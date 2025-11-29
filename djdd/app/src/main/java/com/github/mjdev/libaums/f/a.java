package com.github.mjdev.libaums.f;

import android.util.Log;
import com.github.mjdev.libaums.d.c;
import com.github.mjdev.libaums.e.b;
import com.github.mjdev.libaums.e.d;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;

/* compiled from: Partition.java */
/* loaded from: classes.dex */
public class a extends c {

    /* renamed from: f  reason: collision with root package name */
    private static final String f5280f = "a";

    /* renamed from: e  reason: collision with root package name */
    private b f5281e;

    private a(com.github.mjdev.libaums.d.a aVar, c cVar) {
        super(aVar, cVar.a());
    }

    public static a a(c cVar, com.github.mjdev.libaums.d.a aVar) throws IOException {
        try {
            a aVar2 = new a(aVar, cVar);
            aVar2.f5281e = d.a(cVar, aVar2);
            return aVar2;
        } catch (d.a unused) {
            Log.w(f5280f, m4289("邶齵\uef2cﾊ邓齫\uef30ﾍ邗齾\uef3b\uffdf邅齨\uef7fﾐ邍鼻\uef2fﾞ邑齯\uef36ﾋ邊齴\uef31").intern());
            return null;
        }
    }

    /* renamed from: ًََُُُِّّْْٕٜٕٖٕٖٟٟٙٝٔٙٓ٘ٗٗٔٞٔٓٗٚٗٞٛٞٝٗٞ  reason: not valid java name and contains not printable characters */
    private static String m4289(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37091));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40731));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61279));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٌٌٍٍََُِّّّّْٟٖٕٕٕٕٟٚٚٚٔٚٞٙٝ٘ٚٗٛٞ٘٘ٔٗٚ  reason: not valid java name and contains not printable characters */
    private static int m4290(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 908715150;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public b b() {
        return this.f5281e;
    }

    public String c() {
        return this.f5281e.e();
    }
}
