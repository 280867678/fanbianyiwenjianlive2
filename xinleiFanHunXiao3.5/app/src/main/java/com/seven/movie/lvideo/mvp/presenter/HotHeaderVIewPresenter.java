package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.mvp.BasePresenter;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract;
import com.seven.movie.lvideo.mvp.model.entity.HotTopBean;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import java.util.List;
import javax.inject.Inject;

/* loaded from: classes14.dex */
public class HotHeaderVIewPresenter extends HLWBasePresenter<HotHeaderVIewContract.Model, HotHeaderVIewContract.View> {
    @Inject
    public HotHeaderVIewPresenter(HotHeaderVIewContract.Model model, HotHeaderVIewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void queryRankTopOne() {
        ((HotHeaderVIewContract.Model) this.mModel).queryShortUserRankTopOne(new BaseReq()).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<HotTopBean>>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.HotHeaderVIewPresenter.1
            public void onSuccessHandler(List<HotTopBean> list) throws Exception {
                ((HotHeaderVIewContract.View) ((BasePresenter) HotHeaderVIewPresenter.this).mRootView).showTopOne(list);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
        queryShortRank();
    }

    public void queryShortRank() {
        BasePageReq basePageReq = new BasePageReq();
        basePageReq.setData(new SortRankRule(1, 2));
        ((HotHeaderVIewContract.Model) this.mModel).queryShortRank(basePageReq).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<LVideoPage>>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.HotHeaderVIewPresenter.2
            public void onSuccessHandler(List<LVideoPage> list) throws Exception {
                ((HotHeaderVIewContract.View) ((BasePresenter) HotHeaderVIewPresenter.this).mRootView).showRank(list);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
