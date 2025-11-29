package androidx.collection;

import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1301cw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class LruCacheKt {
    public static final <K, V> LruCache<K, V> lruCache(int i, AbstractC1227aw<? super K, ? super V, Integer> awVar, AbstractC2015wv<? super K, ? extends V> wvVar, AbstractC1301cw<? super Boolean, ? super K, ? super V, ? super V, C2122zs> cwVar) {
        C1907tw.OooO0o(awVar, "sizeOf");
        C1907tw.OooO0o(wvVar, "create");
        C1907tw.OooO0o(cwVar, "onEntryRemoved");
        return new LruCacheKt$lruCache$4(awVar, wvVar, cwVar, i, i);
    }

    public static /* synthetic */ LruCache lruCache$default(int i, AbstractC1227aw awVar, AbstractC2015wv wvVar, AbstractC1301cw cwVar, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            awVar = LruCacheKt$lruCache$1.INSTANCE;
        }
        AbstractC1227aw awVar2 = awVar;
        if ((i2 & 4) != 0) {
            wvVar = LruCacheKt$lruCache$2.INSTANCE;
        }
        AbstractC2015wv wvVar2 = wvVar;
        if ((i2 & 8) != 0) {
            cwVar = LruCacheKt$lruCache$3.INSTANCE;
        }
        AbstractC1301cw cwVar2 = cwVar;
        C1907tw.OooO0o(awVar2, "sizeOf");
        C1907tw.OooO0o(wvVar2, "create");
        C1907tw.OooO0o(cwVar2, "onEntryRemoved");
        return new LruCacheKt$lruCache$4(awVar2, wvVar2, cwVar2, i, i);
    }
}
