package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.ToHuman;

/* renamed from: com.android.dx.dex.file.FieldAnnotationStruct */
/* loaded from: classes.dex */
public final class FieldAnnotationStruct implements ToHuman, Comparable<FieldAnnotationStruct> {

    /* renamed from: a */
    public final CstFieldRef f10071a;

    /* renamed from: b */
    public AnnotationSetItem f10072b;

    public FieldAnnotationStruct(CstFieldRef cstFieldRef, AnnotationSetItem annotationSetItem) {
        if (cstFieldRef == null) {
            throw new NullPointerException("field == null");
        } else if (annotationSetItem != null) {
            this.f10071a = cstFieldRef;
            this.f10072b = annotationSetItem;
        } else {
            throw new NullPointerException("annotations == null");
        }
    }

    /* renamed from: a */
    public int compareTo(FieldAnnotationStruct fieldAnnotationStruct) {
        return this.f10071a.compareTo(fieldAnnotationStruct.f10071a);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10071a.mo33264c() + ": " + this.f10072b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof FieldAnnotationStruct)) {
            return false;
        }
        return this.f10071a.equals(((FieldAnnotationStruct) obj).f10071a);
    }

    public int hashCode() {
        return this.f10071a.hashCode();
    }

    /* renamed from: a */
    public void m34209a(DexFile dexFile) {
        FieldIdsSection f = dexFile.m34234f();
        MixedItemSection s = dexFile.m34221s();
        f.m34203b(this.f10071a);
        this.f10072b = (AnnotationSetItem) s.m34172b((MixedItemSection) this.f10072b);
    }

    /* renamed from: a */
    public void m34208a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int a = dexFile.m34234f().m34204a(this.f10071a);
        int e = this.f10072b.m34165e();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, "    " + this.f10071a.mo33264c());
            annotatedOutput.mo33342a(4, "      field_idx:       " + Hex.m33305h(a));
            annotatedOutput.mo33342a(4, "      annotations_off: " + Hex.m33305h(e));
        }
        annotatedOutput.writeInt(a);
        annotatedOutput.writeInt(e);
    }
}
