package com.github.mjdev.libaums.e.i;

import com.github.mjdev.libaums.d.a;
import com.github.mjdev.libaums.e.b;
import com.github.mjdev.libaums.e.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;

/* compiled from: Fat32FileSystemCreator.java */
/* loaded from: classes.dex */
public class e implements c {
    /* renamed from: ًًًًٌٌٌٌٌٌٌٍََََُُُُِِِّْٕٖٕٙٗ٘ٓ٘ٙٗٔٙ٘٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m4273(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-856544486);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٌٍََََُِّّّّّٖٜٖٟٟٜٕٖٟٚٓٔٙٝٛٚٝٚٚٚٚٔ  reason: not valid java name and contains not printable characters */
    private static String m4274(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33972));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54503));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 39136));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.e.c
    public b a(com.github.mjdev.libaums.f.c cVar, a aVar) throws IOException {
        return d.a(aVar);
    }
}
