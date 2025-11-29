package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.CacheKeyFactory;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.um */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1933um implements CacheKeyFactory {
    public static final /* synthetic */ C1933um OooO00o = new C1933um();

    private /* synthetic */ C1933um() {
    }

    @Override // com.google.android.exoplayer2.upstream.cache.CacheKeyFactory
    public final String buildCacheKey(DataSpec dataSpec) {
        return dataSpec.key;
    }
}
