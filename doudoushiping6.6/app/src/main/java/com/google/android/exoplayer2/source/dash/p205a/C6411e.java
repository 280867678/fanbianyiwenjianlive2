package com.google.android.exoplayer2.source.dash.p205a;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;

/* renamed from: com.google.android.exoplayer2.source.dash.a.e */
/* loaded from: classes4.dex */
public final class C6411e {

    /* renamed from: a */
    public final EventMessage[] f20142a;

    /* renamed from: b */
    public final long[] f20143b;

    /* renamed from: c */
    public final String f20144c;

    /* renamed from: d */
    public final String f20145d;

    /* renamed from: e */
    public final long f20146e;

    public C6411e(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        this.f20144c = str;
        this.f20145d = str2;
        this.f20146e = j;
        this.f20143b = jArr;
        this.f20142a = eventMessageArr;
    }

    /* renamed from: a */
    public String m49448a() {
        return this.f20144c + "/" + this.f20145d;
    }
}
