package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.cst.Constant;

/* renamed from: com.android.dx.cf.attrib.AttAnnotationDefault */
/* loaded from: classes.dex */
public final class AttAnnotationDefault extends BaseAttribute {

    /* renamed from: b */
    public final Constant f9271b;

    /* renamed from: c */
    public final int f9272c;

    public AttAnnotationDefault(Constant constant, int i) {
        super("AnnotationDefault");
        if (constant != null) {
            this.f9271b = constant;
            this.f9272c = i;
            return;
        }
        throw new NullPointerException("value == null");
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return this.f9272c + 6;
    }

    /* renamed from: b */
    public Constant m35043b() {
        return this.f9271b;
    }
}
