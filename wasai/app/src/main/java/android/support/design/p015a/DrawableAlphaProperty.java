package android.support.design.p015a;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import com.tencent.imsdk.TIMImageElem;
import java.util.WeakHashMap;

/* renamed from: android.support.design.a.e */
/* loaded from: classes.dex */
public class DrawableAlphaProperty extends Property<Drawable, Integer> {

    /* renamed from: a */
    public static final Property<Drawable, Integer> f829a = new DrawableAlphaProperty();

    /* renamed from: b */
    private final WeakHashMap<Drawable, Integer> f830b = new WeakHashMap<>();

    private DrawableAlphaProperty() {
        super(Integer.class, "drawableAlphaCompat");
    }

    /* renamed from: a */
    public Integer get(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return Integer.valueOf(drawable.getAlpha());
        }
        if (this.f830b.containsKey(drawable)) {
            return this.f830b.get(drawable);
        }
        return Integer.valueOf((int) TIMImageElem.TIM_IMAGE_FORMAT_UNKNOWN);
    }

    /* renamed from: a */
    public void set(Drawable drawable, Integer num) {
        if (Build.VERSION.SDK_INT < 19) {
            this.f830b.put(drawable, num);
        }
        drawable.setAlpha(num.intValue());
    }
}
