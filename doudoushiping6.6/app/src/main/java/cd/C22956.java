package cd;

import android.app.ActionBar;
import android.app.Activity;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import rxc.internal.operators.CryptoBox;

@AbstractC22935(11)
/* renamed from: cd.̗̙̗̖̙̙  reason: contains not printable characters */
/* loaded from: classes6.dex */
class C22956 {
    private static final String TAG = "ActionBarDrawerToggleHC";
    private static final int[] THEME_ATTRS = {16843531};

    C22956() {
    }

    /* renamed from: ̗ */
    public static C22955 m68772(C22955 r4, Activity activity, Drawable drawable, int i) {
        C22955 r42 = new C22955(activity);
        if (r42.f69629 != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                r42.f69629.invoke(actionBar, drawable);
                r42.f69631.invoke(actionBar, Integer.valueOf(i));
            } catch (Exception e) {
                Log.w(CryptoBox.decrypt("2C92C6EE25B4C2C6F6483B548E4120FF39559BB468AB407A"), "Couldn't set home-as-up indicator via JB-MR2 API", e);
            }
        } else if (r42.f69630 != null) {
            r42.f69630.setImageDrawable(drawable);
        } else {
            Log.w(CryptoBox.decrypt("2C92C6EE25B4C2C6F6483B548E4120FF39559BB468AB407A"), "Couldn't set home-as-up indicator");
        }
        return r42;
    }

    /* renamed from: ̗ */
    public static C22955 m68773(C22955 r3, Activity activity, int i) {
        if (r3 == null) {
            r3 = new C22955(activity);
        }
        if (r3.f69629 != null) {
            try {
                ActionBar actionBar = activity.getActionBar();
                r3.f69631.invoke(actionBar, Integer.valueOf(i));
                if (Build.VERSION.SDK_INT <= 19) {
                    actionBar.setSubtitle(actionBar.getSubtitle());
                }
            } catch (Exception e) {
                Log.w(CryptoBox.decrypt("2C92C6EE25B4C2C6F6483B548E4120FF39559BB468AB407A"), "Couldn't set content description via JB-MR2 API", e);
            }
        }
        return r3;
    }

    /* renamed from: ̗̙ */
    public static Drawable m68771(Activity activity) {
        TypedArray obtainStyledAttributes = activity.obtainStyledAttributes(THEME_ATTRS);
        Drawable drawable = obtainStyledAttributes.getDrawable(0);
        obtainStyledAttributes.recycle();
        return drawable;
    }
}
