package androidx.appcompat.view;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.view.ViewConfiguration;
import androidx.annotation.RestrictTo;
import androidx.appcompat.C0060R;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
/* renamed from: androidx.appcompat.view.a */
/* loaded from: classes.dex */
public class ActionBarPolicy {

    /* renamed from: a */
    private Context f553a;

    /* renamed from: a */
    public static ActionBarPolicy m38416a(Context context) {
        return new ActionBarPolicy(context);
    }

    private ActionBarPolicy(Context context) {
        this.f553a = context;
    }

    /* renamed from: a */
    public int m38417a() {
        Configuration configuration = this.f553a.getResources().getConfiguration();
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
    public boolean m38415b() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.f553a).hasPermanentMenuKey();
    }

    /* renamed from: c */
    public int m38414c() {
        return this.f553a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public boolean m38413d() {
        return this.f553a.getResources().getBoolean(C0060R.bool.abc_action_bar_embed_tabs);
    }

    /* renamed from: e */
    public int m38412e() {
        TypedArray obtainStyledAttributes = this.f553a.obtainStyledAttributes(null, C0060R.styleable.ActionBar, C0060R.attr.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C0060R.styleable.ActionBar_height, 0);
        Resources resources = this.f553a.getResources();
        if (!m38413d()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C0060R.dimen.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: f */
    public boolean m38411f() {
        return this.f553a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: g */
    public int m38410g() {
        return this.f553a.getResources().getDimensionPixelSize(C0060R.dimen.abc_action_bar_stacked_tab_max_width);
    }
}
