package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.annotation.Annotation;

/* renamed from: com.android.dx.rop.cst.CstAnnotation */
/* loaded from: classes.dex */
public final class CstAnnotation extends Constant {

    /* renamed from: a */
    public final Annotation f10769a;

    public CstAnnotation(Annotation annotation) {
        if (annotation != null) {
            annotation.m33271p();
            this.f10769a = annotation;
            return;
        }
        throw new NullPointerException("annotation == null");
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        return this.f10769a.compareTo(((CstAnnotation) constant).f10769a);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10769a.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CstAnnotation)) {
            return false;
        }
        return this.f10769a.equals(((CstAnnotation) obj).f10769a);
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "annotation";
    }

    public int hashCode() {
        return this.f10769a.hashCode();
    }

    /* renamed from: i */
    public Annotation m33842i() {
        return this.f10769a;
    }

    public String toString() {
        return this.f10769a.toString();
    }
}
