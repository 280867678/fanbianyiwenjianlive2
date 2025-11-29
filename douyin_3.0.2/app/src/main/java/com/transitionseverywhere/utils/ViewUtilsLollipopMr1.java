package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;
import android.transition.ChangeBounds;
import android.util.Property;
import android.view.View;

@TargetApi(22)
/* renamed from: com.transitionseverywhere.utils.p */
/* loaded from: classes2.dex */
class ViewUtilsLollipopMr1 extends C5846o {

    /* renamed from: c */
    private static final PointF f31163c = new PointF();

    /* renamed from: a */
    private static final Property<View, PointF> f31161a = m4456a("POSITION_PROPERTY");

    /* renamed from: b */
    private static final Property<View, PointF> f31162b = m4456a("BOTTOM_RIGHT_ONLY_PROPERTY");

    /* renamed from: a */
    private static Property<View, PointF> m4456a(String str) {
        Object a = ReflectionUtils.m4529a((Object) null, (Object) null, ReflectionUtils.m4531a(ChangeBounds.class, str));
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

    @Override // com.transitionseverywhere.utils.C5840n.C5841a
    /* renamed from: a */
    public void mo4457a(View view, int i, int i2, int i3, int i4) {
        if (f31161a == null || f31162b == null) {
            super.mo4457a(view, i, i2, i3, i4);
            return;
        }
        f31163c.set(i, i2);
        f31161a.set(view, f31163c);
        f31163c.set(i3, i4);
        f31162b.set(view, f31163c);
    }
}
