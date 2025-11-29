package com.jg.bh.b.a;

import android.telephony.CellInfo;
import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.reflect.Method;

@QVMProtect
/* loaded from: classes.dex */
public final class h implements d {

    /* renamed from: a  reason: collision with root package name */
    public static CellInfo f5398a = null;

    /* renamed from: b  reason: collision with root package name */
    private int f5399b = -1;

    private native void a(Object obj);

    /* renamed from: ًًٌٌٍُِْْْٟٟٕٟٟٕٟٖٖٜٟٞٚٓٓٝ٘ٞٚٝٓ٘ٗٓٛ٘ٚٞٙٓ  reason: not valid java name and contains not printable characters */
    private static String m4431(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9926));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 4254));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12681));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌََُُِّْْْٜٕٜٜٕٖٟٜٕٕٖٔٗٝٛٔٓٚٔ٘ٓٙ٘٘ٛٞ  reason: not valid java name and contains not printable characters */
    private static int m4432(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1659857727);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.jg.bh.b.a.d
    public final native Object a(Method method, Object[] objArr, Object obj);

    @Override // com.jg.bh.b.a.d
    public final native void a(Method method);

    static {
        StubApp.interface11(11126);
    }
}
