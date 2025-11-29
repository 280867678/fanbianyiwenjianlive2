package com.yanzhenjie.permission;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.os.Build;
import android.support.v4.app.Fragment;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.i.i;
import com.yanzhenjie.permission.i.l;
import com.yanzhenjie.permission.l.a;
import com.yanzhenjie.permission.p.c;
import com.yanzhenjie.permission.p.d;
import com.yanzhenjie.permission.p.e;
import java.io.File;
import java.util.List;

/* compiled from: AndPermission.java */
/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static final l f6114a = new i();

    private b() {
    }

    public static a a(Fragment fragment) {
        return new c(new e(fragment));
    }

    public static a b(Context context) {
        return new c(a(context));
    }

    /* renamed from: ًًًََُُُِِِِّّّْٟٟٟٖٟٖٞٝٚٔٗٓٗٞ٘ٞٗٞٗٗٝٚٓٙ  reason: not valid java name and contains not printable characters */
    private static int m5368(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 188715276;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٌٌٌٌُُُِّّّْْْْْْٖٜٟٖٕٔٗ٘٘ٙٓٔ٘ٛٞٛٚٔ  reason: not valid java name and contains not printable characters */
    private static String m5369(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 43472));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62439));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 44130));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static a a(android.app.Fragment fragment) {
        return new c(new c(fragment));
    }

    public static boolean b(Context context, String... strArr) {
        return f6114a.a(context, strArr);
    }

    public static a a(Activity activity) {
        return new c(new com.yanzhenjie.permission.p.a(activity));
    }

    public static boolean b(Fragment fragment, String... strArr) {
        return b((Activity) fragment.b(), strArr);
    }

    public static boolean a(Context context, List<String> list) {
        return a(a(context), list);
    }

    public static boolean b(android.app.Fragment fragment, String... strArr) {
        return b(fragment.getActivity(), strArr);
    }

    public static boolean a(Fragment fragment, List<String> list) {
        return a(new e(fragment), list);
    }

    public static boolean b(Activity activity, String... strArr) {
        return f6114a.a(activity, strArr);
    }

    public static boolean a(android.app.Fragment fragment, List<String> list) {
        return a(new c(fragment), list);
    }

    public static boolean a(Activity activity, List<String> list) {
        return a(new com.yanzhenjie.permission.p.a(activity), list);
    }

    private static boolean a(d dVar, List<String> list) {
        for (String str : list) {
            if (!dVar.a(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(Context context, String... strArr) {
        return a(a(context), strArr);
    }

    public static boolean a(Fragment fragment, String... strArr) {
        return a(new e(fragment), strArr);
    }

    public static boolean a(android.app.Fragment fragment, String... strArr) {
        return a(new c(fragment), strArr);
    }

    public static boolean a(Activity activity, String... strArr) {
        return a(new com.yanzhenjie.permission.p.a(activity), strArr);
    }

    private static boolean a(d dVar, String... strArr) {
        for (String str : strArr) {
            if (!dVar.a(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean a(Context context, String[]... strArr) {
        for (String[] strArr2 : strArr) {
            if (!f6114a.a(context, strArr2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean a(Fragment fragment, String[]... strArr) {
        return a((Activity) fragment.b(), strArr);
    }

    public static boolean a(android.app.Fragment fragment, String[]... strArr) {
        return a(fragment.getActivity(), strArr);
    }

    public static boolean a(Activity activity, String[]... strArr) {
        for (String[] strArr2 : strArr) {
            if (!f6114a.a(activity, strArr2)) {
                return false;
            }
        }
        return true;
    }

    public static Uri a(Context context, File file) {
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        return FileProvider.a(context, context.getPackageName() + m5369("\ua9fe\uf381갋ﾓꦵ\uf3c9값ﾞꦤ\uf38f걌ﾌꦸ\uf386감ﾚ").intern(), file);
    }

    public static Uri a(Fragment fragment, File file) {
        return a(fragment.i(), file);
    }

    public static Uri a(android.app.Fragment fragment, File file) {
        return a(fragment.getActivity(), file);
    }

    public static Uri a(Activity activity, File file) {
        if (Build.VERSION.SDK_INT < 24) {
            return Uri.fromFile(file);
        }
        return FileProvider.a(activity, activity.getPackageName() + m5369("\ua9fe\uf381갋ﾓꦵ\uf3c9값ﾞꦤ\uf38f걌ﾌꦸ\uf386감ﾚ").intern(), file);
    }

    private static d a(Context context) {
        if (context instanceof Activity) {
            return new com.yanzhenjie.permission.p.a((Activity) context);
        }
        if (context instanceof ContextWrapper) {
            return a(((ContextWrapper) context).getBaseContext());
        }
        return new com.yanzhenjie.permission.p.b(context);
    }
}
