package com.limit.cache.p340g;

import androidx.fragment.app.FragmentActivity;
import com.basics.frame.bean.UpdateUserLocalDataEvent;
import com.basics.frame.bean.UserInfo;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.MySignInEntity;
import com.limit.cache.bean.ViewTimes;
import com.limit.cache.bean.vip.PayAmountEntity;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p342i.AbstractC5531c;
import com.trello.rxlifecycle2.components.support.RxFragment;
import java.util.List;
import org.greenrobot.eventbus.C7759c;
import p063c.p089d.p090a.p093l.C1441g;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.C7118r;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.g.g */
/* loaded from: classes.dex */
public final class C5471g {

    /* renamed from: a */
    private final AbstractC5531c f20980a;

    /* renamed from: com.limit.cache.g.g$a */
    /* loaded from: classes.dex */
    public static final class C5472a extends AbstractC5445c<UserInfo> {
        C5472a(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
            C5471g.this.f20980a.mo21190j(ApplicationC5319b.f20658h.mo12205h());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(UserInfo userInfo) {
            if (userInfo == null) {
                C5471g.this.f20980a.mo21190j(ApplicationC5319b.f20658h.mo12205h());
                return;
            }
            ApplicationC5319b.f20658h.mo12217s(userInfo);
            C7759c.m32683c().mo26425l(new UpdateUserLocalDataEvent());
            C5471g.this.f20980a.mo21190j(userInfo);
        }
    }

    /* renamed from: com.limit.cache.g.g$b */
    /* loaded from: classes.dex */
    public static final class C5473b extends AbstractC5445c<PayAmountEntity> {
        C5473b(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
            C7234l.m30617e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(PayAmountEntity payAmountEntity) {
            if (payAmountEntity != null) {
                C5471g.this.f20980a.mo21191w(payAmountEntity);
            }
        }
    }

    /* renamed from: com.limit.cache.g.g$c */
    /* loaded from: classes.dex */
    public static final class C5474c extends AbstractC5445c<Object> {
        C5474c(FragmentActivity fragmentActivity) {
            super(fragmentActivity, true);
        }

        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: h */
        protected void mo19264h(Object obj) {
            C1465z.m7463e(((RxFragment) C5471g.this.f20980a).getContext(), "签到成功");
            C5471g.this.mo21111c();
            C5471g.this.mo21112d();
            C5471g.this.mo21114f();
        }
    }

    /* renamed from: com.limit.cache.g.g$d */
    /* loaded from: classes.dex */
    public static final class C5475d extends AbstractC5445c<MySignInEntity> {
        C5475d(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(MySignInEntity mySignInEntity) {
            C5471g.this.f20980a.mo21189F(mySignInEntity);
        }
    }

    /* renamed from: com.limit.cache.g.g$e */
    /* loaded from: classes.dex */
    public static final class C5476e extends AbstractC5445c<ViewTimes> {
        C5476e(FragmentActivity fragmentActivity) {
            super(fragmentActivity, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: f */
        public void mo19353f(String str) {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* JADX WARN: Code restructure failed: missing block: B:13:0x0011, code lost:
            r8 = p423f.p426c0.C7096q.m30364j0(r1, new java.lang.String[]{"."}, false, 0, 6, null);
         */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo19264h(ViewTimes viewTimes) {
            List m30364j0;
            if (viewTimes != null) {
                try {
                    Integer view_times = viewTimes.getView_times();
                    String str = null;
                    if (view_times != null && (r1 = view_times.toString()) != null && m30364j0 != null) {
                        str = (String) m30364j0.get(0);
                    }
                    C1441g.f6854a.mo6765a(C7234l.m30623k("viewTime=", str));
                    ApplicationC5319b.f20658h.mo12215q(str);
                    C5471g.this.f20980a.mo21188E(str);
                } catch (Exception e) {
                    C1441g.f6854a.mo6765a(e.toString());
                }
            }
        }
    }

    public C5471g(AbstractC5531c abstractC5531c) {
        C7234l.m30617e(abstractC5531c, "mView");
        this.f20980a = abstractC5531c;
    }

    /* renamed from: b */
    public void mo21110b() {
        C5456i.m24297b().mo21020W().mo24599k(C1459v.m7425g((RxFragment) this.f20980a)).mo24598d(new C5472a(((RxFragment) this.f20980a).getActivity()));
    }

    /* renamed from: c */
    public final C7118r mo21111c() {
        C5456i.m24297b().mo21037g0().mo24599k(C1459v.m7425g((RxFragment) this.f20980a)).mo24598d(new C5475d(((RxFragment) this.f20980a).getActivity()));
        return C7118r.f26294a;
    }

    /* renamed from: d */
    public final C7118r mo21112d() {
        C5456i.m24297b().mo21051n0().mo24599k(C1459v.m7425g((RxFragment) this.f20980a)).mo24598d(new C5476e(((RxFragment) this.f20980a).getActivity()));
        return C7118r.f26294a;
    }

    /* renamed from: e */
    public void mo21113e() {
        mo21114f();
        mo21110b();
        mo21112d();
        mo21111c();
    }

    /* renamed from: f */
    public final void mo21114f() {
        C5456i.m24297b().mo21062t().mo24599k(C1459v.m7425g((RxFragment) this.f20980a)).mo24598d(new C5473b(((RxFragment) this.f20980a).getActivity()));
    }

    /* renamed from: g */
    public final void mo21115g() {
        C5456i.m24297b().mo21070x().mo24599k(C1459v.m7425g((RxFragment) this.f20980a)).mo24598d(new C5474c(((RxFragment) this.f20980a).getActivity()));
    }
}
