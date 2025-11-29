package com.yalantis.ucrop;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.ColorInt;
import androidx.annotation.DrawableRes;
import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yalantis.ucrop.model.AspectRatio;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;

/* renamed from: com.yalantis.ucrop.b */
/* loaded from: classes2.dex */
public class UCrop {

    /* renamed from: a */
    public static final int f34936a = 69;

    /* renamed from: b */
    public static final int f34937b = 96;

    /* renamed from: c */
    public static final int f34938c = 10;

    /* renamed from: d */
    public static final String f34939d = "com.yalantis.ucrop.InputUri";

    /* renamed from: e */
    public static final String f34940e = "com.yalantis.ucrop.OutputUri";

    /* renamed from: f */
    public static final String f34941f = "com.yalantis.ucrop.CropAspectRatio";

    /* renamed from: g */
    public static final String f34942g = "com.yalantis.ucrop.ImageWidth";

    /* renamed from: h */
    public static final String f34943h = "com.yalantis.ucrop.ImageHeight";

    /* renamed from: i */
    public static final String f34944i = "com.yalantis.ucrop.OffsetX";

    /* renamed from: j */
    public static final String f34945j = "com.yalantis.ucrop.OffsetY";

    /* renamed from: k */
    public static final String f34946k = "com.yalantis.ucrop.Error";

    /* renamed from: l */
    public static final String f34947l = "com.yalantis.ucrop.AspectRatioX";

    /* renamed from: m */
    public static final String f34948m = "com.yalantis.ucrop.AspectRatioY";

    /* renamed from: n */
    public static final String f34949n = "com.yalantis.ucrop.MaxSizeX";

    /* renamed from: o */
    public static final String f34950o = "com.yalantis.ucrop.MaxSizeY";

    /* renamed from: p */
    private static final String f34951p = "com.yalantis.ucrop";

    /* renamed from: q */
    private Intent f34952q = new Intent();

    /* renamed from: r */
    private Bundle f34953r = new Bundle();

    /* renamed from: a */
    public static UCrop m4216a(@NonNull Uri uri, @NonNull Uri uri2) {
        return new UCrop(uri, uri2);
    }

    private UCrop(@NonNull Uri uri, @NonNull Uri uri2) {
        this.f34953r.putParcelable(f34939d, uri);
        this.f34953r.putParcelable(f34940e, uri2);
    }

    /* renamed from: a */
    public UCrop m4226a(float f, float f2) {
        this.f34953r.putFloat(f34947l, f);
        this.f34953r.putFloat(f34948m, f2);
        return this;
    }

    /* renamed from: a */
    public UCrop m4227a() {
        this.f34953r.putFloat(f34947l, 0.0f);
        this.f34953r.putFloat(f34948m, 0.0f);
        return this;
    }

    /* renamed from: a */
    public UCrop m4225a(@IntRange(from = 10) int i, @IntRange(from = 10) int i2) {
        if (i < 10) {
            i = 10;
        }
        if (i2 < 10) {
            i2 = 10;
        }
        this.f34953r.putInt(f34949n, i);
        this.f34953r.putInt(f34950o, i2);
        return this;
    }

    /* renamed from: a */
    public UCrop m4214a(@NonNull C6950a aVar) {
        this.f34953r.putAll(aVar.m4208a());
        return this;
    }

    /* renamed from: a */
    public void m4224a(@NonNull Activity activity) {
        m4223a(activity, 69);
    }

    /* renamed from: a */
    public void m4223a(@NonNull Activity activity, int i) {
        activity.startActivityForResult(m4222a((Context) activity), i);
    }

    /* renamed from: a */
    public void m4221a(@NonNull Context context, @NonNull Fragment fragment) {
        m4220a(context, fragment, 69);
    }

    /* renamed from: a */
    public void m4219a(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment) {
        m4218a(context, fragment, 69);
    }

    @TargetApi(11)
    /* renamed from: a */
    public void m4220a(@NonNull Context context, @NonNull Fragment fragment, int i) {
        fragment.startActivityForResult(m4222a(context), i);
    }

    /* renamed from: a */
    public void m4218a(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment, int i) {
        fragment.startActivityForResult(m4222a(context), i);
    }

    /* renamed from: a */
    public Intent m4222a(@NonNull Context context) {
        this.f34952q.setClass(context, UCropActivity.class);
        this.f34952q.putExtras(this.f34953r);
        return this.f34952q;
    }

    /* renamed from: b */
    public UCropFragment m4213b() {
        return UCropFragment.m4256a(this.f34953r);
    }

    /* renamed from: a */
    public UCropFragment m4215a(Bundle bundle) {
        this.f34953r = bundle;
        return m4213b();
    }

