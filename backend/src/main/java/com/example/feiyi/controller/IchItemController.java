package com.example.feiyi.controller;

import com.example.feiyi.entity.IchItem;
import com.example.feiyi.service.IchItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/ich-items")
public class IchItemController {
    @Autowired
    private IchItemService ichItemService;
    
    @GetMapping
    public Map<String, Object> findAll() {
        Map<String, Object> response = new HashMap<>();
        List<IchItem> items = ichItemService.findAll();
        response.put("success", true);
        response.put("data", items);
        return response;
    }
    
    @GetMapping("/{id}")
    public Map<String, Object> findById(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        IchItem item = ichItemService.findById(id);
        if (item != null) {
            response.put("success", true);
            response.put("data", item);
        } else {
            response.put("success", false);
            response.put("message", "项目不存在");
        }
        return response;
    }
    
    @PostMapping
    public Map<String, Object> save(@RequestBody IchItem ichItem) {
        Map<String, Object> response = new HashMap<>();
        try {
            ichItemService.save(ichItem);
            response.put("success", true);
            response.put("message", "保存成功");
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "保存失败: " + e.getMessage());
        }
        return response;
    }
    
    @DeleteMapping("/{id}")
    public Map<String, Object> delete(@PathVariable Long id) {
        Map<String, Object> response = new HashMap<>();
        try {
            ichItemService.delete(id);
            response.put("success", true);
            response.put("message", "删除成功");
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "删除失败: " + e.getMessage());
        }
        return response;
    }
}