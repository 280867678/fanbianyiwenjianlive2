package com.google.android.exoplayer2.source.dash.p190a;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;

/* renamed from: com.google.android.exoplayer2.source.dash.a.e */
/* loaded from: classes.dex */
public final class EventStream {

    /* renamed from: a */
    public final EventMessage[] f18049a;

    /* renamed from: b */
    public final long[] f18050b;

    /* renamed from: c */
    public final String f18051c;

    /* renamed from: d */
    public final String f18052d;

    /* renamed from: e */
    public final long f18053e;

    public EventStream(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        this.f18051c = str;
        this.f18052d = str2;
        this.f18053e = j;
        this.f18050b = jArr;
        this.f18049a = eventMessageArr;
    }

    /* renamed from: a */
    public String m24586a() {
        return this.f18051c + "/" + this.f18052d;
    }
}
