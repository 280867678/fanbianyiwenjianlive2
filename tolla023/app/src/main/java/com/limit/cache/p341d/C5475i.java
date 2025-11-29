package com.limit.cache.p341d;

import android.app.Activity;
import android.content.Context;
import com.limit.cache.p343f.AbstractC5583c;
import com.limit.cache.p343f.C5594i;
import com.trello.rxlifecycle2.components.support.RxAppCompatActivity;
import com.umeng.analytics.pro.C6889d;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1495y;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.d.i */
/* loaded from: classes.dex */
public final class C5475i {

    /* renamed from: a */
    public static final C5475i f23173a = new C5475i();

    /* renamed from: com.limit.cache.d.i$a */
    /* loaded from: classes.dex */
    public static final class C5476a extends AbstractC5583c<Object> {

        /* renamed from: d */
        final /* synthetic */ Context f23174d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5476a(Context context) {
            super((Activity) context, false);
            this.f23174d = context;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: f */
        public void mo5536f(String str) {
            C7603l.m1980e(str, "msg");
        }

        @Override // com.limit.cache.p343f.AbstractC5583c
        /* renamed from: i */
        protected void mo5480i(Object obj) {
            C1495y.f6883a.m21624d("clickObGameTime", Long.valueOf(System.currentTimeMillis()));
        }
    }

    private C5475i() {
    }

    /* renamed from: a */
    public final void m8343a(Context context) {
        C7603l.m1980e(context, C6889d.f27219R);
        Object m21627a = C1495y.f6883a.m21627a("clickObGameTime", 0L);
        Objects.requireNonNull(m21627a, "null cannot be cast to non-null type kotlin.Long");
        long longValue = ((Long) m21627a).longValue();
        if (longValue == 0 || System.currentTimeMillis() - longValue > 86400000) {
            C5594i.m7839b().m7965E0().m2583k(C1493w.m21634f((RxAppCompatActivity) context)).mo2505d(new C5476a(context));
        }
    }
}
