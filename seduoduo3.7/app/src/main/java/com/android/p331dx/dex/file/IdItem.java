package com.android.p331dx.dex.file;

import com.android.p331dx.rop.cst.CstType;

/* renamed from: com.android.dx.dex.file.IdItem */
/* loaded from: classes.dex */
public abstract class IdItem extends IndexedItem {

    /* renamed from: b */
    public final CstType f10075b;

    public IdItem(CstType cstType) {
        if (cstType != null) {
            this.f10075b = cstType;
            return;
        }
        throw new NullPointerException("type == null");
    }

    @Override // com.android.p331dx.dex.file.Item
    /* renamed from: a */
    public void mo34108a(DexFile dexFile) {
        dexFile.m34223q().m34120b(this.f10075b);
    }

    /* renamed from: h */
    public final CstType m34201h() {
        return this.f10075b;
    }
}
