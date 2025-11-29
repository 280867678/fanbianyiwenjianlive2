package com.seven.movie.common.base;

import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.common.ModelService;
import javax.inject.Inject;

/* loaded from: classes10.dex */
public abstract class HModelPresenter<S extends ModelService, M extends IModel, V extends IView> extends HLWBasePresenter<M, V> {
    protected S mModelService;
    @Inject
    protected IRepositoryManager mRepositoryManager;

    protected String initModelServiceUri() {
        return "";
    }

    public HModelPresenter(M m, V v) {
        super(m, v);
        String initModelServiceUri = initModelServiceUri();
        if (StringUtils.isNotEmpty(initModelServiceUri)) {
            this.mModelService = (S) ((ModelService) ARouter.getInstance().build(initModelServiceUri).navigation());
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init() {
        IRepositoryManager iRepositoryManager;
        super.init();
        S s = this.mModelService;
        if (s != null && (iRepositoryManager = this.mRepositoryManager) != null) {
            s.initModelService(iRepositoryManager);
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        this.mRepositoryManager = null;
    }
}
