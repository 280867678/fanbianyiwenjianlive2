package com.limit.cache.p340h;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import com.p391yw.game.floatmenu.C6891a;
import com.p391yw.game.floatmenu.C6892b;
import com.p391yw.game.floatmenu.FloatMenuView;
import com.p481cw.p482x173d658.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.h.l */
/* loaded from: classes.dex */
public final class C5535l {

    /* renamed from: b */
    private static C6892b f23196b;

    /* renamed from: a */
    public static final C5535l f23195a = new C5535l();

    /* renamed from: c */
    public static String f23197c = "返回";

    /* renamed from: d */
    public static String f23198d = "刷新";

    /* renamed from: e */
    public static String f23199e = "充值";

    private C5535l() {
    }

    /* renamed from: a */
    public static final void m6976a() {
        C6892b c6892b = f23196b;
        if (c6892b == null || c6892b == null) {
            return;
        }
        c6892b.m2528G();
    }

    /* renamed from: b */
    public static final void m6975b() {
        C6892b c6892b = f23196b;
        if (c6892b == null || c6892b == null) {
            return;
        }
        c6892b.m2520O();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: c */
    public static final void m6974c(Activity activity, FloatMenuView.AbstractC6890d abstractC6890d) {
        C7261l.m1863e(activity, "activity");
        ArrayList arrayList = new ArrayList();
        String[] strArr = {f23198d, f23197c};
        int[] iArr = {R.mipmap.ic_rotate_easy_photos, R.mipmap.icon_float_logo};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            arrayList.add(new C6891a(strArr[i], -1, -1442840576, BitmapFactory.decodeResource(activity.getResources(), iArr[i]), C7261l.m1867a(f23199e, strArr[i]) ? SdkVersion.MINI_VERSION : ""));
            if (i2 > 1) {
                break;
            }
            i = i2;
        }
        C6892b m2475q = new C6892b.C6903k().m2474r(activity).m2478n(BitmapFactory.decodeResource(activity.getResources(), R.mipmap.icon_float_logo)).m2480l(true).m2482j(Color.parseColor("#70000000")).m2477o(activity.getResources().getDrawable(R.drawable.yw_game_float_menu_bg)).m2476p(arrayList).m2481k(0).m2479m(false).m2475q(abstractC6890d);
        f23196b = m2475q;
        if (m2475q == null) {
            return;
        }
        m2475q.m2520O();
    }
}
