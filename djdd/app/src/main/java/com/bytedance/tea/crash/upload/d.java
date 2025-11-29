package com.bytedance.tea.crash.upload;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import d.c.c.c.i.e;
import d.c.c.c.i.i;
import d.c.c.c.o;

/* compiled from: LaunchScanner.java */
/* loaded from: classes.dex */
public final class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private Context f3567a;

    private d(Context context) {
        this.f3567a = context;
    }

    public static void a(Context context, int i2) {
        try {
            if (!o.a().d().equals(context.getPackageName())) {
                return;
            }
        } catch (Exception unused) {
        }
        i.b().postDelayed(new d(context), i2);
    }

    /* renamed from: ًٌٌٍٍٍٍٍََُُُِِّٖٟٟٖٟٜٞ٘ٚٞٓٚٛٗٗٗٞٓٝٛٓٚٙٗ  reason: not valid java name and contains not printable characters */
    private static String m2549(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 17218));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 54824));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48266));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٌََُِِِّْْٟٟٕٕٖٕٖٝٞٛٞٚٛٓٚٙ٘ٞٛٝٛ٘ٓٝٝٚ  reason: not valid java name and contains not printable characters */
    private static int m2550(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 555594054;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            new e(this.f3567a).a(d.c.c.c.m.i.b(this.f3567a));
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void a(Context context) {
        a(context, 0);
    }
}
