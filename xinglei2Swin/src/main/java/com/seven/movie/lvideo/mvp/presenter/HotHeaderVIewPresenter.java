package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.BasePageReq;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.commonservice.content.bean.LVideoPage;
import com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract$Model;
import com.seven.movie.lvideo.mvp.contract.HotHeaderVIewContract$View;
import com.seven.movie.lvideo.mvp.model.entity.HotTopBean;
import com.seven.movie.lvideo.mvp.model.entity.SortRankRule;
import java.util.List;
import javax.inject.Inject;

public class HotHeaderVIewPresenter extends HLWBasePresenter<HotHeaderVIewContract$Model, HotHeaderVIewContract$View> {
    @Inject
    public HotHeaderVIewPresenter(HotHeaderVIewContract$Model hotHeaderVIewContract$Model, HotHeaderVIewContract$View hotHeaderVIewContract$View) {
        super(hotHeaderVIewContract$Model, hotHeaderVIewContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }

    public void queryRankTopOne() {
        ((HotHeaderVIewContract$Model) this.mModel).queryShortUserRankTopOne(new BaseReq()).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<HotTopBean>>(this.mApplication) {
            public void onSuccessHandler(List<HotTopBean> list) throws Exception {
                ((HotHeaderVIewContract$View) HotHeaderVIewPresenter.this.mRootView).showTopOne(list);
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
        queryShortRank();
    }

    public void queryShortRank() {
        BaseReq basePageReq = new BasePageReq();
        basePageReq.setData(new SortRankRule(1, 2));
        ((HotHeaderVIewContract$Model) this.mModel).queryShortRank(basePageReq).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<List<LVideoPage>>(this.mApplication) {
            public void onSuccessHandler(List<LVideoPage> list) throws Exception {
                ((HotHeaderVIewContract$View) HotHeaderVIewPresenter.this.mRootView).showRank(list);
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
