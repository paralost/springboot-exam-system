package com.exam.controller;

import com.exam.config.Result;
import com.exam.entity.Question;
import com.exam.service.QuestionService;
import com.exam.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

@RestController
public class QuestionController {
    private final QuestionService questionService;
    private final UserService userService;
    
    @Autowired
    public QuestionController(QuestionService questionService, UserService userService) {
        this.questionService = questionService;
        this.userService = userService;
    }
    
    @GetMapping("/getQuestionList.php")
    public Result<?> getQuestionList(@RequestParam(defaultValue = "random") String mode,
                                    @RequestParam(required = false) String chapter,
                                    @RequestParam(defaultValue = "50") int limit,
                                    HttpSession session) {
        if (!userService.isLoggedIn(session)) {
            return Result.error(401, "请先登录");
        }
        
        Integer userId = userService.getCurrentUserId(session);
        List<Question> questions;
        
        switch (mode) {
            case "chapter":
                questions = questionService.findByChapter(chapter);
                break;
            case "wrong":
                questions = questionService.findWrongQuestions(userId);
                break;
            case "favorite":
                questions = questionService.findFavoriteQuestions(userId);
                break;
            default:
                questions = questionService.findRandomQuestions(limit);
        }
        
        return Result.success("获取成功", questions);
    }
    
    @GetMapping("/getQuestionDetail.php")
    public Result<?> getQuestionDetail(@RequestParam Integer id, HttpSession session) {
        if (!userService.isLoggedIn(session)) {
            return Result.error(401, "请先登录");
        }
        
        Question question = questionService.findById(id);
        if (question == null) {
            return Result.error("题目不存在");
        }
        
        return Result.success("获取成功", question);
    }
    
    @GetMapping("/getChapters.php")
    public Result<?> getChapters() {
        List<String> chapters = questionService.findDistinctChapters();
        return Result.success("获取成功", chapters);
    }
    
    @RequestMapping(value = "/admin_question.php", method = {RequestMethod.GET, RequestMethod.POST})
    public Result<?> adminQuestion(@RequestParam String action,
                                  @RequestBody(required = false) Question question,
                                  @RequestParam(required = false) Integer id,
                                  HttpSession session) {
        if (!userService.isAdmin(session)) {
            return Result.error(403, "需要管理员权限");
        }
        
        try {
            switch (action) {
                case "list":
                    return Result.success("获取成功", questionService.findAll());
                case "add":
                    questionService.save(question);
                    return Result.success("添加成功");
                case "edit":
                    questionService.save(question);
                    return Result.success("修改成功");
                case "delete":
                    questionService.deleteById(id);
                    return Result.success("删除成功");
                default:
                    return Result.error("无效操作");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @PostMapping("/csv_import.php")
    public Result<?> csvImport(@RequestParam("file") MultipartFile file, HttpSession session) {
        if (!userService.isAdmin(session)) {
            return Result.error(403, "需要管理员权限");
        }
        
        try {
            questionService.importCsv(file);
            return Result.success("导入成功");
        } catch (Exception e) {
            return Result.error("导入失败: " + e.getMessage());
        }
    }
}
