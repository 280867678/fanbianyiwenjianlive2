package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.net.Uri;
import javax.annotation.Nullable;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public final class s1 {

    /* renamed from: a  reason: collision with root package name */
    final String f6311a;

    /* renamed from: b  reason: collision with root package name */
    final Uri f6312b;

    /* renamed from: c  reason: collision with root package name */
    final String f6313c;

    /* renamed from: d  reason: collision with root package name */
    final String f6314d;
    final boolean e;
    final boolean f;
    final boolean g;
    final boolean h;
    @Nullable
    final w1<Context, Boolean> i;

    public s1(Uri uri) {
        this(null, uri, "", "", false, false, false, false, null);
    }

    public final m1<Long> a(String str, long j) {
        m1<Long> b2;
        b2 = m1.b(this, str, j);
        return b2;
    }

    private s1(String str, Uri uri, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, @Nullable w1<Context, Boolean> w1Var) {
        this.f6311a = null;
        this.f6312b = uri;
        this.f6313c = str2;
        this.f6314d = str3;
        this.e = false;
        this.f = false;
        this.g = false;
        this.h = false;
        this.i = null;
    }

    public final m1<Boolean> a(String str, boolean z) {
        m1<Boolean> b2;
        b2 = m1.b(this, str, z);
        return b2;
    }

    public final m1<Double> a(String str, double d2) {
        m1<Double> b2;
        b2 = m1.b(this, str, -3.0d);
        return b2;
    }

    public final m1<String> a(String str, String str2) {
        m1<String> b2;
        b2 = m1.b(this, str, str2);
        return b2;
    }
}
