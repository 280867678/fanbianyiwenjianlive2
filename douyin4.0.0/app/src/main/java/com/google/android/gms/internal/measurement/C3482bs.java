package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bs */
/* loaded from: classes.dex */
public final class C3482bs {

    /* renamed from: a */
    final String f22027a;

    /* renamed from: b */
    final Uri f22028b;

    /* renamed from: c */
    final String f22029c;

    /* renamed from: d */
    final String f22030d;

    /* renamed from: e */
    final boolean f22031e;

    /* renamed from: f */
    final boolean f22032f;

    /* renamed from: g */
    final boolean f22033g;

    /* renamed from: h */
    final boolean f22034h;
    @Nullable

    /* renamed from: i */
    final AbstractC3486bw<Context, Boolean> f22035i;

    public C3482bs(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    private C3482bs(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, @Nullable AbstractC3486bw<Context, Boolean> bwVar) {
        this.f22027a = null;
        this.f22028b = uri;
        this.f22029c = str2;
        this.f22030d = str3;
        this.f22031e = false;
        this.f22032f = false;
        this.f22033g = false;
        this.f22034h = false;
        this.f22035i = null;
    }

    /* renamed from: a */
    public final AbstractC3476bm<Long> m20720a(String str, long j) {
        AbstractC3476bm<Long> b;
        b = AbstractC3476bm.m20729b(this, str, j);
        return b;
    }

    /* renamed from: a */
    public final AbstractC3476bm<Boolean> m20718a(String str, boolean z) {
        AbstractC3476bm<Boolean> b;
        b = AbstractC3476bm.m20727b(this, str, z);
        return b;
    }

    /* renamed from: a */
    public final AbstractC3476bm<Double> m20721a(String str, double d) {
        AbstractC3476bm<Double> b;
        b = AbstractC3476bm.m20730b(this, str, -3.0d);
        return b;
    }

    /* renamed from: a */
    public final AbstractC3476bm<String> m20719a(String str, String str2) {
        AbstractC3476bm<String> b;
        b = AbstractC3476bm.m20728b(this, str, str2);
        return b;
    }
}
