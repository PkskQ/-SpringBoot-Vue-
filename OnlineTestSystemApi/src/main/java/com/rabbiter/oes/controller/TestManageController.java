package com.rabbiter.oes.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rabbiter.oes.entity.ApiResult;
import com.rabbiter.oes.entity.TestManage;
import com.rabbiter.oes.serviceimpl.TestManageServiceImpl;
import com.rabbiter.oes.util.ApiResultHandler;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class TestManageController {

    @Autowired
    private TestManageServiceImpl testManageService;

    @GetMapping("/tests")
    public ApiResult findAll(){
        System.out.println("不分页查询所有试卷");
        ApiResult apiResult;
        apiResult = ApiResultHandler.buildApiResult(200, "请求成功！", testManageService.findAll());
        return apiResult;
    }

    @GetMapping("/tests/{page}/{size}")
    public ApiResult findAll(@PathVariable("page") Integer page, @PathVariable("size") Integer size){
        System.out.println("分页查询所有试卷");
        ApiResult apiResult;
        Page<TestManage> testManage = new Page<>(page,size);
        IPage<TestManage> all = testManageService.findAll(testManage);
        apiResult = ApiResultHandler.buildApiResult(200, "请求成功！", all);
        return apiResult;
    }

    @GetMapping("/test/{testCode}")
    public ApiResult findById(@PathVariable("testCode") Integer testCode){
        System.out.println("根据ID查找");
        TestManage res = testManageService.findById(testCode);
        if(res == null) {
            return ApiResultHandler.buildApiResult(10000,"测试编号不存在",null);
        }
        return ApiResultHandler.buildApiResult(200,"请求成功！",res);
    }

    @DeleteMapping("/test/{testCode}")
    public ApiResult deleteById(@PathVariable("testCode") Integer testCode){
        int res = testManageService.delete(testCode);
        return ApiResultHandler.buildApiResult(200,"删除成功",res);
    }

    @PutMapping("/test")
    public ApiResult update(@RequestBody TestManage testmanage){
        int res = testManageService.update(testmanage);
//        if (res == 0) {
//            return ApiResultHandler.buildApiResult(20000,"请求参数错误");
//        }
        System.out.print("更新操作执行---");
        return ApiResultHandler.buildApiResult(200,"更新成功",res);
    }

    @PostMapping("/test")
    public ApiResult add(@RequestBody TestManage testmanage){
        int res = testManageService.add(testmanage);
        if (res ==1) {
            return ApiResultHandler.buildApiResult(200, "添加成功", res);
        } else {
            return  ApiResultHandler.buildApiResult(400,"添加失败",res);
        }
    }

    @GetMapping("/testManagePaperId")
    public ApiResult findOnlyPaperId() {
        TestManage res = testManageService.findOnlyPaperId();
        if (res != null) {
            return ApiResultHandler.buildApiResult(200,"请求成功",res);
        }
        return ApiResultHandler.buildApiResult(400,"请求失败",res);
    }
}
