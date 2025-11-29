package com.android.p331dx.dex.file;

import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.rop.annotation.AnnotationsList;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstArray;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import java.util.ArrayList;

/* renamed from: com.android.dx.dex.file.ClassDefItem */
/* loaded from: classes.dex */
public final class ClassDefItem extends IndexedItem {

    /* renamed from: b */
    public final int f10004b;

    /* renamed from: c */
    public final CstType f10005c;

    /* renamed from: d */
    public TypeListItem f10006d;

    /* renamed from: e */
    public final CstString f10007e;

    /* renamed from: f */
    public final ClassDataItem f10008f;

    /* renamed from: g */
    public EncodedArrayItem f10009g;

    /* renamed from: h */
    public AnnotationsDirectoryItem f10010h;
    public final CstType thisClass;

    public ClassDefItem(CstType cstType, int i, CstType cstType2, TypeList typeList, CstString cstString) {
        if (cstType == null) {
            throw new NullPointerException("thisClass == null");
        } else if (typeList != null) {
            this.thisClass = cstType;
            this.f10004b = i;
            this.f10005c = cstType2;
            this.f10006d = typeList.size() == 0 ? null : new TypeListItem(typeList);
            this.f10007e = cstString;
            this.f10008f = new ClassDataItem(cstType);
            this.f10009g = null;
            this.f10010h = new AnnotationsDirectoryItem();
        } else {
            throw new NullPointerException("interfaces == null");
        }
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_CLASS_DEF_ITEM;
    }

