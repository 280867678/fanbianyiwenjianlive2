package com.yanzhenjie.permission.i;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Arrays;
import java.util.List;

/* compiled from: StandardChecker.java */
/* loaded from: classes.dex */
public final class s implements l {

    /* renamed from: a  reason: collision with root package name */
    private static final int f6155a = 4;

    /* renamed from: ًٌٍََُُُِِِْْْْٕٕٜٜٖٟٕٕٟٜٟٝٙٞٛٙٗٞٔٛٓٙٗ٘٘  reason: not valid java name and contains not printable characters */
    private static int m5464(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 997818598;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٍٍٍٍٍَََُُِّْْْٟٜٜٖٖٜٞٚٚٞٞٚٓٓٛٓٚٞ٘ٚٔٓٚ  reason: not valid java name and contains not printable characters */
    private static String m5465(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 6481));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35333));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 59677));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.yanzhenjie.permission.i.l
    public boolean a(Context context, String... strArr) {
        return a(context, Arrays.asList(strArr));
    }

    @Override // com.yanzhenjie.permission.i.l
    public boolean a(Context context, List<String> list) {
        if (Build.VERSION.SDK_INT < 23) {
            return true;
        }
        AppOpsManager appOpsManager = null;
        for (String str : list) {
            if (context.checkPermission(str, Process.myPid(), Process.myUid()) == -1) {
                return false;
            }
            String permissionToOp = AppOpsManager.permissionToOp(str);
            if (!TextUtils.isEmpty(permissionToOp)) {
                if (appOpsManager == null) {
                    appOpsManager = (AppOpsManager) context.getSystemService(m5465("ᤰ詵\ue96dﾐᤡ詶").intern());
                }
                int checkOpNoThrow = appOpsManager.checkOpNoThrow(permissionToOp, Process.myUid(), context.getPackageName());
                if (!(checkOpNoThrow == 0 || checkOpNoThrow == 4)) {
                    return false;
                }
            }
        }
        return true;
    }
}
