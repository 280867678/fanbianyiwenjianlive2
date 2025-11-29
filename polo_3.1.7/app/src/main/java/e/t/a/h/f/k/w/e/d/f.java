package e.t.a.h.f.k.w.e.d;

import android.content.Context;

/* compiled from: UIUtils.java */
/* loaded from: classes2.dex */
public class f {
    public static int a(Context context, int i2) {
        int round = Math.round(context.getResources().getDisplayMetrics().widthPixels / i2);
        if (round == 0) {
            return 1;
        }
        return round;
    }
}
