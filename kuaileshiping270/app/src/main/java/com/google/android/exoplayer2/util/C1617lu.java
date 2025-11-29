package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;
import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.lu */
/* loaded from: classes5.dex */
public final class C1617lu implements AbstractC1582ku, Serializable {
    public static final C1617lu OooO0Oo = new C1617lu();

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public <R> R fold(R r, AbstractC1227aw<? super R, ? super AbstractC1582ku.OooO0O0, ? extends R> awVar) {
        C1907tw.OooO0o0(awVar, "operation");
        return r;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public <E extends AbstractC1582ku.OooO0O0> E get(AbstractC1582ku.OooO0OO<E> oooO0OO) {
        C1907tw.OooO0o0(oooO0OO, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku minusKey(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        C1907tw.OooO0o0(oooO0OO, "key");
        return this;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku plus(AbstractC1582ku kuVar) {
        C1907tw.OooO0o0(kuVar, "context");
        return kuVar;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
