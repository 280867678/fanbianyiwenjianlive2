package e.v.g;

import android.annotation.TargetApi;
import android.graphics.PointF;
import android.transition.ChangeBounds;
import android.util.Property;
import android.view.View;

/* compiled from: ViewUtilsLollipopMr1.java */
@TargetApi(22)
/* loaded from: classes2.dex */
public class m extends l {

    /* renamed from: i  reason: collision with root package name */
    public static final PointF f14206i = new PointF();

    /* renamed from: g  reason: collision with root package name */
    public static final Property<View, PointF> f14204g = a("POSITION_PROPERTY");

    /* renamed from: h  reason: collision with root package name */
    public static final Property<View, PointF> f14205h = a("BOTTOM_RIGHT_ONLY_PROPERTY");

    public static Property<View, PointF> a(String str) {
        Object a2 = g.a((Object) null, (Object) null, g.a(ChangeBounds.class, str));
        if (!(a2 instanceof Property)) {
            return null;
        }
        Property<View, PointF> property = (Property) a2;
        try {
            property.set(null, new PointF());
            return property;
        } catch (NullPointerException unused) {
            return property;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // e.v.g.k.a
    public void a(View view, int i2, int i3, int i4, int i5) {
        if (f14204g == null || f14205h == null) {
            super.a(view, i2, i3, i4, i5);
            return;
        }
        f14206i.set(i2, i3);
        f14204g.set(view, f14206i);
        f14206i.set(i4, i5);
        f14205h.set(view, f14206i);
    }
}
