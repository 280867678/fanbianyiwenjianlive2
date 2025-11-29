package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.ApiRetrofit;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.MyAccountEntity;
import com.slzhibo.library.utils.live.SimpleRxObserver;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.ICarMallDetailView;
import io1.reactivex.Observer;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.r */
/* loaded from: classes2.dex */
public class CarMallDetailPresenter extends BasePresenter<ICarMallDetailView> {

    /* compiled from: CarMallDetailPresenter.java */
    /* renamed from: e.t.a.h.e.r$a */
    /* loaded from: classes2.dex */
    public class C5433a extends SimpleRxObserver<MyAccountEntity> {
        public C5433a() {
        }

        /* renamed from: a */
        public void accept(MyAccountEntity myAccountEntity) {
            if (!CarMallDetailPresenter.this.m4427h()) {
                if (myAccountEntity == null) {
                    ((ICarMallDetailView) CarMallDetailPresenter.this.m4430e()).mo3097b();
                } else {
                    ((ICarMallDetailView) CarMallDetailPresenter.this.m4430e()).mo3096e(myAccountEntity.getAccountBalance());
                }
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onError(Throwable th) {
            super.onError(th);
            if (!CarMallDetailPresenter.this.m4427h()) {
                ((ICarMallDetailView) CarMallDetailPresenter.this.m4430e()).mo3097b();
            }
        }

        @Override // com.slzhibo.library.utils.live.SimpleRxObserver, p481f.p482a.Observer
        public void onSubscribe(Disposable bVar) {
            super.onSubscribe(bVar);
            CarMallDetailPresenter.this.m4434a(bVar);
        }
    }

    /* compiled from: CarMallDetailPresenter.java */
    /* renamed from: e.t.a.h.e.r$b */
    /* loaded from: classes2.dex */
    public class C5434b extends ServerResultFunction<MyAccountEntity> {
        public C5434b(CarMallDetailPresenter rVar) {
        }
    }

    /* compiled from: CarMallDetailPresenter.java */
    /* renamed from: e.t.a.h.e.r$c */
    /* loaded from: classes2.dex */
    public class C5435c implements ResultCallBack<Object> {

        /* renamed from: a */
        public final /* synthetic */ String f18387a;

        /* renamed from: b */
        public final /* synthetic */ String f18388b;

        public C5435c(String str, String str2) {
            this.f18387a = str;
            this.f18388b = str2;
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            if (obj != null) {
                ((ICarMallDetailView) CarMallDetailPresenter.this.m4430e()).mo3098a(this.f18387a, this.f18388b);
            }
        }
    }

    public CarMallDetailPresenter(Context context, ICarMallDetailView kVar) {
        super(context, kVar);
    }

    /* renamed from: i */
    public void m3684i() {
        ApiRetrofit.getInstance().getApiService().getQueryBalanceService(new RequestParams().getDefaultParams()).m484c(new C5434b(this)).m479d(new HttpResultFunction()).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new C5433a());
    }

    /* renamed from: a */
    public void m3690a(String str, String str2, String str3) {
        m4435a(this.f17605a.getBuyCarService(new RequestParams().getBuyCarParams(str, str2, str3)), new HttpRxObserver(m4432c(), new C5435c(str2, str3), true));
    }
}
