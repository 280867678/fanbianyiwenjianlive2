package com.bytedance.sdk.openadsdk.core.g;

import android.content.Context;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: MIUIPermissionUtils.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static final String f2152a = "a";

    public static boolean a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            return b(context, str);
        }
        return c(context, str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006d, code lost:
        if (r0 == 1) goto L_0x0099;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x006f, code lost:
        if (r0 == 2) goto L_0x008e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
        r7 = r7.replaceFirst(m1357("㇈힅ʾﾍ㇆힂ʾ\uffd1㇙힎ʨﾒ㇀힘ʩﾖ㇆힅˴").intern(), m1357("㇈힅ʾﾍ㇆힂ʾￅ").intern()).toLowerCase();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x008e, code lost:
        r7 = m1357("㇈힅ʾﾍ㇆힂ʾￅ㇛힎ʻﾛㇶ힛ʲﾐ㇇힎ʅﾌ㇝힊ʮﾚ").intern();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0099, code lost:
        r7 = m1357("㇈힅ʾﾍ㇆힂ʾￅ㇏힂ʴﾚㇶ힇ʵﾜ㇈힟ʳﾐ㇇").intern();
     */
    @a.b.a.l0(api = 19)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean b(android.content.Context r6, java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.g.a.b(android.content.Context, java.lang.String):boolean");
    }

    private static boolean c(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    /* renamed from: ًًٌٌَََُُُُِّّٜٕٜٖٕٜٟٗٛٛٝٞٚٓٝٝٔٗٗٞٔٝٓٗٚٗ  reason: not valid java name and contains not printable characters */
    private static String m1357(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 12713));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55275));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 730));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَُُُُِِّّّْٕٕٜٟٟٖٟٟٛٗ٘٘ٞ٘ٓٛٞٙٝٗٝٚٔٛٝ  reason: not valid java name and contains not printable characters */
    private static int m1358(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1912426713);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
