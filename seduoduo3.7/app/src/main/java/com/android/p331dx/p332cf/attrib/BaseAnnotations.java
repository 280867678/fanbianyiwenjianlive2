package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.util.MutabilityException;

/* renamed from: com.android.dx.cf.attrib.BaseAnnotations */
/* loaded from: classes.dex */
public abstract class BaseAnnotations extends BaseAttribute {

    /* renamed from: b */
    public final Annotations f9289b;

    /* renamed from: c */
    public final int f9290c;

    public BaseAnnotations(String str, Annotations annotations, int i) {
        super(str);
        try {
            if (!annotations.m33275h()) {
                this.f9289b = annotations;
                this.f9290c = i;
                return;
            }
            throw new MutabilityException("annotations.isMutable()");
        } catch (NullPointerException unused) {
            throw new NullPointerException("annotations == null");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public final int mo34655a() {
        return this.f9290c + 6;
    }

    /* renamed from: b */
    public final Annotations m35027b() {
        return this.f9289b;
    }
}
