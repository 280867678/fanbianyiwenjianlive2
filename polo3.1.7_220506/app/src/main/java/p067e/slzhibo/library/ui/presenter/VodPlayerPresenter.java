package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import android.support.p001v4.content.ContextCompat;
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
import java.util.List;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IVodPlayerView;

/* renamed from: e.t.a.h.e.j1 */
/* loaded from: classes2.dex */
public class VodPlayerPresenter extends BasePresenter<IVodPlayerView> {

    /* compiled from: VodPlayerPresenter.java */
    /* renamed from: e.t.a.h.e.j1$a */
    /* loaded from: classes2.dex */
    public class C5375a implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ boolean f18302a;

        /* compiled from: VodPlayerPresenter.java */
        /* renamed from: e.t.a.h.e.j1$a$a */
        /* loaded from: classes2.dex */
        public class C5376a extends TypeToken<List<HJProductUrlEntity>> {
            public C5376a(C5375a aVar) {
            }
        }

        public C5375a(boolean z) {
            this.f18302a = z;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (i == 210089) {
                ((IVodPlayerView) VodPlayerPresenter.this.m4430e()).mo3163g();
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            List<HJProductUrlEntity> list = (List) GsonUtils.fromJson(GsonUtils.toJson(obj), new C5376a(this).getType());
            if (list != null && list.size() > 0) {
                ((IVodPlayerView) VodPlayerPresenter.this.m4430e()).mo3164b(list, this.f18302a);
            }
        }
    }

    /* compiled from: VodPlayerPresenter.java */
    /* renamed from: e.t.a.h.e.j1$b */
    /* loaded from: classes2.dex */
    public class C5377b implements ResultCallBack {

        /* renamed from: a */
        public final /* synthetic */ View f18304a;

        public C5377b(View view) {
            this.f18304a = view;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (i == 200002) {
                onSuccess(null);
                return;
            }
            TextView textView = (TextView) this.f18304a;
            textView.setEnabled(true);
            textView.setText(R$string.fq_hj_submit_report);
            textView.setTextColor(-1);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            TextView textView = (TextView) this.f18304a;
            textView.setEnabled(false);
            textView.setText(R$string.fq_hj_submitted_report);
            textView.setTextColor(ContextCompat.getColor(VodPlayerPresenter.this.m4432c(), R$color.fq_msg_C7C7C7));
        }
    }

    /* compiled from: VodPlayerPresenter.java */
    /* renamed from: e.t.a.h.e.j1$c */
    /* loaded from: classes2.dex */
    public class C5378c implements ResultCallBack<ReportTypeEntity> {
        public C5378c() {
        }

        /* renamed from: a */
        public void onSuccess(ReportTypeEntity reportTypeEntity) {
            if (TextUtils.equals(reportTypeEntity.reportUserId, UserInfoManager.getInstance().getUserId())) {
                ((IVodPlayerView) VodPlayerPresenter.this.m4430e()).mo3162h();
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: VodPlayerPresenter.java */
    /* renamed from: e.t.a.h.e.j1$d */
    /* loaded from: classes2.dex */
    public class C5379d implements ResultCallBack<Object> {
        public C5379d(VodPlayerPresenter j1Var) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
        }
    }

    public VodPlayerPresenter(Context context, IVodPlayerView b1Var) {
        super(context, b1Var);
    }

    /* renamed from: a */
    public void m3867a(String str, boolean z) {
        m4435a(this.f17605a.getPlayUrlService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(m4432c(), new C5375a(z)));
    }

    /* renamed from: b */
    public void m3865b(String str) {
        m4435a(this.f17605a.getProductReportService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(m4432c(), new C5378c()));
    }

    /* renamed from: a */
    public void m3870a(View view, String str, String str2, String str3) {
        m4435a(this.f17605a.submitProductReportService(new RequestParams().getSubmitProductReport(str, str2, str3)), new HttpRxObserver(m4432c(), new C5377b(view)));
    }

    /* renamed from: a */
    public void m3868a(String str) {
        m4435a(this.f17605a.addWatchTimesReportService(new RequestParams().getPlayUrlParam(str)), new HttpRxObserver(m4432c(), new C5379d(this)));
    }
}
