package com.github.mjdev.libaums.d.e.b;

import com.github.mjdev.libaums.d.e.b.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;

/* compiled from: ScsiTestUnitReady.java */
/* loaded from: classes.dex */
public class i extends a {

    /* renamed from: h  reason: collision with root package name */
    private static final byte f5196h = 6;

    /* renamed from: i  reason: collision with root package name */
    private static final byte f5197i = 0;

    public i() {
        super(0, a.EnumC0118a.NONE, (byte) 0, f5196h);
    }

    /* renamed from: ًًًٌٌٌٍٍَََِِّْٕٜٜٖٟٖٜٟٜٚٗٝٙٗٞٞٙ٘ٞٔ٘٘٘ٗٓ  reason: not valid java name and contains not printable characters */
    private static int m4243(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 229610173;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٍَََُُِِّْْْٖٜٖٜٕٟٟٞ٘ٔ٘ٔٚ٘ٚ٘٘ٓٗٙٝٗٚٚٞٝٙ  reason: not valid java name and contains not printable characters */
    private static String m4244(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 47254));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 7459));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48066));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.d.e.b.a
    public void a(ByteBuffer byteBuffer) {
        super.a(byteBuffer);
        byteBuffer.put((byte) 0);
    }
}
