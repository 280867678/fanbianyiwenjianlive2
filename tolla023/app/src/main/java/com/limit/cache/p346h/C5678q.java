package com.limit.cache.p346h;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import com.p396yw.game.floatmenu.C7233a;
import com.p396yw.game.floatmenu.C7234b;
import com.p396yw.game.floatmenu.FloatMenuView;
import com.p490wr.p491xf0493707.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.h.q */
/* loaded from: classes.dex */
public final class C5678q {

    /* renamed from: b */
    private static C7234b f23541b;

    /* renamed from: a */
    public static final C5678q f23540a = new C5678q();

    /* renamed from: c */
    public static String f23542c = "返回";

    /* renamed from: d */
    public static String f23543d = "刷新";

    /* renamed from: e */
    public static String f23544e = "充值";

    private C5678q() {
    }

    /* renamed from: a */
    public static final void m7631a() {
        C7234b c7234b = f23541b;
        if (c7234b == null || c7234b == null) {
            return;
        }
        c7234b.m2657G();
    }

    /* renamed from: b */
    public static final void m7630b() {
        C7234b c7234b = f23541b;
        if (c7234b == null || c7234b == null) {
            return;
        }
        c7234b.m2649O();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: c */
    public static final void m7629c(Activity activity, FloatMenuView.AbstractC7232d abstractC7232d) {
        C7603l.m1980e(activity, "activity");
        ArrayList arrayList = new ArrayList();
        String[] strArr = {f23543d, f23542c};
        int[] iArr = {R.mipmap.ic_rotate_easy_photos, R.drawable.icon_float_logo};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            arrayList.add(new C7233a(strArr[i], -1, -1442840576, BitmapFactory.decodeResource(activity.getResources(), iArr[i]), C7603l.m1984a(f23544e, strArr[i]) ? SdkVersion.MINI_VERSION : ""));
            if (i2 > 1) {
                break;
            }
            i = i2;
        }
        C7234b m2604q = new C7234b.C7245k().m2603r(activity).m2607n(BitmapFactory.decodeResource(activity.getResources(), R.drawable.icon_float_logo)).m2609l(true).m2611j(Color.parseColor("#70000000")).m2606o(activity.getResources().getDrawable(R.drawable.yw_game_float_menu_bg)).m2605p(arrayList).m2610k(0).m2608m(false).m2604q(abstractC7232d);
        f23541b = m2604q;
        if (m2604q == null) {
            return;
        }
        m2604q.m2649O();
    }
}