    @Nullable
    /* renamed from: a */
    public static Uri m4217a(@NonNull Intent intent) {
        return (Uri) intent.getParcelableExtra(f34940e);
    }

    /* renamed from: b */
    public static int m4212b(@NonNull Intent intent) {
        return intent.getIntExtra(f34942g, -1);
    }

    /* renamed from: c */
    public static int m4211c(@NonNull Intent intent) {
        return intent.getIntExtra(f34943h, -1);
    }

    /* renamed from: d */
    public static float m4210d(@NonNull Intent intent) {
        return ((Float) intent.getParcelableExtra(f34941f)).floatValue();
    }

    @Nullable
    /* renamed from: e */
    public static Throwable m4209e(@NonNull Intent intent) {
        return (Throwable) intent.getSerializableExtra(f34946k);
    }

    /* compiled from: UCrop.java */
    /* renamed from: com.yalantis.ucrop.b$a */
    /* loaded from: classes2.dex */
    public static class C6950a {

        /* renamed from: A */
        public static final String f34954A = "com.yalantis.ucrop.AspectRatioSelectedByDefault";

        /* renamed from: B */
        public static final String f34955B = "com.yalantis.ucrop.AspectRatioOptions";

        /* renamed from: C */
        public static final String f34956C = "com.yalantis.ucrop.UcropRootViewBackgroundColor";

        /* renamed from: a */
        public static final String f34957a = "com.yalantis.ucrop.CompressionFormatName";

        /* renamed from: b */
        public static final String f34958b = "com.yalantis.ucrop.CompressionQuality";

        /* renamed from: c */
        public static final String f34959c = "com.yalantis.ucrop.AllowedGestures";

        /* renamed from: d */
        public static final String f34960d = "com.yalantis.ucrop.MaxBitmapSize";

        /* renamed from: e */
        public static final String f34961e = "com.yalantis.ucrop.MaxScaleMultiplier";

        /* renamed from: f */
        public static final String f34962f = "com.yalantis.ucrop.ImageToCropBoundsAnimDuration";

        /* renamed from: g */
        public static final String f34963g = "com.yalantis.ucrop.DimmedLayerColor";

        /* renamed from: h */
        public static final String f34964h = "com.yalantis.ucrop.CircleDimmedLayer";

        /* renamed from: i */
        public static final String f34965i = "com.yalantis.ucrop.ShowCropFrame";

        /* renamed from: j */
        public static final String f34966j = "com.yalantis.ucrop.CropFrameColor";

        /* renamed from: k */
        public static final String f34967k = "com.yalantis.ucrop.CropFrameStrokeWidth";

        /* renamed from: l */
        public static final String f34968l = "com.yalantis.ucrop.ShowCropGrid";

        /* renamed from: m */
        public static final String f34969m = "com.yalantis.ucrop.CropGridRowCount";

        /* renamed from: n */
        public static final String f34970n = "com.yalantis.ucrop.CropGridColumnCount";

        /* renamed from: o */
        public static final String f34971o = "com.yalantis.ucrop.CropGridColor";

        /* renamed from: p */
        public static final String f34972p = "com.yalantis.ucrop.CropGridStrokeWidth";

        /* renamed from: q */
        public static final String f34973q = "com.yalantis.ucrop.ToolbarColor";

        /* renamed from: r */
        public static final String f34974r = "com.yalantis.ucrop.StatusBarColor";

        /* renamed from: s */
        public static final String f34975s = "com.yalantis.ucrop.UcropColorWidgetActive";

        /* renamed from: t */
        public static final String f34976t = "com.yalantis.ucrop.UcropToolbarWidgetColor";

        /* renamed from: u */
        public static final String f34977u = "com.yalantis.ucrop.UcropToolbarTitleText";

        /* renamed from: v */
        public static final String f34978v = "com.yalantis.ucrop.UcropToolbarCancelDrawable";

        /* renamed from: w */
        public static final String f34979w = "com.yalantis.ucrop.UcropToolbarCropDrawable";

        /* renamed from: x */
        public static final String f34980x = "com.yalantis.ucrop.UcropLogoColor";

        /* renamed from: y */
        public static final String f34981y = "com.yalantis.ucrop.HideBottomControls";

        /* renamed from: z */
        public static final String f34982z = "com.yalantis.ucrop.FreeStyleCrop";

        /* renamed from: D */
        private final Bundle f34983D = new Bundle();

        @NonNull
        /* renamed from: a */
        public Bundle m4208a() {
            return this.f34983D;
        }

        /* renamed from: a */
        public void m4199a(@NonNull Bitmap.CompressFormat compressFormat) {
            this.f34983D.putString(f34957a, compressFormat.name());
        }

        /* renamed from: a */
        public void m4204a(@IntRange(from = 0) int i) {
            this.f34983D.putInt(f34958b, i);
        }

