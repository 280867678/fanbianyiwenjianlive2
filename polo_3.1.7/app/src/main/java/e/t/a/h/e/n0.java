package e.t.a.h.e;

import android.content.Context;
import com.slzhibo.library.http.HttpRxObserver;
import com.slzhibo.library.http.RequestParams;
import com.slzhibo.library.http.ResultCallBack;
import com.slzhibo.library.model.AnchorEntity;
import com.slzhibo.library.model.HJShopEntity;
import com.slzhibo.library.model.LiveHelperAppConfigEntity;
import com.slzhibo.library.model.MessageDetailEntity;
import com.slzhibo.library.model.MyLiveEntity;
import com.slzhibo.library.model.UserEntity;
import com.slzhibo.library.ui.view.widget.StateView;
import e.t.a.h.f.g.h0;

/* compiled from: MyLivePresenter.java */
/* loaded from: classes2.dex */
public class n0 extends e.t.a.e.a<h0> {

    /* compiled from: MyLivePresenter.java */
    /* loaded from: classes2.dex */
    public class a implements ResultCallBack<MyLiveEntity> {
        public a() {
        }

        /* renamed from: a */
        public void onSuccess(MyLiveEntity myLiveEntity) {
            ((h0) n0.this.e()).a(myLiveEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: MyLivePresenter.java */
    /* loaded from: classes2.dex */
    public class b implements ResultCallBack<AnchorEntity> {
        public b() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((h0) n0.this.e()).a(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: MyLivePresenter.java */
    /* loaded from: classes2.dex */
    public class c implements ResultCallBack<UserEntity> {
        public c() {
        }

        /* renamed from: a */
        public void onSuccess(UserEntity userEntity) {
            if (userEntity != null) {
                ((h0) n0.this.e()).b(userEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: MyLivePresenter.java */
    /* loaded from: classes2.dex */
    public class d implements ResultCallBack<AnchorEntity> {
        public d() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((h0) n0.this.e()).c(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
        }
    }

    /* compiled from: MyLivePresenter.java */
    /* loaded from: classes2.dex */
    public class e implements ResultCallBack<LiveHelperAppConfigEntity> {
        public e() {
        }

        /* renamed from: a */
        public void onSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
            ((h0) n0.this.e()).a(liveHelperAppConfigEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i2, String str) {
            ((h0) n0.this.e()).e();
        }
    }

    public n0(Context context, h0 h0Var) {
        super(context, h0Var);
    }

    public void i() {
        a(this.f11813a.getAnchorInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(c(), new d()));
    }

    public void j() {
        a(this.f11813a.getStartLiveAppConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), new e()));
    }

    public void k() {
        a(this.f11813a.getUserInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(c(), new c()));
    }

    public void l() {
        a(this.f11813a.getAnchorAuthService(new RequestParams().getUserIdParams()), new HttpRxObserver(c(), new b(), true));
    }

    public void a(StateView stateView, boolean z) {
        a(this.f11813a.getMyLiveInitDataService(new RequestParams().getUserIdParams()), new HttpRxObserver(c(), new a(), stateView, z));
    }

    public void a(boolean z, ResultCallBack<MessageDetailEntity> resultCallBack) {
        if (z) {
            a(this.f11813a.getWinningUnReadService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), resultCallBack));
        } else {
            a(this.f11813a.getSendPrizeUnReadService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), resultCallBack));
        }
    }

    public void a(ResultCallBack<HJShopEntity> resultCallBack, boolean z) {
        a(this.f11813a.isOpenShopService(new RequestParams().getDefaultParams()), new HttpRxObserver(c(), (ResultCallBack) resultCallBack, false, z));
    }
}
