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
    public static final int f31310a = 69;

    /* renamed from: b */
    public static final int f31311b = 96;

    /* renamed from: c */
    public static final int f31312c = 10;

    /* renamed from: d */
    public static final String f31313d = "com.yalantis.ucrop.InputUri";

    /* renamed from: e */
    public static final String f31314e = "com.yalantis.ucrop.OutputUri";

    /* renamed from: f */
    public static final String f31315f = "com.yalantis.ucrop.CropAspectRatio";

    /* renamed from: g */
    public static final String f31316g = "com.yalantis.ucrop.ImageWidth";

    /* renamed from: h */
    public static final String f31317h = "com.yalantis.ucrop.ImageHeight";

    /* renamed from: i */
    public static final String f31318i = "com.yalantis.ucrop.OffsetX";

    /* renamed from: j */
    public static final String f31319j = "com.yalantis.ucrop.OffsetY";

    /* renamed from: k */
    public static final String f31320k = "com.yalantis.ucrop.Error";

    /* renamed from: l */
    public static final String f31321l = "com.yalantis.ucrop.AspectRatioX";

    /* renamed from: m */
    public static final String f31322m = "com.yalantis.ucrop.AspectRatioY";

    /* renamed from: n */
    public static final String f31323n = "com.yalantis.ucrop.MaxSizeX";

    /* renamed from: o */
    public static final String f31324o = "com.yalantis.ucrop.MaxSizeY";

    /* renamed from: p */
    private static final String f31325p = "com.yalantis.ucrop";

    /* renamed from: q */
    private Intent f31326q = new Intent();

    /* renamed from: r */
    private Bundle f31327r = new Bundle();

    /* renamed from: a */
    public static UCrop m4289a(@NonNull Uri uri, @NonNull Uri uri2) {
        return new UCrop(uri, uri2);
    }

    private UCrop(@NonNull Uri uri, @NonNull Uri uri2) {
        this.f31327r.putParcelable(f31313d, uri);
        this.f31327r.putParcelable(f31314e, uri2);
    }

    /* renamed from: a */
    public UCrop m4299a(float f, float f2) {
        this.f31327r.putFloat(f31321l, f);
        this.f31327r.putFloat(f31322m, f2);
        return this;
    }

    /* renamed from: a */
    public UCrop m4300a() {
        this.f31327r.putFloat(f31321l, 0.0f);
        this.f31327r.putFloat(f31322m, 0.0f);
        return this;
    }

    /* renamed from: a */
    public UCrop m4298a(@IntRange(from = 10) int i, @IntRange(from = 10) int i2) {
        if (i < 10) {
            i = 10;
        }
        if (i2 < 10) {
            i2 = 10;
        }
        this.f31327r.putInt(f31323n, i);
        this.f31327r.putInt(f31324o, i2);
        return this;
    }

    /* renamed from: a */
    public UCrop m4287a(@NonNull C5880a aVar) {
        this.f31327r.putAll(aVar.m4281a());
        return this;
    }

    /* renamed from: a */
    public void m4297a(@NonNull Activity activity) {
        m4296a(activity, 69);
    }

    /* renamed from: a */
    public void m4296a(@NonNull Activity activity, int i) {
        activity.startActivityForResult(m4295a((Context) activity), i);
    }

    /* renamed from: a */
    public void m4294a(@NonNull Context context, @NonNull Fragment fragment) {
        m4293a(context, fragment, 69);
    }

    /* renamed from: a */
    public void m4292a(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment) {
        m4291a(context, fragment, 69);
    }

    @TargetApi(11)
    /* renamed from: a */
    public void m4293a(@NonNull Context context, @NonNull Fragment fragment, int i) {
        fragment.startActivityForResult(m4295a(context), i);
    }

    /* renamed from: a */
    public void m4291a(@NonNull Context context, @NonNull androidx.fragment.app.Fragment fragment, int i) {
        fragment.startActivityForResult(m4295a(context), i);
    }

    /* renamed from: a */
    public Intent m4295a(@NonNull Context context) {
        this.f31326q.setClass(context, UCropActivity.class);
        this.f31326q.putExtras(this.f31327r);
        return this.f31326q;
    }

    /* renamed from: b */
    public UCropFragment m4286b() {
        return UCropFragment.m4329a(this.f31327r);
    }

    /* renamed from: a */
    public UCropFragment m4288a(Bundle bundle) {
        this.f31327r = bundle;
        return m4286b();
    }

    @Nullable
    /* renamed from: a */
    public static Uri m4290a(@NonNull Intent intent) {
        return (Uri) intent.getParcelableExtra(f31314e);
    }

    /* renamed from: b */
    public static int m4285b(@NonNull Intent intent) {
        return intent.getIntExtra(f31316g, -1);
    }

    /* renamed from: c */
    public static int m4284c(@NonNull Intent intent) {
        return intent.getIntExtra(f31317h, -1);
    }

    /* renamed from: d */
    public static float m4283d(@NonNull Intent intent) {
        return ((Float) intent.getParcelableExtra(f31315f)).floatValue();
    }

    @Nullable
    /* renamed from: e */
    public static Throwable m4282e(@NonNull Intent intent) {
        return (Throwable) intent.getSerializableExtra(f31320k);
    }

    /* compiled from: UCrop.java */
    /* renamed from: com.yalantis.ucrop.b$a */
    /* loaded from: classes2.dex */
    public static class C5880a {

        /* renamed from: A */
        public static final String f31328A = "com.yalantis.ucrop.AspectRatioSelectedByDefault";

        /* renamed from: B */
        public static final String f31329B = "com.yalantis.ucrop.AspectRatioOptions";

        /* renamed from: C */
        public static final String f31330C = "com.yalantis.ucrop.UcropRootViewBackgroundColor";

        /* renamed from: a */
        public static final String f31331a = "com.yalantis.ucrop.CompressionFormatName";

        /* renamed from: b */
        public static final String f31332b = "com.yalantis.ucrop.CompressionQuality";

        /* renamed from: c */
        public static final String f31333c = "com.yalantis.ucrop.AllowedGestures";

        /* renamed from: d */
        public static final String f31334d = "com.yalantis.ucrop.MaxBitmapSize";

        /* renamed from: e */
        public static final String f31335e = "com.yalantis.ucrop.MaxScaleMultiplier";

        /* renamed from: f */
        public static final String f31336f = "com.yalantis.ucrop.ImageToCropBoundsAnimDuration";

        /* renamed from: g */
        public static final String f31337g = "com.yalantis.ucrop.DimmedLayerColor";

        /* renamed from: h */
        public static final String f31338h = "com.yalantis.ucrop.CircleDimmedLayer";

        /* renamed from: i */
        public static final String f31339i = "com.yalantis.ucrop.ShowCropFrame";

        /* renamed from: j */
        public static final String f31340j = "com.yalantis.ucrop.CropFrameColor";

        /* renamed from: k */
        public static final String f31341k = "com.yalantis.ucrop.CropFrameStrokeWidth";

        /* renamed from: l */
        public static final String f31342l = "com.yalantis.ucrop.ShowCropGrid";

        /* renamed from: m */
        public static final String f31343m = "com.yalantis.ucrop.CropGridRowCount";

        /* renamed from: n */
        public static final String f31344n = "com.yalantis.ucrop.CropGridColumnCount";

        /* renamed from: o */
        public static final String f31345o = "com.yalantis.ucrop.CropGridColor";

        /* renamed from: p */
        public static final String f31346p = "com.yalantis.ucrop.CropGridStrokeWidth";

        /* renamed from: q */
        public static final String f31347q = "com.yalantis.ucrop.ToolbarColor";

        /* renamed from: r */
        public static final String f31348r = "com.yalantis.ucrop.StatusBarColor";

        /* renamed from: s */
        public static final String f31349s = "com.yalantis.ucrop.UcropColorWidgetActive";

        /* renamed from: t */
        public static final String f31350t = "com.yalantis.ucrop.UcropToolbarWidgetColor";

        /* renamed from: u */
        public static final String f31351u = "com.yalantis.ucrop.UcropToolbarTitleText";

        /* renamed from: v */
        public static final String f31352v = "com.yalantis.ucrop.UcropToolbarCancelDrawable";

        /* renamed from: w */
        public static final String f31353w = "com.yalantis.ucrop.UcropToolbarCropDrawable";

        /* renamed from: x */
        public static final String f31354x = "com.yalantis.ucrop.UcropLogoColor";

        /* renamed from: y */
        public static final String f31355y = "com.yalantis.ucrop.HideBottomControls";

        /* renamed from: z */
        public static final String f31356z = "com.yalantis.ucrop.FreeStyleCrop";

        /* renamed from: D */
        private final Bundle f31357D = new Bundle();

        @NonNull
        /* renamed from: a */
        public Bundle m4281a() {
            return this.f31357D;
        }

        /* renamed from: a */
        public void m4272a(@NonNull Bitmap.CompressFormat compressFormat) {
            this.f31357D.putString(f31331a, compressFormat.name());
        }

        /* renamed from: a */
        public void m4277a(@IntRange(from = 0) int i) {
            this.f31357D.putInt(f31332b, i);
        }

        /* renamed from: a */
        public void m4274a(int i, int i2, int i3) {
            this.f31357D.putIntArray(f31333c, new int[]{i, i2, i3});
        }

        /* renamed from: a */
        public void m4279a(@FloatRange(from = 1.0d, fromInclusive = false) float f) {
            this.f31357D.putFloat(f31335e, f);
        }

        /* renamed from: b */
        public void m4265b(@IntRange(from = 10) int i) {
            this.f31357D.putInt(f31336f, i);
        }

        /* renamed from: c */
        public void m4263c(@IntRange(from = 10) int i) {
            this.f31357D.putInt(f31334d, i);
        }

        /* renamed from: d */
        public void m4261d(@ColorInt int i) {
            this.f31357D.putInt(f31337g, i);
        }

        /* renamed from: a */
        public void m4268a(boolean z) {
            this.f31357D.putBoolean(f31338h, z);
        }

        /* renamed from: b */
        public void m4264b(boolean z) {
            this.f31357D.putBoolean(f31339i, z);
        }

        /* renamed from: e */
        public void m4259e(@ColorInt int i) {
            this.f31357D.putInt(f31340j, i);
        }

        /* renamed from: f */
        public void m4257f(@IntRange(from = 0) int i) {
            this.f31357D.putInt(f31341k, i);
        }

        /* renamed from: c */
        public void m4262c(boolean z) {
            this.f31357D.putBoolean(f31342l, z);
        }

        /* renamed from: g */
        public void m4256g(@IntRange(from = 0) int i) {
            this.f31357D.putInt(f31343m, i);
        }

        /* renamed from: h */
        public void m4255h(@IntRange(from = 0) int i) {
            this.f31357D.putInt(f31344n, i);
        }

        /* renamed from: i */
        public void m4254i(@ColorInt int i) {
            this.f31357D.putInt(f31345o, i);
        }

        /* renamed from: j */
        public void m4253j(@IntRange(from = 0) int i) {
            this.f31357D.putInt(f31346p, i);
        }

        /* renamed from: k */
        public void m4252k(@ColorInt int i) {
            this.f31357D.putInt(f31347q, i);
        }

        /* renamed from: l */
        public void m4251l(@ColorInt int i) {
            this.f31357D.putInt(f31348r, i);
        }

        /* renamed from: m */
        public void m4250m(@ColorInt int i) {
            this.f31357D.putInt(f31349s, i);
        }

        /* renamed from: n */
        public void m4249n(@ColorInt int i) {
            this.f31357D.putInt(f31350t, i);
        }

        /* renamed from: a */
        public void m4270a(@Nullable String str) {
            this.f31357D.putString(f31351u, str);
        }

        /* renamed from: o */
        public void m4248o(@DrawableRes int i) {
            this.f31357D.putInt(f31352v, i);
        }

        /* renamed from: p */
        public void m4247p(@DrawableRes int i) {
            this.f31357D.putInt(f31353w, i);
        }

        /* renamed from: q */
        public void m4246q(@ColorInt int i) {
            this.f31357D.putInt(f31354x, i);
        }

        /* renamed from: d */
        public void m4260d(boolean z) {
            this.f31357D.putBoolean(f31355y, z);
        }

        /* renamed from: e */
        public void m4258e(boolean z) {
            this.f31357D.putBoolean(f31356z, z);
        }

        /* renamed from: a */
        public void m4273a(int i, AspectRatio... aspectRatioArr) {
            if (i <= aspectRatioArr.length) {
                this.f31357D.putInt(f31328A, i);
                this.f31357D.putParcelableArrayList(f31329B, new ArrayList<>(Arrays.asList(aspectRatioArr)));
                return;
            }
            throw new IllegalArgumentException(String.format(Locale.US, "Index [selectedByDefault = %d] cannot be higher than aspect ratio options count [count = %d].", Integer.valueOf(i), Integer.valueOf(aspectRatioArr.length)));
        }

        /* renamed from: r */
        public void m4245r(@ColorInt int i) {
            this.f31357D.putInt(f31330C, i);
        }

        /* renamed from: a */
        public void m4278a(float f, float f2) {
            this.f31357D.putFloat(UCrop.f31321l, f);
            this.f31357D.putFloat(UCrop.f31322m, f2);
        }

        /* renamed from: b */
        public void m4266b() {
            this.f31357D.putFloat(UCrop.f31321l, 0.0f);
            this.f31357D.putFloat(UCrop.f31322m, 0.0f);
        }

        /* renamed from: a */
        public void m4276a(@IntRange(from = 10) int i, @IntRange(from = 10) int i2) {
            this.f31357D.putInt(UCrop.f31323n, i);
            this.f31357D.putInt(UCrop.f31324o, i2);
        }
    }
}
