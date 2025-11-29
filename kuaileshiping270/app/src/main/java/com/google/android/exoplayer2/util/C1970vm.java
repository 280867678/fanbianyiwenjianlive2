package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.upstream.cache.CacheSpan;
import com.google.android.exoplayer2.upstream.cache.LeastRecentlyUsedCacheEvictor;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.vm */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1970vm implements Comparator {
    public static final /* synthetic */ C1970vm OooO0Oo = new C1970vm();

    private /* synthetic */ C1970vm() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return LeastRecentlyUsedCacheEvictor.compare((CacheSpan) obj, (CacheSpan) obj2);
    }
}
