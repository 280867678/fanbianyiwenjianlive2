package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C3156aa;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.k */
/* loaded from: classes.dex */
final class C4119k {

    /* renamed from: a */
    final String f23380a;

    /* renamed from: b */
    final String f23381b;

    /* renamed from: c */
    final long f23382c;

    /* renamed from: d */
    final long f23383d;

    /* renamed from: e */
    final long f23384e;

    /* renamed from: f */
    final long f23385f;

    /* renamed from: g */
    final long f23386g;

    /* renamed from: h */
    final Long f23387h;

    /* renamed from: i */
    final Long f23388i;

    /* renamed from: j */
    final Long f23389j;

    /* renamed from: k */
    final Boolean f23390k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4119k(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        C3156aa.m21633a(str);
        C3156aa.m21633a(str2);
        boolean z = true;
        C3156aa.m21627b(j >= 0);
        C3156aa.m21627b(j2 >= 0);
        C3156aa.m21627b(j3 >= 0);
        C3156aa.m21627b(j5 < 0 ? false : z);
        this.f23380a = str;
        this.f23381b = str2;
        this.f23382c = j;
        this.f23383d = j2;
        this.f23384e = j3;
        this.f23385f = j4;
        this.f23386g = j5;
        this.f23387h = l;
        this.f23388i = l2;
        this.f23389j = l3;
        this.f23390k = bool;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4119k(String str, String str2, long j, long j2, long j3, long j4, Long l, Long l2, Long l3, Boolean bool) {
        this(str, str2, j, j2, 0L, j3, 0L, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C4119k m18438a(long j) {
        return new C4119k(this.f23380a, this.f23381b, this.f23382c, this.f23383d, this.f23384e, j, this.f23386g, this.f23387h, this.f23388i, this.f23389j, this.f23390k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C4119k m18437a(long j, long j2) {
        return new C4119k(this.f23380a, this.f23381b, this.f23382c, this.f23383d, this.f23384e, this.f23385f, j, Long.valueOf(j2), this.f23388i, this.f23389j, this.f23390k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C4119k m18436a(Long l, Long l2, Boolean bool) {
        return new C4119k(this.f23380a, this.f23381b, this.f23382c, this.f23383d, this.f23384e, this.f23385f, this.f23386g, this.f23387h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }
}
