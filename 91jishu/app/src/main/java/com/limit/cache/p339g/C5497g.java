package com.limit.cache.p339g;

import androidx.fragment.app.FragmentActivity;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.MySignInEntity;
import com.limit.cache.bean.ViewTimes;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p341i.AbstractC5557c;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.List;
import org.greenrobot.eventbus.C7786c;
import p063c.p089d.p090a.p093l.C1459g;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.C7145r;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.g.g */
/* loaded from: classes.dex */
public final class C5497g {

    /* renamed from: a */
    private final AbstractC5557c f23132a;

    /* renamed from: com.limit.cache.g.g$a */
    /* loaded from: classes.dex */
    public static final class C5498a extends AbstractC5471c<UserInfo> {
        C5498a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
            C5497g.this.f23132a.mo6804j(ApplicationC5344b.f22811h.m14601h());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(UserInfo userInfo) {
            if (userInfo == null) {
                C5497g.this.f23132a.mo6804j(ApplicationC5344b.f22811h.m14601h());
                return;
            }
            ApplicationC5344b.f22811h.m14590s(userInfo);
            C7786c.m177c().m168l(new UpdateUserLocalDataEvent());
            C5497g.this.f23132a.mo6804j(userInfo);
        }
    }

    /* renamed from: com.limit.cache.g.g$b */
    /* loaded from: classes.dex */
    public static final class C5499b extends AbstractC5471c<PayAmountEntity> {
        C5499b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
            C7261l.m1863e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(PayAmountEntity payAmountEntity) {
            if (payAmountEntity != null) {
                C5497g.this.f23132a.mo6795w(payAmountEntity);
            }
        }
    }

    /* renamed from: com.limit.cache.g.g$c */
    /* loaded from: classes.dex */
    public static final class C5500c extends AbstractC5471c<Object> {
        C5500c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
        }

        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: h */
        protected void mo5349h(Object obj) {
            C1483z.m20581e(((RxFragment) C5497g.this.f23132a).getContext(), "签到成功");
            C5497g.this.m7067c();
            C5497g.this.m7066d();
            C5497g.this.m7064f();
        }
    }

    /* renamed from: com.limit.cache.g.g$d */
    /* loaded from: classes.dex */
    public static final class C5501d extends AbstractC5471c<MySignInEntity> {
        C5501d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(MySignInEntity mySignInEntity) {
            C5497g.this.f23132a.mo6828F(mySignInEntity);
        }
    }

    /* renamed from: com.limit.cache.g.g$e */
    /* loaded from: classes.dex */
    public static final class C5502e extends AbstractC5471c<ViewTimes> {
        C5502e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: f */
        public void mo5405f(String str) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
            r8 = p421f.p424c0.C7123q.m2096j0(r1, new java.lang.String[]{"."}, false, 0, 6, null);
         */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo5349h(ViewTimes viewTimes) {
            List m2096j0;
            if (viewTimes != null) {
                try {
                    Integer view_times = viewTimes.getView_times();
                    String str = null;
                    if (view_times != null && (r1 = view_times.toString()) != null && m2096j0 != null) {
                        str = (String) m2096j0.get(0);
                    }
                    C1459g.f6860a.m20683a(C7261l.m1857k("viewTime=", str));
                    ApplicationC5344b.f22811h.m14592q(str);
                    C5497g.this.f23132a.mo6829E(str);
                } catch (Exception e) {
                    C1459g.f6860a.m20683a(e.toString());
                }
            }
        }
    }

    public C5497g(AbstractC5557c abstractC5557c) {
        C7261l.m1863e(abstractC5557c, "mView");
        this.f23132a = abstractC5557c;
    }

    /* renamed from: b */
    public void m7068b() {
        C5482i.m7101b().m7171W().m2454k(C1477v.m20620g((RxFragment) this.f23132a)).mo2376d(new C5498a(((RxFragment) this.f23132a).getActivity()));
    }

    /* renamed from: c */
    public final C7145r m7067c() {
        C5482i.m7101b().m7154g0().m2454k(C1477v.m20620g((RxFragment) this.f23132a)).mo2376d(new C5501d(((RxFragment) this.f23132a).getActivity()));
        return C7145r.f29143a;
    }

    /* renamed from: d */
    public final C7145r m7066d() {
        C5482i.m7101b().m7140n0().m2454k(C1477v.m20620g((RxFragment) this.f23132a)).mo2376d(new C5502e(((RxFragment) this.f23132a).getActivity()));
        return C7145r.f29143a;
    }

    /* renamed from: e */
    public void m7065e() {
        m7064f();
        m7068b();
        m7066d();
        m7067c();
    }

    /* renamed from: f */
    public final void m7064f() {
        C5482i.m7101b().m7129t().m2454k(C1477v.m20620g((RxFragment) this.f23132a)).mo2376d(new C5499b(((RxFragment) this.f23132a).getActivity()));
    }

    /* renamed from: g */
    public final void m7063g() {
        C5482i.m7101b().m7121x().m2454k(C1477v.m20620g((RxFragment) this.f23132a)).mo2376d(new C5500c(((RxFragment) this.f23132a).getActivity()));
    }
}
