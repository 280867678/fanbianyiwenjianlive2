package p063c.p089d.p090a.p091j;

import android.content.Context;
import android.os.Build;

/* renamed from: c.d.a.j.b */
/* loaded from: classes.dex */
public final class C1444b {
    /* renamed from: a */
    public static final int m20711a(Context context, int i) {
        if (context == null) {
            return 0;
        }
        try {
            int i2 = Build.VERSION.SDK_INT;
            int color = i2 >= 23 ? context.getResources().getColor(i, null) : context.getResources().getColor(i);
            if (color > 0) {
                return color;
            }
            return i2 >= 23 ? context.getColor(i) : context.getResources().getColor(i);
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }
}
