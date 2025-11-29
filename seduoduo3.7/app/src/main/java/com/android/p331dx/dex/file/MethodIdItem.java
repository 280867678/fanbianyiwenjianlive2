package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstBaseMethodRef;

/* renamed from: com.android.dx.dex.file.MethodIdItem */
/* loaded from: classes.dex */
public final class MethodIdItem extends MemberIdItem {
    public MethodIdItem(CstBaseMethodRef cstBaseMethodRef) {
        super(cstBaseMethodRef);
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public ItemType mo34109a() {
        return ItemType.TYPE_METHOD_ID_ITEM;
    }

    @Override // com.android.p331dx.dex.file.MemberIdItem
    /* renamed from: b */
    public int mo34181b(DexFile dexFile) {
        return dexFile.m34227m().m34154a(m34179k().m33836k());
    }

    @Override // com.android.p331dx.dex.file.MemberIdItem
    /* renamed from: j */
    public String mo34180j() {
        return "proto_idx";
    }

    /* renamed from: k */
    public CstBaseMethodRef m34179k() {
        return (CstBaseMethodRef) m34192i();
    }

    @Override // com.android.p331dx.dex.file.MemberIdItem, com.android.p331dx.dex.file.IdItem, com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        super.mo34108a(dexFile);
        dexFile.m34227m().m34153b(m34179k().m33836k());
    }
}
