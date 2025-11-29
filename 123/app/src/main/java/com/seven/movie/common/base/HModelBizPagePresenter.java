package com.seven.movie.common.base;

import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IModel;
import com.seven.movie.common.mvp.IPageView;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.common.ModelService;
import javax.inject.Inject;

/* loaded from: classes10.dex */
public abstract class HModelBizPagePresenter<S extends ModelService, B extends BizService, M extends IModel, V extends IPageView, P> extends HLWBasePagePresenter<M, V, P> {
    protected B mBizService;
    protected S mModelService;
    @Inject
    protected IRepositoryManager mRepositoryManager;

    protected String initBizServiceUri() {
        return "";
    }

    protected String initModelServiceUri() {
        return "";
    }

    public HModelBizPagePresenter(M m, V v) {
        super(m, v);
        String initModelServiceUri = initModelServiceUri();
        if (StringUtils.isNotEmpty(initModelServiceUri)) {
            this.mModelService = (S) ((ModelService) ARouter.getInstance().build(initModelServiceUri).navigation());
        }
        String initBizServiceUri = initBizServiceUri();
        if (StringUtils.isNotEmpty(initBizServiceUri)) {
            this.mBizService = (B) ((BizService) ARouter.getInstance().build(initBizServiceUri).navigation());
        }
    }

    @Override // com.seven.movie.common.base.HLWBasePagePresenter, com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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
