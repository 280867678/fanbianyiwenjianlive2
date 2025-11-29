package com.seven.movie.commonservice.common;

import com.alibaba.android.arouter.facade.template.IProvider;
import com.jess.arms.integration.IRepositoryManager;

public interface ModelService extends IProvider {
    void initModelService(IRepositoryManager iRepositoryManager);
}
