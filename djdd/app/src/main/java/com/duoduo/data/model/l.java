package com.duoduo.data.model;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.List;

/* compiled from: LyricSentence.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    public String f3653a;

    /* renamed from: b  reason: collision with root package name */
    public long f3654b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f3655c;

    /* renamed from: ًًٌٍَََُِْْْْْْٜٕٕٕٜٖٖٖٕٟٙ٘ٗٛٔٞٗٚٗٗٔٞٝٛٞ  reason: not valid java name and contains not printable characters */
    private static String m2585(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 2334));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 871));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 61936));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٍٍٍَََُُُِِِْْٖٕٟٟٖٜٟٜٜٜ٘ٙٛٗٓٔٛٓٗٝٛٞٞ  reason: not valid java name and contains not printable characters */
    private static int m2586(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 816750454;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        if (this.f3654b <= 0) {
            return this.f3653a;
        }
        return m2585("ॅ").intern() + r.a(this.f3654b / 1000) + m2585("र").intern() + String.format(m2585("ऻ͗\uf1c3ﾛ").intern(), Long.valueOf(this.f3654b % 1000)) + m2585("ृ").intern() + this.f3653a;
    }

    public static String a(List<Long> list, String str) {
        StringBuilder sb = new StringBuilder();
        for (Long l : list) {
            sb.append(m2585("ॅ").intern() + r.a(l.longValue() / 1000) + m2585("र").intern() + String.format(m2585("ऻ͗\uf1c3ﾛ").intern(), Long.valueOf(l.longValue() % 1000)) + m2585("ृ").intern());
        }
        sb.append(str);
        return sb.toString();
    }
}
