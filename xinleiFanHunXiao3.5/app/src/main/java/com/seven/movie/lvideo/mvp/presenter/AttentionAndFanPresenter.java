package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class AttentionAndFanPresenter extends HLWBasePresenter<AttentionAndFanContract.Model, AttentionAndFanContract.View> {
    private int type = 0;

    @Inject
    public AttentionAndFanPresenter(AttentionAndFanContract.Model model, AttentionAndFanContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type", 0);
            ((AttentionAndFanContract.View) this.mRootView).setSelect(this.type);
        }
        super.init(bundle);
        queryUpUserStat();
    }

    private void queryUpUserStat() {
        ((AttentionAndFanContract.Model) this.mModel).queryUpUserStat(SessionManager.getDefault().getSessionUser().getUserId()).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<UpUserStat>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.AttentionAndFanPresenter.1
            public void onSuccessHandler(UpUserStat upUserStat) throws Exception {
                if (upUserStat != null) {
                    ((AttentionAndFanContract.View) ((BasePresenter) AttentionAndFanPresenter.this).mRootView).initTittle(upUserStat);
                }
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
