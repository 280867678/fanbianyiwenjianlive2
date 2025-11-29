package com.google.android.exoplayer2.source.dash.manifest;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;

/* loaded from: classes.dex */
public final class EventStream {

    /* renamed from: a */
    public final EventMessage[] f17181a;

    /* renamed from: b */
    public final long[] f17182b;

    /* renamed from: c */
    public final String f17183c;

    /* renamed from: d */
    public final String f17184d;

    /* renamed from: e */
    public final long f17185e;

    public EventStream(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        this.f17183c = str;
        this.f17184d = str2;
        this.f17185e = j;
        this.f17182b = jArr;
        this.f17181a = eventMessageArr;
    }

    /* renamed from: a */
    public String m27657a() {
        String str = this.f17183c;
        String str2 = this.f17184d;
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 1 + String.valueOf(str2).length());
        sb.append(str);
        sb.append("/");
        sb.append(str2);
        return sb.toString();
    }
}
