package com.rabbiter.oes.serviceimpl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rabbiter.oes.entity.TestManage;
import com.rabbiter.oes.mapper.TestManageMapper;
import com.rabbiter.oes.service.TestManageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Random;

@Service
public class TestManageServiceImpl implements TestManageService {
    @Autowired
    private TestManageMapper testManageMapper;
    @Autowired
    private PaperServiceImpl paperService;

    private void setMaxScore(List<TestManage> testManageList) {
        for (TestManage testManage : testManageList) {
            testManage.setTotalScore(paperService.getMaxScore(testManage.getPaperId()));
        }
    }

    @Override
    public List<TestManage> findAll() {
        Page<TestManage> testManage = new Page<>(0,9999);
        List<TestManage> testManageList = testManageMapper.findAll(testManage).getRecords();
        setMaxScore(testManageList);
        return testManageList;
    }

    @Override
    public IPage<TestManage> findAll(Page<TestManage> page) {
        IPage<TestManage> iPage = testManageMapper.findAll(page);
        setMaxScore(iPage.getRecords());
        return iPage;
    }

    @Override
    public TestManage findById(Integer testCode) {
        TestManage testManage = testManageMapper.findById(testCode);
        testManage.setTotalScore(paperService.getMaxScore(testManage.getPaperId()));
        return testManage;
    }

    @Override
    public int delete(Integer testCode) {
        // 移除题目关联
        TestManage testManage = testManageMapper.findById(testCode);
        if(testManage == null) {
            return 0;
        }
        paperService.deleteByPaperId(testManage.getPaperId());
        return testManageMapper.delete(testCode);
    }

    @Override
    public int update(TestManage testmanage) {
        return testManageMapper.update(testmanage);
    }

    @Override
    public int add(TestManage testmanage) {
        return testManageMapper.add(testmanage);
    }

    @Override
    public TestManage findOnlyPaperId() {
//        int max=999999;
//        int min=1;
//        Random random = new Random();
//        TestManage testManage = new TestManage();
//        testManage.setPaperId(random.nextInt(max)%(max-min+1) + min);
//        return testManage;
        return testManageMapper.findOnlyPaperId();
    }
}
