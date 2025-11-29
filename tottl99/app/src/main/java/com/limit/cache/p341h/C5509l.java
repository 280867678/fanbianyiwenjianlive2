package com.limit.cache.p341h;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import com.p392yw.game.floatmenu.C6864a;
import com.p392yw.game.floatmenu.C6865b;
import com.p392yw.game.floatmenu.FloatMenuView;
import com.p486fq.p000x2d5a7ca1.R;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.ArrayList;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.h.l */
/* loaded from: classes.dex */
public final class C5509l {

    /* renamed from: b */
    private static C6865b f21044b;

    /* renamed from: a */
    public static final C5509l f21043a = new C5509l();

    /* renamed from: c */
    public static String f21045c = "返回";

    /* renamed from: d */
    public static String f21046d = "刷新";

    /* renamed from: e */
    public static String f21047e = "充值";

    private C5509l() {
    }

    /* renamed from: a */
    public static final void m24465a() {
        C6865b c6865b = f21044b;
        if (c6865b == null || c6865b == null) {
            return;
        }
        c6865b.mo24555G();
    }

    /* renamed from: b */
    public static final void m24466b() {
        C6865b c6865b = f21044b;
        if (c6865b == null || c6865b == null) {
            return;
        }
        c6865b.mo24557O();
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    /* renamed from: c */
    public static final void m24467c(Activity activity, FloatMenuView.AbstractC6863d abstractC6863d) {
        C7234l.m30617e(activity, "activity");
        ArrayList arrayList = new ArrayList();
        String[] strArr = {f21046d, f21045c};
        int[] iArr = {R.mipmap.ic_rotate_easy_photos, R.mipmap.icon_float_logo};
        int i = 0;
        while (true) {
            int i2 = i + 1;
            arrayList.add(new C6864a(strArr[i], -1, -1442840576, BitmapFactory.decodeResource(activity.getResources(), iArr[i]), C7234l.m30613a(f21047e, strArr[i]) ? SdkVersion.MINI_VERSION : ""));
            if (i2 > 1) {
                break;
            }
            i = i2;
        }
        C6865b mo24582q = new C6865b.C6876k().mo24583r(activity).mo24579n(BitmapFactory.decodeResource(activity.getResources(), R.mipmap.icon_float_logo)).mo24577l(true).mo24575j(Color.parseColor("#70000000")).mo24580o(activity.getResources().getDrawable(R.drawable.yw_game_float_menu_bg)).mo24581p(arrayList).mo24576k(0).mo24578m(false).mo24582q(abstractC6863d);
        f21044b = mo24582q;
        if (mo24582q == null) {
            return;
        }
        mo24582q.mo24557O();
    }
}
