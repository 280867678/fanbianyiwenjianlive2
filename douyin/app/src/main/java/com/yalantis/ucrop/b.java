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

/* compiled from: UCrop.java */
/* loaded from: classes2.dex */
public class b {

    /* renamed from: c  reason: collision with root package name */
    public static final int f9737c = 69;

    /* renamed from: d  reason: collision with root package name */
    public static final int f9738d = 96;
    public static final int e = 10;
    private static final String f = "com.yalantis.ucrop";
    public static final String g = "com.yalantis.ucrop.InputUri";
    public static final String h = "com.yalantis.ucrop.OutputUri";
    public static final String i = "com.yalantis.ucrop.CropAspectRatio";
    public static final String j = "com.yalantis.ucrop.ImageWidth";
    public static final String k = "com.yalantis.ucrop.ImageHeight";
    public static final String l = "com.yalantis.ucrop.OffsetX";
    public static final String m = "com.yalantis.ucrop.OffsetY";
    public static final String n = "com.yalantis.ucrop.Error";
    public static final String o = "com.yalantis.ucrop.AspectRatioX";
    public static final String p = "com.yalantis.ucrop.AspectRatioY";
    public static final String q = "com.yalantis.ucrop.MaxSizeX";
    public static final String r = "com.yalantis.ucrop.MaxSizeY";

    /* renamed from: a  reason: collision with root package name */
    private Intent f9739a = new Intent();

    /* renamed from: b  reason: collision with root package name */
    private Bundle f9740b = new Bundle();

    /* compiled from: UCrop.java */
    /* loaded from: classes2.dex */
    public static class a {
        public static final String A = "com.yalantis.ucrop.FreeStyleCrop";
        public static final String B = "com.yalantis.ucrop.AspectRatioSelectedByDefault";
        public static final String C = "com.yalantis.ucrop.AspectRatioOptions";
        public static final String D = "com.yalantis.ucrop.UcropRootViewBackgroundColor";

        /* renamed from: b  reason: collision with root package name */
        public static final String f9741b = "com.yalantis.ucrop.CompressionFormatName";

        /* renamed from: c  reason: collision with root package name */
        public static final String f9742c = "com.yalantis.ucrop.CompressionQuality";

        /* renamed from: d  reason: collision with root package name */
        public static final String f9743d = "com.yalantis.ucrop.AllowedGestures";
        public static final String e = "com.yalantis.ucrop.MaxBitmapSize";
        public static final String f = "com.yalantis.ucrop.MaxScaleMultiplier";
        public static final String g = "com.yalantis.ucrop.ImageToCropBoundsAnimDuration";
        public static final String h = "com.yalantis.ucrop.DimmedLayerColor";
        public static final String i = "com.yalantis.ucrop.CircleDimmedLayer";
        public static final String j = "com.yalantis.ucrop.ShowCropFrame";
        public static final String k = "com.yalantis.ucrop.CropFrameColor";
        public static final String l = "com.yalantis.ucrop.CropFrameStrokeWidth";
        public static final String m = "com.yalantis.ucrop.ShowCropGrid";
        public static final String n = "com.yalantis.ucrop.CropGridRowCount";
        public static final String o = "com.yalantis.ucrop.CropGridColumnCount";
        public static final String p = "com.yalantis.ucrop.CropGridColor";
        public static final String q = "com.yalantis.ucrop.CropGridStrokeWidth";
        public static final String r = "com.yalantis.ucrop.ToolbarColor";
        public static final String s = "com.yalantis.ucrop.StatusBarColor";
        public static final String t = "com.yalantis.ucrop.UcropColorWidgetActive";
        public static final String u = "com.yalantis.ucrop.UcropToolbarWidgetColor";
        public static final String v = "com.yalantis.ucrop.UcropToolbarTitleText";
        public static final String w = "com.yalantis.ucrop.UcropToolbarCancelDrawable";
        public static final String x = "com.yalantis.ucrop.UcropToolbarCropDrawable";
        public static final String y = "com.yalantis.ucrop.UcropLogoColor";
        public static final String z = "com.yalantis.ucrop.HideBottomControls";

        /* renamed from: a  reason: collision with root package name */
        private final Bundle f9744a = new Bundle();

        @NonNull
        public Bundle a() {
            return this.f9744a;
        }

        public void b(@IntRange(from = 0) int i2) {
            this.f9744a.putInt(f9742c, i2);
        }

        public void c(@ColorInt int i2) {
            this.f9744a.putInt(k, i2);
        }

        public void d(boolean z2) {
            this.f9744a.putBoolean(j, z2);
        }

        public void e(boolean z2) {
            this.f9744a.putBoolean(m, z2);
        }

        public void f(@IntRange(from = 0) int i2) {
            this.f9744a.putInt(o, i2);
        }

        public void g(@IntRange(from = 0) int i2) {
            this.f9744a.putInt(n, i2);
        }

        public void h(@IntRange(from = 0) int i2) {
            this.f9744a.putInt(q, i2);
        }

        public void i(@ColorInt int i2) {
            this.f9744a.putInt(h, i2);
        }

        public void j(@IntRange(from = 10) int i2) {
            this.f9744a.putInt(g, i2);
        }

        public void k(@ColorInt int i2) {
            this.f9744a.putInt(y, i2);
        }

        public void l(@IntRange(from = 10) int i2) {
            this.f9744a.putInt(e, i2);
        }

