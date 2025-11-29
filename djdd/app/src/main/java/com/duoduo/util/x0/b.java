package com.duoduo.util.x0;

import a.b.a.g0;
import a.b.a.k;
import a.b.a.p;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.os.Build;
import android.view.View;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: ToastyUtils.java */
/* loaded from: classes.dex */
final class b {
    private b() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable a(@g0 Drawable drawable, @k int i2) {
        drawable.setColorFilter(i2, PorterDuff.Mode.SRC_IN);
        return drawable;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable b(@g0 Context context, @k int i2) {
        return a((NinePatchDrawable) a(context, m4202(-1445014968)), i2);
    }

    /* renamed from: ًًٌٌٌٌٌٍٍٍٍٍََََُُُّّْْٕٜٖٓٞ٘ٛٓٔٛٗٙٙٞٗٝٝ  reason: not valid java name and contains not printable characters */
    private static String m4201(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 28267));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25250));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16519));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَُِِِّْْْْٜٖٕٖٜٟٟٜٜٖٕٞ٘ٛٙٙٝٞٓٙٞٓٗٗٔٛ  reason: not valid java name and contains not printable characters */
    private static int m4202(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1883697622;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void a(@g0 View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Drawable a(@g0 Context context, @p int i2) {
        if (Build.VERSION.SDK_INT >= 21) {
            return context.getDrawable(i2);
        }
        return context.getResources().getDrawable(i2);
    }
}
