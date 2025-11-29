package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.TypeIdItem */
/* loaded from: classes.dex */
public final class TypeIdItem extends IdItem {
    public TypeIdItem(CstType cstType) {
        super(cstType);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_TYPE_ID_ITEM;
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public int mo34124d() {
        return 4;
    }

    @Override // com.android.p331dx.dex.file.IdItem, com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        dexFile.m34224p().m34127b(m34201h().m33761j());
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        CstString j = m34201h().m33761j();
        int a = dexFile.m34224p().m34128a(j);
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34197g() + ' ' + j.mo33264c());
            StringBuilder sb = new StringBuilder();
            sb.append("  descriptor_idx: ");
            sb.append(Hex.m33305h(a));
            annotatedOutput.mo33342a(4, sb.toString());
        }
        annotatedOutput.writeInt(a);
    }
}
