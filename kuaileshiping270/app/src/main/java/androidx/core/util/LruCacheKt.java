package androidx.core.util;

import android.util.LruCache;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1301cw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class LruCacheKt {
    public static final <K, V> LruCache<K, V> lruCache(int i, AbstractC1227aw<? super K, ? super V, Integer> awVar, AbstractC2015wv<? super K, ? extends V> wvVar, AbstractC1301cw<? super Boolean, ? super K, ? super V, ? super V, C2122zs> cwVar) {
        C1907tw.OooO0o0(awVar, "sizeOf");
        C1907tw.OooO0o0(wvVar, "create");
        C1907tw.OooO0o0(cwVar, "onEntryRemoved");
        return new LruCacheKt$lruCache$4(awVar, wvVar, cwVar, i);
    }

    public static /* synthetic */ LruCache lruCache$default(int i, AbstractC1227aw awVar, AbstractC2015wv wvVar, AbstractC1301cw cwVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            awVar = LruCacheKt$lruCache$1.INSTANCE;
        }
        if ((i2 & 4) != 0) {
            wvVar = LruCacheKt$lruCache$2.INSTANCE;
        }
        if ((i2 & 8) != 0) {
            cwVar = LruCacheKt$lruCache$3.INSTANCE;
        }
        C1907tw.OooO0o0(awVar, "sizeOf");
        C1907tw.OooO0o0(wvVar, "create");
        C1907tw.OooO0o0(cwVar, "onEntryRemoved");
        return new LruCacheKt$lruCache$4(awVar, wvVar, cwVar, i);
    }
}