    /* renamed from: b */
    public void m34294b(EncodedMethod encodedMethod) {
        this.f10008f.m34308b(encodedMethod);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public int mo34124d() {
        return 32;
    }

    /* renamed from: h */
    public TypeList m34292h() {
        TypeListItem typeListItem = this.f10006d;
        if (typeListItem == null) {
            return StdTypeList.f10859c;
        }
        return typeListItem.m34115i();
    }

    /* renamed from: i */
    public ArrayList<EncodedMethod> m34291i() {
        return this.f10008f.m34306i();
    }

    /* renamed from: j */
    public CstString m34290j() {
        return this.f10007e;
    }

    /* renamed from: k */
    public CstType m34289k() {
        return this.f10005c;
    }

    /* renamed from: p */
    public CstType m34288p() {
        return this.thisClass;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        TypeIdsSection q = dexFile.m34223q();
        MixedItemSection a = dexFile.m34248a();
        MixedItemSection s = dexFile.m34221s();
        MixedItemSection r = dexFile.m34222r();
        StringIdsSection p = dexFile.m34224p();
        q.m34120b(this.thisClass);
        if (!this.f10008f.m34304k()) {
            dexFile.m34237c().m34174a((OffsettedItem) this.f10008f);
            CstArray j = this.f10008f.m34305j();
            if (j != null) {
                this.f10009g = (EncodedArrayItem) a.m34172b((MixedItemSection) new EncodedArrayItem(j));
            }
        }
        CstType cstType = this.f10005c;
        if (cstType != null) {
            q.m34120b(cstType);
        }
        TypeListItem typeListItem = this.f10006d;
        if (typeListItem != null) {
            this.f10006d = (TypeListItem) r.m34172b((MixedItemSection) typeListItem);
        }
        CstString cstString = this.f10007e;
        if (cstString != null) {
            p.m34127b(cstString);
        }
        if (this.f10010h.m34328i()) {
            return;
        }
        if (this.f10010h.m34327j()) {
            this.f10010h = (AnnotationsDirectoryItem) s.m34172b((MixedItemSection) this.f10010h);
        } else {
            s.m34174a((OffsettedItem) this.f10010h);
        }
    }

    /* renamed from: b */
    public AnnotationsList m34293b(CstMethodRef cstMethodRef) {
        return this.f10010h.m34329b(cstMethodRef);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        boolean e = annotatedOutput.mo33334e();
        TypeIdsSection q = dexFile.m34223q();
        int a = q.m34122a(this.thisClass);
        CstType cstType = this.f10005c;
        int i = -1;
        int a2 = cstType == null ? -1 : q.m34122a(cstType);
        int c = OffsettedItem.m34166c(this.f10006d);
        int e2 = this.f10010h.m34328i() ? 0 : this.f10010h.m34165e();
        if (this.f10007e != null) {
            i = dexFile.m34224p().m34128a(this.f10007e);
        }
        int e3 = this.f10008f.m34304k() ? 0 : this.f10008f.m34165e();
        int c2 = OffsettedItem.m34166c(this.f10009g);
        if (e) {
            annotatedOutput.mo33342a(0, m34197g() + ' ' + this.thisClass.mo33264c());
            StringBuilder sb = new StringBuilder();
            sb.append("  class_idx:           ");
            sb.append(Hex.m33305h(a));
            annotatedOutput.mo33342a(4, sb.toString());
            annotatedOutput.mo33342a(4, "  access_flags:        " + AccessFlags.m34060a(this.f10004b));
            StringBuilder sb2 = new StringBuilder();
            sb2.append("  superclass_idx:      ");
            sb2.append(Hex.m33305h(a2));
            sb2.append(" // ");
            CstType cstType2 = this.f10005c;
            String str = "<none>";
            sb2.append(cstType2 == null ? str : cstType2.mo33264c());
            annotatedOutput.mo33342a(4, sb2.toString());
            annotatedOutput.mo33342a(4, "  interfaces_off:      " + Hex.m33305h(c));
            if (c != 0) {
                TypeList i2 = this.f10006d.m34115i();
                int size = i2.size();
                for (int i3 = 0; i3 < size; i3++) {
                    annotatedOutput.mo33342a(0, "    " + i2.getType(i3).mo33264c());
                }
            }
            StringBuilder sb3 = new StringBuilder();
            sb3.append("  source_file_idx:     ");
            sb3.append(Hex.m33305h(i));
            sb3.append(" // ");
            CstString cstString = this.f10007e;
            if (cstString != null) {
                str = cstString.mo33264c();
            }
            sb3.append(str);
            annotatedOutput.mo33342a(4, sb3.toString());
            annotatedOutput.mo33342a(4, "  annotations_off:     " + Hex.m33305h(e2));
            annotatedOutput.mo33342a(4, "  class_data_off:      " + Hex.m33305h(e3));
            annotatedOutput.mo33342a(4, "  static_values_off:   " + Hex.m33305h(c2));
        }
        annotatedOutput.writeInt(a);
        annotatedOutput.writeInt(this.f10004b);
        annotatedOutput.writeInt(a2);
        annotatedOutput.writeInt(c);
        annotatedOutput.writeInt(i);
        annotatedOutput.writeInt(e2);
        annotatedOutput.writeInt(e3);
        annotatedOutput.writeInt(c2);
    }

    /* renamed from: a */
    public void m34301a(EncodedField encodedField, Constant constant) {
        this.f10008f.m34310a(encodedField, constant);
    }

    /* renamed from: a */
    public void m34302a(EncodedField encodedField) {
        this.f10008f.m34311a(encodedField);
    }

    /* renamed from: a */
    public void m34300a(EncodedMethod encodedMethod) {
        this.f10008f.m34309a(encodedMethod);
    }

    /* renamed from: a */
    public void m34299a(Annotations annotations, DexFile dexFile) {
        this.f10010h.m34335a(annotations, dexFile);
    }

    /* renamed from: a */
    public void m34298a(CstFieldRef cstFieldRef, Annotations annotations, DexFile dexFile) {
        this.f10010h.m34334a(cstFieldRef, annotations, dexFile);
    }

    /* renamed from: a */
    public void m34296a(CstMethodRef cstMethodRef, Annotations annotations, DexFile dexFile) {
        this.f10010h.m34332a(cstMethodRef, annotations, dexFile);
    }

    /* renamed from: a */
    public void m34295a(CstMethodRef cstMethodRef, AnnotationsList annotationsList, DexFile dexFile) {
        this.f10010h.m34331a(cstMethodRef, annotationsList, dexFile);
    }

    /* renamed from: a */
    public Annotations m34297a(CstMethodRef cstMethodRef) {
        return this.f10010h.m34333a(cstMethodRef);
    }
}
