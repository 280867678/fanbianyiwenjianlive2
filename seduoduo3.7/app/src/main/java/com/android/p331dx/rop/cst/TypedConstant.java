package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.TypeBearer;

/* renamed from: com.android.dx.rop.cst.TypedConstant */
/* loaded from: classes.dex */
public abstract class TypedConstant extends Constant implements TypeBearer {
    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: d */
    public final int mo33709d() {
        return getType().mo33709d();
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: e */
    public final int mo33708e() {
        return getType().mo33708e();
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: f */
    public final TypeBearer mo33707f() {
        return this;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: g */
    public final boolean mo33706g() {
        return true;
    }
}
