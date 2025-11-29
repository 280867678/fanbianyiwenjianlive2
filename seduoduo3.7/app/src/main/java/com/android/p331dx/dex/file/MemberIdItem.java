package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstMemberRef;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.file.MemberIdItem */
/* loaded from: classes.dex */
public abstract class MemberIdItem extends IdItem {

    /* renamed from: c */
    public final CstMemberRef f10110c;

    public MemberIdItem(CstMemberRef cstMemberRef) {
        super(cstMemberRef.m33796i());
        this.f10110c = cstMemberRef;
    }

    @Override // com.android.p331dx.dex.file.IdItem, com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        super.mo34108a(dexFile);
        dexFile.m34224p().m34127b(m34192i().m33795j().m33784k());
    }

    /* renamed from: b */
    public abstract int mo34181b(DexFile dexFile);

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: d */
    public int mo34124d() {
        return 8;
    }

    /* renamed from: i */
    public final CstMemberRef m34192i() {
        return this.f10110c;
    }

    /* renamed from: j */
    public abstract String mo34180j();

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public final void mo34125a(DexFile dexFile, AnnotatedOutput annotatedOutput) {
        TypeIdsSection q = dexFile.m34223q();
        StringIdsSection p = dexFile.m34224p();
        CstNat j = this.f10110c.m33795j();
        int a = q.m34122a(m34201h());
        int a2 = p.m34128a(j.m33784k());
        int b = mo34181b(dexFile);
        if (annotatedOutput.mo33334e()) {
            annotatedOutput.mo33342a(0, m34197g() + ' ' + this.f10110c.mo33264c());
            StringBuilder sb = new StringBuilder();
            sb.append("  class_idx: ");
            sb.append(Hex.m33308e(a));
            annotatedOutput.mo33342a(2, sb.toString());
            annotatedOutput.mo33342a(2, String.format("  %-10s %s", mo34180j() + ':', Hex.m33308e(b)));
            annotatedOutput.mo33342a(4, "  name_idx:  " + Hex.m33305h(a2));
        }
        annotatedOutput.writeShort(a);
        annotatedOutput.writeShort(b);
        annotatedOutput.writeInt(a2);
    }
}
