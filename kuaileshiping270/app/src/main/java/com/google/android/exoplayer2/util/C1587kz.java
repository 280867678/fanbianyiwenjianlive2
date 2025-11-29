package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.kz */
/* loaded from: classes5.dex */
public final class C1587kz {
    public final Object OooO00o;
    public final AbstractC2092yy OooO0O0;
    public final AbstractC2015wv<Throwable, C2122zs> OooO0OO;
    public final Object OooO0Oo;
    public final Throwable OooO0o0;

    /* JADX WARN: Multi-variable type inference failed */
    public C1587kz(Object obj, AbstractC2092yy yyVar, AbstractC2015wv<? super Throwable, C2122zs> wvVar, Object obj2, Throwable th) {
        this.OooO00o = obj;
        this.OooO0O0 = yyVar;
        this.OooO0OO = wvVar;
        this.OooO0Oo = obj2;
        this.OooO0o0 = th;
    }

    public static /* synthetic */ C1587kz OooO0O0(C1587kz kzVar, Object obj, AbstractC2092yy yyVar, AbstractC2015wv wvVar, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = kzVar.OooO00o;
        }
        if ((i & 2) != 0) {
            yyVar = kzVar.OooO0O0;
        }
        AbstractC2092yy yyVar2 = yyVar;
        AbstractC2015wv<Throwable, C2122zs> wvVar2 = wvVar;
        if ((i & 4) != 0) {
            wvVar2 = kzVar.OooO0OO;
        }
        AbstractC2015wv wvVar3 = wvVar2;
        if ((i & 8) != 0) {
            obj2 = kzVar.OooO0Oo;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = kzVar.OooO0o0;
        }
        return kzVar.OooO00o(obj, yyVar2, wvVar3, obj4, th);
    }

    public final C1587kz OooO00o(Object obj, AbstractC2092yy yyVar, AbstractC2015wv<? super Throwable, C2122zs> wvVar, Object obj2, Throwable th) {
        return new C1587kz(obj, yyVar, wvVar, obj2, th);
    }

    public final boolean OooO0OO() {
        return this.OooO0o0 != null;
    }

    public final void OooO0Oo(C1267bz<?> bzVar, Throwable th) {
        AbstractC2092yy yyVar = this.OooO0O0;
        if (yyVar != null) {
            bzVar.OooOO0O(yyVar, th);
        }
        AbstractC2015wv<Throwable, C2122zs> wvVar = this.OooO0OO;
        if (wvVar != null) {
            bzVar.OooOO0o(wvVar, th);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1587kz)) {
            return false;
        }
        C1587kz kzVar = (C1587kz) obj;
        return C1907tw.OooO00o(this.OooO00o, kzVar.OooO00o) && C1907tw.OooO00o(this.OooO0O0, kzVar.OooO0O0) && C1907tw.OooO00o(this.OooO0OO, kzVar.OooO0OO) && C1907tw.OooO00o(this.OooO0Oo, kzVar.OooO0Oo) && C1907tw.OooO00o(this.OooO0o0, kzVar.OooO0o0);
    }

    public int hashCode() {
        Object obj = this.OooO00o;
        int i = 0;
        int hashCode = (obj != null ? obj.hashCode() : 0) * 31;
        AbstractC2092yy yyVar = this.OooO0O0;
        int hashCode2 = (hashCode + (yyVar != null ? yyVar.hashCode() : 0)) * 31;
        AbstractC2015wv<Throwable, C2122zs> wvVar = this.OooO0OO;
        int hashCode3 = (hashCode2 + (wvVar != null ? wvVar.hashCode() : 0)) * 31;
        Object obj2 = this.OooO0Oo;
        int hashCode4 = (hashCode3 + (obj2 != null ? obj2.hashCode() : 0)) * 31;
        Throwable th = this.OooO0o0;
        if (th != null) {
            i = th.hashCode();
        }
        return hashCode4 + i;
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.OooO00o + ", cancelHandler=" + this.OooO0O0 + ", onCancellation=" + this.OooO0OO + ", idempotentResume=" + this.OooO0Oo + ", cancelCause=" + this.OooO0o0 + ")";
    }

    public /* synthetic */ C1587kz(Object obj, AbstractC2092yy yyVar, AbstractC2015wv wvVar, Object obj2, Throwable th, int i, C1728ow owVar) {
        this(obj, (i & 2) != 0 ? null : yyVar, (i & 4) != 0 ? null : wvVar, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
