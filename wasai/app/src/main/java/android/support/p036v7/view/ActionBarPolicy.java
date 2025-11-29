package android.support.p036v7.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.p036v7.p037a.C0512a;
import android.view.ViewConfiguration;

/* renamed from: android.support.v7.view.a */
/* loaded from: classes.dex */
public class ActionBarPolicy {

    /* renamed from: a */
    private Context f3035a;

    /* renamed from: a */
    public static ActionBarPolicy m23111a(Context context) {
        return new ActionBarPolicy(context);
    }

    private ActionBarPolicy(Context context) {
        this.f3035a = context;
    }

    /* renamed from: a */
    public int m23112a() {
        Configuration configuration = this.f3035a.getResources().getConfiguration();
        int i = configuration.screenWidthDp;
        int i2 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i > 600) {
            return 5;
        }
        if (i > 960 && i2 > 720) {
            return 5;
        }
        if (i > 720 && i2 > 960) {
            return 5;
        }
        if (i >= 500) {
            return 4;
        }
        if (i > 640 && i2 > 480) {
            return 4;
        }
        if (i <= 480 || i2 <= 640) {
            return i >= 360 ? 3 : 2;
        }
        return 4;
    }

    /* renamed from: b */
    public boolean m23110b() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.f3035a).hasPermanentMenuKey();
    }

    /* renamed from: c */
    public int m23109c() {
        return this.f3035a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public boolean m23108d() {
        return this.f3035a.getResources().getBoolean(C0512a.C0514b.abc_action_bar_embed_tabs);
    }

    /* renamed from: e */
    public int m23107e() {
        TypedArray obtainStyledAttributes = this.f3035a.obtainStyledAttributes(null, C0512a.C0522j.ActionBar, C0512a.C0513a.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C0512a.C0522j.ActionBar_height, 0);
        Resources resources = this.f3035a.getResources();
        if (!m23108d()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C0512a.C0516d.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: f */
    public boolean m23106f() {
        return this.f3035a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: g */
    public int m23105g() {
        return this.f3035a.getResources().getDimensionPixelSize(C0512a.C0516d.abc_action_bar_stacked_tab_max_width);
    }
}
