package com.jg.bh.b.a;

import android.content.Context;
import com.jg.bh.QVMProtect;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

@QVMProtect
/* loaded from: classes.dex */
public final class e extends a {

    /* renamed from: a  reason: collision with root package name */
    private Object f5395a = null;

    static {
        StubApp.interface11(11123);
    }

    private native boolean a(Context context, String str, String str2);

    /* renamed from: ًٌٌٍَِِِّْْٕٖٜٕٖٟٟٜٟٝٝٓ٘ٛٔٞٚٝٝ٘ٗٙٚ٘ٝٙ٘ٞٙ  reason: not valid java name and contains not printable characters */
    private static int m4425(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1727169317;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍٍٍَََُُُِّٖٖٖٖٜٖٜٜٕٚٚٚٞٝٙٚٚٞٚٞ  reason: not valid java name and contains not printable characters */
    private static String m4426(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62864));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 19357));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 8309));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.jg.bh.b.a.a
    protected final native Object a();

    @Override // com.jg.bh.b.a.a
    public final native boolean a(Context context, String str, String str2, String str3);

    public e(d dVar) {
        super(dVar);
    }
}
