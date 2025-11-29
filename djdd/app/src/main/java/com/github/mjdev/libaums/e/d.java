package com.github.mjdev.libaums.e;

import com.github.mjdev.libaums.e.i.e;
import com.github.mjdev.libaums.f.c;
import com.pgl.sys.ces.out.ISdkLite;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;

/* compiled from: FileSystemFactory.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private static List<c> f5203a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private static TimeZone f5204b = TimeZone.getDefault();

    /* compiled from: FileSystemFactory.java */
    /* loaded from: classes.dex */
    public static class a extends IOException {
        /* renamed from: ًًٌٌٌٌٌٍََُُُُِّٖٜٖٟٚٗٝٝٝٚٝٗٛٔٛٚٓٝٞٞٗٝٗٚ  reason: not valid java name and contains not printable characters */
        private static String m4255(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62678));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 55450));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24726));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍٍٍََََِِِِّٟٟٟٜٜٜٖٗٚٗٛٔٓٛٝٝٓ٘ٞٞٛٙ٘ٛ  reason: not valid java name and contains not printable characters */
        private static int m4256(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1204599636);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    static {
        a(new e());
    }

    public static b a(c cVar, com.github.mjdev.libaums.d.a aVar) throws IOException, a {
        for (c cVar2 : f5203a) {
            b a2 = cVar2.a(cVar, aVar);
            if (a2 != null) {
                return a2;
            }
        }
        throw new a();
    }

    /* renamed from: ًًًٍٍٍٍٍََُِِّّّْْْْٟٖٖٕٕٝٝٝ٘ٗٗٝٞٔٗٞٙٓ٘ٝ  reason: not valid java name and contains not printable characters */
    private static int m4253(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 429135006;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌَِِِِْْٕٖٜٜٕٕٕٕٖٟٜٜٜ٘ٙٓٔٔٞٛٙٝٞٗٝٚٝٔٓٚٝٗ  reason: not valid java name and contains not printable characters */
    private static String m4254(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 24212));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 50532));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 32859));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static synchronized void a(c cVar) {
        synchronized (d.class) {
            f5203a.add(cVar);
        }
    }

    public static void a(TimeZone timeZone) {
        f5204b = timeZone;
    }

    public static TimeZone a() {
        return f5204b;
    }
}
