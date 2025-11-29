package androidx.collection;

import com.google.android.exoplayer2.util.AbstractC1227aw;
import com.google.android.exoplayer2.util.AbstractC1301cw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* loaded from: classes3.dex */
public final class LruCacheKt$lruCache$4 extends LruCache<K, V> {
    public final /* synthetic */ AbstractC2015wv $create;
    public final /* synthetic */ int $maxSize;
    public final /* synthetic */ AbstractC1301cw $onEntryRemoved;
    public final /* synthetic */ AbstractC1227aw $sizeOf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LruCacheKt$lruCache$4(AbstractC1227aw awVar, AbstractC2015wv wvVar, AbstractC1301cw cwVar, int i, int i2) {
        super(i2);
        this.$sizeOf = awVar;
        this.$create = wvVar;
        this.$onEntryRemoved = cwVar;
        this.$maxSize = i;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [V, java.lang.Object] */
    @Override // androidx.collection.LruCache
    public V create(K k) {
        C1907tw.OooO0o(k, "key");
        return this.$create.invoke(k);
    }

    @Override // androidx.collection.LruCache
    public void entryRemoved(boolean z, K k, V v, V v2) {
        C1907tw.OooO0o(k, "key");
        C1907tw.OooO0o(v, "oldValue");
        this.$onEntryRemoved.invoke(Boolean.valueOf(z), k, v, v2);
    }

    @Override // androidx.collection.LruCache
    public int sizeOf(K k, V v) {
        C1907tw.OooO0o(k, "key");
        C1907tw.OooO0o(v, AppMeasurementSdk.ConditionalUserProperty.VALUE);
        return ((Number) this.$sizeOf.invoke(k, v)).intValue();
    }
}
