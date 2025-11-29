package androidx.core.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.Build;
import android.view.PointerIcon;
import androidx.annotation.RestrictTo;

/* renamed from: androidx.core.view.aa */
/* loaded from: classes.dex */
public final class PointerIconCompat {

    /* renamed from: a */
    public static final int f5352a = 0;

    /* renamed from: b */
    public static final int f5353b = 1000;

    /* renamed from: c */
    public static final int f5354c = 1001;

    /* renamed from: d */
    public static final int f5355d = 1002;

    /* renamed from: e */
    public static final int f5356e = 1003;

    /* renamed from: f */
    public static final int f5357f = 1004;

    /* renamed from: g */
    public static final int f5358g = 1006;

    /* renamed from: h */
    public static final int f5359h = 1007;

    /* renamed from: i */
    public static final int f5360i = 1008;

    /* renamed from: j */
    public static final int f5361j = 1009;

    /* renamed from: k */
    public static final int f5362k = 1010;

    /* renamed from: l */
    public static final int f5363l = 1011;

    /* renamed from: m */
    public static final int f5364m = 1012;

    /* renamed from: n */
    public static final int f5365n = 1013;

    /* renamed from: o */
    public static final int f5366o = 1014;

    /* renamed from: p */
    public static final int f5367p = 1015;

    /* renamed from: q */
    public static final int f5368q = 1016;

    /* renamed from: r */
    public static final int f5369r = 1017;

    /* renamed from: s */
    public static final int f5370s = 1018;

    /* renamed from: t */
    public static final int f5371t = 1019;

    /* renamed from: u */
    public static final int f5372u = 1020;

    /* renamed from: v */
    public static final int f5373v = 1021;

    /* renamed from: w */
    public static final int f5374w = 1000;

    /* renamed from: x */
    private Object f5375x;

    private PointerIconCompat(Object obj) {
        this.f5375x = obj;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
    /* renamed from: a */
    public Object m38623a() {
        return this.f5375x;
    }

    /* renamed from: a */
    public static PointerIconCompat m38622a(Context context, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(PointerIcon.getSystemIcon(context, i));
        }
        return new PointerIconCompat(null);
    }

    /* renamed from: a */
    public static PointerIconCompat m38620a(Bitmap bitmap, float f, float f2) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(PointerIcon.create(bitmap, f, f2));
        }
        return new PointerIconCompat(null);
    }

    /* renamed from: a */
    public static PointerIconCompat m38621a(Resources resources, int i) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new PointerIconCompat(PointerIcon.load(resources, i));
        }
        return new PointerIconCompat(null);
    }
}
