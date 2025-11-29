package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstCallSite;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.CallSiteIdItem */
/* loaded from: classes.dex */
public final class CallSiteIdItem extends IndexedItem implements Comparable {

    /* renamed from: b */
    public final CstCallSiteRef f9986b;

    /* renamed from: c */
    public CallSiteItem f9987c = null;

    public CallSiteIdItem(CstCallSiteRef cstCallSiteRef) {
        this.f9986b = cstCallSiteRef;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_CALL_SITE_ID_ITEM;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return this.f9986b.compareTo(((CallSiteIdItem) obj).f9986b);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public int mo34124d() {
        return 4;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        CstCallSite i = this.f9986b.m33826i();
        CallSiteIdsSection b = dexFile.m34240b();
        CallSiteItem a = b.m34325a(i);
        if (a == null) {
            MixedItemSection a2 = dexFile.m34248a();
            a = new CallSiteItem(i);
            a2.m34174a((OffsettedItem) a);
            b.m34324a(i, a);
        }
        this.f9987c = a;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        int e = this.f9987c.m34165e();
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34197g() + ' ' + this.f9986b.toString());
            StringBuilder sb = new StringBuilder();
            sb.append("call_site_off: ");
            sb.append(Hex.m33305h(e));
            annotatedOutput.mo33342a(4, sb.toString());
        }
        annotatedOutput.writeInt(e);
    }
}
