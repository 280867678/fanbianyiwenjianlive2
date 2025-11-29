package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.annotation.AnnotationsList;
import com.android.p331dx.util.MutabilityException;

/* renamed from: com.android.dx.cf.attrib.BaseParameterAnnotations */
/* loaded from: classes.dex */
public abstract class BaseParameterAnnotations extends BaseAttribute {

    /* renamed from: b */
    public final AnnotationsList f9293b;

    /* renamed from: c */
    public final int f9294c;

    public BaseParameterAnnotations(String str, AnnotationsList annotationsList, int i) {
        super(str);
        try {
            if (!annotationsList.m33275h()) {
                this.f9293b = annotationsList;
                this.f9294c = i;
                return;
            }
            throw new MutabilityException("parameterAnnotations.isMutable()");
        } catch (NullPointerException unused) {
            throw new NullPointerException("parameterAnnotations == null");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public final int mo34655a() {
        return this.f9294c + 6;
    }

    /* renamed from: b */
    public final AnnotationsList m35025b() {
        return this.f9293b;
    }
}
