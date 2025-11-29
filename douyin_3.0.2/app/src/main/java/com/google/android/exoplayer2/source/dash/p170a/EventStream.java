package com.google.android.exoplayer2.source.dash.p170a;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;

/* renamed from: com.google.android.exoplayer2.source.dash.a.e */
/* loaded from: classes.dex */
public final class EventStream {

    /* renamed from: a */
    public final EventMessage[] f16023a;

    /* renamed from: b */
    public final long[] f16024b;

    /* renamed from: c */
    public final String f16025c;

    /* renamed from: d */
    public final String f16026d;

    /* renamed from: e */
    public final long f16027e;

    public EventStream(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        this.f16025c = str;
        this.f16026d = str2;
        this.f16027e = j;
        this.f16024b = jArr;
        this.f16023a = eventMessageArr;
    }

    /* renamed from: a */
    public String m22001a() {
        return this.f16025c + "/" + this.f16026d;
    }
}
