package tencent.p558r7;

import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@20.1.2 */
/* renamed from: tencent.r7.r */
/* loaded from: classes.dex */
public final class C4968r {

    /* renamed from: a */
    public final String f19328a;

    /* renamed from: b */
    public final String f19329b;

    /* renamed from: c */
    public final long f19330c;

    /* renamed from: d */
    public final long f19331d;

    /* renamed from: e */
    public final long f19332e;

    /* renamed from: f */
    public final long f19333f;

    /* renamed from: g */
    public final long f19334g;

    /* renamed from: h */
    public final Long f19335h;

    /* renamed from: i */
    public final Long f19336i;

    /* renamed from: j */
    public final Long f19337j;

    /* renamed from: k */
    public final Boolean f19338k;

    public C4968r(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        C5817h0.m2436n(str);
        C5817h0.m2436n(str2);
        boolean z = true;
        C5817h0.m2454h(j >= 0);
        C5817h0.m2454h(j2 >= 0);
        C5817h0.m2454h(j3 >= 0);
        C5817h0.m2454h(j5 < 0 ? false : z);
        this.f19328a = str;
        this.f19329b = str2;
        this.f19330c = j;
        this.f19331d = j2;
        this.f19332e = j3;
        this.f19333f = j4;
        this.f19334g = j5;
        this.f19335h = l;
        this.f19336i = l2;
        this.f19337j = l3;
        this.f19338k = bool;
    }

    /* renamed from: a */
    public final C4968r m3953a(Long l, Long l2, Boolean bool) {
        return new C4968r(this.f19328a, this.f19329b, this.f19330c, this.f19331d, this.f19332e, this.f19333f, this.f19334g, this.f19335h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }

    /* renamed from: b */
    public final C4968r m3952b(long j, long j2) {
        return new C4968r(this.f19328a, this.f19329b, this.f19330c, this.f19331d, this.f19332e, this.f19333f, j, Long.valueOf(j2), this.f19336i, this.f19337j, this.f19338k);
    }

    /* renamed from: c */
    public final C4968r m3951c(long j) {
        return new C4968r(this.f19328a, this.f19329b, this.f19330c, this.f19331d, this.f19332e, j, this.f19334g, this.f19335h, this.f19336i, this.f19337j, this.f19338k);
    }
}
