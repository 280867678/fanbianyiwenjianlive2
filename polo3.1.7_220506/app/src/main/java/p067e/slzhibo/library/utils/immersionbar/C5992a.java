package p067e.slzhibo.library.utils.immersionbar;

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
import com.slzhibo.library.R$id;

/* compiled from: BarConfig.java */
/* renamed from: e.t.a.i.j0.a */
/* loaded from: classes2.dex */
public class C5992a {

    /* renamed from: a */
    public final int f20100a;

    /* renamed from: b */
    public final int f20101b;

    /* renamed from: c */
    public final boolean f20102c;

    /* renamed from: d */
    public final int f20103d;

    /* renamed from: e */
    public final int f20104e;

    /* renamed from: f */
    public final boolean f20105f;

    /* renamed from: g */
    public final float f20106g;

    public C5992a(Activity activity) {
        boolean z = false;
        this.f20105f = activity.getResources().getConfiguration().orientation == 1;
        this.f20106g = m1463b(activity);
        this.f20100a = m1465a(activity, "status_bar_height");
        this.f20101b = m1467a(activity);
        this.f20103d = m1466a((Context) activity);
        this.f20104e = m1462b((Context) activity);
        this.f20102c = this.f20103d > 0 ? true : z;
    }

    @TargetApi(14)
    /* renamed from: a */
    public final int m1467a(Activity activity) {
        int i = 0;
        if (Build.VERSION.SDK_INT < 14) {
            return 0;
        }
        View findViewById = activity.getWindow().findViewById(R$id.fq_common_action_bar_container);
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
    public final int m1462b(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m1460c((Activity) context)) {
            return 0;
        }
        return m1465a(context, "navigation_bar_width");
    }

    @TargetApi(14)
    /* renamed from: c */
    public final boolean m1460c(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17) {
            if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
                return false;
            }
            if (C6006k.m1410e()) {
                if (C6006k.m1407h() || Build.VERSION.SDK_INT < 21) {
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
    public int m1459d() {
        return this.f20100a;
    }

    /* renamed from: e */
    public boolean m1458e() {
        return this.f20102c;
    }

    /* renamed from: f */
    public boolean m1457f() {
        return this.f20106g >= 600.0f || this.f20105f;
    }

    @SuppressLint({"NewApi"})
    /* renamed from: b */
    public final float m1463b(Activity activity) {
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
    public final int m1466a(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !m1460c((Activity) context)) {
            return 0;
        }
        return m1465a(context, this.f20105f ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    /* renamed from: a */
    public final int m1465a(Context context, String str) {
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
    public int m1464b() {
        return this.f20103d;
    }

    /* renamed from: a */
    public int m1468a() {
        return this.f20101b;
    }

    /* renamed from: c */
    public int m1461c() {
        return this.f20104e;
    }
}
