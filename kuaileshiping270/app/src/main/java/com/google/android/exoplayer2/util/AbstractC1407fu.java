package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0;

/* renamed from: com.google.android.exoplayer2.util.fu */
/* loaded from: classes5.dex */
public abstract class AbstractC1407fu<B extends AbstractC1582ku.OooO0O0, E extends B> implements AbstractC1582ku.OooO0OO<E> {
    public final AbstractC1582ku.OooO0OO<?> OooO00o;
    public final AbstractC2015wv<AbstractC1582ku.OooO0O0, E> OooO0O0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [com.google.android.exoplayer2.util.wv<? super com.google.android.exoplayer2.util.ku$OooO0O0, ? extends E extends B>, java.lang.Object, com.google.android.exoplayer2.util.wv<com.google.android.exoplayer2.util.ku$OooO0O0, E extends B>] */
    public AbstractC1407fu(AbstractC1582ku.OooO0OO<B> oooO0OO, AbstractC2015wv<? super AbstractC1582ku.OooO0O0, ? extends E> wvVar) {
        C1907tw.OooO0o0(oooO0OO, "baseKey");
        C1907tw.OooO0o0(wvVar, "safeCast");
        this.OooO0O0 = wvVar;
        this.OooO00o = oooO0OO instanceof AbstractC1407fu ? (AbstractC1582ku.OooO0OO<B>) ((AbstractC1407fu) oooO0OO).OooO00o : oooO0OO;
    }

    public final boolean OooO00o(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        C1907tw.OooO0o0(oooO0OO, "key");
        return oooO0OO == this || this.OooO00o == oooO0OO;
    }

    /* JADX WARN: Incorrect return type in method signature: (Lcom/google/android/exoplayer2/util/ku$OooO0O0;)TE; */
    public final AbstractC1582ku.OooO0O0 OooO0O0(AbstractC1582ku.OooO0O0 oooO0O0) {
        C1907tw.OooO0o0(oooO0O0, "element");
        return (AbstractC1582ku.OooO0O0) this.OooO0O0.invoke(oooO0O0);
    }
}
