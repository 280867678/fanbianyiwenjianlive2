package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ViewConfiguration;
import androidx.appcompat.C0072R;

/* loaded from: classes.dex */
public class ActionBarPolicy {

    /* renamed from: a */
    public Context f496a;

    public ActionBarPolicy(Context context) {
        this.f496a = context;
    }

    /* renamed from: a */
    public static ActionBarPolicy m42401a(Context context) {
        return new ActionBarPolicy(context);
    }

    /* renamed from: b */
    public int m42400b() {
        return this.f496a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: c */
    public int m42399c() {
        Configuration configuration = this.f496a.getResources().getConfiguration();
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

    /* renamed from: d */
    public int m42398d() {
        return this.f496a.getResources().getDimensionPixelSize(C0072R.dimen.abc_action_bar_stacked_tab_max_width);
    }

    /* renamed from: e */
    public int m42397e() {
        TypedArray obtainStyledAttributes = this.f496a.obtainStyledAttributes(null, C0072R.styleable.ActionBar, C0072R.attr.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C0072R.styleable.ActionBar_height, 0);
        Resources resources = this.f496a.getResources();
        if (!m42396f()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C0072R.dimen.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: f */
    public boolean m42396f() {
        return this.f496a.getResources().getBoolean(C0072R.bool.abc_action_bar_embed_tabs);
    }

    /* renamed from: g */
    public boolean m42395g() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.f496a).hasPermanentMenuKey();
    }

    /* renamed from: a */
    public boolean m42402a() {
        return this.f496a.getApplicationInfo().targetSdkVersion < 14;
    }
}
