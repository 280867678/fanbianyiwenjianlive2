package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstArray;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.ByteArrayAnnotatedOutput;

/* renamed from: com.android.dx.dex.file.EncodedArrayItem */
/* loaded from: classes.dex */
public final class EncodedArrayItem extends OffsettedItem {

    /* renamed from: e */
    public final CstArray f10065e;

    /* renamed from: f */
    public byte[] f10066f;

    public EncodedArrayItem(CstArray cstArray) {
        super(1, -1);
        if (cstArray != null) {
            this.f10065e = cstArray;
            this.f10066f = null;
            return;
        }
        throw new NullPointerException("array == null");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_ENCODED_ARRAY_ITEM;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public int mo34116b(OffsettedItem offsettedItem) {
        return this.f10065e.compareTo(((EncodedArrayItem) offsettedItem).f10065e);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        return this.f10065e.mo33264c();
    }

    public int hashCode() {
        return this.f10065e.hashCode();
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        ValueEncoder.m34099a(dexFile, this.f10065e);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput();
        new ValueEncoder(section.m34148b(), byteArrayAnnotatedOutput).m34096a(this.f10065e, false);
        this.f10066f = byteArrayAnnotatedOutput.m33328i();
        m34169a(this.f10066f.length);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34163g() + " encoded array");
            new ValueEncoder(dexFile, annotatedOutput).m34096a(this.f10065e, true);
            return;
        }
        annotatedOutput.write(this.f10066f);
    }
}
