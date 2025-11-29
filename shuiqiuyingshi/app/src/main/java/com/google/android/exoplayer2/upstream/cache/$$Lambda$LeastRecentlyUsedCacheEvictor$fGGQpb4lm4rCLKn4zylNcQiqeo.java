package com.google.android.exoplayer2.upstream.cache;

import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.upstream.cache.-$$Lambda$LeastRecentlyUsedCacheEvictor$fGGQpb4lm4rCLKn4-zylNcQiqeo  reason: invalid class name */
/* loaded from: classes7.dex */
public final /* synthetic */ class $$Lambda$LeastRecentlyUsedCacheEvictor$fGGQpb4lm4rCLKn4zylNcQiqeo implements Comparator {
    public static final /* synthetic */ $$Lambda$LeastRecentlyUsedCacheEvictor$fGGQpb4lm4rCLKn4zylNcQiqeo INSTANCE = new $$Lambda$LeastRecentlyUsedCacheEvictor$fGGQpb4lm4rCLKn4zylNcQiqeo();

    private /* synthetic */ $$Lambda$LeastRecentlyUsedCacheEvictor$fGGQpb4lm4rCLKn4zylNcQiqeo() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int compare;
        compare = LeastRecentlyUsedCacheEvictor.compare((CacheSpan) obj, (CacheSpan) obj2);
        return compare;
    }
}
