package com.github.mjdev.libaums.f.f;

import a.b.a.h0;
import com.github.mjdev.libaums.d.a;
import com.github.mjdev.libaums.d.c;
import com.github.mjdev.libaums.e.d;
import com.github.mjdev.libaums.f.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;

/* compiled from: FileSystemPartitionTableCreator.java */
/* loaded from: classes.dex */
public class b implements d.a {
    /* renamed from: ًًٌٍَُِْْْْْْٕٕٕٟٞٔٚٙٞٙٞٙٞٝٚٚٛٚٚٞٚٞٛٙٝٛٙ  reason: not valid java name and contains not printable characters */
    private static int m4305(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-122095653);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٍُُُِِّّّّّٖٖٜٜٖٖٖٖٜٕٟٛٗٗٗٛ٘ٝٓ٘٘٘ٙٝٞ  reason: not valid java name and contains not printable characters */
    private static String m4306(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37301));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 15779));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 20120));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.github.mjdev.libaums.f.d.a
    @h0
    public com.github.mjdev.libaums.f.b a(a aVar) throws IOException {
        try {
            return new a(aVar, com.github.mjdev.libaums.e.d.a(null, new c(aVar)));
        } catch (d.a unused) {
            return null;
        }
    }
}
