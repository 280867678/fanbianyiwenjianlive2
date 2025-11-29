package com.google.android.exoplayer2.source.dash.k;

import com.google.android.exoplayer2.metadata.emsg.EventMessage;

/* compiled from: EventStream.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public final EventMessage[] f5165a;

    /* renamed from: b  reason: collision with root package name */
    public final long[] f5166b;

    /* renamed from: c  reason: collision with root package name */
    public final String f5167c;

    /* renamed from: d  reason: collision with root package name */
    public final String f5168d;
    public final long e;

    public e(String str, String str2, long j, long[] jArr, EventMessage[] eventMessageArr) {
        this.f5167c = str;
        this.f5168d = str2;
        this.e = j;
        this.f5166b = jArr;
        this.f5165a = eventMessageArr;
    }

    public String a() {
        return this.f5167c + "/" + this.f5168d;
    }
}
