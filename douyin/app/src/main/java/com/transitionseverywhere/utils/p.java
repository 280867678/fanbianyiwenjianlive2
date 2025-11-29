package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;
import android.transition.ChangeBounds;
import android.util.Property;
import android.view.View;

/* compiled from: ViewUtilsLollipopMr1.java */
@TargetApi(22)
/* loaded from: classes2.dex */
class p extends o {
    private static final PointF m = new PointF();
    private static final Property<View, PointF> k = a("POSITION_PROPERTY");
    private static final Property<View, PointF> l = a("BOTTOM_RIGHT_ONLY_PROPERTY");

    private static Property<View, PointF> a(String str) {
        Object a2 = j.a((Object) null, (Object) null, j.a(ChangeBounds.class, str));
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

    @Override // com.transitionseverywhere.utils.n.a
    public void a(View view, int i, int i2, int i3, int i4) {
        if (k == null || l == null) {
            super.a(view, i, i2, i3, i4);
            return;
        }
        m.set(i, i2);
        k.set(view, m);
        m.set(i3, i4);
        l.set(view, m);
    }
}
