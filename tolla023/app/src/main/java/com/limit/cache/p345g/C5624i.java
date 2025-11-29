package com.limit.cache.p345g;

import androidx.fragment.app.FragmentActivity;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.MySignInEntity;
import com.limit.cache.bean.ViewTimes;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p347i.AbstractC5695e;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.List;
import org.greenrobot.eventbus.C8162c;
import p063c.p089d.p090a.p093l.C1467b0;
import p063c.p089d.p090a.p093l.C1474g;
import p063c.p089d.p090a.p093l.C1493w;
import p426f.C7487r;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.g.i */
/* loaded from: classes.dex */
public final class C5624i {

    /* renamed from: a */
    private final AbstractC5695e f23455a;

    /* renamed from: com.limit.cache.g.i$a */
    /* loaded from: classes.dex */
    public static final class C5625a extends AbstractC5583c<UserInfo> {
        C5625a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
            C5624i.this.f23455a.mo7416i(ApplicationC5437b.f23061h.m15538h());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(UserInfo userInfo) {
            if (userInfo == null) {
                C5624i.this.f23455a.mo7416i(ApplicationC5437b.f23061h.m15538h());
                return;
            }
            ApplicationC5437b.f23061h.m15527s(userInfo);
            C8162c.m177c().m168l(new UpdateUserLocalDataEvent());
            C5624i.this.f23455a.mo7416i(userInfo);
        }
    }

    /* renamed from: com.limit.cache.g.i$b */
    /* loaded from: classes.dex */
    public static final class C5626b extends AbstractC5583c<PayAmountEntity> {
        C5626b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(PayAmountEntity payAmountEntity) {
            if (payAmountEntity != null) {
                C5624i.this.f23455a.mo7402x(payAmountEntity);
            }
        }
    }

    /* renamed from: com.limit.cache.g.i$c */
    /* loaded from: classes.dex */
    public static final class C5627c extends AbstractC5583c<Object> {
        C5627c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C1467b0.m21713e(((RxFragment) C5624i.this.f23455a).getContext(), "签到成功");
            C5624i.this.m7759c();
            C5624i.this.m7758d();
            C5624i.this.m7756f();
        }
    }

    /* renamed from: com.limit.cache.g.i$d */
    /* loaded from: classes.dex */
    public static final class C5628d extends AbstractC5583c<MySignInEntity> {
        C5628d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(MySignInEntity mySignInEntity) {
            C5624i.this.f23455a.mo7434I(mySignInEntity);
        }
    }

    /* renamed from: com.limit.cache.g.i$e */
    /* loaded from: classes.dex */
    public static final class C5629e extends AbstractC5583c<ViewTimes> {
        C5629e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
            r8 = p426f.p429c0.C7465q.m2220m0(r1, new java.lang.String[]{"."}, false, 0, 6, null);
         */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo5480i(ViewTimes viewTimes) {
            List m2220m0;
            if (viewTimes != null) {
                try {
                    Integer view_times = viewTimes.getView_times();
                    String str = null;
                    if (view_times != null && (r1 = view_times.toString()) != null && m2220m0 != null) {
                        str = (String) m2220m0.get(0);
                    }
                    C1474g.f6864a.m21704a(C7603l.m1974k("viewTime=", str));
                    ApplicationC5437b.f23061h.m15529q(str);
                    C5624i.this.f23455a.mo7435H(str);
                } catch (Exception e) {
                    C1474g.f6864a.m21704a(e.toString());
                }
            }
        }
    }

    public C5624i(AbstractC5695e abstractC5695e) {
        C7603l.m1980e(abstractC5695e, "mView");
        this.f23455a = abstractC5695e;
    }

    /* renamed from: b */
    public void m7760b() {
        C5594i.m7839b().m7891k0().m2583k(C1493w.m21633g((RxFragment) this.f23455a)).mo2505d(new C5625a(((RxFragment) this.f23455a).getActivity()));
    }

    /* renamed from: c */
    public final C7487r m7759c() {
        C5594i.m7839b().m7862v0().m2583k(C1493w.m21633g((RxFragment) this.f23455a)).mo2505d(new C5628d(((RxFragment) this.f23455a).getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: d */
    public final C7487r m7758d() {
        C5594i.m7839b().m7967D0().m2583k(C1493w.m21633g((RxFragment) this.f23455a)).mo2505d(new C5629e(((RxFragment) this.f23455a).getActivity()));
        return C7487r.f29901a;
    }

    /* renamed from: e */
    public void m7757e() {
        m7756f();
        m7760b();
        m7758d();
        m7759c();
    }

    /* renamed from: f */
    public final void m7756f() {
        C5594i.m7839b().m7861w().m2583k(C1493w.m21633g((RxFragment) this.f23455a)).mo2505d(new C5626b(((RxFragment) this.f23455a).getActivity()));
    }

    /* renamed from: g */
    public final void m7755g() {
        C5594i.m7839b().m7970C().m2583k(C1493w.m21633g((RxFragment) this.f23455a)).mo2505d(new C5627c(((RxFragment) this.f23455a).getActivity()));
    }
}
