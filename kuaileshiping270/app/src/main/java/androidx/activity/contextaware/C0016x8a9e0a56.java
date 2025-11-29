package androidx.activity.contextaware;

import com.google.android.exoplayer2.util.AbstractC1943uw;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C2122zs;

/* renamed from: androidx.activity.contextaware.ContextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$2 */
/* loaded from: classes7.dex */
public final class C0016x8a9e0a56 extends AbstractC1943uw implements AbstractC2015wv<Throwable, C2122zs> {
    public final /* synthetic */ C0015x8a9e0a55 $listener;
    public final /* synthetic */ AbstractC2015wv $onContextAvailable$inlined;
    public final /* synthetic */ ContextAware $this_withContextAvailable$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0016x8a9e0a56(C0015x8a9e0a55 contextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1, ContextAware contextAware, AbstractC2015wv wvVar) {
        super(1);
        this.$listener = contextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1;
        this.$this_withContextAvailable$inlined = contextAware;
        this.$onContextAvailable$inlined = wvVar;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC2015wv
    public /* bridge */ /* synthetic */ C2122zs invoke(Throwable th) {
        invoke2(th);
        return C2122zs.OooO00o;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2(Throwable th) {
        this.$this_withContextAvailable$inlined.removeOnContextAvailableListener(this.$listener);
    }
}
