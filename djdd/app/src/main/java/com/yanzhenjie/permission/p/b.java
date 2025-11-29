package com.yanzhenjie.permission.p;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;

/* compiled from: ContextSource.java */
/* loaded from: classes.dex */
public class b extends d {
    private Context m;

    public b(Context context) {
        this.m = context;
    }

    /* renamed from: ًٌٍٍََََُُِِِّْْٜٖٕٕٜٕ٘ٗ٘ٔٔٔٓٓٓٔ٘ٓٙٔٚٓٓٔ  reason: not valid java name and contains not printable characters */
    private static String m5594(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37201));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1263));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 25573));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌَََُُُِْْٖٟٖٜٕٜٟٜٕٟٝٞٚٛٗ٘ٙٚٞٓٔٝٙٙٗ٘ٞٚ  reason: not valid java name and contains not printable characters */
    private static int m5595(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-946162479);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.p.d
    public void a(Intent intent) {
        intent.addFlags(268435456);
        this.m.startActivity(intent);
    }

    @Override // com.yanzhenjie.permission.p.d
    public Context f() {
        return this.m;
    }

    @Override // com.yanzhenjie.permission.p.d
    public void a(Intent intent, int i2) {
        throw new UnsupportedOperationException(m5594("鄄ҁ掖ﾊ鄡ҟ掊ﾍ鄥Ҋ掁\uffdf鄾ҟ掀ﾍ鄰қ掌ﾐ鄿Ӂ").intern());
    }

    @Override // com.yanzhenjie.permission.p.d
    public boolean a(String str) {
        if (Build.VERSION.SDK_INT < 23) {
            return false;
        }
        PackageManager packageManager = this.m.getPackageManager();
        try {
            Method method = packageManager.getClass().getMethod(m5594("鄢҇掊ﾊ鄽ҋ掶ﾗ鄾Ҙ掷ﾚ鄠Қ掀ﾌ鄥ҿ掀ﾍ鄼҆掖ﾌ鄸Ҁ掋ﾭ鄰қ掌ﾐ鄿Ҏ掉ﾚ").intern(), String.class);
            if (!method.isAccessible()) {
                method.setAccessible(true);
            }
            return ((Boolean) method.invoke(packageManager, str)).booleanValue();
        } catch (Exception unused) {
            return false;
        }
    }
}
