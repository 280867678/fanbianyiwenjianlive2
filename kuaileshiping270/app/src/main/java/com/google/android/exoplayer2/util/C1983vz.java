package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;
import com.google.android.exoplayer2.util.u10;

/* renamed from: com.google.android.exoplayer2.util.vz */
/* loaded from: classes5.dex */
public final class C1983vz extends AbstractC1372eu implements u10<String> {
    public static final OooO00o OooO0o0 = new OooO00o(null);
    public final long OooO0Oo;

    /* renamed from: com.google.android.exoplayer2.util.vz$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements AbstractC1582ku.OooO0OO<C1983vz> {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    public C1983vz(long j) {
        super(OooO0o0);
        this.OooO0Oo = j;
    }

    public final long OooOOOo() {
        return this.OooO0Oo;
    }

    /* renamed from: OooOOo */
    public String OooOOO(AbstractC1582ku kuVar) {
        String str;
        C2019wz wzVar = (C2019wz) kuVar.get(C2019wz.OooO0o0);
        if (wzVar == null || (str = wzVar.OooOOOo()) == null) {
            str = "coroutine";
        }
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        int Oooo00o = C1801qy.Oooo00o(name, " @", 0, false, 6, null);
        if (Oooo00o < 0) {
            Oooo00o = name.length();
        }
        StringBuilder sb = new StringBuilder(str.length() + Oooo00o + 10);
        if (name != null) {
            String substring = name.substring(0, Oooo00o);
            C1907tw.OooO0Oo(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            sb.append(substring);
            sb.append(" @");
            sb.append(str);
            sb.append('#');
            sb.append(this.OooO0Oo);
            C2122zs zsVar = C2122zs.OooO00o;
            String sb2 = sb.toString();
            C1907tw.OooO0Oo(sb2, "StringBuilder(capacity).…builderAction).toString()");
            currentThread.setName(sb2);
            return name;
        }
        throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
    }

    /* renamed from: OooOOo0 */
    public void OooOO0(AbstractC1582ku kuVar, String str) {
        Thread.currentThread().setName(str);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C1983vz) && this.OooO0Oo == ((C1983vz) obj).OooO0Oo;
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1372eu, com.google.android.exoplayer2.util.AbstractC1582ku
    public <R> R fold(R r, AbstractC1227aw<? super R, ? super AbstractC1582ku.OooO0O0, ? extends R> awVar) {
        return (R) u10.OooO00o.OooO00o(this, r, awVar);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1372eu, com.google.android.exoplayer2.util.AbstractC1582ku.OooO0O0, com.google.android.exoplayer2.util.AbstractC1582ku
    public <E extends AbstractC1582ku.OooO0O0> E get(AbstractC1582ku.OooO0OO<E> oooO0OO) {
        return (E) u10.OooO00o.OooO0O0(this, oooO0OO);
    }

    public int hashCode() {
        long j = this.OooO0Oo;
        return (int) (j ^ (j >>> 32));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1372eu, com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku minusKey(AbstractC1582ku.OooO0OO<?> oooO0OO) {
        return u10.OooO00o.OooO0OO(this, oooO0OO);
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1372eu, com.google.android.exoplayer2.util.AbstractC1582ku
    public AbstractC1582ku plus(AbstractC1582ku kuVar) {
        return u10.OooO00o.OooO0Oo(this, kuVar);
    }

    public String toString() {
        return "CoroutineId(" + this.OooO0Oo + ')';
    }
}
