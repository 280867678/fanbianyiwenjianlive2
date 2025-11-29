package com.duoduo.ui.widgets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.duoduo.data.model.r;
import com.duoduo.dj.App;
import com.duoduo.util.j;
import com.duoduo.util.k0;
import com.duoduo.util.u0.b;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: CoverLoader.java */
/* loaded from: classes.dex */
public class f {
    public static final int THUMBNAIL_MAX_LENGTH = 500;

    /* renamed from: a  reason: collision with root package name */
    private static Bitmap f4656a;

    /* JADX WARN: Type inference failed for: r0v2, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context, com.duoduo.dj.App] */
    public static Bitmap a() {
        if (f4656a == null) {
            f4656a = b.a(BitmapFactory.decodeResource(App.d().getResources(), m3746(-1746867376)), j.c((Context) App.d()) / 2, j.c((Context) App.d()) / 2);
        }
        return f4656a;
    }

    /* renamed from: ًٌٌٍَُُُُِِِّْْٖٟٜٟٕٜٟٟٛٗٔٚ٘ٗٔٓٛٝٙٓٛٙٔٙٞ  reason: not valid java name and contains not printable characters */
    private static String m3745(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 1084));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2268));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 3889));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٍٍٍََُُُُِِّٖٕٕٟٕٚٙٗٝٛ٘ٛٓٚٓٛٙٝٞٔٚٞٔ  reason: not valid java name and contains not printable characters */
    private static int m3746(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1896927256);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [android.app.Application, com.duoduo.dj.App] */
    /* JADX WARN: Type inference failed for: r1v5, types: [android.app.Application, com.duoduo.dj.App] */
    public static Bitmap a(r rVar) {
        String c2 = rVar.c();
        int i2 = m3746(-1746867376);
        if (c2 == null) {
            return BitmapFactory.decodeResource(App.d().getResources(), i2);
        }
        return BitmapFactory.decodeResource(App.d().getResources(), i2);
    }

    public static Bitmap a(int i2) {
        String a2 = com.duoduo.util.f.a(i2);
        if (k0.e(a2)) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        return BitmapFactory.decodeFile(a2, options);
    }
}
