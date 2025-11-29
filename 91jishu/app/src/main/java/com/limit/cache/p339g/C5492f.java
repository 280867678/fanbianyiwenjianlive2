package com.limit.cache.p339g;

import android.app.Activity;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.p336d.C5379k;
import com.limit.cache.p338f.AbstractC5470b;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.limit.cache.p340h.C5543r;
import com.limit.cache.p340h.C5546t;
import com.limit.cache.p341i.AbstractC5556b;
import com.limit.shortvideo.p347dc.LongAdData;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.AbstractC3160e;
import p063c.p242k.p243a.p244e.C3158c;
import p421f.C7145r;
import p421f.p435x.p436b.AbstractC7240p;
import p421f.p435x.p437c.C7261l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.g.f */
/* loaded from: classes.dex */
public final class C5492f {

    /* renamed from: a */
    private final AbstractC5556b f23129a;

    /* renamed from: com.limit.cache.g.f$a */
    /* loaded from: classes.dex */
    public static final class C5493a extends AbstractC5471c<AppVersion> {
        C5493a(AbstractC5556b abstractC5556b) {
            super((Activity) abstractC5556b, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(AppVersion appVersion) {
            if (appVersion == null || appVersion.getIs_new() != 1) {
                return;
            }
            C5492f.this.f23129a.mo6241v(appVersion);
        }
    }

    /* renamed from: com.limit.cache.g.f$b */
    /* loaded from: classes.dex */
    public static final class C5494b extends AbstractC3159d<LongAdData> {
        C5494b(AbstractC5556b abstractC5556b) {
            super((RxAppCompatActivity) abstractC5556b, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            C7261l.m1863e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(LongAdData longAdData) {
            C5379k.m7451s(longAdData);
        }
    }

    /* renamed from: com.limit.cache.g.f$c */
    /* loaded from: classes.dex */
    public static final class C5495c extends AbstractC5471c<ObGameToken> {

        /* renamed from: d */
        final /* synthetic */ AbstractC7240p<ObGameToken, Integer, C7145r> f23131d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C5495c(AbstractC7240p<? super ObGameToken, ? super Integer, C7145r> abstractC7240p, AbstractC5556b abstractC5556b) {
            super((Activity) abstractC5556b, true);
            this.f23131d = abstractC7240p;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ObGameToken obGameToken) {
            this.f23131d.mo1882c(obGameToken, 0);
        }
    }

    /* renamed from: com.limit.cache.g.f$d */
    /* loaded from: classes.dex */
    public static final class C5496d extends AbstractC3159d<Object> {
        C5496d(AbstractC5556b abstractC5556b) {
            super((RxAppCompatActivity) abstractC5556b, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            C7261l.m1863e(str, "msg");
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: g */
        protected void mo5436g(Object obj) {
        }
    }

    public C5492f(AbstractC5556b abstractC5556b) {
        C7261l.m1863e(abstractC5556b, "mView");
        this.f23129a = abstractC5556b;
    }

    /* renamed from: b */
    private final void m7080b() {
        AbstractC5470b m7101b = C5482i.m7101b();
        m7101b.m7147k("2", C5546t.m6950a(ApplicationC5344b.f22811h) + "").m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23129a)).mo2376d(new C5493a(this.f23129a));
    }

    /* renamed from: d */
    private final void m7078d() {
        C3158c.m14947c().m14926q().m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23129a)).mo2376d(new C5494b(this.f23129a));
    }

    /* renamed from: h */
    private final void m7074h() {
        if (C5379k.m7464f() != null) {
            AbstractC5556b abstractC5556b = this.f23129a;
            ConfigEntity m7464f = C5379k.m7464f();
            abstractC5556b.mo6242s(m7464f == null ? null : m7464f.getMsgHomeList());
        }
    }

    /* renamed from: c */
    public void m7079c() {
        AppVersion m7465e = C5379k.f22897a.m7465e();
        if (m7465e == null) {
            m7080b();
        } else if (m7465e.getIs_new() == 1) {
            this.f23129a.mo6241v(m7465e);
        }
        m7078d();
    }

    /* renamed from: e */
    public final void m7077e() {
        C5543r.f23213a.m6959a((Activity) this.f23129a);
    }

    /* renamed from: f */
    public void m7076f() {
        m7074h();
        m7079c();
    }

    /* renamed from: g */
    public final void m7075g(AbstractC7240p<? super ObGameToken, ? super Integer, C7145r> abstractC7240p) {
        C7261l.m1863e(abstractC7240p, "callback");
        C5482i.m7101b().m7208C0().m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23129a)).mo2376d(new C5495c(abstractC7240p, this.f23129a));
    }

    /* renamed from: i */
    public final void m7073i(long j, long j2) {
        AbstractC3160e m14947c = C3158c.m14947c();
        long j3 = (long) IjkMediaCodecInfo.RANK_MAX;
        m14947c.m14925r(j / j3, j2 / j3).m2454k(C1477v.m20621f((RxAppCompatActivity) this.f23129a)).mo2376d(new C5496d(this.f23129a));
    }
}
