package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstFieldRef;

/* renamed from: com.android.dx.dex.file.FieldIdItem */
/* loaded from: classes.dex */
public final class FieldIdItem extends MemberIdItem {
    public FieldIdItem(CstFieldRef cstFieldRef) {
        super(cstFieldRef);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_FIELD_ID_ITEM;
    }

    @Override // com.android.p331dx.dex.file.MemberIdItem
    /* renamed from: b */
    public int mo34181b(DexFile dexFile) {
        return dexFile.m34223q().m34121a(m34206k().getType());
    }

    @Override // com.android.p331dx.dex.file.MemberIdItem
    /* renamed from: j */
    public String mo34180j() {
        return "type_idx";
    }

    /* renamed from: k */
    public CstFieldRef m34206k() {
        return (CstFieldRef) m34192i();
    }

    @Override // com.android.p331dx.dex.file.MemberIdItem, com.android.p331dx.dex.file.IdItem, com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        super.mo34108a(dexFile);
        dexFile.m34223q().m34119b(m34206k().getType());
    }
}
