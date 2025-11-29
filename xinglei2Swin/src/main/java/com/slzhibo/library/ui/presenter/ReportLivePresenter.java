package com.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.R;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.ui.view.iview.IReportLiveView;
import com.slzhibo.library.utils.AppUtils;
import io.reactivex.ObservableSource;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class ReportLivePresenter extends BasePresenter<IReportLiveView> {
    public ReportLivePresenter(Context context, IReportLiveView iReportLiveView) {
        super(context, iReportLiveView);
    }

    public void getReportTypeList() {
        ((IReportLiveView) getView()).onReportTypeListSuccess(getTypeList());
    }

    public void submitReport(boolean z, String str, String str2, String str3, String str4) {
        if (z) {
            this.mApiService.getSaveReportService(new RequestParams().getReportLiveParams(str, str2, str3, null, str4)).map(new ServerResultFunction<Object>() {
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBackImpl<Object>() {
                public void onError(int i, String str) {
                }

                public void onSubscribeCallBack(Disposable disposable) {
                    super.onSubscribeCallBack(disposable);
                    ReportLivePresenter.this.baseCompositeDisposableAdd(disposable);
                }

                public void onSuccess(Object obj) {
                    if (obj != null && ReportLivePresenter.this.isViewNull() == null) {
                        ((IReportLiveView) ReportLivePresenter.this.getView()).onReportSuccess();
                    }
                }
            }, true));
        } else {
            this.mApiService.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(AppUtils.getScreenshotPath()))).map(new ServerResultFunction<UploadFileEntity>() {
            }).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).flatMap(new -$$Lambda$ReportLivePresenter$EgeTUqVmWL0hg71pNkVKswyT74A(this, str, str2, str3, str4)).onErrorResumeNext(new HttpResultFunction()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBackImpl<Object>() {
                public void onError(int i, String str) {
                }

                public void onSubscribeCallBack(Disposable disposable) {
                    super.onSubscribeCallBack(disposable);
                    ReportLivePresenter.this.baseCompositeDisposableAdd(disposable);
                }

                public void onSuccess(Object obj) {
                    if (obj != null && ReportLivePresenter.this.isViewNull() == null) {
                        ((IReportLiveView) ReportLivePresenter.this.getView()).onReportSuccess();
                    }
                }
            }, true));
        }
    }

    public /* synthetic */ ObservableSource lambda$submitReport$0$ReportLivePresenter(String str, String str2, String str3, String str4, UploadFileEntity uploadFileEntity) throws Exception {
        return this.mApiService.getSaveReportService(new RequestParams().getReportLiveParams(str, str2, str3, uploadFileEntity.getFilename(), str4)).map(new ServerResultFunction<Object>() {
        });
    }

    private List<ReportTypeEntity> getTypeList() {
        List<ReportTypeEntity> arrayList = new ArrayList();
        r1 = new String[6];
        int i = 0;
        r1[0] = getContext().getString(R.string.fq_report_live_radio_1);
        r1[1] = getContext().getString(R.string.fq_report_live_radio_2);
        r1[2] = getContext().getString(R.string.fq_report_live_radio_3);
        r1[3] = getContext().getString(R.string.fq_report_live_radio_4);
        r1[4] = getContext().getString(R.string.fq_report_live_radio_5);
        r1[5] = getContext().getString(R.string.fq_report_live_radio_6);
        String[] strArr = new String[]{"1", "2", "3", "4", "5", "6"};
        while (i < r1.length) {
            ReportTypeEntity reportTypeEntity = new ReportTypeEntity();
            reportTypeEntity.desc = r1[i];
            reportTypeEntity.code = strArr[i];
            arrayList.add(reportTypeEntity);
            i++;
        }
        return arrayList;
    }
}
