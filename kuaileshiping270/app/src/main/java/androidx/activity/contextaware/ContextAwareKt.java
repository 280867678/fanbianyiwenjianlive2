package androidx.activity.contextaware;

import android.content.Context;
import com.google.android.exoplayer2.util.AbstractC1476hu;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1267bz;
import com.google.android.exoplayer2.util.C1689nu;
import com.google.android.exoplayer2.util.C1726ou;
import com.google.android.exoplayer2.util.C1872sw;
import com.google.android.exoplayer2.util.C2014wu;

/* loaded from: classes7.dex */
public final class ContextAwareKt {
    public static final <R> Object withContextAvailable(ContextAware contextAware, AbstractC2015wv<? super Context, ? extends R> wvVar, AbstractC1476hu<? super R> huVar) {
        Context peekAvailableContext = contextAware.peekAvailableContext();
        if (peekAvailableContext != null) {
            return wvVar.invoke(peekAvailableContext);
        }
        C1267bz bzVar = new C1267bz(C1689nu.OooO0O0(huVar), 1);
        bzVar.OooOo0o();
        C0015x8a9e0a55 contextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1 = new C0015x8a9e0a55(bzVar, contextAware, wvVar);
        contextAware.addOnContextAvailableListener(contextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1);
        bzVar.OooO0O0(new C0016x8a9e0a56(contextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1, contextAware, wvVar));
        Object OooOo0 = bzVar.OooOo0();
        if (OooOo0 != C1726ou.OooO0OO()) {
            return OooOo0;
        }
        C2014wu.OooO0OO(huVar);
        return OooOo0;
    }

    public static final Object withContextAvailable$$forInline(ContextAware contextAware, AbstractC2015wv wvVar, AbstractC1476hu huVar) {
        Context peekAvailableContext = contextAware.peekAvailableContext();
        if (peekAvailableContext != null) {
            return wvVar.invoke(peekAvailableContext);
        }
        C1872sw.OooO0OO(0);
        C1267bz bzVar = new C1267bz(C1689nu.OooO0O0(huVar), 1);
        bzVar.OooOo0o();
        C0015x8a9e0a55 contextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1 = new C0015x8a9e0a55(bzVar, contextAware, wvVar);
        contextAware.addOnContextAvailableListener(contextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1);
        bzVar.OooO0O0(new C0016x8a9e0a56(contextAwareKt$withContextAvailable$$inlined$suspendCancellableCoroutine$lambda$1, contextAware, wvVar));
        Object OooOo0 = bzVar.OooOo0();
        if (OooOo0 == C1726ou.OooO0OO()) {
            C2014wu.OooO0OO(huVar);
        }
        C1872sw.OooO0OO(1);
        return OooOo0;
    }
}
