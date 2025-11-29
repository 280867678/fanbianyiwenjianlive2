package com.seven.movie.common.base;

import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.IModel;
import com.jess.arms.mvp.IView;
import com.seven.movie.commonservice.common.BizService;
import javax.inject.Inject;

public abstract class HBizPresenter<B extends BizService, M extends IModel, V extends IView> extends HLWBasePresenter<M, V> {
    protected B mBizService;
    @Inject
    protected IRepositoryManager mRepositoryManager;

    protected String initBizServiceUri() {
        return "";
    }

    public HBizPresenter(M m, V v) {
        super(m, v);
        m = initBizServiceUri();
        if (StringUtils.isNotEmpty(m) != null) {
            this.mBizService = (BizService) ARouter.getInstance().build(m).navigation();
        }
    }

    public void init() {
        super.init();
    }

    public void onDestroy() {
        super.onDestroy();
        this.mRepositoryManager = null;
    }
}
