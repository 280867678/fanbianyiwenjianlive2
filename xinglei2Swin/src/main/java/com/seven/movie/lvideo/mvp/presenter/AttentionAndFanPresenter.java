package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract$Model;
import com.seven.movie.lvideo.mvp.contract.AttentionAndFanContract$View;
import javax.inject.Inject;

@ActivityScope
public class AttentionAndFanPresenter extends HLWBasePresenter<AttentionAndFanContract$Model, AttentionAndFanContract$View> {
    private int type = null;

    @Inject
    public AttentionAndFanPresenter(AttentionAndFanContract$Model attentionAndFanContract$Model, AttentionAndFanContract$View attentionAndFanContract$View) {
        super(attentionAndFanContract$Model, attentionAndFanContract$View);
    }

    public void init(Bundle bundle) {
        if (bundle != null) {
            this.type = bundle.getInt("type", 0);
            ((AttentionAndFanContract$View) this.mRootView).setSelect(this.type);
        }
        super.init(bundle);
        queryUpUserStat();
    }

    private void queryUpUserStat() {
        ((AttentionAndFanContract$Model) this.mModel).queryUpUserStat(SessionManager.getDefault().getSessionUser().getUserId()).compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<UpUserStat>(this.mApplication) {
            public void onSuccessHandler(UpUserStat upUserStat) throws Exception {
                if (upUserStat != null) {
                    ((AttentionAndFanContract$View) AttentionAndFanPresenter.this.mRootView).initTittle(upUserStat);
                }
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
