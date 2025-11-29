package com.android.p331dx.dex.file;

import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.ToHuman;

/* renamed from: com.android.dx.dex.file.MethodAnnotationStruct */
/* loaded from: classes.dex */
public final class MethodAnnotationStruct implements ToHuman, Comparable<MethodAnnotationStruct> {

    /* renamed from: a */
    public final CstMethodRef f10111a;

    /* renamed from: b */
    public AnnotationSetItem f10112b;

    public MethodAnnotationStruct(CstMethodRef cstMethodRef, AnnotationSetItem annotationSetItem) {
        if (cstMethodRef == null) {
            throw new NullPointerException("method == null");
        } else if (annotationSetItem != null) {
            this.f10111a = cstMethodRef;
            this.f10112b = annotationSetItem;
        } else {
            throw new NullPointerException("annotations == null");
        }
    }

    /* renamed from: a */
    public int compareTo(MethodAnnotationStruct methodAnnotationStruct) {
        return this.f10111a.compareTo(methodAnnotationStruct.f10111a);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10111a.mo33264c() + ": " + this.f10112b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MethodAnnotationStruct)) {
            return false;
        }
        return this.f10111a.equals(((MethodAnnotationStruct) obj).f10111a);
    }

    /* renamed from: h */
    public CstMethodRef m34186h() {
        return this.f10111a;
    }

    public int hashCode() {
        return this.f10111a.hashCode();
    }

    /* renamed from: a */
    public void m34189a(DexFile dexFile) {
        MethodIdsSection l = dexFile.m34228l();
        MixedItemSection s = dexFile.m34221s();
        l.m34176b(this.f10111a);
        this.f10112b = (AnnotationSetItem) s.m34172b((MixedItemSection) this.f10112b);
    }

    /* renamed from: a */
    public void m34188a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int a = dexFile.m34228l().m34177a((CstBaseMethodRef) this.f10111a);
        int e = this.f10112b.m34165e();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, "    " + this.f10111a.mo33264c());
            annotatedOutput.mo33342a(4, "      method_idx:      " + Hex.m33305h(a));
            annotatedOutput.mo33342a(4, "      annotations_off: " + Hex.m33305h(e));
        }
        annotatedOutput.writeInt(a);
        annotatedOutput.writeInt(e);
    }

    /* renamed from: a */
    public Annotations m34190a() {
        return this.f10112b.m34345i();
    }
}
