package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.lvideo.mvp.contract.LVideoContract;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class LVideoPresenter extends HLWBasePresenter<LVideoContract.Model, LVideoContract.View> {
    private boolean hasBack;

    @Inject
    public LVideoPresenter(LVideoContract.Model model, LVideoContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        super.init(bundle);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBasePresenter
    public void initParameter(@Nullable Bundle bundle) {
        super.initParameter(bundle);
        if (bundle != null) {
            this.hasBack = bundle.getBoolean(RouterHub.LVideoComponent.ARG_L_VIDEO_HAS_BACK, false);
        }
        ((LVideoContract.View) this.mRootView).showBackView(this.hasBack);
        ((LVideoContract.View) this.mRootView).showUpload(SessionManager.getDefault().getSessionBrand().isVideoUpFlag());
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshUserInfo(int i) {
        if (1 != i && 9 != i) {
            LVideoPlayerManager.getInstance().clearVideoAdr();
        }
    }

    @Subscriber(tag = EventBusHub.START_UPLOAD_ACTIVITY)
    public void startUploadActivity(boolean z) {
        getUploadConfig();
    }

    public void getUploadConfig() {
        if (StartActivityUtils.isLogin()) {
            StartActivityUtils.upload();
        }
    }

    @Subscriber(tag = EventBusHub.SHORT_VIDEO_BACK)
    public void shortVideoBack(int i) {
        Log.i("LVide", "shortVideoBack:" + i);
        if (this.hasBack && i == 1) {
            ((LVideoContract.View) this.mRootView).videoResume();
        } else if (i == 2) {
            ((LVideoContract.View) this.mRootView).videoResume();
        }
    }
}
