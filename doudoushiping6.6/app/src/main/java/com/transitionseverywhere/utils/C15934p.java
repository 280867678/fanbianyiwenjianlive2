package com.transitionseverywhere.utils;

import android.annotation.TargetApi;
import android.graphics.PointF;
import android.transition.ChangeBounds;
import android.util.Property;
import android.view.View;

@TargetApi(22)
/* renamed from: com.transitionseverywhere.utils.p */
/* loaded from: classes5.dex */
class C15934p extends C15933o {

    /* renamed from: c */
    private static final PointF f49467c = new PointF();

    /* renamed from: a */
    private static final Property<View, PointF> f49465a = m24774a("POSITION_PROPERTY");

    /* renamed from: b */
    private static final Property<View, PointF> f49466b = m24774a("BOTTOM_RIGHT_ONLY_PROPERTY");

    /* renamed from: a */
    private static Property<View, PointF> m24774a(String str) {
        Object a = C15915j.m24847a((Object) null, (Object) null, C15915j.m24849a(ChangeBounds.class, str));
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

    @Override // com.transitionseverywhere.utils.C15927n.C15928a
    /* renamed from: a */
    public void mo24775a(View view, int i, int i2, int i3, int i4) {
        if (f49465a == null || f49466b == null) {
            super.mo24775a(view, i, i2, i3, i4);
            return;
        }
        f49467c.set(i, i2);
        f49465a.set(view, f49467c);
        f49467c.set(i3, i4);
        f49466b.set(view, f49467c);
    }
}
