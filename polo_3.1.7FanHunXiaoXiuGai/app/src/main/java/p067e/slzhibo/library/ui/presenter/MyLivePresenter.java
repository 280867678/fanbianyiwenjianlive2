package p067e.slzhibo.library.ui.presenter;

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
import p067e.slzhibo.library.base.BasePresenter;
import p067e.slzhibo.library.ui.view.iview.IMyLiveView;

/* renamed from: e.t.a.h.e.n0 */
/* loaded from: classes2.dex */
public class MyLivePresenter extends BasePresenter<IMyLiveView> {

    /* compiled from: MyLivePresenter.java */
    /* renamed from: e.t.a.h.e.n0$a */
    /* loaded from: classes2.dex */
    public class C5410a implements ResultCallBack<MyLiveEntity> {
        public C5410a() {
        }

        /* renamed from: a */
        public void onSuccess(MyLiveEntity myLiveEntity) {
            ((IMyLiveView) MyLivePresenter.this.m4430e()).mo3117a(myLiveEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: MyLivePresenter.java */
    /* renamed from: e.t.a.h.e.n0$b */
    /* loaded from: classes2.dex */
    public class C5411b implements ResultCallBack<AnchorEntity> {
        public C5411b() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((IMyLiveView) MyLivePresenter.this.m4430e()).mo3119a(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: MyLivePresenter.java */
    /* renamed from: e.t.a.h.e.n0$c */
    /* loaded from: classes2.dex */
    public class C5412c implements ResultCallBack<UserEntity> {
        public C5412c() {
        }

        /* renamed from: a */
        public void onSuccess(UserEntity userEntity) {
            if (userEntity != null) {
                ((IMyLiveView) MyLivePresenter.this.m4430e()).mo3116b(userEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: MyLivePresenter.java */
    /* renamed from: e.t.a.h.e.n0$d */
    /* loaded from: classes2.dex */
    public class C5413d implements ResultCallBack<AnchorEntity> {
        public C5413d() {
        }

        /* renamed from: a */
        public void onSuccess(AnchorEntity anchorEntity) {
            if (anchorEntity != null) {
                ((IMyLiveView) MyLivePresenter.this.m4430e()).mo3115c(anchorEntity);
            }
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
        }
    }

    /* compiled from: MyLivePresenter.java */
    /* renamed from: e.t.a.h.e.n0$e */
    /* loaded from: classes2.dex */
    public class C5414e implements ResultCallBack<LiveHelperAppConfigEntity> {
        public C5414e() {
        }

        /* renamed from: a */
        public void onSuccess(LiveHelperAppConfigEntity liveHelperAppConfigEntity) {
            ((IMyLiveView) MyLivePresenter.this.m4430e()).mo3118a(liveHelperAppConfigEntity);
        }

        @Override // com.slzhibo.library.http.ResultCallBack
        public void onError(int i, String str) {
            ((IMyLiveView) MyLivePresenter.this.m4430e()).mo3114e();
        }
    }

    public MyLivePresenter(Context context, IMyLiveView h0Var) {
        super(context, h0Var);
    }

    /* renamed from: i */
    public void m3762i() {
        m4435a(this.f17605a.getAnchorInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(m4432c(), new C5413d()));
    }

    /* renamed from: j */
    public void m3761j() {
        m4435a(this.f17605a.getStartLiveAppConfigService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), new C5414e()));
    }

    /* renamed from: k */
    public void m3760k() {
        m4435a(this.f17605a.getUserInfoService(new RequestParams().getUserIdByIdParams()), new HttpRxObserver(m4432c(), new C5412c()));
    }

    /* renamed from: l */
    public void m3759l() {
        m4435a(this.f17605a.getAnchorAuthService(new RequestParams().getUserIdParams()), new HttpRxObserver(m4432c(), new C5411b(), true));
    }

    /* renamed from: a */
    public void m3770a(StateView stateView, boolean z) {
        m4435a(this.f17605a.getMyLiveInitDataService(new RequestParams().getUserIdParams()), new HttpRxObserver(m4432c(), new C5410a(), stateView, z));
    }

    /* renamed from: a */
    public void m3768a(boolean z, ResultCallBack<MessageDetailEntity> resultCallBack) {
        if (z) {
            m4435a(this.f17605a.getWinningUnReadService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), resultCallBack));
        } else {
            m4435a(this.f17605a.getSendPrizeUnReadService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), resultCallBack));
        }
    }

    /* renamed from: a */
    public void m3771a(ResultCallBack<HJShopEntity> resultCallBack, boolean z) {
        m4435a(this.f17605a.isOpenShopService(new RequestParams().getDefaultParams()), new HttpRxObserver(m4432c(), (ResultCallBack) resultCallBack, false, z));
    }
}
