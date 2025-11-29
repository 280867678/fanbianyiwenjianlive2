package com.slzhibo.library.p095ui.presenter;

import android.content.Context;
import com.slzhibo.library.R$string;
import com.slzhibo.library.base.BasePresenter;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBackImpl;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.p095ui.view.iview.IReportLiveView;
import com.slzhibo.library.utils.AppUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p114io.reactivex.ObservableSource;
import p114io.reactivex.android.schedulers.AndroidSchedulers;
import p114io.reactivex.disposables.Disposable;
import p114io.reactivex.functions.Function;
import p114io.reactivex.schedulers.Schedulers;

/* renamed from: com.slzhibo.library.ui.presenter.ReportLivePresenter */
public class ReportLivePresenter extends BasePresenter<IReportLiveView> {
    public ReportLivePresenter(Context context, IReportLiveView iReportLiveView) {
        super(context, iReportLiveView);
    }

    public void getReportTypeList() {
        ((IReportLiveView) getView()).onReportTypeListSuccess(getTypeList());
    }

    public void submitReport(String str, String str2, String str3, String str4) {
        this.mApiService.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(AppUtils.getScreenshotPath()))).map(new ServerResultFunction<UploadFileEntity>(this) {
            /* class com.slzhibo.library.p095ui.presenter.ReportLivePresenter.C33493 */
        }).subscribeOn(Schedulers.m3306io()).observeOn(Schedulers.m3306io()).flatMap(new Function(str, str2, str3, str4) {
            /* class com.slzhibo.library.p095ui.presenter.$$Lambda$ReportLivePresenter$EgeTUqVmWL0hg71pNkVKswyT74A */
            private final /* synthetic */ String f$1;
            private final /* synthetic */ String f$2;
            private final /* synthetic */ String f$3;
            private final /* synthetic */ String f$4;

            {
                this.f$1 = r2;
                this.f$2 = r3;
                this.f$3 = r4;
                this.f$4 = r5;
            }

            @Override // p114io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return ReportLivePresenter.this.lambda$submitReport$0$ReportLivePresenter(this.f$1, this.f$2, this.f$3, this.f$4, (UploadFileEntity) obj);
            }
        }).onErrorResumeNext(new HttpResultFunction()).observeOn(AndroidSchedulers.mainThread()).subscribe(new HttpRxObserver(getContext(), new ResultCallBackImpl<Object>() {
            /* class com.slzhibo.library.p095ui.presenter.ReportLivePresenter.C33471 */

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onError(int i, String str) {
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl
            public void onSubscribeCallBack(Disposable disposable) {
                super.onSubscribeCallBack(disposable);
                ReportLivePresenter.this.baseCompositeDisposableAdd(disposable);
            }

            @Override // com.slzhibo.library.http.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (obj != null && !ReportLivePresenter.this.isViewNull()) {
                    ((IReportLiveView) ReportLivePresenter.this.getView()).onReportSuccess();
                }
            }
        }, true));
    }

    public /* synthetic */ ObservableSource lambda$submitReport$0$ReportLivePresenter(String str, String str2, String str3, String str4, UploadFileEntity uploadFileEntity) throws Exception {
        return this.mApiService.getSaveReportService(new RequestParams().getReportLiveParams(str, str2, str3, uploadFileEntity.getFilename(), str4)).map(new ServerResultFunction<Object>(this) {
            /* class com.slzhibo.library.p095ui.presenter.ReportLivePresenter.C33482 */
        });
    }

    private List<ReportTypeEntity> getTypeList() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {getContext().getString(R$string.fq_report_live_radio_1), getContext().getString(R$string.fq_report_live_radio_2), getContext().getString(R$string.fq_report_live_radio_3), getContext().getString(R$string.fq_report_live_radio_4), getContext().getString(R$string.fq_report_live_radio_5), getContext().getString(R$string.fq_report_live_radio_6)};
        String[] strArr2 = {"1", "2", "3", "4", "5", "6"};
        for (int i = 0; i < strArr.length; i++) {
            ReportTypeEntity reportTypeEntity = new ReportTypeEntity();
            reportTypeEntity.desc = strArr[i];
            reportTypeEntity.code = strArr2[i];
            arrayList.add(reportTypeEntity);
        }
        return arrayList;
    }
}
