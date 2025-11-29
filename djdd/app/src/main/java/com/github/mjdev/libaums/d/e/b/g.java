package com.github.mjdev.libaums.d.e.b;

import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* compiled from: ScsiReadCapacityResponse.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private int f5191a;

    /* renamed from: b  reason: collision with root package name */
    private int f5192b;

    private g() {
    }

    public static g a(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.BIG_ENDIAN);
        g gVar = new g();
        gVar.f5191a = byteBuffer.getInt();
        gVar.f5192b = byteBuffer.getInt();
        return gVar;
    }

    /* renamed from: ًًٌٍٍٍٍُِِِّٜٕٜٜٖٜٟٓٗٞٛٛٗٓ٘ٞٙٝٗٗٛٙٚٛٞٝٔٔ  reason: not valid java name and contains not printable characters */
    private static int m4239(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-2075033474);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍََُُُِِِّْْٕٟٟٜٜٜٖٕٖ٘٘ٔٛٝ٘ٚٚٝٗ٘ٗٓٞٝٙٝ  reason: not valid java name and contains not printable characters */
    private static String m4240(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 705));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 30758));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49180));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public int b() {
        return this.f5191a;
    }

    public int a() {
        return this.f5192b;
    }
}
