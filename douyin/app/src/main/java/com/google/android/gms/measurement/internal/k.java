package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.a0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class k {

    /* renamed from: a  reason: collision with root package name */
    final String f6525a;

    /* renamed from: b  reason: collision with root package name */
    final String f6526b;

    /* renamed from: c  reason: collision with root package name */
    final long f6527c;

    /* renamed from: d  reason: collision with root package name */
    final long f6528d;
    final long e;
    final long f;
    final long g;
    final Long h;
    final Long i;
    final Long j;
    final Boolean k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        a0.b(str);
        a0.b(str2);
        boolean z = true;
        a0.a(j >= 0);
        a0.a(j2 >= 0);
        a0.a(j3 >= 0);
        a0.a(j5 < 0 ? false : z);
        this.f6525a = str;
        this.f6526b = str2;
        this.f6527c = j;
        this.f6528d = j2;
        this.e = j3;
        this.f = j4;
        this.g = j5;
        this.h = l;
        this.i = l2;
        this.j = l3;
        this.k = bool;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final k a(long j) {
        return new k(this.f6525a, this.f6526b, this.f6527c, this.f6528d, this.e, j, this.g, this.h, this.i, this.j, this.k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final k a(long j, long j2) {
        return new k(this.f6525a, this.f6526b, this.f6527c, this.f6528d, this.e, this.f, j, Long.valueOf(j2), this.i, this.j, this.k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final k a(Long l, Long l2, Boolean bool) {
        return new k(this.f6525a, this.f6526b, this.f6527c, this.f6528d, this.e, this.f, this.g, this.h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(String str, String str2, long j, long j2, long j3, long j4, Long l, Long l2, Long l3, Boolean bool) {
        this(str, str2, j, j2, 0L, j3, 0L, null, null, null, null);
    }
}
