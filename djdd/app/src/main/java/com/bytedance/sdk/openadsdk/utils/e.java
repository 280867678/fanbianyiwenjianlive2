package com.bytedance.sdk.openadsdk.utils;

import android.content.Context;
import android.content.pm.Signature;
import com.duoduo.ui.widgets.KeyboardListenRelativeLayout;
import com.pgl.sys.ces.out.ISdkLite;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: AppSigning.java */
/* loaded from: classes.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    private static HashMap<String, ArrayList<String>> f3509a = new HashMap<>();

    public static ArrayList<String> a(Context context, String str) {
        Signature[] b2;
        String intern = m2456("\ue68bᢡ귷ￍ\ue6edᣟ").intern();
        String intern2 = m2456("\ue68bᢡ귷ￎ").intern();
        String intern3 = m2456("\ue695\u18ad궃").intern();
        ArrayList<String> arrayList = null;
        if (!(context == null || str == null)) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (f3509a.get(str) != null) {
                return f3509a.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : b(context, packageName)) {
                    String intern4 = m2456("\ue6bdᢛ귄ﾐ\ue6aaᣈ").intern();
                    if (intern3.equals(str)) {
                        intern4 = a(signature, intern3);
                    } else if (intern2.equals(str)) {
                        intern4 = a(signature, intern2);
                    } else if (intern.equals(str)) {
                        intern4 = a(signature, intern);
                    }
                    arrayList.add(intern4);
                }
            } catch (Exception e2) {
                s.b(e2.toString());
            }
            f3509a.put(str, arrayList);
        }
        return arrayList;
    }

    private static Signature[] b(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e2) {
            s.b(e2.toString());
            return null;
        }
    }

    /* renamed from: ًًٌٌٍََُُُِِِّْْٜٜٟٟٕٟٖٗٙٚٝٚٓٞٝٚٛٚٙٙ٘٘ٛٞ  reason: not valid java name and contains not printable characters */
    private static int m2455(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-492964312);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌََُُِِّٟٟٖٜٜٖٕٖٜٞٛٚٞٗٝٙٚٝٞٙٓٗٙ٘ٙٝٞٞ٘  reason: not valid java name and contains not printable characters */
    private static String m2456(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59096));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 6377));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44470));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static String a(Context context) {
        StringBuilder sb = new StringBuilder();
        ArrayList<String> a2 = a(context, m2456("\ue68bᢡ귷ￎ").intern());
        if (!(a2 == null || a2.size() == 0)) {
            for (int i2 = 0; i2 < a2.size(); i2++) {
                sb.append(a2.get(i2));
                if (i2 < a2.size() - 1) {
                    sb.append(m2456("\ue6f4").intern());
                }
            }
        }
        return sb.toString();
    }

    private static String a(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        String intern = m2456("\ue6bdᢛ귄ﾐ\ue6aaᣈ").intern();
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            if (instance == null) {
                return intern;
            }
            byte[] digest = instance.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 & KeyboardListenRelativeLayout.KEYBOARD_STATE_INIT) | 256).substring(1, 3).toUpperCase());
                sb.append(m2456("\ue6e2").intern());
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e2) {
            s.b(e2.toString());
            return intern;
        }
    }
}
