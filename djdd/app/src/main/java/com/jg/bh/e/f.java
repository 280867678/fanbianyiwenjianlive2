package com.jg.bh.e;

import com.jg.bh.QVMProtect;
import com.jg.bh.b.a.d;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.lang.reflect.Method;

@QVMProtect
/* loaded from: classes.dex */
public class f implements d {
    static {
        StubApp.interface11(11137);
    }

    private static native int a(int i2, int i3, int i4, int i5, int i6, int[] iArr);

    public static final native String a(String str, byte[] bArr);

    private static native byte[] a(byte[] bArr);

    private static native byte[] a(int[] iArr, boolean z);

    private static native int[] a(byte[] bArr, boolean z);

    public static final native String b(String str, byte[] bArr);

    private static native byte[] c(String str, byte[] bArr);

    /* renamed from: ًٌٍََُُُِّّّْٟٜٕٜٟٜٕٖٖٜٓٙٞٙٛٙٔٗٞ٘ٓٙٓٓٛ٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m4453(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1268590326);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍٍٍٍَُُِْٜٖٕٕٕٖٕٝٙٝٞٞٚٔٛٗٙٔ٘ٞٗٞ٘ٞٔٚٙ  reason: not valid java name and contains not printable characters */
    private static String m4454(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18328));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 3877));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61915));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.jg.bh.b.a.d
    public native Object a(Method method, Object[] objArr, Object obj);

    @Override // com.jg.bh.b.a.d
    public native void a(Method method);
}
