package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import e.t.a.h.f.g.k;

/* compiled from: CarMallDetailPresenter.java */
/* loaded from: classes2.dex */
public class r extends e.t.a.e.a<k> {

    /* compiled from: CarMallDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class a extends SimpleRxObserver<MyAccountEntity> {
        public a() {
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            if (!r.this.h()) {
                if (myAccountEntity == null) {
                    ((k) r.this.e()).b();
                } else {
                    ((k) r.this.e()).e(myAccountEntity.getAccountBalance());
                }
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onError(Throwable th) {
            super.onError(th);
            if (!r.this.h()) {
                ((k) r.this.e()).b();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, f.a.r
        public void onSubscribe(f.a.y.b bVar) {
            super.onSubscribe(bVar);
            r.this.a(bVar);
        }
    }

    /* compiled from: CarMallDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<MyAccountEntity> {
        public b(r rVar) {
        }
    }

    /* compiled from: CarMallDetailPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<Object> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ String f12595a;

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ String f12596b;

        public c(String str, String str2) {
            this.f12595a = str;
            this.f12596b = str2;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((k) r.this.e()).a(this.f12595a, this.f12596b);
            }
        }
    }

    public r(Context context, k kVar) {
        super(context, kVar);
    }

    public void i() {
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).c(new b(this)).d(new HttpResultFunction()).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((f.a.r) new a());
    }

    public void a(String str, String str2, String str3) {
        a(this.f11813a.getBuyCarService(new RequestParams().getBuyCarParams(str, str2, str3)), new HttpRxObserver(c(), new c(str2, str3), true));
    }
}
