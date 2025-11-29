package com.seven.movie.common.task;

import com.alibaba.android.alpha.Task;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IView;
import io.reactivex.ObservableTransformer;

/* loaded from: classes10.dex */
public abstract class HModelTask<T extends IView> extends Task {
    protected ObservableTransformer mCompose;
    protected IRepositoryManager mRepositoryManager;
    protected T mView;

    protected void init() {
    }

    public HModelTask(IRepositoryManager iRepositoryManager, ObservableTransformer observableTransformer, T t) {
        this.mView = t;
        this.mRepositoryManager = iRepositoryManager;
        this.mCompose = observableTransformer;
        this.mIsCurThread = true;
        init();
    }
}
