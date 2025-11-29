package com.github.mjdev.libaums.d.e.b;

import com.github.mjdev.libaums.d.e.b.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;

/* compiled from: ScsiReadCapacity.java */
/* loaded from: classes.dex */
public class f extends a {

    /* renamed from: h  reason: collision with root package name */
    private static final int f5188h = 8;

    /* renamed from: i  reason: collision with root package name */
    private static final byte f5189i = 16;

    /* renamed from: j  reason: collision with root package name */
    private static final byte f5190j = 37;

    public f() {
        super(8, a.EnumC0118a.IN, (byte) 0, f5189i);
    }

    /* renamed from: ًًٌٌٍٍٍَُُِِْْْٖٜٜٜٖٕٜٖٗٗٞٗٙ٘ٓٔ٘ٞٗٚٛ٘ٓٚ٘  reason: not valid java name and contains not printable characters */
    private static String m4237(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48918));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 64038));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 51709));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍُِِِِِّّّٖٖٜٖٟٛٔٓٗٙٔٛٗٝٛٚٚ٘ٛ٘٘ٗ٘ٛٓٔٓٔ  reason: not valid java name and contains not printable characters */
    private static int m4238(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-410253148);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.github.mjdev.libaums.d.e.b.a
    public void a(ByteBuffer byteBuffer) {
        super.a(byteBuffer);
        byteBuffer.put(f5190j);
    }
}
