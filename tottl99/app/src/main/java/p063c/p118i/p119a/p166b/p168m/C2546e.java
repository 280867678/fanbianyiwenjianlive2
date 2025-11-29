package p063c.p118i.p119a.p166b.p168m;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import java.util.WeakHashMap;

/* renamed from: c.i.a.b.m.e */
/* loaded from: classes.dex */
public class C2546e extends Property<Drawable, Integer> {

    /* renamed from: a */
    public static final Property<Drawable, Integer> f11731a = new C2546e();

    /* renamed from: b */
    private final WeakHashMap<Drawable, Integer> f11732b = new WeakHashMap<>();

    private C2546e() {
        super(Integer.class, "drawableAlphaCompat");
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Integer get(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return Integer.valueOf(drawable.getAlpha());
        }
        if (!this.f11732b.containsKey(drawable)) {
            return 255;
        }
        return this.f11732b.get(drawable);
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(Drawable drawable, Integer num) {
        if (Build.VERSION.SDK_INT < 19) {
            this.f11732b.put(drawable, num);
        }
        drawable.setAlpha(num.intValue());
    }
}
