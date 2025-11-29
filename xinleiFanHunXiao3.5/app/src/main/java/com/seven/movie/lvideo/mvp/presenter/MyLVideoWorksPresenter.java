package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class MyLVideoWorksPresenter extends HLWBasePresenter<MyLVideoWorksContract.Model, MyLVideoWorksContract.View> {
    private int from;
    private LVideoModelService lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    private UploadService mUploadService = (UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
    private UpUserStat oldData;
    private int position;
    private int videoType;

    @Inject
    public MyLVideoWorksPresenter(MyLVideoWorksContract.Model model, MyLVideoWorksContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        IRepositoryManager iRepositoryManager;
        super.init(bundle);
        if (bundle != null) {
            this.position = bundle.getInt("position", 0);
            this.videoType = bundle.getInt("video_type");
            this.from = bundle.getInt(ApiConstant.FROM);
        }
        ((MyLVideoWorksContract.View) this.mRootView).initView(this.position);
        LVideoModelService lVideoModelService = this.lVideoModelService;
        if (lVideoModelService != null && (iRepositoryManager = this.mRepositoryManager) != null) {
            lVideoModelService.initModelService(iRepositoryManager);
        }
    }

    public boolean isUploadFrom() {
        return this.from == 100;
    }

    public boolean isShortVideo() {
        return this.videoType == 2;
    }

    public int getVideoType() {
        return this.videoType;
    }

    @Subscriber(tag = EventBusHub.JUMP_TO_REVIEW)
    public void currentPosition(boolean z) {
        if (z && this.videoType == 2) {
            ((MyLVideoWorksContract.View) this.mRootView).showReviewPosition();
        } else if (!z && this.videoType == 1) {
            ((MyLVideoWorksContract.View) this.mRootView).showReviewPosition();
        }
    }
}
