package p067e.p304t.p305a.p316h.p328f.p352k.p402w.p406e.p412d;

import android.content.Context;

/* renamed from: e.t.a.h.f.k.w.e.d.f */
/* loaded from: classes2.dex */
public class UIUtils {
    /* renamed from: a */
    public static int m1975a(Context context, int i) {
        int round = Math.round(context.getResources().getDisplayMetrics().widthPixels / i);
        if (round == 0) {
            return 1;
        }
        return round;
    }
}
