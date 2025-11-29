package com.tomatolive.library.p400ui.presenter;

import android.content.Context;
import com.one.cucumber.constants.AbstractC8888a;
import com.tomatolive.library.C14375R;
import com.tomatolive.library.base.C14432a;
import com.tomatolive.library.http.HttpRxObserver;
import com.tomatolive.library.http.RequestParams;
import com.tomatolive.library.http.ResultCallBack;
import com.tomatolive.library.http.function.HttpResultFunction;
import com.tomatolive.library.http.function.ServerResultFunction;
import com.tomatolive.library.model.ReportTypeEntity;
import com.tomatolive.library.model.UploadFileEntity;
import com.tomatolive.library.p400ui.view.iview.IReportLiveView;
import com.tomatolive.library.utils.AppUtils;
import io.reactivex.AbstractC17740ae;
import io.reactivex.p464a.p466b.C17730a;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p471f.C17800b;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.tomatolive.library.ui.presenter.ReportLivePresenter */
/* loaded from: classes5.dex */
public class ReportLivePresenter extends C14432a<IReportLiveView> {
    public ReportLivePresenter(Context context, IReportLiveView iReportLiveView) {
        super(context, iReportLiveView);
    }

    public void getReportTypeList() {
        getView().onReportTypeListSuccess(getTypeList());
    }

    public void submitReport(final String str, final String str2, final String str3, final String str4) {
        this.mApiService.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(AppUtils.getScreenshotPath()))).m15073u(new ServerResultFunction<UploadFileEntity>() { // from class: com.tomatolive.library.ui.presenter.ReportLivePresenter.3
        }).m15250c(C17800b.m17020b()).m15425a(C17800b.m17020b()).m15097o(new AbstractC17774h() { // from class: com.tomatolive.library.ui.presenter.-$$Lambda$ReportLivePresenter$Gt1kqAJdAhB8q7idBjF0eXk3Aiw
            @Override // io.reactivex.p468c.AbstractC17774h
            public final Object apply(Object obj) {
                return ReportLivePresenter.this.lambda$submitReport$0$ReportLivePresenter(str, str2, str3, str4, (UploadFileEntity) obj);
            }
        }).m15070v(new HttpResultFunction()).m15425a(C17730a.m17310a()).subscribe(new HttpRxObserver(getContext(), new ResultCallBack<Object>() { // from class: com.tomatolive.library.ui.presenter.ReportLivePresenter.1
            @Override // com.tomatolive.library.http.ResultCallBack
            public void onError(int i, String str5) {
            }

            @Override // com.tomatolive.library.http.ResultCallBack
            public void onSuccess(Object obj) {
                if (obj != null) {
                    ((IReportLiveView) ReportLivePresenter.this.getView()).onReportSuccess();
                }
            }
        }, true));
    }

    public /* synthetic */ AbstractC17740ae lambda$submitReport$0$ReportLivePresenter(String str, String str2, String str3, String str4, UploadFileEntity uploadFileEntity) throws Exception {
        return this.mApiService.getSaveReportService(new RequestParams().getReportLiveParams(str, str2, str3, uploadFileEntity.getFilename(), str4)).m15073u(new ServerResultFunction<Object>() { // from class: com.tomatolive.library.ui.presenter.ReportLivePresenter.2
        });
    }

    private List<ReportTypeEntity> getTypeList() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {getContext().getString(C14375R.string.fq_report_live_radio_1), getContext().getString(C14375R.string.fq_report_live_radio_2), getContext().getString(C14375R.string.fq_report_live_radio_3), getContext().getString(C14375R.string.fq_report_live_radio_4), getContext().getString(C14375R.string.fq_report_live_radio_5), getContext().getString(C14375R.string.fq_report_live_radio_6)};
        String[] strArr2 = {"1", "2", "3", "4", "5", AbstractC8888a.f28876f};
        for (int i = 0; i < strArr.length; i++) {
            ReportTypeEntity reportTypeEntity = new ReportTypeEntity();
            reportTypeEntity.desc = strArr[i];
            reportTypeEntity.code = strArr2[i];
            arrayList.add(reportTypeEntity);
        }
        return arrayList;
    }
}
