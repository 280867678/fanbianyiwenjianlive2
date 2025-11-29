package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;

/* compiled from: AnchorAuthResultPresenter.java */
/* loaded from: classes2.dex */
public class i extends e.t.a.e.a<e.t.a.h.f.g.a> {

    /* compiled from: AnchorAuthResultPresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<AnchorEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((e.t.a.h.f.g.a) i.this.e()).a(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e.t.a.h.f.g.a) i.this.e()).k();
        }
    }

    /* compiled from: AnchorAuthResultPresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<LiveHelperAppConfigEntity> {
        public b() {
        }

        /* renamed from: a */
        public void onSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
            ((e.t.a.h.f.g.a) i.this.e()).b(liveHelperAppConfigEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((e.t.a.h.f.g.a) i.this.e()).r();
        }
    }

    public i(Context context, e.t.a.h.f.g.a aVar) {
        super(context, aVar);
    }

    public void i() {
        a(this.f11813a.getAnchorAuthService(new RequestParams().getUserIdParams()), new HttpRxObserver(c(), new a()));
    }

    public void j() {
        a(this.f11813a.getStartLiveAppConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new b()));
    }
}
