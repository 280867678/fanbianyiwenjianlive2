package tencent.p392lr;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.umeng.analytics.pro.UContent;
import tencent.p455ns.TypeCastException;
import tencent.p703vs.C5964j;

/* renamed from: tencent.lr.a */
/* loaded from: classes.dex */
public abstract class BaseRom implements Rom {
    @Override // tencent.p392lr.Rom
    /* renamed from: a */
    public boolean mo7117a(Context context) {
        C5964j.m2152f(context, UContent.f3484Q);
        if (mo7118b(context)) {
            return mo7119c(context);
        }
        C5964j.m2152f(context, "$this$commonNavigationBarExist");
        Object systemService = context.getSystemService("window");
        if (systemService != null) {
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            int i = displayMetrics.heightPixels;
            int i2 = displayMetrics.widthPixels;
            DisplayMetrics displayMetrics2 = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics2);
            return i2 - displayMetrics2.widthPixels > 0 || i - displayMetrics2.heightPixels > 0;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }

    /* renamed from: b */
    public abstract boolean mo7118b(Context context);

    /* renamed from: c */
    public boolean mo7119c(Context context) {
        C5964j.m2152f(context, UContent.f3484Q);
        return false;
    }
}
