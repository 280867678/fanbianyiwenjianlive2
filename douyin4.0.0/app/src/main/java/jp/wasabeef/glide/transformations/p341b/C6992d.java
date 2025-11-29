package jp.wasabeef.glide.transformations.p341b;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* compiled from: Utils.java */
/* renamed from: jp.wasabeef.glide.transformations.b.d */
/* loaded from: classes2.dex */
public final class C6992d {
    private C6992d() {
    }

    /* renamed from: a */
    public static Drawable m3944a(Context context, int i) {
        Drawable drawable;
        if (Build.VERSION.SDK_INT >= 21) {
            drawable = context.getDrawable(i);
        } else {
            drawable = context.getResources().getDrawable(i);
        }
        if (drawable != null) {
            return drawable;
        }
        throw new IllegalArgumentException("maskId is invalid");
    }
}
