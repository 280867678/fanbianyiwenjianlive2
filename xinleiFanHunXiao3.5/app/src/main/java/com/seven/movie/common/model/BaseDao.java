package com.seven.movie.common.model;

import com.jess.arms.integration.IRepositoryManager;

/* loaded from: classes10.dex */
public class BaseDao {
    protected IRepositoryManager mRepositoryManager;

    public BaseDao(IRepositoryManager iRepositoryManager) {
        this.mRepositoryManager = iRepositoryManager;
    }
}
