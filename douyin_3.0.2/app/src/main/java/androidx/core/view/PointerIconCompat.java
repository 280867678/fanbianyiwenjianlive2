package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.core.view.z */
/* loaded from: classes.dex */
public final class PointerIconCompat {

    /* renamed from: a */
    public static final int f4173a = 0;

    /* renamed from: b */
    public static final int f4174b = 1000;

    /* renamed from: c */
    public static final int f4175c = 1001;

    /* renamed from: d */
    public static final int f4176d = 1002;

    /* renamed from: e */
    public static final int f4177e = 1003;

    /* renamed from: f */
    public static final int f4178f = 1004;

    /* renamed from: g */
    public static final int f4179g = 1006;

    /* renamed from: h */
    public static final int f4180h = 1007;

    /* renamed from: i */
    public static final int f4181i = 1008;

    /* renamed from: j */
    public static final int f4182j = 1009;

    /* renamed from: k */
    public static final int f4183k = 1010;

    /* renamed from: l */
    public static final int f4184l = 1011;

    /* renamed from: m */
    public static final int f4185m = 1012;

    /* renamed from: n */
    public static final int f4186n = 1013;

    /* renamed from: o */
    public static final int f4187o = 1014;

    /* renamed from: p */
    public static final int f4188p = 1015;

    /* renamed from: q */
    public static final int f4189q = 1016;

    /* renamed from: r */
    public static final int f4190r = 1017;

    /* renamed from: s */
    public static final int f4191s = 1018;

    /* renamed from: t */
    public static final int f4192t = 1019;

    /* renamed from: u */
    public static final int f4193u = 1020;

    /* renamed from: v */
    public static final int f4194v = 1021;

    /* renamed from: w */
    public static final int f4195w = 1000;

    /* renamed from: x */
    private Object f4196x;

    private PointerIconCompat(Object obj) {
        this.f4196x = obj;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public Object m34612a() {
        return this.f4196x;
    }

    /* renamed from: a */
    public static PointerIconCompat m34611a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(PointerIcon.getSystemIcon(context, i));
        }
        return new PointerIconCompat(null);
    }

    /* renamed from: a */
    public static PointerIconCompat m34609a(Bitmap bitmap, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(PointerIcon.create(bitmap, f, f2));
        }
        return new PointerIconCompat(null);
    }

    /* renamed from: a */
    public static PointerIconCompat m34610a(Resources resources, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(PointerIcon.load(resources, i));
        }
        return new PointerIconCompat(null);
    }
}
