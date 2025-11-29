package tencent.p392lr;

import android.content.Context;
import android.graphics.Point;
import android.provider.Settings;
import android.view.WindowManager;
import com.umeng.analytics.pro.UContent;
import tencent.p455ns.TypeCastException;
import tencent.p670uq.C5659d;
import tencent.p703vs.C5964j;

/* renamed from: tencent.lr.d */
/* loaded from: classes.dex */
public final class MiuiRom extends BaseRom {
    @Override // tencent.p392lr.BaseRom
    /* renamed from: b */
    public boolean mo7118b(Context context) {
        C5964j.m2152f(context, UContent.f3484Q);
        return Settings.Global.getInt(context.getContentResolver(), "force_fsg_nav_bar", -1) > 0;
    }

    @Override // tencent.p392lr.BaseRom
    /* renamed from: c */
    public boolean mo7119c(Context context) {
        C5964j.m2152f(context, UContent.f3484Q);
        C5964j.m2152f(context, "$this$navigationBarHeight");
        int b = C5659d.m3002b(context, "navigation_bar_height");
        C5964j.m2152f(context, "$this$screenHeight");
        Object systemService = context.getSystemService("window");
        if (systemService != null) {
            Point point = new Point();
            ((WindowManager) systemService).getDefaultDisplay().getRealSize(point);
            return b > 0 && point.y / b > 30;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.WindowManager");
    }
}
