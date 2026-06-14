package com.exam.controller;

import com.exam.config.Result;
import com.exam.entity.Chapter;
import com.exam.entity.User;
import com.exam.service.ChapterService;
import com.exam.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class AdminController {
    private final UserService userService;
    private final ChapterService chapterService;
    
    @Autowired
    public AdminController(UserService userService, ChapterService chapterService) {
        this.userService = userService;
        this.chapterService = chapterService;
    }
    
    @RequestMapping(value = "/admin_user.php", method = {RequestMethod.GET, RequestMethod.POST})
    public Result<?> adminUser(@RequestParam String action,
                              @RequestBody(required = false) User user,
                              @RequestParam(required = false) Integer id,
                              HttpSession session) {
        if (!userService.isAdmin(session)) {
            return Result.error(403, "需要管理员权限");
        }
        
        try {
            switch (action) {
                case "list":
                    return Result.success("获取成功", userService.findAll());
                case "add":
                    userService.save(user);
                    return Result.success("添加成功");
                case "edit":
                    userService.save(user);
                    return Result.success("修改成功");
                case "delete":
                    userService.deleteById(id);
                    return Result.success("删除成功");
                default:
                    return Result.error("无效操作");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
    
    @RequestMapping(value = "/admin_chapter.php", method = {RequestMethod.GET, RequestMethod.POST})
    public Result<?> adminChapter(@RequestParam String action,
                                 @RequestBody(required = false) Chapter chapter,
                                 @RequestParam(required = false) Integer id,
                                 HttpSession session) {
        if (!userService.isAdmin(session)) {
            return Result.error(403, "需要管理员权限");
        }
        
        try {
            switch (action) {
                case "list":
                    return Result.success("获取成功", chapterService.findAll());
                case "add":
                    chapterService.save(chapter);
                    return Result.success("添加成功");
                case "edit":
                    chapterService.save(chapter);
                    return Result.success("修改成功");
                case "delete":
                    chapterService.deleteById(id);
                    return Result.success("删除成功");
                default:
                    return Result.error("无效操作");
            }
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
