package com.seven.movie.lvideo.mvp.presenter;

import android.os.Bundle;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract$Model;
import com.seven.movie.lvideo.mvp.contract.MyLVideoWorksContract$View;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class MyLVideoWorksPresenter extends HLWBasePresenter<MyLVideoWorksContract$Model, MyLVideoWorksContract$View> {
    private int from;
    private LVideoModelService lVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    private UploadService mUploadService = ((UploadService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SERVICE));
    private UpUserStat oldData;
    private int position;
    private int videoType;

    @Inject
    public MyLVideoWorksPresenter(MyLVideoWorksContract$Model myLVideoWorksContract$Model, MyLVideoWorksContract$View myLVideoWorksContract$View) {
        super(myLVideoWorksContract$Model, myLVideoWorksContract$View);
    }

    public void init(Bundle bundle) {
        super.init(bundle);
        if (bundle != null) {
            this.position = bundle.getInt("position", 0);
            this.videoType = bundle.getInt("video_type");
            this.from = bundle.getInt(ApiConstant.FROM);
        }
        ((MyLVideoWorksContract$View) this.mRootView).initView(this.position);
        bundle = this.lVideoModelService;
        if (bundle != null) {
            IRepositoryManager iRepositoryManager = this.mRepositoryManager;
            if (iRepositoryManager != null) {
                bundle.initModelService(iRepositoryManager);
            }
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

    @Subscriber(tag = "jump_to_review")
    public void currentPosition(boolean z) {
        if (z && this.videoType == 2) {
            ((MyLVideoWorksContract$View) this.mRootView).showReviewPosition();
        } else if (!z && this.videoType) {
            ((MyLVideoWorksContract$View) this.mRootView).showReviewPosition();
        }
    }
}
