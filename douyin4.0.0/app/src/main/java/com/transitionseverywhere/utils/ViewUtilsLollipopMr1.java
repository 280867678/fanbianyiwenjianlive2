package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;
import android.transition.ChangeBounds;
import android.util.Property;
import android.view.View;

@TargetApi(22)
/* renamed from: com.transitionseverywhere.utils.p */
/* loaded from: classes2.dex */
class ViewUtilsLollipopMr1 extends C6918o {

    /* renamed from: c */
    private static final PointF f34796c = new PointF();

    /* renamed from: a */
    private static final Property<View, PointF> f34794a = m4372a("POSITION_PROPERTY");

    /* renamed from: b */
    private static final Property<View, PointF> f34795b = m4372a("BOTTOM_RIGHT_ONLY_PROPERTY");

    /* renamed from: a */
    private static Property<View, PointF> m4372a(String str) {
        Object a = ReflectionUtils.m4445a((Object) null, (Object) null, ReflectionUtils.m4447a(ChangeBounds.class, str));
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

    @Override // com.transitionseverywhere.utils.C6912n.C6913a
    /* renamed from: a */
    public void mo4373a(View view, int i, int i2, int i3, int i4) {
        if (f34794a == null || f34795b == null) {
            super.mo4373a(view, i, i2, i3, i4);
            return;
        }
        f34796c.set(i, i2);
        f34794a.set(view, f34796c);
        f34796c.set(i3, i4);
        f34795b.set(view, f34796c);
    }
}
