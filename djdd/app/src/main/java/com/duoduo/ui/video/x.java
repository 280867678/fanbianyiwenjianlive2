package com.duoduo.ui.video;

import com.duoduo.dj.App;
import com.duoduo.util.s0.b;
import com.duoduo.util.s0.d;
import com.pgl.sys.ces.out.ISdkLite;
import d.d.a.i;
import d.d.a.w.c;
import java.io.File;

/* compiled from: VideoPlayCacheMgr.java */
/* loaded from: classes.dex */
public class x {

    /* renamed from: a  reason: collision with root package name */
    private static i f4378a;

    /* compiled from: VideoPlayCacheMgr.java */
    /* loaded from: classes.dex */
    static class a implements c {
        a() {
        }

        /* renamed from: ًٌٌٍََََُّّْْٖٖٟٜٕٜٟٟٖٖٞٝٚٞٙٛ٘ٞٗ٘ٝ٘ٛٓٔٓٚ  reason: not valid java name and contains not printable characters */
        private static String m3515(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51215));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 40034));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56084));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍٍَََُّّٖٜٜٕٟٖٜٝٝٗٔٚٓٝ٘ٔٔٞٝٝٚٙٞٛٞٔ٘ٛ٘  reason: not valid java name and contains not printable characters */
        private static int m3516(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1041242622);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.d.a.w.c
        public String a(String str) {
            try {
                return d.a(b.a(str));
            } catch (Exception unused) {
                return com.duoduo.util.s0.c.g(str);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context, com.duoduo.dj.App] */
    public static i a() {
        if (f4378a == null) {
            File file = new File(com.duoduo.util.i.a(19));
            if (!file.exists()) {
                file.mkdirs();
            }
            f4378a = new i.b(App.d()).a(new a()).a(536870912L).a(file).a();
        }
        return f4378a;
    }

    /* renamed from: ٌٌٍٍٍََُِّْْْٕٟٖٕٟٟٜٜٜٕٕٛٗٚٙٞٗٙٙ٘ٚٔٓٔٙٚ٘  reason: not valid java name and contains not printable characters */
    private static int m3513(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1967329037;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌَََِْٟٜٜٖٜٕٕٕٜٛٝٛٚٚٛٔٓ٘ٔٛٔٞٚٓٛٛٔ٘ٞٙ  reason: not valid java name and contains not printable characters */
    private static String m3514(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18491));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14518));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 33603));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
