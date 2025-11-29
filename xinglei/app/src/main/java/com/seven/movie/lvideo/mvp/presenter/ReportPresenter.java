package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import android.os.Bundle;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.mvp.BasePresenter;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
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
        }
    }

    public void submitReport(String str, String str2) {
        ReportSubmitBean reportSubmitBean = new ReportSubmitBean();
        reportSubmitBean.setContent(str);
        reportSubmitBean.setTypeList(str2);
        reportSubmitBean.setUserId(this.upId);
        int i = this.vId;
        if (i != 0) {
            reportSubmitBean.setVideoId(Integer.valueOf(i));
        }
        reportSubmitBean.setVideoName(this.title);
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
}
