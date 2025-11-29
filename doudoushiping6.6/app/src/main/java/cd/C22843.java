package cd;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Build;
import android.support.annotation.RestrictTo;
import android.view.ViewConfiguration;

@RestrictTo(̙̗̖ = {RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: cd.̗̗̗̗̗̖  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C22843 {
    private Context mContext;

    /* renamed from: ̗̗ */
    public static C22843 m68940(Context context) {
        return new C22843(context);
    }

    private C22843(Context context) {
        this.mContext = context;
    }

    /* renamed from: ̖̗̖̖̖  reason: not valid java name and contains not printable characters */
    public int m73286() {
        Configuration configuration = this.mContext.getResources().getConfiguration();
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

    /* renamed from: ̖̗̖̗̙  reason: not valid java name and contains not printable characters */
    public boolean m73288() {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        return !ViewConfiguration.get(this.mContext).hasPermanentMenuKey();
    }

    /* renamed from: ̙̖̖̗̖  reason: not valid java name and contains not printable characters */
    public int m73289() {
        return this.mContext.getResources().getDisplayMetrics().widthPixels / 2;
    }

    /* renamed from: ̙̖̗̖̖  reason: not valid java name and contains not printable characters */
    public boolean m73290() {
        return this.mContext.getResources().getBoolean(C22896.abc_action_bar_embed_tabs);
    }

    /* renamed from: ̖̗̖̗̗  reason: not valid java name and contains not printable characters */
    public int m73287() {
        TypedArray obtainStyledAttributes = this.mContext.obtainStyledAttributes(null, C22830.ActionBar, C22897.actionBarStyle, 0);
        int layoutDimension = obtainStyledAttributes.getLayoutDimension(C22830.ActionBar_height, 0);
        Resources resources = this.mContext.getResources();
        if (!m73290()) {
            layoutDimension = Math.min(layoutDimension, resources.getDimensionPixelSize(C22901.abc_action_bar_stacked_max_height));
        }
        obtainStyledAttributes.recycle();
        return layoutDimension;
    }

    /* renamed from: ̙̙̗̙̖  reason: not valid java name and contains not printable characters */
    public boolean m73292() {
        return this.mContext.getApplicationInfo().targetSdkVersion < 14;
    }

    /* renamed from: ̙̖̗̙̙  reason: not valid java name and contains not printable characters */
    public int m73291() {
        return this.mContext.getResources().getDimensionPixelSize(C22901.abc_action_bar_stacked_tab_max_width);
    }
}
