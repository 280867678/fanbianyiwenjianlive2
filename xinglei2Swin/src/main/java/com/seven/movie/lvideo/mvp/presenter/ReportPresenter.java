package com.seven.movie.lvideo.mvp.presenter;

import android.content.Intent;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.api.BaseReq;
import com.seven.movie.lvideo.mvp.contract.ReportContract$Model;
import com.seven.movie.lvideo.mvp.contract.ReportContract$View;
import com.seven.movie.lvideo.mvp.model.entity.ReportSubmitBean;
import javax.inject.Inject;

@ActivityScope
public class ReportPresenter extends HLWBasePresenter<ReportContract$Model, ReportContract$View> {
    private String title;
    private int upId;
    private int vId;

    @Inject
    public ReportPresenter(ReportContract$Model reportContract$Model, ReportContract$View reportContract$View) {
        super(reportContract$Model, reportContract$View);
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

    public void init(Intent intent) {
        super.init(intent);
        intent = intent.getExtras();
        if (intent != null) {
            this.upId = intent.getInt(ApiConstant.DATA);
            this.vId = intent.getInt(ApiConstant.VIDEO_ID);
            this.title = intent.getString("title");
        }
    }

    public void submitReport(String str, String str2) {
        ReportSubmitBean reportSubmitBean = new ReportSubmitBean();
        reportSubmitBean.setContent(str);
        reportSubmitBean.setTypeList(str2);
        reportSubmitBean.setUserId(this.upId);
        str = this.vId;
        if (str != null) {
            reportSubmitBean.setVideoId(Integer.valueOf(str));
        }
        reportSubmitBean.setVideoName(this.title);
        str = new BaseReq();
        str.setData(reportSubmitBean);
        ((ReportContract$Model) this.mModel).submitShortVideoFeedback(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<String>(this.mApplication) {
            public void onSuccessHandler(String str) throws Exception {
                ToastUtils.showShort("提交成功");
                ((ReportContract$View) ReportPresenter.this.mRootView).killMyself();
            }

            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
            }
        });
    }
}
