package androidx.core.util;

import android.util.LruCache;
import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1301cw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes3.dex */
public final class LruCacheKt$lruCache$4 extends LruCache<K, V> {
    public final /* synthetic */ AbstractC2015wv<K, V> $create;
    public final /* synthetic */ int $maxSize;
    public final /* synthetic */ AbstractC1301cw<Boolean, K, V, V, C2122zs> $onEntryRemoved;
    public final /* synthetic */ AbstractC1227aw<K, V, Integer> $sizeOf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LruCacheKt$lruCache$4(AbstractC1227aw<? super K, ? super V, Integer> awVar, AbstractC2015wv<? super K, ? extends V> wvVar, AbstractC1301cw<? super Boolean, ? super K, ? super V, ? super V, C2122zs> cwVar, int i) {
        super(i);
        this.$sizeOf = awVar;
        this.$create = wvVar;
        this.$onEntryRemoved = cwVar;
        this.$maxSize = i;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [V, java.lang.Object] */
    @Override // android.util.LruCache
    public V create(K k) {
        C1907tw.OooO0o0(k, "key");
        return this.$create.invoke(k);
    }

    @Override // android.util.LruCache
    public void entryRemoved(boolean z, K k, V v, V v2) {
        C1907tw.OooO0o0(k, "key");
        C1907tw.OooO0o0(v, "oldValue");
        this.$onEntryRemoved.invoke(Boolean.valueOf(z), k, v, v2);
    }

    @Override // android.util.LruCache
    public int sizeOf(K k, V v) {
        C1907tw.OooO0o0(k, "key");
        C1907tw.OooO0o0(v, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        return this.$sizeOf.invoke(k, v).intValue();
    }
}
