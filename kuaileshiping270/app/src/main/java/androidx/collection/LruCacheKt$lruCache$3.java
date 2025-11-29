package androidx.collection;

import com.google.android.exoplayer2.util.AbstractC1301cw;
import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class LruCacheKt$lruCache$3 extends AbstractC1943uw implements AbstractC1301cw<Boolean, K, V, V, C2122zs> {
    public static final LruCacheKt$lruCache$3 INSTANCE = new LruCacheKt$lruCache$3();

    public LruCacheKt$lruCache$3() {
        super(4);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1301cw
    public /* bridge */ /* synthetic */ C2122zs invoke(Boolean bool, Object obj, Object obj2, Object obj3) {
        invoke(bool.booleanValue(), (boolean) obj, obj2, obj3);
        return C2122zs.OooO00o;
    }

    public final void invoke(boolean z, K k, V v, V v2) {
        C1907tw.OooO0o(k, "<anonymous parameter 1>");
        C1907tw.OooO0o(v, "<anonymous parameter 2>");
    }
}
