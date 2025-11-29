package com.google.android.material.p202a;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import java.util.WeakHashMap;

/* renamed from: com.google.android.material.a.e */
/* loaded from: classes.dex */
public class DrawableAlphaProperty extends Property<Drawable, Integer> {

    /* renamed from: a */
    public static final Property<Drawable, Integer> f21684a = new DrawableAlphaProperty();

    /* renamed from: b */
    private final WeakHashMap<Drawable, Integer> f21685b = new WeakHashMap<>();

    private DrawableAlphaProperty() {
        super(Integer.class, "drawableAlphaCompat");
    }

    /* renamed from: a */
    public Integer get(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return Integer.valueOf(drawable.getAlpha());
        }
        if (this.f21685b.containsKey(drawable)) {
            return this.f21685b.get(drawable);
        }
        return 255;
    }

    /* renamed from: a */
    public void set(Drawable drawable, Integer num) {
        if (Build.VERSION.SDK_INT < 19) {
            this.f21685b.put(drawable, num);
        }
        drawable.setAlpha(num.intValue());
    }
}
