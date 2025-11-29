package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.android.exoplayer2.util.AbstractC1582ku;
import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.gu */
/* loaded from: classes5.dex */
public final class C1442gu implements AbstractC1582ku, Serializable {
    public final AbstractC1582ku OooO0Oo;
    public final AbstractC1582ku.OooO0O0 OooO0o0;

    /* renamed from: com.google.android.exoplayer2.util.gu$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1943uw implements AbstractC1227aw<String, AbstractC1582ku.OooO0O0, String> {
        public static final OooO00o OooO0Oo = new OooO00o();

        public OooO00o() {
            super(2);
        }

        /* renamed from: OooO0O0 */
        public final String invoke(String str, AbstractC1582ku.OooO0O0 oooO0O0) {
            C1907tw.OooO0o0(str, "acc");
            C1907tw.OooO0o0(oooO0O0, "element");
            if (str.length() == 0) {
                return oooO0O0.toString();
            }
            return str + ", " + oooO0O0;
        }
    }

    public C1442gu(AbstractC1582ku kuVar, AbstractC1582ku.OooO0O0 oooO0O0) {
        C1907tw.OooO0o0(kuVar, TtmlNode.LEFT);
        C1907tw.OooO0o0(oooO0O0, "element");
        this.OooO0Oo = kuVar;
        this.OooO0o0 = oooO0O0;
    }

    public final boolean OooO00o(AbstractC1582ku.OooO0O0 oooO0O0) {
        return C1907tw.OooO00o(get(oooO0O0.getKey()), oooO0O0);
    }

    public final boolean OooO0O0(C1442gu guVar) {
        while (OooO00o(guVar.OooO0o0)) {
            AbstractC1582ku kuVar = guVar.OooO0Oo;
            if (kuVar instanceof C1442gu) {
                guVar = (C1442gu) kuVar;
            } else if (kuVar != null) {
                return OooO00o((AbstractC1582ku.OooO0O0) kuVar);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.coroutines.CoroutineContext.Element");
            }
        }
        return false;
    }

    public final int OooO0o() {
        int i = 2;
        C1442gu guVar = this;
        while (true) {
            AbstractC1582ku kuVar = guVar.OooO0Oo;
            if (!(kuVar instanceof C1442gu)) {
                kuVar = null;
            }
            guVar = (C1442gu) kuVar;
            if (guVar == null) {
                return i;
            }
            i++;
        }
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1442gu) {
                C1442gu guVar = (C1442gu) obj;
                if (guVar.OooO0o() != OooO0o() || !guVar.OooO0O0(this)) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public <R> R fold(R r, AbstractC1227aw<? super R, ? super AbstractC1582ku.OooO0O0, ? extends R> awVar) {
        C1907tw.OooO0o0(awVar, "operation");
        return awVar.invoke((Object) this.OooO0Oo.fold(r, awVar), this.OooO0o0);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public <E extends AbstractC1582ku.OooO0O0> E get(AbstractC1582ku.OooO0OO<E> oooO0OO) {
        C1907tw.OooO0o0(oooO0OO, "key");
        C1442gu guVar = this;
        while (true) {
            E e = (E) guVar.OooO0o0.get(oooO0OO);
            if (e != null) {
                return e;
            }
            AbstractC1582ku kuVar = guVar.OooO0Oo;
            if (!(kuVar instanceof C1442gu)) {
                return (E) kuVar.get(oooO0OO);
            }
            guVar = (C1442gu) kuVar;
        }
    }

    public int hashCode() {
        return this.OooO0Oo.hashCode() + this.OooO0o0.hashCode();
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku minusKey(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        C1907tw.OooO0o0(oooO0OO, "key");
        if (this.OooO0o0.get(oooO0OO) != null) {
            return this.OooO0Oo;
        }
        AbstractC1582ku minusKey = this.OooO0Oo.minusKey(oooO0OO);
        return minusKey == this.OooO0Oo ? this : minusKey == C1617lu.OooO0Oo ? this.OooO0o0 : new C1442gu(minusKey, this.OooO0o0);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku plus(AbstractC1582ku kuVar) {
        C1907tw.OooO0o0(kuVar, "context");
        return AbstractC1582ku.OooO00o.OooO00o(this, kuVar);
    }

    public String toString() {
        return "[" + ((String) fold("", OooO00o.OooO0Oo)) + "]";
    }
}
