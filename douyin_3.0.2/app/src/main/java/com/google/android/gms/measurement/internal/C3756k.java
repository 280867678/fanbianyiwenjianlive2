package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.C2793aa;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.k */
/* loaded from: classes.dex */
final class C3756k {

    /* renamed from: a */
    final String f21354a;

    /* renamed from: b */
    final String f21355b;

    /* renamed from: c */
    final long f21356c;

    /* renamed from: d */
    final long f21357d;

    /* renamed from: e */
    final long f21358e;

    /* renamed from: f */
    final long f21359f;

    /* renamed from: g */
    final long f21360g;

    /* renamed from: h */
    final Long f21361h;

    /* renamed from: i */
    final Long f21362i;

    /* renamed from: j */
    final Long f21363j;

    /* renamed from: k */
    final Boolean f21364k;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3756k(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        C2793aa.m19048a(str);
        C2793aa.m19048a(str2);
        boolean z = true;
        C2793aa.m19042b(j >= 0);
        C2793aa.m19042b(j2 >= 0);
        C2793aa.m19042b(j3 >= 0);
        C2793aa.m19042b(j5 < 0 ? false : z);
        this.f21354a = str;
        this.f21355b = str2;
        this.f21356c = j;
        this.f21357d = j2;
        this.f21358e = j3;
        this.f21359f = j4;
        this.f21360g = j5;
        this.f21361h = l;
        this.f21362i = l2;
        this.f21363j = l3;
        this.f21364k = bool;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3756k(String str, String str2, long j, long j2, long j3, long j4, Long l, Long l2, Long l3, Boolean bool) {
        this(str, str2, j, j2, 0L, j3, 0L, null, null, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C3756k m15853a(long j) {
        return new C3756k(this.f21354a, this.f21355b, this.f21356c, this.f21357d, this.f21358e, j, this.f21360g, this.f21361h, this.f21362i, this.f21363j, this.f21364k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C3756k m15852a(long j, long j2) {
        return new C3756k(this.f21354a, this.f21355b, this.f21356c, this.f21357d, this.f21358e, this.f21359f, j, Long.valueOf(j2), this.f21362i, this.f21363j, this.f21364k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final C3756k m15851a(Long l, Long l2, Boolean bool) {
        return new C3756k(this.f21354a, this.f21355b, this.f21356c, this.f21357d, this.f21358e, this.f21359f, this.f21360g, this.f21361h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }
}
