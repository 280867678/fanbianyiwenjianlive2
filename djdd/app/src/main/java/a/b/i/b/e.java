package a.b.i.b;

import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Property;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.WeakHashMap;

/* compiled from: DrawableAlphaProperty.java */
/* loaded from: classes.dex */
public class e extends Property<Drawable, Integer> {
    public static final Property<Drawable, Integer> DRAWABLE_ALPHA_COMPAT = new e();

    /* renamed from: a  reason: collision with root package name */
    private final WeakHashMap<Drawable, Integer> f112a = new WeakHashMap<>();

    private e() {
        super(Integer.class, "drawableAlphaCompat");
    }

    /* renamed from: a */
    public Integer get(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 19) {
            return Integer.valueOf(drawable.getAlpha());
        }
        if (this.f112a.containsKey(drawable)) {
            return this.f112a.get(drawable);
        }
        return Integer.valueOf((int) ISdkLite.REGION_UNSET);
    }

    /* renamed from: a */
    public void set(Drawable drawable, Integer num) {
        if (Build.VERSION.SDK_INT < 19) {
            this.f112a.put(drawable, num);
        }
        drawable.setAlpha(num.intValue());
    }
}
