package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzan {

    /* renamed from: a */
    public final String f21100a;

    /* renamed from: b */
    public final String f21101b;

    /* renamed from: c */
    public final long f21102c;

    /* renamed from: d */
    public final long f21103d;

    /* renamed from: e */
    public final long f21104e;

    /* renamed from: f */
    public final long f21105f;

    /* renamed from: g */
    public final long f21106g;

    /* renamed from: h */
    public final Long f21107h;

    /* renamed from: i */
    public final Long f21108i;

    /* renamed from: j */
    public final Long f21109j;

    /* renamed from: k */
    public final Boolean f21110k;

    public zzan(String str, String str2, long j, long j2, long j3, long j4, long j5, Long l, Long l2, Long l3, Boolean bool) {
        Preconditions.m24851b(str);
        Preconditions.m24851b(str2);
        boolean z = true;
        Preconditions.m24854a(j >= 0);
        Preconditions.m24854a(j2 >= 0);
        Preconditions.m24854a(j3 >= 0);
        Preconditions.m24854a(j5 < 0 ? false : z);
        this.f21100a = str;
        this.f21101b = str2;
        this.f21102c = j;
        this.f21103d = j2;
        this.f21104e = j3;
        this.f21105f = j4;
        this.f21106g = j5;
        this.f21107h = l;
        this.f21108i = l2;
        this.f21109j = l3;
        this.f21110k = bool;
    }

    /* renamed from: a */
    public final zzan m22735a(long j) {
        return new zzan(this.f21100a, this.f21101b, this.f21102c, this.f21103d, this.f21104e, j, this.f21106g, this.f21107h, this.f21108i, this.f21109j, this.f21110k);
    }

    /* renamed from: a */
    public final zzan m22734a(long j, long j2) {
        return new zzan(this.f21100a, this.f21101b, this.f21102c, this.f21103d, this.f21104e, this.f21105f, j, Long.valueOf(j2), this.f21108i, this.f21109j, this.f21110k);
    }

    /* renamed from: a */
    public final zzan m22733a(Long l, Long l2, Boolean bool) {
        return new zzan(this.f21100a, this.f21101b, this.f21102c, this.f21103d, this.f21104e, this.f21105f, this.f21106g, this.f21107h, l, l2, (bool == null || bool.booleanValue()) ? bool : null);
    }

    public zzan(String str, String str2, long j, long j2, long j3, long j4, Long l, Long l2, Long l3, Boolean bool) {
        this(str, str2, 0L, 0L, 0L, j3, 0L, null, null, null, null);
    }
}
