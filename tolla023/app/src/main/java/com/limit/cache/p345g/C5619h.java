package com.limit.cache.p345g;

import android.app.Activity;
import com.limit.cache.ApplicationC5437b;
import com.limit.cache.bean.AppVersion;
import com.limit.cache.bean.ConfigEntity;
import com.limit.cache.bean.ObGameToken;
import com.limit.cache.p341d.C5479l;
import com.limit.cache.p343f.AbstractC5582b;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.limit.cache.p343f.p344j.C5603h;
import com.limit.cache.p346h.C5686w;
import com.limit.cache.p346h.C5689y;
import com.limit.cache.p347i.AbstractC5694d;
import com.limit.shortvideo.p352dc.LongAdData;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.AbstractC3184e;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.C7487r;
import p426f.p440x.p441b.AbstractC7582p;
import p426f.p440x.p442c.C7603l;
import tv.danmaku.ijk.media.player.IjkMediaCodecInfo;

/* renamed from: com.limit.cache.g.h */
/* loaded from: classes.dex */
public final class C5619h {

    /* renamed from: a */
    private final AbstractC5694d f23452a;

    /* renamed from: com.limit.cache.g.h$a */
    /* loaded from: classes.dex */
    public static final class C5620a extends AbstractC5583c<AppVersion> {
        C5620a(AbstractC5694d abstractC5694d) {
            super((Activity) abstractC5694d, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(AppVersion appVersion) {
            if (appVersion == null || appVersion.getIs_new() != 1) {
                return;
            }
            C5619h.this.f23452a.mo6548z(appVersion);
        }
    }

    /* renamed from: com.limit.cache.g.h$b */
    /* loaded from: classes.dex */
    public static final class C5621b extends AbstractC3183d<LongAdData> {
        C5621b(AbstractC5694d abstractC5694d) {
            super((RxAppCompatActivity) abstractC5694d, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            C7603l.m1980e(str, "msg");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(LongAdData longAdData) {
            C5479l.m8239w(longAdData);
        }
    }

    /* renamed from: com.limit.cache.g.h$c */
    /* loaded from: classes.dex */
    public static final class C5622c extends AbstractC5583c<ObGameToken> {

        /* renamed from: d */
        final /* synthetic */ AbstractC7582p<ObGameToken, Integer, C7487r> f23454d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C5622c(AbstractC7582p<? super ObGameToken, ? super Integer, C7487r> abstractC7582p, AbstractC5694d abstractC5694d) {
            super((Activity) abstractC5694d, true);
            this.f23454d = abstractC7582p;
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: h */
        public void mo7763h(int i, String str) {
            C7603l.m1980e(str, "msg");
            super.mo7763h(i, str);
            this.f23454d.mo1999c(null, 1);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: k */
        public void mo5480i(ObGameToken obGameToken) {
            this.f23454d.mo1999c(obGameToken, 0);
        }
    }

    /* renamed from: com.limit.cache.g.h$d */
    /* loaded from: classes.dex */
    public static final class C5623d extends AbstractC3183d<Object> {
        C5623d(AbstractC5694d abstractC5694d) {
            super((RxAppCompatActivity) abstractC5694d, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
        }
    }

    public C5619h(AbstractC5694d abstractC5694d) {
        C7603l.m1980e(abstractC5694d, "mView");
        this.f23452a = abstractC5694d;
    }

    /* renamed from: b */
    private final void m7773b() {
        AbstractC5582b m7839b = C5594i.m7839b();
        m7839b.m7892k("2", C5689y.m7605a(ApplicationC5437b.f23061h) + "").m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23452a)).mo2505d(new C5620a(this.f23452a));
    }

    /* renamed from: d */
    private final void m7771d() {
        C3182c.m15947d().m15915x().m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23452a)).mo2505d(new C5621b(this.f23452a));
    }

    /* renamed from: h */
    private final void m7767h() {
        if (C5479l.m8256f() != null) {
            AbstractC5694d abstractC5694d = this.f23452a;
            ConfigEntity m8256f = C5479l.m8256f();
            abstractC5694d.mo6549w(m8256f == null ? null : m8256f.getMsgHomeList());
        }
    }

    /* renamed from: c */
    public void m7772c() {
        AppVersion m8257e = C5479l.f23177a.m8257e();
        if (m8257e == null) {
            m7773b();
        } else if (m8257e.getIs_new() == 1) {
            this.f23452a.mo6548z(m8257e);
        }
        m7771d();
    }

    /* renamed from: e */
    public final void m7770e() {
        C5686w.f23558a.m7614a((Activity) this.f23452a);
        C5603h c5603h = C5603h.f23433a;
        c5603h.m7812b();
        c5603h.m7800n();
    }

    /* renamed from: f */
    public void m7769f() {
        m7767h();
        m7772c();
    }

    /* renamed from: g */
    public final void m7768g(AbstractC7582p<? super ObGameToken, ? super Integer, C7487r> abstractC7582p) {
        C7603l.m1980e(abstractC7582p, "callback");
        C5594i.m7839b().m7925Y0().m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23452a)).mo2505d(new C5622c(abstractC7582p, this.f23452a));
    }

    /* renamed from: i */
    public final void m7766i(long j, long j2) {
        AbstractC3184e m15947d = C3182c.m15947d();
        long j3 = (long) IjkMediaCodecInfo.RANK_MAX;
        m15947d.m15914y(j / j3, j2 / j3).m2583k(C1493w.m21634f((RxAppCompatActivity) this.f23452a)).mo2505d(new C5623d(this.f23452a));
    }
}
