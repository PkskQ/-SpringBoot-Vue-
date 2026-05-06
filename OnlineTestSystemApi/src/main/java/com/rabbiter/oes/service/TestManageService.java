package com.rabbiter.oes.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rabbiter.oes.entity.TestManage;

import java.util.List;

public interface TestManageService {

    /**
     * 不分页查询所有测试信息
     */
    List<TestManage> findAll();
    IPage<TestManage> findAll(Page<TestManage> page);

    TestManage findById(Integer testCode);

    int delete(Integer testCode);

    int update(TestManage testmanage);

    int add(TestManage testmanage);

    TestManage findOnlyPaperId();


}
