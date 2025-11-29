package com.android.p331dx.dex.file;

import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.AnnotationSetRefItem */
/* loaded from: classes.dex */
public final class AnnotationSetRefItem extends OffsettedItem {

    /* renamed from: e */
    public AnnotationSetItem f9970e;

    public AnnotationSetRefItem(AnnotationSetItem annotationSetItem) {
        super(4, 4);
        if (annotationSetItem != null) {
            this.f9970e = annotationSetItem;
            return;
        }
        throw new NullPointerException("annotations == null");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_ANNOTATION_SET_REF_ITEM;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int e = this.f9970e.m34165e();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(4, "  annotations_off: " + Hex.m33305h(e));
        }
        annotatedOutput.writeInt(e);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        return this.f9970e.mo34103h();
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        this.f9970e = (AnnotationSetItem) dexFile.m34221s().m34172b((MixedItemSection) this.f9970e);
    }
}
