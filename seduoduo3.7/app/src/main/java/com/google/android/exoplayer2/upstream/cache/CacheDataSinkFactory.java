package com.google.android.exoplayer2.upstream.cache;

import com.google.android.exoplayer2.upstream.DataSink;

@Deprecated
/* loaded from: classes.dex */
public final class CacheDataSinkFactory implements DataSink.Factory {

    /* renamed from: a */
    public final Cache f19303a;

    /* renamed from: b */
    public final long f19304b;

    /* renamed from: c */
    public final int f19305c;

    @Override // com.google.android.exoplayer2.upstream.DataSink.Factory
    /* renamed from: a */
    public DataSink mo25897a() {
        return new CacheDataSink(this.f19303a, this.f19304b, this.f19305c);
    }
}
