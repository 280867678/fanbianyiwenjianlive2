package com.google.android.exoplayer2.util;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.View;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.drawable.ResourceDrawableDecoder;
import com.google.android.exoplayer2.util.C1898tn;
import com.gyf.immersionbar.R$id;

/* renamed from: com.google.android.exoplayer2.util.mn */
/* loaded from: classes6.dex */
public class C1646mn {
    public final int OooO00o;
    public final int OooO0O0;
    public final boolean OooO0OO;
    public final int OooO0Oo;
    public final boolean OooO0o;
    public final int OooO0o0;
    public final float OooO0oO;

    public C1646mn(Activity activity) {
        boolean z = false;
        this.OooO0o = activity.getResources().getConfiguration().orientation == 1;
        this.OooO0oO = OooO(activity);
        this.OooO00o = OooO0OO(activity, "status_bar_height");
        this.OooO0O0 = OooO0O0(activity);
        this.OooO0Oo = OooO0o0(activity);
        this.OooO0o0 = OooO0oo(activity);
        this.OooO0OO = this.OooO0Oo > 0 ? true : z;
    }

    public static int OooO0OO(Context context, String str) {
        try {
            int identifier = Resources.getSystem().getIdentifier(str, "dimen", ResourceDrawableDecoder.ANDROID_PACKAGE_NAME);
            if (identifier > 0) {
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
                int dimensionPixelSize2 = Resources.getSystem().getDimensionPixelSize(identifier);
                if (dimensionPixelSize2 >= dimensionPixelSize && (Build.VERSION.SDK_INT < 29 || str.equals("status_bar_height"))) {
                    return dimensionPixelSize2;
                }
                float f = (dimensionPixelSize * Resources.getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density;
                return (int) (f >= 0.0f ? f + 0.5f : f - 0.5f);
            }
        } catch (Resources.NotFoundException unused) {
        }
        return 0;
    }

    public static int OooO0o(@NonNull Context context) {
        return OooO0OO(context, context.getResources().getConfiguration().orientation == 1 ? "navigation_bar_height" : "navigation_bar_height_landscape");
    }

    @SuppressLint({"NewApi"})
    public final float OooO(Activity activity) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        if (Build.VERSION.SDK_INT >= 16) {
            activity.getWindowManager().getDefaultDisplay().getRealMetrics(displayMetrics);
        } else {
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        }
        float f = displayMetrics.density;
        return Math.min(displayMetrics.widthPixels / f, displayMetrics.heightPixels / f);
    }

    public int OooO00o() {
        return this.OooO0O0;
    }

    @TargetApi(14)
    public final int OooO0O0(Activity activity) {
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

    public int OooO0Oo() {
        return this.OooO0Oo;
    }

    @TargetApi(14)
    public final int OooO0o0(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !OooOO0O((Activity) context)) {
            return 0;
        }
        return OooO0o(context);
    }

    public int OooO0oO() {
        return this.OooO0o0;
    }

    @TargetApi(14)
    public final int OooO0oo(Context context) {
        if (Build.VERSION.SDK_INT < 14 || !OooOO0O((Activity) context)) {
            return 0;
        }
        return OooO0OO(context, "navigation_bar_width");
    }

    public int OooOO0() {
        return this.OooO00o;
    }

    @TargetApi(14)
    public final boolean OooOO0O(Activity activity) {
        if (Build.VERSION.SDK_INT >= 17) {
            C1898tn.OooO00o OooO00o = C1898tn.OooO00o(activity);
            if (!OooO00o.OooO0O0 && OooO00o.OooO00o) {
                return false;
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

    public boolean OooOO0o() {
        return this.OooO0OO;
    }

    public boolean OooOOO0() {
        return this.OooO0oO >= 600.0f || this.OooO0o;
    }
}
