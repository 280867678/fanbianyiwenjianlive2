package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstArray;
import com.android.p331dx.rop.cst.CstCallSite;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.ByteArrayAnnotatedOutput;

/* renamed from: com.android.dx.dex.file.CallSiteItem */
/* loaded from: classes.dex */
public final class CallSiteItem extends OffsettedItem {

    /* renamed from: e */
    public final CstCallSite f9990e;

    /* renamed from: f */
    public byte[] f9991f;

    public CallSiteItem(CstCallSite cstCallSite) {
        super(1, m34322a(cstCallSite));
        this.f9990e = cstCallSite;
    }

    /* renamed from: a */
    public static int m34322a(CstCallSite cstCallSite) {
        return -1;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_ENCODED_ARRAY_ITEM;
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34105b(Section section, int i) {
        ByteArrayAnnotatedOutput byteArrayAnnotatedOutput = new ByteArrayAnnotatedOutput();
        new ValueEncoder(section.m34148b(), byteArrayAnnotatedOutput).m34096a((CstArray) this.f9990e, true);
        this.f9991f = byteArrayAnnotatedOutput.m33328i();
        m34169a(this.f9991f.length);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: h */
    public String mo34103h() {
        return this.f9990e.mo33264c();
    }

    public String toString() {
        return this.f9990e.toString();
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        ValueEncoder.m34099a(dexFile, this.f9990e);
    }

    @Override // com.android.p331dx.dex.file.OffsettedItem
    /* renamed from: b */
    public void mo34106b(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34163g() + " call site");
            new ValueEncoder(dexFile, annotatedOutput).m34096a((CstArray) this.f9990e, true);
            return;
        }
        annotatedOutput.write(this.f9991f);
    }
}
