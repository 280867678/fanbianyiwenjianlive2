package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import android.util.Log;
import androidx.annotation.Nullable;
import com.jess.arms.di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonsdk.core.RouterHub.LVideoComponent;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.lvideo.mvp.contract.LVideoContract$Model;
import com.seven.movie.lvideo.mvp.contract.LVideoContract$View;
import com.seven.movie.lvideo.mvp.mgr.LVideoPlayerManager;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class LVideoPresenter extends HLWBasePresenter<LVideoContract$Model, LVideoContract$View> {
    private boolean hasBack;

    @Inject
    public LVideoPresenter(LVideoContract$Model lVideoContract$Model, LVideoContract$View lVideoContract$View) {
        super(lVideoContract$Model, lVideoContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
    }

    protected void initParameter(@Nullable Bundle bundle) {
        super.initParameter(bundle);
        if (bundle != null) {
            this.hasBack = bundle.getBoolean(LVideoComponent.ARG_L_VIDEO_HAS_BACK, false);
        }
        ((LVideoContract$View) this.mRootView).showBackView(this.hasBack);
        ((LVideoContract$View) this.mRootView).showUpload(SessionManager.getDefault().getSessionBrand().isVideoUpFlag());
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshUserInfo(int i) {
        if (1 != i && 9 != i) {
            LVideoPlayerManager.getInstance().clearVideoAdr();
        }
    }

    @Subscriber(tag = "start_upload_activity")
    public void startUploadActivity(boolean z) {
        getUploadConfig();
    }

    public void getUploadConfig() {
        if (StartActivityUtils.isLogin()) {
            StartActivityUtils.upload();
        }
    }

    @Subscriber(tag = "short_video_back")
    public void shortVideoBack(int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("shortVideoBack:");
        stringBuilder.append(i);
        Log.i("LVide", stringBuilder.toString());
        if (this.hasBack && i == 1) {
            ((LVideoContract$View) this.mRootView).videoResume();
        } else if (i == 2) {
            ((LVideoContract$View) this.mRootView).videoResume();
        }
    }
}
