package p063c.p120j.p121a.p168b.p170m;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import java.util.WeakHashMap;

/* renamed from: c.j.a.b.m.e */
/* loaded from: classes.dex */
public class C2588e extends Property<Drawable, Integer> {

    /* renamed from: a */
    public static final Property<Drawable, Integer> f11765a = new C2588e();

    /* renamed from: b */
    private final WeakHashMap<Drawable, Integer> f11766b = new WeakHashMap<>();

    private C2588e() {
        super(Integer.class, "drawableAlphaCompat");
    }

    @Override // android.util.Property
    /* renamed from: a */
    public Integer get(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return Integer.valueOf(drawable.getAlpha());
        }
        if (!this.f11766b.containsKey(drawable)) {
            return 255;
        }
        return this.f11766b.get(drawable);
    }

    @Override // android.util.Property
    /* renamed from: b */
    public void set(Drawable drawable, Integer num) {
        if (Build.VERSION.SDK_INT < 19) {
            this.f11766b.put(drawable, num);
        }
        drawable.setAlpha(num.intValue());
    }
}
