package com.github.mjdev.libaums.d.e.b;

import com.github.mjdev.libaums.d.e.b.a;
import com.pgl.sys.ces.out.ISdkLite;
import java.nio.ByteBuffer;

/* compiled from: ScsiInquiry.java */
/* loaded from: classes.dex */
public class c extends a {

    /* renamed from: i  reason: collision with root package name */
    private static final byte f5176i = 6;

    /* renamed from: j  reason: collision with root package name */
    private static final byte f5177j = 18;

    /* renamed from: h  reason: collision with root package name */
    private byte f5178h;

    public c(byte b2) {
        super(b2, a.EnumC0118a.IN, (byte) 0, f5176i);
        this.f5178h = b2;
    }

    /* renamed from: ًٌَُُُّّّّٕٖٜٕٜٖٕٖٟٜٗ٘ٞ٘ٓٔٛٙٗٔٔٝٙٗٚٓٚٚٚٗ  reason: not valid java name and contains not printable characters */
    private static int m4231(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 255259878;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٌٍٍََُِّّْٜٟٜٟٜٕٖٝ٘ٛٓٗٗٚٔٙ٘ٞ٘ٗٔٓٓٛٙ  reason: not valid java name and contains not printable characters */
    private static String m4232(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 4264));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63752));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31010));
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
        byteBuffer.put(f5177j);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put((byte) 0);
        byteBuffer.put(this.f5178h);
    }
}
