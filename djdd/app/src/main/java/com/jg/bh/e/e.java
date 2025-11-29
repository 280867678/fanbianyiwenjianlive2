package com.jg.bh.e;

import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

@QVMProtect
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    private static final e f5424a = new e();

    /* renamed from: b  reason: collision with root package name */
    private boolean f5425b = false;

    /* renamed from: c  reason: collision with root package name */
    private boolean f5426c = false;

    /* renamed from: d  reason: collision with root package name */
    private boolean f5427d = false;

    /* renamed from: e  reason: collision with root package name */
    private int f5428e = 0;

    public static native e a();

    /* renamed from: ًٌٌٌٍٍََََُُُِّّّْْٖٜٟٕٙٔ٘ٙٔٛٚٔ٘ٝ٘ٝٗٛٓٚٗ  reason: not valid java name and contains not printable characters */
    private static int m4451(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1293402631);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌَُّّّْٜٕٖٕٟٜٟٕٖٟٗٙٞٓٗٗٝ٘ٔٗٙٞٙٝ٘ٔٔٝ  reason: not valid java name and contains not printable characters */
    private static String m4452(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 29951));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 16355));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4884));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public final native synchronized void b();

    public final native boolean c();

    public final native boolean d();

    public final native boolean e();

    public final native int f();

    static {
        StubApp.interface11(11136);
    }

    private e() {
    }
}
