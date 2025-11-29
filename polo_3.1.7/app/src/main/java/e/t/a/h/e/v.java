package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.http.function.HttpResultFunction;
import com.slzhibo.library.http.function.ServerResultFunction;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.g.j;
import e.t.a.h.f.g.o;
import f.a.m;
import f.a.r;

/* compiled from: HJApplyOpenPresenter.java */
/* loaded from: classes2.dex */
public class v extends e.t.a.e.a<o> {

    /* compiled from: HJApplyOpenPresenter.java */
    /* loaded from: classes2.dex */
    public class a extends ServerResultFunction<HJShopEntity> {
        public a(v vVar) {
        }
    }

    /* compiled from: HJApplyOpenPresenter.java */
    /* loaded from: classes2.dex */
    public class b extends ServerResultFunction<HJShopEntity> {
        public b(v vVar) {
        }
    }

    /* compiled from: HJApplyOpenPresenter.java */
    /* loaded from: classes2.dex */
    public class c implements f.a.a0.b<HJShopEntity, HJShopEntity, HJShopEntity> {
        public c(v vVar) {
        }

        /* renamed from: a */
        public HJShopEntity apply(HJShopEntity hJShopEntity, HJShopEntity hJShopEntity2) throws Exception {
            if (hJShopEntity == null || hJShopEntity2 == null) {
                return new HJShopEntity();
            }
            hJShopEntity.id = hJShopEntity2.id;
            hJShopEntity.status = hJShopEntity2.status;
            return hJShopEntity;
        }
    }

    /* compiled from: HJApplyOpenPresenter.java */
    /* loaded from: classes2.dex */
    public class e implements ResultCallBack<Object> {
        public e() {
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((o) v.this.e()).Y();
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onSuccess(Object obj) {
            ((o) v.this.e()).W();
        }
    }

    public v(Context context, o oVar) {
        super(context, oVar);
    }

    public void i() {
        a(this.f11813a.openShopApplyService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new e(), true));
    }

    /* compiled from: HJApplyOpenPresenter.java */
    /* loaded from: classes2.dex */
    public class d extends j<HJShopEntity> {
        public d() {
        }

        @Override // e.t.a.g.j
        public void a(f.a.y.b bVar) {
            super.a(bVar);
            v.this.a(bVar);
        }

        @Override // e.t.a.g.j, com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            if (!v.this.h()) {
                ((o) v.this.e()).q();
            }
        }

        /* renamed from: a */
        public void onSuccess(HJShopEntity hJShopEntity) {
            if (!v.this.h() && hJShopEntity != null && !v.this.h()) {
                ((o) v.this.e()).a(hJShopEntity);
            }
        }
    }

    public void a(StateView stateView, boolean z) {
        m.b(this.f11813a.shopAuthInfoService(new RequestParams().getDefaultParams()).c(new a(this)).d(new HttpResultFunction()), this.f11813a.shopApplyRecordService(new RequestParams().getDefaultParams()).c(new b(this)).d(new HttpResultFunction()), new c(this)).b(f.a.f0.b.b()).a(f.a.x.c.a.a()).a((r) new HttpRxObserver(c(), new d(), stateView, z));
    }
}
