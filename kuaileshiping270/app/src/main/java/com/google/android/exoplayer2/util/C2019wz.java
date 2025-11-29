package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.AbstractC1582ku;

/* renamed from: com.google.android.exoplayer2.util.wz */
/* loaded from: classes5.dex */
public final class C2019wz extends AbstractC1372eu {
    public static final OooO00o OooO0o0 = new OooO00o(null);
    public final String OooO0Oo;

    /* renamed from: com.google.android.exoplayer2.util.wz$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o implements AbstractC1582ku.OooO0OO<C2019wz> {
        public OooO00o() {
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    public final String OooOOOo() {
        return this.OooO0Oo;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            return (obj instanceof C2019wz) && C1907tw.OooO00o(this.OooO0Oo, ((C2019wz) obj).OooO0Oo);
        }
        return true;
    }

    public int hashCode() {
        String str = this.OooO0Oo;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    public String toString() {
        return "CoroutineName(" + this.OooO0Oo + ')';
    }
}
