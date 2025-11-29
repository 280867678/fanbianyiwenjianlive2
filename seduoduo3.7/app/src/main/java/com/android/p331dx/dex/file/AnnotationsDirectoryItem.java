package com.android.p331dx.dex.file;

import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.rop.annotation.AnnotationsList;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* renamed from: com.android.dx.dex.file.AnnotationsDirectoryItem */
/* loaded from: classes.dex */
public final class AnnotationsDirectoryItem extends OffsettedItem {

    /* renamed from: e */
    public AnnotationSetItem f9982e = null;

    /* renamed from: f */
    public ArrayList<FieldAnnotationStruct> f9983f = null;

    /* renamed from: g */
    public ArrayList<MethodAnnotationStruct> f9984g = null;

    /* renamed from: h */
    public ArrayList<ParameterAnnotationStruct> f9985h = null;

    public AnnotationsDirectoryItem() {
        super(4, -1);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_ANNOTATIONS_DIRECTORY_ITEM;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public int mo34116b(OffsettedItem offsettedItem) {
        if (m34327j()) {
            return this.f9982e.compareTo(((AnnotationsDirectoryItem) offsettedItem).f9982e);
        }
        throw new UnsupportedOperationException("uninternable instance");
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        throw new RuntimeException("unsupported");
    }

    public int hashCode() {
        AnnotationSetItem annotationSetItem = this.f9982e;
        if (annotationSetItem == null) {
            return 0;
        }
        return annotationSetItem.hashCode();
    }

    /* renamed from: i */
    public boolean m34328i() {
        return this.f9982e == null && this.f9983f == null && this.f9984g == null && this.f9985h == null;
    }

    /* renamed from: j */
    public boolean m34327j() {
        return this.f9982e != null && this.f9983f == null && this.f9984g == null && this.f9985h == null;
    }

    /* renamed from: a */
    public void m34335a(Annotations annotations, DexFile dexFile) {
        if (annotations == null) {
            throw new NullPointerException("annotations == null");
        } else if (this.f9982e == null) {
            this.f9982e = new AnnotationSetItem(annotations, dexFile);
        } else {
            throw new UnsupportedOperationException("class annotations already set");
        }
    }

    /* renamed from: b */
    public AnnotationsList m34329b(CstMethodRef cstMethodRef) {
        ArrayList<ParameterAnnotationStruct> arrayList = this.f9985h;
        if (arrayList == null) {
            return null;
        }
        Iterator<ParameterAnnotationStruct> it = arrayList.iterator();
        while (it.hasNext()) {
            ParameterAnnotationStruct next = it.next();
            if (next.m34158h().equals(cstMethodRef)) {
                return next.m34162a();
            }
        }
        return null;
    }

    /* renamed from: a */
    public void m34334a(CstFieldRef cstFieldRef, Annotations annotations, DexFile dexFile) {
        if (this.f9983f == null) {
            this.f9983f = new ArrayList<>();
        }
        this.f9983f.add(new FieldAnnotationStruct(cstFieldRef, new AnnotationSetItem(annotations, dexFile)));
    }

    /* renamed from: a */
    public void m34332a(CstMethodRef cstMethodRef, Annotations annotations, DexFile dexFile) {
        if (this.f9984g == null) {
            this.f9984g = new ArrayList<>();
        }
        this.f9984g.add(new MethodAnnotationStruct(cstMethodRef, new AnnotationSetItem(annotations, dexFile)));
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        m34169a(((m34330a(this.f9983f) + m34330a(this.f9984g) + m34330a(this.f9985h)) * 8) + 16);
    }

    /* renamed from: a */
    public void m34331a(CstMethodRef cstMethodRef, AnnotationsList annotationsList, DexFile dexFile) {
        if (this.f9985h == null) {
            this.f9985h = new ArrayList<>();
        }
        this.f9985h.add(new ParameterAnnotationStruct(cstMethodRef, annotationsList, dexFile));
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        boolean e = annotatedOutput.mo33334e();
        int c = OffsettedItem.m34166c(this.f9982e);
        int a = m34330a(this.f9983f);
        int a2 = m34330a(this.f9984g);
        int a3 = m34330a(this.f9985h);
        if (e) {
            annotatedOutput.mo33342a(0, m34163g() + " annotations directory");
            annotatedOutput.mo33342a(4, "  class_annotations_off: " + Hex.m33305h(c));
            annotatedOutput.mo33342a(4, "  fields_size:           " + Hex.m33305h(a));
            annotatedOutput.mo33342a(4, "  methods_size:          " + Hex.m33305h(a2));
            annotatedOutput.mo33342a(4, "  parameters_size:       " + Hex.m33305h(a3));
        }
        annotatedOutput.writeInt(c);
        annotatedOutput.writeInt(a);
        annotatedOutput.writeInt(a2);
        annotatedOutput.writeInt(a3);
        if (a != 0) {
            Collections.sort(this.f9983f);
            if (e) {
                annotatedOutput.mo33342a(0, "  fields:");
            }
            Iterator<FieldAnnotationStruct> it = this.f9983f.iterator();
            while (it.hasNext()) {
                it.next().m34208a(dexFile, annotatedOutput);
            }
        }
        if (a2 != 0) {
            Collections.sort(this.f9984g);
            if (e) {
                annotatedOutput.mo33342a(0, "  methods:");
            }
            Iterator<MethodAnnotationStruct> it2 = this.f9984g.iterator();
            while (it2.hasNext()) {
                it2.next().m34188a(dexFile, annotatedOutput);
            }
        }
        if (a3 != 0) {
            Collections.sort(this.f9985h);
            if (e) {
                annotatedOutput.mo33342a(0, "  parameters:");
            }
            Iterator<ParameterAnnotationStruct> it3 = this.f9985h.iterator();
            while (it3.hasNext()) {
                it3.next().m34160a(dexFile, annotatedOutput);
            }
        }
    }

    /* renamed from: a */
    public Annotations m34333a(CstMethodRef cstMethodRef) {
        ArrayList<MethodAnnotationStruct> arrayList = this.f9984g;
        if (arrayList == null) {
            return null;
        }
        Iterator<MethodAnnotationStruct> it = arrayList.iterator();
        while (it.hasNext()) {
            MethodAnnotationStruct next = it.next();
            if (next.m34186h().equals(cstMethodRef)) {
                return next.m34190a();
            }
        }
        return null;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        MixedItemSection s = dexFile.m34221s();
        AnnotationSetItem annotationSetItem = this.f9982e;
        if (annotationSetItem != null) {
            this.f9982e = (AnnotationSetItem) s.m34172b((MixedItemSection) annotationSetItem);
        }
        ArrayList<FieldAnnotationStruct> arrayList = this.f9983f;
        if (arrayList != null) {
            Iterator<FieldAnnotationStruct> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().m34209a(dexFile);
            }
        }
        ArrayList<MethodAnnotationStruct> arrayList2 = this.f9984g;
        if (arrayList2 != null) {
            Iterator<MethodAnnotationStruct> it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                it2.next().m34189a(dexFile);
            }
        }
        ArrayList<ParameterAnnotationStruct> arrayList3 = this.f9985h;
        if (arrayList3 != null) {
            Iterator<ParameterAnnotationStruct> it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                it3.next().m34161a(dexFile);
            }
        }
    }

    /* renamed from: a */
    public static int m34330a(ArrayList<?> arrayList) {
        if (arrayList == null) {
            return 0;
        }
        return arrayList.size();
    }
}
