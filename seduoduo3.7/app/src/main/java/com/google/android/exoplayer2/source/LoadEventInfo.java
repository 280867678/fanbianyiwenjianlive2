package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.DataSpec;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class LoadEventInfo {

    /* renamed from: a */
    public static final AtomicLong f16590a = new AtomicLong();

    /* renamed from: b */
    public final long f16591b;

    /* renamed from: c */
    public final DataSpec f16592c;

    /* renamed from: d */
    public final Uri f16593d;

    /* renamed from: e */
    public final Map<String, List<String>> f16594e;

    /* renamed from: f */
    public final long f16595f;

    /* renamed from: g */
    public final long f16596g;

    /* renamed from: h */
    public final long f16597h;

    public LoadEventInfo(long j, DataSpec dataSpec, long j2) {
        this(j, dataSpec, dataSpec.f19106a, Collections.emptyMap(), j2, 0L, 0L);
    }

    /* renamed from: a */
    public static long m28208a() {
        return f16590a.getAndIncrement();
    }

    public LoadEventInfo(long j, DataSpec dataSpec, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.f16591b = j;
        this.f16592c = dataSpec;
        this.f16593d = uri;
        this.f16594e = map;
        this.f16595f = j2;
        this.f16596g = j3;
        this.f16597h = j4;
    }
}
