package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.utils.AppUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.http.ResultCallBackImpl;
import p067e.slzhibo.library.ui.view.iview.IReportLiveView;
import io1.reactivex.ObservableSource;
import io1.reactivex.Observer;
import io1.reactivex.functions.Function;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.a1 */
/* loaded from: classes2.dex */
public class ReportLivePresenter extends BasePresenter<IReportLiveView> {

    /* compiled from: ReportLivePresenter.java */
    /* renamed from: e.t.a.h.e.a1$a */
    /* loaded from: classes2.dex */
    public class C5199a extends ResultCallBackImpl<Object> {
        public C5199a() {
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl
        /* renamed from: a */
        public void mo3534a(Disposable bVar) {
            super.mo3534a(bVar);
            ReportLivePresenter.this.m4434a(bVar);
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null && !ReportLivePresenter.this.m4427h()) {
                ((IReportLiveView) ReportLivePresenter.this.m4430e()).mo3029l();
            }
        }
    }

    /* compiled from: ReportLivePresenter.java */
    /* renamed from: e.t.a.h.e.a1$b */
    /* loaded from: classes2.dex */
    public class C5200b extends ServerResultFunction<UploadFileEntity> {
        public C5200b(ReportLivePresenter a1Var) {
        }
    }

    public ReportLivePresenter(Context context, IReportLiveView t0Var) {
        super(context, t0Var);
    }

    /* renamed from: i */
    public void m4195i() {
        m4430e().mo3028l(m4194j());
    }

    /* renamed from: j */
    public final List<ReportTypeEntity> m4194j() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {m4432c().getString(R$string.fq_report_live_radio_1), m4432c().getString(R$string.fq_report_live_radio_2), m4432c().getString(R$string.fq_report_live_radio_3), m4432c().getString(R$string.fq_report_live_radio_4), m4432c().getString(R$string.fq_report_live_radio_5), m4432c().getString(R$string.fq_report_live_radio_6)};
        String[] strArr2 = {"1", "2", "3", "4", "5", "6"};
        for (int i = 0; i < strArr.length; i++) {
            ReportTypeEntity reportTypeEntity = new ReportTypeEntity();
            reportTypeEntity.desc = strArr[i];
            reportTypeEntity.code = strArr2[i];
            arrayList.add(reportTypeEntity);
        }
        return arrayList;
    }

    /* renamed from: a */
    public void m4198a(final String str, final String str2, final String str3, final String str4) {
        this.f17605a.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(AppUtils.getScreenshotPath()))).m484c(new C5200b(this)).m489b(Schedulers.m549b()).m507a(Schedulers.m549b()).m522a(new Function() { // from class: e.t.a.h.e.g
            @Override // p481f.p482a.p483a0.Function
            public final Object apply(Object obj) {
                return ReportLivePresenter.this.m4197a(str, str2, str3, str4, (UploadFileEntity) obj);
            }
        }).m479d(new HttpResultFunction()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new HttpRxObserver(m4432c(), new C5199a(), true));
    }

    /* renamed from: a */
    public /* synthetic */ ObservableSource m4197a(String str, String str2, String str3, String str4, UploadFileEntity uploadFileEntity) throws Exception {
        return this.f17605a.getSaveReportService(new RequestParams().getReportLiveParams(str, str2, str3, uploadFileEntity.getFilename(), str4)).m484c(new C5208b1(this));
    }
}
