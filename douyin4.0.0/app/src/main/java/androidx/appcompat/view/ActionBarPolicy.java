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
    private Context f551a;

    /* renamed from: a */
    public static ActionBarPolicy m43340a(Context context) {
        return new ActionBarPolicy(context);
    }

    private ActionBarPolicy(Context context) {
        this.f551a = context;
    }

    /* renamed from: a */
    public int m43341a() {
        Configuration configuration = this.f551a.getResources().getConfiguration();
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
    public boolean m43339b() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.f551a).hasPermanentMenuKey();
    }

    /* renamed from: c */
    public int m43338c() {
        return this.f551a.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: d */
    public boolean m43337d() {
        return this.f551a.getResources().getBoolean(C0060R.bool.abc_action_bar_embed_tabs);
    }

    /* renamed from: e */
    public int m43336e() {
        TypedArray obtainStyledAttributes = this.f551a.obtainStyledAttributes(null, C0060R.styleable.ActionBar, C0060R.attr.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C0060R.styleable.ActionBar_height, 0);
        Resources resources = this.f551a.getResources();
        if (!m43337d()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C0060R.dimen.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: f */
    public boolean m43335f() {
        return this.f551a.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: g */
    public int m43334g() {
        return this.f551a.getResources().getDimensionPixelSize(C0060R.dimen.abc_action_bar_stacked_tab_max_width);
    }
}
