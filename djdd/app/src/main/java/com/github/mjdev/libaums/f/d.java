package com.github.mjdev.libaums.f;

import a.b.a.h0;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PartitionTableFactory.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static List<a> f5285a = new ArrayList();

    /* compiled from: PartitionTableFactory.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًًٌٌٌٌٍَََُُُِّّّْٕٜٟٟٕٟٚٝٞٞٔٞٞٞٔٗٝٛٝٙٝ  reason: not valid java name and contains not printable characters */
        private static String m4297(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 30099));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 1926));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 30234));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌَُِِّْْْٜٜٕٜٟٟٕٕٟٕ٘ٚ٘ٓٚٞ٘٘٘ٙٛٛٓٞٛٔ  reason: not valid java name and contains not printable characters */
        private static int m4298(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1589757481;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @h0
        com.github.mjdev.libaums.f.b a(com.github.mjdev.libaums.d.a aVar) throws IOException;
    }

    /* compiled from: PartitionTableFactory.java */
    /* loaded from: classes.dex */
    public static class b extends IOException {
        /* renamed from: ًًٌٌٌٍََُِِِِِّّٜٜٟٖٜٕٕٙٗٙٙٙٛٚٛٙٝ٘ٗٝٚٞٔٛ  reason: not valid java name and contains not printable characters */
        private static String m4299(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60443));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59384));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 3114));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٌٍََِّْٟٜٕٜٟٕٕٕٖٕٕٓٞٞٗٓ٘ٝ٘ٝٚٝٙٙٚٚٙ  reason: not valid java name and contains not printable characters */
        private static int m4300(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1770201721;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    static {
        a(new com.github.mjdev.libaums.f.f.b());
        a(new com.github.mjdev.libaums.f.g.b());
    }

    public static com.github.mjdev.libaums.f.b a(com.github.mjdev.libaums.d.a aVar) throws IOException {
        for (a aVar2 : f5285a) {
            com.github.mjdev.libaums.f.b a2 = aVar2.a(aVar);
            if (a2 != null) {
                return a2;
            }
        }
        throw new b();
    }

    /* renamed from: ًًٌٍٍٍََُُِِِٖٖٕٖٜٕٖٔٙٛ٘٘ٚٙٛٚٛٗٙ٘ٛٞٛٔٙٞٔ  reason: not valid java name and contains not printable characters */
    private static String m4295(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 3488));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 17499));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 17317));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًَُِّّْْْٕٟٟٜٜٟٜٜٕٖٝٓٞٝٝٔٞٔٙٗٔٔٝ٘ٓٝٙٛ  reason: not valid java name and contains not printable characters */
    private static int m4296(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1797287436;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static synchronized void a(a aVar) {
        synchronized (d.class) {
            f5285a.add(aVar);
        }
    }
}
