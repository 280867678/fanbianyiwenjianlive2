package com.bytedance.sdk.openadsdk.h.e;

import a.b.a.g0;
import a.b.a.h0;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.b.a.e.c;
import d.c.b.a.e.m;
import d.c.b.a.e.p;

/* compiled from: VideoCacheRequest.java */
/* loaded from: classes.dex */
public class e extends c {
    public e(int i2, String str) {
        this(i2, str, null);
    }

    /* renamed from: ًًٌٍٍٍٍٍِِِِِِّْٕٜٖٖٟٖٟٟٟٟٜٜٔٓٔ٘٘ٛ٘ٙٚٝ٘ٙ  reason: not valid java name and contains not printable characters */
    private static String m2205(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 10715));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61231));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 58966));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍٍََُِِِِٟٖٟٖٟٖٖٛٓٗٓٗٞ٘ٙٔٙٓٔٙٞٙٚ٘٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m2206(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 867984935;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public p a(m mVar) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // d.c.b.a.e.c
    public void a(p pVar) {
    }

    @Override // d.c.b.a.e.c, java.lang.Comparable
    public int compareTo(@g0 Object obj) {
        return 0;
    }

    public e(int i2, String str, @h0 p.a aVar) {
        super(i2, str, aVar);
    }
}
