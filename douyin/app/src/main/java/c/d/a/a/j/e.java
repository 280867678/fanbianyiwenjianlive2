package c.d.a.a.j;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* compiled from: Util.java */
/* loaded from: classes2.dex */
public class e {
    public static void a(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }

    public static boolean b() {
        return a().contains("oneplus");
    }

    public static String a() {
        return Build.MANUFACTURER.toLowerCase();
    }
}
