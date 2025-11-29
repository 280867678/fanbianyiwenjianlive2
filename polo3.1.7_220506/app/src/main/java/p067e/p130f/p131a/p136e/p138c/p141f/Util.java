package p067e.p130f.p131a.p136e.p138c.p141f;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;

/* renamed from: e.f.a.e.c.f.d */
/* loaded from: classes.dex */
public class Util {
    /* renamed from: a */
    public static void m9019a(View view, Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            view.setBackground(drawable);
        } else {
            view.setBackgroundDrawable(drawable);
        }
    }
}
