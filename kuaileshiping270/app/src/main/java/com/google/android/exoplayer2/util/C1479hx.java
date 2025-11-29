package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.hx */
/* loaded from: classes5.dex */
public final class C1479hx extends C1410fx implements AbstractC1375ex<Integer> {
    public static final OooO00o OooO = new OooO00o(null);
    public static final C1479hx OooO0oo = new C1479hx(1, 0);

    /* renamed from: com.google.android.exoplayer2.util.hx$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o {
        public OooO00o() {
        }

        public final C1479hx OooO00o() {
            return C1479hx.OooO0oo;
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    public C1479hx(int i, int i2) {
        super(i, i2, 1);
    }

    /* renamed from: OooO0o */
    public Integer getEndInclusive() {
        return Integer.valueOf(OooO0O0());
    }

    /* renamed from: OooO0oO */
    public Integer getStart() {
        return Integer.valueOf(OooO00o());
    }

    @Override // com.google.android.exoplayer2.util.C1410fx
    public boolean equals(Object obj) {
        if (obj instanceof C1479hx) {
            if (!isEmpty() || !((C1479hx) obj).isEmpty()) {
                C1479hx hxVar = (C1479hx) obj;
                if (!(OooO00o() == hxVar.OooO00o() && OooO0O0() == hxVar.OooO0O0())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.util.C1410fx
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (OooO00o() * 31) + OooO0O0();
    }

    @Override // com.google.android.exoplayer2.util.C1410fx
    public boolean isEmpty() {
        return OooO00o() > OooO0O0();
    }

    @Override // com.google.android.exoplayer2.util.C1410fx
    public String toString() {
        return OooO00o() + ".." + OooO0O0();
    }
}
