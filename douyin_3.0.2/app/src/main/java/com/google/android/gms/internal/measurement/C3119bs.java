package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bs */
/* loaded from: classes.dex */
public final class C3119bs {

    /* renamed from: a */
    final String f20001a;

    /* renamed from: b */
    final Uri f20002b;

    /* renamed from: c */
    final String f20003c;

    /* renamed from: d */
    final String f20004d;

    /* renamed from: e */
    final boolean f20005e;

    /* renamed from: f */
    final boolean f20006f;

    /* renamed from: g */
    final boolean f20007g;

    /* renamed from: h */
    final boolean f20008h;
    @Nullable

    /* renamed from: i */
    final AbstractC3123bw<Context, Boolean> f20009i;

    public C3119bs(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    private C3119bs(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, @Nullable AbstractC3123bw<Context, Boolean> bwVar) {
        this.f20001a = null;
        this.f20002b = uri;
        this.f20003c = str2;
        this.f20004d = str3;
        this.f20005e = false;
        this.f20006f = false;
        this.f20007g = false;
        this.f20008h = false;
        this.f20009i = null;
    }

    /* renamed from: a */
    public final AbstractC3113bm<Long> m18135a(String str, long j) {
        AbstractC3113bm<Long> b;
        b = AbstractC3113bm.m18144b(this, str, j);
        return b;
    }

    /* renamed from: a */
    public final AbstractC3113bm<Boolean> m18133a(String str, boolean z) {
        AbstractC3113bm<Boolean> b;
        b = AbstractC3113bm.m18142b(this, str, z);
        return b;
    }

    /* renamed from: a */
    public final AbstractC3113bm<Double> m18136a(String str, double d) {
        AbstractC3113bm<Double> b;
        b = AbstractC3113bm.m18145b(this, str, -3.0d);
        return b;
    }

    /* renamed from: a */
    public final AbstractC3113bm<String> m18134a(String str, String str2) {
        AbstractC3113bm<String> b;
        b = AbstractC3113bm.m18143b(this, str, str2);
        return b;
    }
}
