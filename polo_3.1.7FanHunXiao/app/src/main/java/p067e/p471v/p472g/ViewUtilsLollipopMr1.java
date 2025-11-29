package p067e.p471v.p472g;

import android.annotation.TargetApi;
import android.graphics.PointF;
import android.transition.ChangeBounds;
import android.util.Property;
import android.view.View;

@TargetApi(22)
/* renamed from: e.v.g.m */
/* loaded from: classes2.dex */
public class ViewUtilsLollipopMr1 extends ViewUtilsLollipop {

    /* renamed from: i */
    public static final PointF f20469i = new PointF();

    /* renamed from: g */
    public static final Property<View, PointF> f20467g = m840a("POSITION_PROPERTY");

    /* renamed from: h */
    public static final Property<View, PointF> f20468h = m840a("BOTTOM_RIGHT_ONLY_PROPERTY");

    /* renamed from: a */
    public static Property<View, PointF> m840a(String str) {
        Object a = ReflectionUtils.m887a((Object) null, (Object) null, ReflectionUtils.m889a(ChangeBounds.class, str));
        if (!(a instanceof Property)) {
            return null;
        }
        Property<View, PointF> property = (Property) a;
        try {
            property.set(null, new PointF());
            return property;
        } catch (NullPointerException unused) {
            return property;
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p067e.p471v.p472g.ViewUtils.C6097a
    /* renamed from: a */
    public void mo841a(View view, int i, int i2, int i3, int i4) {
        if (f20467g == null || f20468h == null) {
            super.mo841a(view, i, i2, i3, i4);
            return;
        }
        f20469i.set(i, i2);
        f20467g.set(view, f20469i);
        f20469i.set(i3, i4);
        f20468h.set(view, f20469i);
    }
}