        /* renamed from: a */
        public void m4201a(int i, int i2, int i3) {
            this.f34983D.putIntArray(f34959c, new int[]{i, i2, i3});
        }

        /* renamed from: a */
        public void m4206a(@FloatRange(from = 1.0d, fromInclusive = false) float f) {
            this.f34983D.putFloat(f34961e, f);
        }

        /* renamed from: b */
        public void m4192b(@IntRange(from = 10) int i) {
            this.f34983D.putInt(f34962f, i);
        }

        /* renamed from: c */
        public void m4190c(@IntRange(from = 10) int i) {
            this.f34983D.putInt(f34960d, i);
        }

        /* renamed from: d */
        public void m4188d(@ColorInt int i) {
            this.f34983D.putInt(f34963g, i);
        }

        /* renamed from: a */
        public void m4195a(boolean z) {
            this.f34983D.putBoolean(f34964h, z);
        }

        /* renamed from: b */
        public void m4191b(boolean z) {
            this.f34983D.putBoolean(f34965i, z);
        }

        /* renamed from: e */
        public void m4186e(@ColorInt int i) {
            this.f34983D.putInt(f34966j, i);
        }

        /* renamed from: f */
        public void m4184f(@IntRange(from = 0) int i) {
            this.f34983D.putInt(f34967k, i);
        }

        /* renamed from: c */
        public void m4189c(boolean z) {
            this.f34983D.putBoolean(f34968l, z);
        }

        /* renamed from: g */
        public void m4183g(@IntRange(from = 0) int i) {
            this.f34983D.putInt(f34969m, i);
        }

        /* renamed from: h */
        public void m4182h(@IntRange(from = 0) int i) {
            this.f34983D.putInt(f34970n, i);
        }

        /* renamed from: i */
        public void m4181i(@ColorInt int i) {
            this.f34983D.putInt(f34971o, i);
        }

        /* renamed from: j */
        public void m4180j(@IntRange(from = 0) int i) {
            this.f34983D.putInt(f34972p, i);
        }

        /* renamed from: k */
        public void m4179k(@ColorInt int i) {
            this.f34983D.putInt(f34973q, i);
        }

        /* renamed from: l */
        public void m4178l(@ColorInt int i) {
            this.f34983D.putInt(f34974r, i);
        }

        /* renamed from: m */
        public void m4177m(@ColorInt int i) {
            this.f34983D.putInt(f34975s, i);
        }

        /* renamed from: n */
        public void m4176n(@ColorInt int i) {
            this.f34983D.putInt(f34976t, i);
        }

        /* renamed from: a */
        public void m4197a(@Nullable String str) {
            this.f34983D.putString(f34977u, str);
        }

        /* renamed from: o */
        public void m4175o(@DrawableRes int i) {
            this.f34983D.putInt(f34978v, i);
        }

        /* renamed from: p */
        public void m4174p(@DrawableRes int i) {
            this.f34983D.putInt(f34979w, i);
        }

        /* renamed from: q */
        public void m4173q(@ColorInt int i) {
            this.f34983D.putInt(f34980x, i);
        }

        /* renamed from: d */
        public void m4187d(boolean z) {
            this.f34983D.putBoolean(f34981y, z);
        }

        /* renamed from: e */
        public void m4185e(boolean z) {
            this.f34983D.putBoolean(f34982z, z);
        }

        /* renamed from: a */
        public void m4200a(int i, AspectRatio... aspectRatioArr) {
            if (i <= aspectRatioArr.length) {
                this.f34983D.putInt(f34954A, i);
                this.f34983D.putParcelableArrayList(f34955B, new ArrayList<>(Arrays.asList(aspectRatioArr)));
                return;
            }
            throw new IllegalArgumentException(String.format(Locale.US, "Index [selectedByDefault = %d] cannot be higher than aspect ratio options count [count = %d].", Integer.valueOf(i), Integer.valueOf(aspectRatioArr.length)));
        }

        /* renamed from: r */
        public void m4172r(@ColorInt int i) {
            this.f34983D.putInt(f34956C, i);
        }

        /* renamed from: a */
        public void m4205a(float f, float f2) {
            this.f34983D.putFloat(UCrop.f34947l, f);
            this.f34983D.putFloat(UCrop.f34948m, f2);
        }

        /* renamed from: b */
        public void m4193b() {
            this.f34983D.putFloat(UCrop.f34947l, 0.0f);
            this.f34983D.putFloat(UCrop.f34948m, 0.0f);
        }

        /* renamed from: a */
        public void m4203a(@IntRange(from = 10) int i, @IntRange(from = 10) int i2) {
            this.f34983D.putInt(UCrop.f34949n, i);
            this.f34983D.putInt(UCrop.f34950o, i2);
        }
    }
}
