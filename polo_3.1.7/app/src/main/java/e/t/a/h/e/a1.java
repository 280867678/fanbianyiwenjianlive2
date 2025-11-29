package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.model.UploadFileEntity;
import com.slzhibo.library.utils.AppUtils;
import e.t.a.g.j;
import e.t.a.h.f.g.t0;
import f.a.a0.h;
import f.a.p;
import f.a.r;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ReportLivePresenter.java */
/* loaded from: classes2.dex */
public class a1 extends e.t.a.e.a<t0> {

    /* compiled from: ReportLivePresenter.java */
    /* loaded from: classes2.dex */
    public class a extends j<Object> {
        public a() {
        }

        @Override // e.t.a.g.j
        public void a(f.a.y.b bVar) {
            super.a(bVar);
            a1.this.a(bVar);
        }

        @Override // e.t.a.g.j, com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // e.t.a.g.j, com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null && !a1.this.h()) {
                ((t0) a1.this.e()).l();
            }
        }
    }

    /* compiled from: ReportLivePresenter.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<UploadFileEntity> {
        public b(a1 a1Var) {
        }
    }

    public a1(Context context, t0 t0Var) {
        super(context, t0Var);
    }

    public void i() {
        e().l(j());
    }

    public final List<ReportTypeEntity> j() {
        ArrayList arrayList = new ArrayList();
        String[] strArr = {c().getString(R$string.fq_report_live_radio_1), c().getString(R$string.fq_report_live_radio_2), c().getString(R$string.fq_report_live_radio_3), c().getString(R$string.fq_report_live_radio_4), c().getString(R$string.fq_report_live_radio_5), c().getString(R$string.fq_report_live_radio_6)};
        String[] strArr2 = {"1", "2", "3", "4", "5", "6"};
        for (int i2 = 0; i2 < strArr.length; i2++) {
            ReportTypeEntity reportTypeEntity = new ReportTypeEntity();
            reportTypeEntity.desc = strArr[i2];
            reportTypeEntity.code = strArr2[i2];
            arrayList.add(reportTypeEntity);
        }
        return arrayList;
    }

    public void a(final String str, final String str2, final String str3, final String str4) {
        this.f11813a.uploadFile(AppUtils.getImgUploadUrl(), AppUtils.getImgUploadRequestBody(new File(AppUtils.getScreenshotPath()))).c(new b(this)).b(f.a.f0.b.b()).a(f.a.f0.b.b()).a(new h() { // from class: e.t.a.h.e.g
            @Override // f.a.a0.h
            public final Object apply(Object obj) {
                return a1.this.a(str, str2, str3, str4, (UploadFileEntity) obj);
            }
        }).d(new HttpResultFunction()).a(f.a.x.c.a.a()).a((r) new HttpRxObserver(c(), new a(), true));
    }

    public /* synthetic */ p a(String str, String str2, String str3, String str4, UploadFileEntity uploadFileEntity) throws Exception {
        return this.f11813a.getSaveReportService(new RequestParams().getReportLiveParams(str, str2, str3, uploadFileEntity.getFilename(), str4)).c(new b1(this));
    }
}