        public void m(@ColorInt int i2) {
            this.f9744a.putInt(D, i2);
        }

        public void n(@ColorInt int i2) {
            this.f9744a.putInt(s, i2);
        }

        public void o(@DrawableRes int i2) {
            this.f9744a.putInt(w, i2);
        }

        public void p(@ColorInt int i2) {
            this.f9744a.putInt(r, i2);
        }

        public void q(@DrawableRes int i2) {
            this.f9744a.putInt(x, i2);
        }

        public void r(@ColorInt int i2) {
            this.f9744a.putInt(u, i2);
        }

        public void a(@NonNull Bitmap.CompressFormat compressFormat) {
            this.f9744a.putString(f9741b, compressFormat.name());
        }

        public void b(boolean z2) {
            this.f9744a.putBoolean(A, z2);
        }

        public void c(boolean z2) {
            this.f9744a.putBoolean(z, z2);
        }

        public void d(@IntRange(from = 0) int i2) {
            this.f9744a.putInt(l, i2);
        }

        public void e(@ColorInt int i2) {
            this.f9744a.putInt(p, i2);
        }

        public void a(int i2, int i3, int i4) {
            this.f9744a.putIntArray(f9743d, new int[]{i2, i3, i4});
        }

        public void b() {
            this.f9744a.putFloat(b.o, 0.0f);
            this.f9744a.putFloat(b.p, 0.0f);
        }

        public void a(@FloatRange(from = 1.0d, fromInclusive = false) float f2) {
            this.f9744a.putFloat(f, f2);
        }

        public void a(boolean z2) {
            this.f9744a.putBoolean(i, z2);
        }

        public void a(@ColorInt int i2) {
            this.f9744a.putInt(t, i2);
        }

        public void a(@Nullable String str) {
            this.f9744a.putString(v, str);
        }

        public void a(int i2, AspectRatio... aspectRatioArr) {
            if (i2 <= aspectRatioArr.length) {
                this.f9744a.putInt(B, i2);
                this.f9744a.putParcelableArrayList(C, new ArrayList<>(Arrays.asList(aspectRatioArr)));
                return;
            }
            throw new IllegalArgumentException(String.format(Locale.US, "Index [selectedByDefault = %d] cannot be higher than aspect ratio options count [count = %d].", Integer.valueOf(i2), Integer.valueOf(aspectRatioArr.length)));
        }

        public void a(float f2, float f3) {
            this.f9744a.putFloat(b.o, f2);
            this.f9744a.putFloat(b.p, f3);
        }

        public void a(@IntRange(from = 10) int i2, @IntRange(from = 10) int i3) {
            this.f9744a.putInt(b.q, i2);
            this.f9744a.putInt(b.r, i3);
        }
    }

    private b(@NonNull Uri uri, @NonNull Uri uri2) {
        this.f9740b.putParcelable(g, uri);
        this.f9740b.putParcelable(h, uri2);
    }

    public static b a(@NonNull Uri uri, @NonNull Uri uri2) {
        return new b(uri, uri2);
    }

    public static float c(@NonNull Intent intent) {
        return ((Float) intent.getParcelableExtra(i)).floatValue();
    }

    public static int d(@NonNull Intent intent) {
        return intent.getIntExtra(k, -1);
    }

    public static int e(@NonNull Intent intent) {
        return intent.getIntExtra(j, -1);
    }

    public b b() {
        this.f9740b.putFloat(o, 0.0f);
        this.f9740b.putFloat(p, 0.0f);
        return this;
    }

    public b a(float f2, float f3) {
        this.f9740b.putFloat(o, f2);
        this.f9740b.putFloat(p, f3);
        return this;
    }

    @Nullable
    public static Uri b(@NonNull Intent intent) {
        return (Uri) intent.getParcelableExtra(h);
    }

    public b a(@IntRange(from = 10) int i2, @IntRange(from = 10) int i3) {
        if (i2 < 10) {
            i2 = 10;
        }
        if (i3 < 10) {
            i3 = 10;
        }
        this.f9740b.putInt(q, i2);
        this.f9740b.putInt(r, i3);
        return this;
    }

    public b a(@NonNull a aVar) {
        this.f9740b.putAll(aVar.a());
        return this;
    }

    public void a(@NonNull Activity activity) {
        a(activity, 69);
    }

    public void a(@NonNull Activity activity, int i2) {
        activity.startActivityForResult(a((Context) activity), i2);
    }

    public void a(@NonNull Context context, @NonNull Fragment fragment) {
        a(context, fragment, 69);
    }

    public void a(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment) {
        a(context, fragment, 69);
    }

    @TargetApi(11)
    public void a(@NonNull Context context, @NonNull Fragment fragment, int i2) {
        fragment.startActivityForResult(a(context), i2);
    }

    public void a(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment, int i2) {
        fragment.startActivityForResult(a(context), i2);
    }

    public Intent a(@NonNull Context context) {
        this.f9739a.setClass(context, UCropActivity.class);
        this.f9739a.putExtras(this.f9740b);
        return this.f9739a;
    }

    public UCropFragment a() {
        return UCropFragment.a(this.f9740b);
    }

    public UCropFragment a(Bundle bundle) {
        this.f9740b = bundle;
        return a();
    }

    @Nullable
    public static Throwable a(@NonNull Intent intent) {
        return (Throwable) intent.getSerializableExtra(n);
    }
}
