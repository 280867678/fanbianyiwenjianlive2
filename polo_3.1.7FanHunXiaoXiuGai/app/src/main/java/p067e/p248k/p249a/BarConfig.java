package p067e.p248k.p249a;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.gyf.immersionbar.R$id;

/* renamed from: e.k.a.a */
/* loaded from: classes.dex */
public class BarConfig {

    /* renamed from: a */
    public final int f17033a;

    /* renamed from: b */
    public final int f17034b;

    /* renamed from: c */
    public final boolean f17035c;

    /* renamed from: d */
    public final int f17036d;

    /* renamed from: e */
    public final int f17037e;

    /* renamed from: f */
    public final boolean f17038f;

    /* renamed from: g */
    public final float f17039g;

    public BarConfig(Activity activity) {
        boolean z = false;
        this.f17038f = activity.getResources().getConfiguration().orientation == 1;
        this.f17039g = m5133b(activity);
        this.f17033a = m5135a(activity, "status_bar_height");
        this.f17034b = m5137a(activity);
        this.f17036d = m5136a((Context) activity);
        this.f17037e = m5132b((Context) activity);
        this.f17035c = this.f17036d > 0 ? true : z;
    }

    @TargetApi(14)
    /* renamed from: a */
    public final int m5137a(Activity activity) {
        int i = 0;
        if (Build.VERSION.SDK_INT < 14) {
            return 0;
        }
        View findViewById = activity.getWindow().findViewById(R$id.action_bar_container);
        if (findViewById != null) {
            i = findViewById.getMeasuredHeight();
        }
        if (i != 0) {
            return i;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(16843499, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
    }

    @TargetApi(14)
    /* renamed from: b */
    public final int m5132b(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m5130c((Activity) context)) {
            return 0;
        }
        return m5135a(context, "navigation_bar_width");
    }

    @TargetApi(14)
    /* renamed from: c */
    public final boolean m5130c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17) {
            if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                return false;
            }
            if (OSUtils.m5016e()) {
                if (OSUtils.m5013h() || Build.VERSION.SDK_INT < 21) {
                    if (Settings.System.getInt(activity.getContentResolver(), "navigationbar_is_min", 0) != 0) {
                        return false;
                    }
                } else if (Settings.Global.getInt(activity.getContentResolver(), "navigationbar_is_min", 0) != 0) {
                    return false;
                }
            }
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 17) {
            defaultDisplay.getRealMetrics(displayMetrics);
        }
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i2 - displayMetrics2.widthPixels > 0 || i - displayMetrics2.heightPixels > 0;
    }

    /* renamed from: d */
    public int m5129d() {
        return this.f17033a;
    }

    /* renamed from: e */
    public boolean m5128e() {
        return this.f17035c;
    }

    /* renamed from: f */
    public boolean m5127f() {
        return this.f17039g >= 600.0f || this.f17038f;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public final float m5133b(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 16) {
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        float f = displayMetrics.density;
        return Math.min(displayMetrics.widthPixels / f, displayMetrics.heightPixels / f);
    }

    @TargetApi(14)
    /* renamed from: a */
    public final int m5136a(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m5130c((Activity) context)) {
            return 0;
        }
        return m5135a(context, this.f17038f ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    /* renamed from: a */
    public final int m5135a(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
                if (dimensionPixelSize2 >= dimensionPixelSize) {
                    return dimensionPixelSize2;
                }
                float f = (dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density;
                return (int) (f >= 0.0f ? f + 0.5f : f - 0.5f);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return 0;
    }

    /* renamed from: b */
    public int m5134b() {
        return this.f17036d;
    }

    /* renamed from: a */
    public int m5138a() {
        return this.f17034b;
    }

    /* renamed from: c */
    public int m5131c() {
        return this.f17037e;
    }
}
