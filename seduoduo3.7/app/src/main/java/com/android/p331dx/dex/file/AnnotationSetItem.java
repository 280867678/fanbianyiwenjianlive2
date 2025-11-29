package com.android.p331dx.dex.file;

import com.android.p331dx.rop.annotation.Annotation;
import com.android.p331dx.rop.annotation.Annotations;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.AnnotationSetItem */
/* loaded from: classes.dex */
public final class AnnotationSetItem extends OffsettedItem {

    /* renamed from: e */
    public final Annotations f9968e;

    /* renamed from: f */
    public final AnnotationItem[] f9969f;

    public AnnotationSetItem(Annotations annotations, DexFile dexFile) {
        super(4, m34346a(annotations));
        this.f9968e = annotations;
        this.f9969f = new AnnotationItem[annotations.size()];
        int i = 0;
        for (Annotation annotation : annotations.m34066q()) {
            this.f9969f[i] = new AnnotationItem(annotation, dexFile);
            i++;
        }
    }

    /* renamed from: a */
    public static int m34346a(Annotations annotations) {
        try {
            return (annotations.size() * 4) + 4;
        } catch (NullPointerException unused) {
            throw new NullPointerException("list == null");
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public int mo34116b(OffsettedItem offsettedItem) {
        return this.f9968e.compareTo(((AnnotationSetItem) offsettedItem).f9968e);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        return this.f9968e.toString();
    }

    public int hashCode() {
        return this.f9968e.hashCode();
    }

    /* renamed from: i */
    public Annotations m34345i() {
        return this.f9968e;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_ANNOTATION_SET_ITEM;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        AnnotationItem.m34348a(this.f9969f);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        MixedItemSection a = dexFile.m34248a();
        int length = this.f9969f.length;
        for (int i = 0; i < length; i++) {
            AnnotationItem[] annotationItemArr = this.f9969f;
            annotationItemArr[i] = (AnnotationItem) a.m34172b((MixedItemSection) annotationItemArr[i]);
        }
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        boolean e = annotatedOutput.mo33334e();
        int length = this.f9969f.length;
        if (e) {
            annotatedOutput.mo33342a(0, m34163g() + " annotation set");
            annotatedOutput.mo33342a(4, "  size: " + Hex.m33305h(length));
        }
        annotatedOutput.writeInt(length);
        for (int i = 0; i < length; i++) {
            int e2 = this.f9969f[i].m34165e();
            if (e) {
                annotatedOutput.mo33342a(4, "  entries[" + Integer.toHexString(i) + "]: " + Hex.m33305h(e2));
                this.f9969f[i].m34349a(annotatedOutput, "    ");
            }
            annotatedOutput.writeInt(e2);
        }
    }
}
