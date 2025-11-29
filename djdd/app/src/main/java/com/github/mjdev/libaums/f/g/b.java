package com.github.mjdev.libaums.f.g;

import a.b.a.h0;
import com.github.mjdev.libaums.d.a;
import com.github.mjdev.libaums.f.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: MasterBootRecordCreator.java */
/* loaded from: classes.dex */
public class b implements d.a {
    /* renamed from: ًًٌٌٍٍٍََُُِِِّْٜٜٖٖٕٜٟٖٕٟٚٙٚٛٓٓٞٛٞٔٝٞٙٚ  reason: not valid java name and contains not printable characters */
    private static String m4311(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 27538));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 39361));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59530));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٍٍَََُّّّّّْْٖٕٟٕٕٟٖٖٜٚٓٚٙٝٞٝ٘ٞٗٝٙٓٔ  reason: not valid java name and contains not printable characters */
    private static int m4312(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 6799377;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.github.mjdev.libaums.f.d.a
    @h0
    public com.github.mjdev.libaums.f.b a(a aVar) throws IOException {
        ByteBuffer allocate = ByteBuffer.allocate(e.a.a.c.b.FILTER_TYPE_OVERLAPPING);
        aVar.a(0L, allocate);
        return a.a(allocate);
    }
}
