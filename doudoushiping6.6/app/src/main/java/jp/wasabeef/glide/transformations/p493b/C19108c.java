package jp.wasabeef.glide.transformations.p493b;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;

/* renamed from: jp.wasabeef.glide.transformations.b.c */
/* loaded from: classes.dex */
public final class C19108c {
    private C19108c() {
    }

    /* renamed from: a */
    public static Drawable m14594a(Context context, int i) {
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
