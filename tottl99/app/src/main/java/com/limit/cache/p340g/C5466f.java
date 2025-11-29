package com.limit.cache.p340g;

import android.app.Activity;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.p337d.C5354k;
import com.limit.cache.p339f.AbstractC5444b;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.limit.cache.p341h.C5517r;
import com.limit.cache.p341h.C5520t;
import com.limit.cache.p342i.AbstractC5530b;
import com.limit.shortvideo.p348dc.LongAdData;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.AbstractC3142e;
import p063c.p242k.p243a.p244e.C3140c;
import p423f.C7118r;
import p423f.p437x.p438b.AbstractC7213p;
import p423f.p437x.p439c.C7234l;
import p485tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.g.f */
/* loaded from: classes.dex */
public final class C5466f {

    /* renamed from: a */
    private final AbstractC5530b f20977a;

    /* renamed from: com.limit.cache.g.f$a */
    /* loaded from: classes.dex */
    public static final class C5467a extends AbstractC5445c<AppVersion> {
        C5467a(AbstractC5530b abstractC5530b) {
            super((Activity) abstractC5530b, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(AppVersion appVersion) {
            if (appVersion == null || appVersion.getIs_new() != 1) {
                return;
            }
            C5466f.this.f20977a.mo21187v(appVersion);
        }
    }

    /* renamed from: com.limit.cache.g.f$b */
    /* loaded from: classes.dex */
    public static final class C5468b extends AbstractC3141d<LongAdData> {
        C5468b(AbstractC5530b abstractC5530b) {
            super((RxAppCompatActivity) abstractC5530b, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            C7234l.m30617e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(LongAdData longAdData) {
            C5354k.m23879s(longAdData);
        }
    }

    /* renamed from: com.limit.cache.g.f$c */
    /* loaded from: classes.dex */
    public static final class C5469c extends AbstractC5445c<ObGameToken> {

        /* renamed from: d */
        final /* synthetic */ AbstractC7213p<ObGameToken, Integer, C7118r> f20979d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C5469c(AbstractC7213p<? super ObGameToken, ? super Integer, C7118r> abstractC7213p, AbstractC5530b abstractC5530b) {
            super((Activity) abstractC5530b, true);
            this.f20979d = abstractC7213p;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ObGameToken obGameToken) {
            this.f20979d.mo6776c(obGameToken, 0);
        }
    }

    /* renamed from: com.limit.cache.g.f$d */
    /* loaded from: classes.dex */
    public static final class C5470d extends AbstractC3141d<Object> {
        C5470d(AbstractC5530b abstractC5530b) {
            super((RxAppCompatActivity) abstractC5530b, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            C7234l.m30617e(str, "msg");
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: g */
        protected void mo10577g(Object obj) {
        }
    }

    public C5466f(AbstractC5530b abstractC5530b) {
        C7234l.m30617e(abstractC5530b, "mView");
        this.f20977a = abstractC5530b;
    }

    /* renamed from: b */
    private final void m24324b() {
        AbstractC5444b m24297b = C5456i.m24297b();
        m24297b.mo21044k("2", C5520t.m24494a(ApplicationC5319b.f20658h) + "").mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20977a)).mo24598d(new C5467a(this.f20977a));
    }

    /* renamed from: d */
    private final void m24325d() {
        C3140c.m14823c().mo10596q().mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20977a)).mo24598d(new C5468b(this.f20977a));
    }

    /* renamed from: h */
    private final void m24326h() {
        if (C5354k.m23866f() != null) {
            AbstractC5530b abstractC5530b = this.f20977a;
            ConfigEntity m23866f = C5354k.m23866f();
            abstractC5530b.mo21186s(m23866f == null ? null : m23866f.getMsgHomeList());
        }
    }

    /* renamed from: c */
    public void mo21102c() {
        AppVersion mo20833e = C5354k.f20744a.mo20833e();
        if (mo20833e == null) {
            m24324b();
        } else if (mo20833e.getIs_new() == 1) {
            this.f20977a.mo21187v(mo20833e);
        }
        m24325d();
    }

    /* renamed from: e */
    public final void mo21103e() {
        C5517r.f21061a.mo21168a((Activity) this.f20977a);
    }

    /* renamed from: f */
    public void mo21104f() {
        m24326h();
        mo21102c();
    }

    /* renamed from: g */
    public final void mo21105g(AbstractC7213p<? super ObGameToken, ? super Integer, C7118r> abstractC7213p) {
        C7234l.m30617e(abstractC7213p, "callback");
        C5456i.m24297b().mo20983C0().mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20977a)).mo24598d(new C5469c(abstractC7213p, this.f20977a));
    }

    /* renamed from: i */
    public final void mo21106i(long j, long j2) {
        AbstractC3142e m14823c = C3140c.m14823c();
        long j3 = (long) IjkMediaCodecInfo.RANK_MAX;
        m14823c.mo10597r(j / j3, j2 / j3).mo24599k(C1459v.m7424f((RxAppCompatActivity) this.f20977a)).mo24598d(new C5470d(this.f20977a));
    }
}
