package e.k.a;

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

/* compiled from: BarConfig.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final int f11389a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11390b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f11391c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11392d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11393e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f11394f;

    /* renamed from: g  reason: collision with root package name */
    public final float f11395g;

    public a(Activity activity) {
        boolean z = false;
        this.f11394f = activity.getResources().getConfiguration().orientation == 1;
        this.f11395g = b(activity);
        this.f11389a = a(activity, "status_bar_height");
        this.f11390b = a(activity);
        this.f11392d = a((Context) activity);
        this.f11393e = b((Context) activity);
        this.f11391c = this.f11392d > 0 ? true : z;
    }

    @TargetApi(14)
    public final int a(Activity activity) {
        int i2 = 0;
        if (Build.VERSION.SDK_INT < 14) {
            return 0;
        }
        View findViewById = activity.getWindow().findViewById(R$id.action_bar_container);
        if (findViewById != null) {
            i2 = findViewById.getMeasuredHeight();
        }
        if (i2 != 0) {
            return i2;
        }
        TypedValue typedValue = new TypedValue();
        activity.getTheme().resolveAttribute(16843499, typedValue, true);
        return TypedValue.complexToDimensionPixelSize(typedValue.data, activity.getResources().getDisplayMetrics());
    }

    @TargetApi(14)
    public final int b(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !c((Activity) context)) {
            return 0;
        }
        return a(context, "navigation_bar_width");
    }

    @TargetApi(14)
    public final boolean c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17) {
            if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                return false;
            }
            if (l.e()) {
                if (l.h() || Build.VERSION.SDK_INT < 21) {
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
        int i2 = displayMetrics.heightPixels;
        int i3 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        return i3 - displayMetrics2.widthPixels > 0 || i2 - displayMetrics2.heightPixels > 0;
    }

    public int d() {
        return this.f11389a;
    }

    public boolean e() {
        return this.f11391c;
    }

    public boolean f() {
        return this.f11395g >= 600.0f || this.f11394f;
    }

    @SuppressLint({"NewApi"})
    public final float b(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 16) {
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        float f2 = displayMetrics.density;
        return Math.min(displayMetrics.widthPixels / f2, displayMetrics.heightPixels / f2);
    }

    @TargetApi(14)
    public final int a(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !c((Activity) context)) {
            return 0;
        }
        return a(context, this.f11394f ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    public final int a(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
                if (dimensionPixelSize2 >= dimensionPixelSize) {
                    return dimensionPixelSize2;
                }
                float f2 = (dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density;
                return (int) (f2 >= 0.0f ? f2 + 0.5f : f2 - 0.5f);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return 0;
    }

    public int b() {
        return this.f11392d;
    }

    public int a() {
        return this.f11390b;
    }

    public int c() {
        return this.f11393e;
    }
}
