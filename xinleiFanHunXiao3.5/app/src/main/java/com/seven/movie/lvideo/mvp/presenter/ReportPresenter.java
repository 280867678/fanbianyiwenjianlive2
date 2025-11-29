package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.lvideo.mvp.contract.ReportContract;
import com.seven.movie.lvideo.mvp.model.entity.ReportSubmitBean;
import javax.inject.Inject;

@ActivityScope
/* loaded from: classes14.dex */
public class ReportPresenter extends HLWBasePresenter<ReportContract.Model, ReportContract.View> {
    private String title;
    private int upId;
    private int vId;
    private boolean isVideo = false;
    private boolean isJump = false;

    @Inject
    public ReportPresenter(ReportContract.Model model, ReportContract.View view) {
        super(model, view);
    }

    public int getUpId() {
        return this.upId;
    }

    public int getvId() {
        return this.vId;
    }

    public String getTitle() {
        return this.title;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        Bundle extras = intent.getExtras();
        if (extras != null) {
            this.upId = extras.getInt(ApiConstant.DATA);
            this.vId = extras.getInt(ApiConstant.VIDEO_ID);
            this.title = extras.getString("title");
            this.isJump = extras.getBoolean(ApiConstant.IS_JUMP_ACTIVITY);
            this.isVideo = extras.getBoolean(ApiConstant.IS_VIDEO);
            initData();
        }
    }

    public void initData() {
        String str = "举报用户";
        ((ReportContract.View) this.mRootView).setTitle(this.isVideo ? "举报视频" : str);
        if (this.isJump) {
            ((ReportContract.View) this.mRootView).setRightText("举报视频");
        } else {
            ReportContract.View view = (ReportContract.View) this.mRootView;
            if (!this.isVideo) {
                str = "";
            }
            view.setRightText(str);
        }
        ((ReportContract.View) this.mRootView).setVideoType(this.isVideo);
    }

    public void submitReport(String str, String str2) {
        ReportSubmitBean reportSubmitBean = new ReportSubmitBean();
        reportSubmitBean.setContent(str);
        reportSubmitBean.setTypeList(str2);
        if (this.isVideo) {
            reportSubmitBean.setVideoId(Integer.valueOf(this.vId));
            reportSubmitBean.setVideoName(this.title);
        }
        reportSubmitBean.setUserId(this.upId);
        BaseReq baseReq = new BaseReq();
        baseReq.setData(reportSubmitBean);
        ((ReportContract.Model) this.mModel).submitShortVideoFeedback(baseReq).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) { // from class: com.seven.movie.lvideo.mvp.presenter.ReportPresenter.1
            public void onSuccessHandler(String str3) throws Exception {
                ToastUtils.showShort("提交成功");
                ((ReportContract.View) ((BasePresenter) ReportPresenter.this).mRootView).killMyself();
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str3) {
                super.onErrorHandlerCode(str3);
            }
        });
    }

    public void startActivity() {
        if (this.isJump) {
            ((ReportContract.View) this.mRootView).killMyself();
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt(ApiConstant.DATA, this.upId);
        bundle.putInt(ApiConstant.VIDEO_ID, this.vId);
        bundle.putString("title", this.title);
        bundle.putBoolean(ApiConstant.IS_JUMP_ACTIVITY, true);
        bundle.putBoolean(ApiConstant.IS_VIDEO, false);
        Utils.navigation(AppManager.getAppManager().getTopActivity(), RouterHub.LVideo.LVIDEO_REPORT_ACTIVITY, bundle);
    }
}
