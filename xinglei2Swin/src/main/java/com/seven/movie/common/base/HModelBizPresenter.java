package com.seven.movie.common.base;

import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.common.BizService;
import com.seven.movie.commonservice.common.ModelService;
import javax.inject.Inject;

public abstract class HModelBizPresenter<S extends ModelService, B extends BizService, M extends IModel, V extends IView> extends HModelPresenter<S, M, V> {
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

    public HModelBizPresenter(M m, V v) {
        super(m, v);
        m = initModelServiceUri();
        if (StringUtils.isNotEmpty(m) != null) {
            this.mModelService = (ModelService) ARouter.getInstance().build(m).navigation();
        }
        m = initBizServiceUri();
        if (StringUtils.isNotEmpty(m) != null) {
            this.mBizService = (BizService) ARouter.getInstance().build(m).navigation();
        }
    }

    public void init() {
        super.init();
        ModelService modelService = this.mModelService;
        if (modelService != null) {
            IRepositoryManager iRepositoryManager = this.mRepositoryManager;
            if (iRepositoryManager != null) {
                modelService.initModelService(iRepositoryManager);
            }
        }
    }

    public void onDestroy() {
        super.onDestroy();
        this.mRepositoryManager = null;
    }
}
