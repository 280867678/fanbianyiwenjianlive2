package p067e.slzhibo.library.ui.presenter;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.http.ResultCallBackImpl;
import p067e.slzhibo.library.ui.view.iview.IHJApplyOpenView;
import io1.reactivex.Observable;
import io1.reactivex.Observer;
import io1.reactivex.functions.BiFunction;
import io1.reactivex.schedulers.Schedulers;
import io1.reactivex.android.schedulers.AndroidSchedulers;
import io1.reactivex.disposables.Disposable;

/* renamed from: e.t.a.h.e.v */
/* loaded from: classes2.dex */
public class HJApplyOpenPresenter extends BasePresenter<IHJApplyOpenView> {

    /* compiled from: HJApplyOpenPresenter.java */
    /* renamed from: e.t.a.h.e.v$a */
    /* loaded from: classes2.dex */
    public class C5448a extends ServerResultFunction<HJShopEntity> {
        public C5448a(HJApplyOpenPresenter vVar) {
        }
    }

    /* compiled from: HJApplyOpenPresenter.java */
    /* renamed from: e.t.a.h.e.v$b */
    /* loaded from: classes2.dex */
    public class C5449b extends ServerResultFunction<HJShopEntity> {
        public C5449b(HJApplyOpenPresenter vVar) {
        }
    }

    /* compiled from: HJApplyOpenPresenter.java */
    /* renamed from: e.t.a.h.e.v$c */
    /* loaded from: classes2.dex */
    public class C5450c implements BiFunction<HJShopEntity, HJShopEntity, HJShopEntity> {
        public C5450c(HJApplyOpenPresenter vVar) {
        }

        /* renamed from: a */
        public HJShopEntity apply(HJShopEntity hJShopEntity, HJShopEntity hJShopEntity2) throws Exception {
            if (hJShopEntity == null || hJShopEntity2 == null) {
                return new HJShopEntity();
            }
            hJShopEntity.f4638id = hJShopEntity2.f4638id;
            hJShopEntity.status = hJShopEntity2.status;
            return hJShopEntity;
        }
    }

    /* compiled from: HJApplyOpenPresenter.java */
    /* renamed from: e.t.a.h.e.v$e */
    /* loaded from: classes2.dex */
    public class C5452e implements ResultCallBack<Object> {
        public C5452e() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IHJApplyOpenView) HJApplyOpenPresenter.this.m4430e()).mo3076Y();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((IHJApplyOpenView) HJApplyOpenPresenter.this.m4430e()).mo3077W();
        }
    }

    public HJApplyOpenPresenter(Context context, IHJApplyOpenView oVar) {
        super(context, oVar);
    }

    /* renamed from: i */
    public void m3632i() {
        m4435a(this.f17605a.openShopApplyService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5452e(), true));
    }

    /* compiled from: HJApplyOpenPresenter.java */
    /* renamed from: e.t.a.h.e.v$d */
    /* loaded from: classes2.dex */
    public class C5451d extends ResultCallBackImpl<HJShopEntity> {
        public C5451d() {
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl
        /* renamed from: a */
        public void mo3534a(Disposable bVar) {
            super.mo3534a(bVar);
            HJApplyOpenPresenter.this.m4434a(bVar);
        }

        @Override // p067e.p304t.p305a.p313g.ResultCallBackImpl, com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            if (!HJApplyOpenPresenter.this.m4427h()) {
                ((IHJApplyOpenView) HJApplyOpenPresenter.this.m4430e()).mo3074q();
            }
        }

        /* renamed from: a */
        public void onSuccess(HJShopEntity hJShopEntity) {
            if (!HJApplyOpenPresenter.this.m4427h() && hJShopEntity != null && !HJApplyOpenPresenter.this.m4427h()) {
                ((IHJApplyOpenView) HJApplyOpenPresenter.this.m4430e()).mo3075a(hJShopEntity);
            }
        }
    }

    /* renamed from: a */
    public void m3640a(StateView stateView, boolean z) {
        Observable.m490b(this.f17605a.shopAuthInfoService(new RequestParams().getDefaultParams()).m484c(new C5448a(this)).m479d(new HttpResultFunction()), this.f17605a.shopApplyRecordService(new RequestParams().getDefaultParams()).m484c(new C5449b(this)).m479d(new HttpResultFunction()), new C5450c(this)).m489b(Schedulers.m549b()).m507a(AndroidSchedulers.m453a()).mo118a((Observer) new HttpRxObserver(m4432c(), new C5451d(), stateView, z));
    }
}
