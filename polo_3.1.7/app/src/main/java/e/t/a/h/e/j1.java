package e.t.a.h.e;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.google.gson.reflect.TypeToken;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$string;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.HJProductUrlEntity;
import com.slzhibo.library.model.ReportTypeEntity;
import com.slzhibo.library.utils.GsonUtils;
import com.slzhibo.library.utils.UserInfoManager;
import e.t.a.h.f.g.b1;
import java.util.List;

/* compiled from: VodPlayerPresenter.java */
/* loaded from: classes2.dex */
public class j1 extends e.t.a.e.a<b1> {

    /* compiled from: VodPlayerPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ boolean f12510a;

        /* compiled from: VodPlayerPresenter.java */
        /* renamed from: e.t.a.h.e.j1$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public class C0129a extends TypeToken<List<HJProductUrlEntity>> {
            public C0129a(a aVar) {
            }
        }

        public a(boolean z) {
            this.f12510a = z;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (i2 == 210089) {
                ((b1) j1.this.e()).g();
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            List<HJProductUrlEntity> list = (List) GsonUtils.fromJson(GsonUtils.toJson(obj), new C0129a(this).getType());
            if (list != null && list.size() > 0) {
                ((b1) j1.this.e()).b(list, this.f12510a);
            }
        }
    }

    /* compiled from: VodPlayerPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f12512a;

        public b(View view) {
            this.f12512a = view;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (i2 == 200002) {
                onSuccess(null);
                return;
            }
            TextView textView = (TextView) this.f12512a;
            textView.setEnabled(true);
            textView.setText(R$string.fq_hj_submit_report);
            textView.setTextColor(-1);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            TextView textView = (TextView) this.f12512a;
            textView.setEnabled(false);
            textView.setText(R$string.fq_hj_submitted_report);
            textView.setTextColor(ContextCompat.getColor(j1.this.c(), R$color.fq_msg_C7C7C7));
        }
    }

    /* compiled from: VodPlayerPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<ReportTypeEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(ReportTypeEntity reportTypeEntity) {
            if (TextUtils.equals(reportTypeEntity.reportUserId, UserInfoManager.getInstance().getUserId())) {
                ((b1) j1.this.e()).h();
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: VodPlayerPresenter.java */
    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<Object> {
        public d(j1 j1Var) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
        }
    }

    public j1(Context context, b1 b1Var) {
        super(context, b1Var);
    }

    public void a(String str, boolean z) {
        a(this.f11813a.getPlayUrlService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(c(), new a(z)));
    }

    public void b(String str) {
        a(this.f11813a.getProductReportService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(c(), new c()));
    }

    public void a(View view, String str, String str2, String str3) {
        a(this.f11813a.submitProductReportService(new RequestParams().getSubmitProductReport(str, str2, str3)), new HttpRxObserver(c(), new b(view)));
    }

    public void a(String str) {
        a(this.f11813a.addWatchTimesReportService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(c(), new d(this)));
    }
}
