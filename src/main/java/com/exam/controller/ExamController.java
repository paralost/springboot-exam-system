package com.exam.controller;

import com.exam.config.Result;
import com.exam.service.AnswerRecordService;
import com.exam.service.FavoriteService;
import com.exam.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
public class ExamController {
    private final AnswerRecordService answerRecordService;
    private final FavoriteService favoriteService;
    private final UserService userService;
    
    @Autowired
    public ExamController(AnswerRecordService answerRecordService, FavoriteService favoriteService, UserService userService) {
        this.answerRecordService = answerRecordService;
        this.favoriteService = favoriteService;
        this.userService = userService;
    }
    
    @RequestMapping(value = "/submitAnswer.php", method = {RequestMethod.GET, RequestMethod.POST})
    public Result<?> submitAnswer(@RequestBody(required = false) Map<String, Object> body,
                                 @RequestParam(required = false) Integer question_id,
                                 @RequestParam(required = false) String user_answer,
                                 HttpSession session) {
        if (!userService.isLoggedIn(session)) {
            return Result.error(401, "请先登录");
        }
        
        try {
            Integer userId = userService.getCurrentUserId(session);
            Integer questionId;
            String answer;
            
            // 支持GET参数和POST body两种方式
            if (body != null) {
                questionId = Integer.valueOf(body.get("question_id").toString());
                answer = body.get("user_answer").toString();
            } else {
                questionId = question_id;
                answer = user_answer;
            }
            
            Map<String, Object> result = answerRecordService.submitAnswer(userId, questionId, answer);
            return Result.success("提交成功", result);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @GetMapping("/getStats.php")
    public Result<?> getStats(HttpSession session) {
        if (!userService.isLoggedIn(session)) {
            return Result.error(401, "请先登录");
        }
        
        Integer userId = userService.getCurrentUserId(session);
        Map<String, Object> stats = answerRecordService.getStats(userId);
        return Result.success("获取成功", stats);
    }
    
    @GetMapping("/getRecords.php")
    public Result<?> getRecords(HttpSession session) {
        if (!userService.isLoggedIn(session)) {
            return Result.error(401, "请先登录");
        }
        
        Integer userId = userService.getCurrentUserId(session);
        return Result.success("获取成功", answerRecordService.findByUserId(userId));
    }
    
    @RequestMapping(value = "/favorite.php", method = {RequestMethod.GET, RequestMethod.POST})
    public Result<?> favorite(@RequestParam(defaultValue = "list") String action,
                             @RequestBody(required = false) Map<String, Object> body,
                             @RequestParam(required = false) Integer question_id,
                             HttpSession session) {
        if (!userService.isLoggedIn(session)) {
            return Result.error(401, "请先登录");
        }
        
        Integer userId = userService.getCurrentUserId(session);
        
        if ("toggle".equals(action)) {
            Integer questionId;
            if (body != null) {
                questionId = Integer.valueOf(body.get("question_id").toString());
            } else {
                questionId = question_id;
            }
            Map<String, Object> result = favoriteService.toggleFavorite(userId, questionId);
            return Result.success(result.get("favorited").equals(true) ? "收藏成功" : "取消收藏", result);
        }
        
        return Result.success("获取成功", null);
    }
}
