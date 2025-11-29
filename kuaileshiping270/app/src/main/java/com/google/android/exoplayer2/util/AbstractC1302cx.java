package com.google.android.exoplayer2.util;

import java.io.Serializable;

/* renamed from: com.google.android.exoplayer2.util.cx */
/* loaded from: classes5.dex */
public abstract class AbstractC1302cx {
    public static final OooO00o OooO0o0 = new OooO00o(null);
    public static final AbstractC1302cx OooO0Oo = C1300cv.OooO00o.OooO0O0();

    /* renamed from: com.google.android.exoplayer2.util.cx$OooO00o */
    /* loaded from: classes5.dex */
    public static final class OooO00o extends AbstractC1302cx implements Serializable {
        public OooO00o() {
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1302cx
        public int OooO0O0(int i) {
            return AbstractC1302cx.OooO0Oo.OooO0O0(i);
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1302cx
        public int OooO0OO() {
            return AbstractC1302cx.OooO0Oo.OooO0OO();
        }

        @Override // com.google.android.exoplayer2.util.AbstractC1302cx
        public int OooO0Oo(int i, int i2) {
            return AbstractC1302cx.OooO0Oo.OooO0Oo(i, i2);
        }

        public /* synthetic */ OooO00o(C1728ow owVar) {
            this();
        }
    }

    public abstract int OooO0O0(int i);

    public abstract int OooO0OO();

    public int OooO0Oo(int i, int i2) {
        int i3;
        int OooO0OO;
        int i4;
        C1338dx.OooO0O0(i, i2);
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i3 = OooO0O0(C1338dx.OooO0OO(i5));
            } else {
                do {
                    OooO0OO = OooO0OO() >>> 1;
                    i4 = OooO0OO % i5;
                } while ((OooO0OO - i4) + (i5 - 1) < 0);
                i3 = i4;
            }
            return i + i3;
        }
        while (true) {
            int OooO0OO2 = OooO0OO();
            if (i <= OooO0OO2 && i2 > OooO0OO2) {
                return OooO0OO2;
            }
        }
    }
}
