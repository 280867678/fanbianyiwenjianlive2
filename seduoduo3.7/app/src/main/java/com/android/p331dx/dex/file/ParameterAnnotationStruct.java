package com.android.p331dx.dex.file;

import com.android.p331dx.rop.annotation.AnnotationsList;
import com.android.p331dx.rop.cst.CstBaseMethodRef;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.ToHuman;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.file.ParameterAnnotationStruct */
/* loaded from: classes.dex */
public final class ParameterAnnotationStruct implements ToHuman, Comparable<ParameterAnnotationStruct> {

    /* renamed from: a */
    public final CstMethodRef f10131a;

    /* renamed from: b */
    public final AnnotationsList f10132b;

    /* renamed from: c */
    public final UniformListItem<AnnotationSetRefItem> f10133c;

    public ParameterAnnotationStruct(CstMethodRef cstMethodRef, AnnotationsList annotationsList, DexFile dexFile) {
        if (cstMethodRef == null) {
            throw new NullPointerException("method == null");
        } else if (annotationsList != null) {
            this.f10131a = cstMethodRef;
            this.f10132b = annotationsList;
            int size = annotationsList.size();
            ArrayList arrayList = new ArrayList(size);
            for (int i = 0; i < size; i++) {
                arrayList.add(new AnnotationSetRefItem(new AnnotationSetItem(annotationsList.get(i), dexFile)));
            }
            this.f10133c = new UniformListItem<>(ItemType.TYPE_ANNOTATION_SET_REF_LIST, arrayList);
        } else {
            throw new NullPointerException("annotationsList == null");
        }
    }

    /* renamed from: a */
    public int compareTo(ParameterAnnotationStruct parameterAnnotationStruct) {
        return this.f10131a.compareTo(parameterAnnotationStruct.f10131a);
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f10131a.mo33264c());
        sb.append(": ");
        boolean z = true;
        for (AnnotationSetRefItem annotationSetRefItem : this.f10133c.m34102i()) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(annotationSetRefItem.mo34103h());
        }
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ParameterAnnotationStruct)) {
            return false;
        }
        return this.f10131a.equals(((ParameterAnnotationStruct) obj).f10131a);
    }

    /* renamed from: h */
    public CstMethodRef m34158h() {
        return this.f10131a;
    }

    public int hashCode() {
        return this.f10131a.hashCode();
    }

    /* renamed from: a */
    public void m34161a(DexFile dexFile) {
        MethodIdsSection l = dexFile.m34228l();
        MixedItemSection s = dexFile.m34221s();
        l.m34176b(this.f10131a);
        s.m34174a((OffsettedItem) this.f10133c);
    }

    /* renamed from: a */
    public void m34160a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int a = dexFile.m34228l().m34177a((CstBaseMethodRef) this.f10131a);
        int e = this.f10133c.m34165e();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, "    " + this.f10131a.mo33264c());
            annotatedOutput.mo33342a(4, "      method_idx:      " + Hex.m33305h(a));
            annotatedOutput.mo33342a(4, "      annotations_off: " + Hex.m33305h(e));
        }
        annotatedOutput.writeInt(a);
        annotatedOutput.writeInt(e);
    }

    /* renamed from: a */
    public AnnotationsList m34162a() {
        return this.f10132b;
    }
}
