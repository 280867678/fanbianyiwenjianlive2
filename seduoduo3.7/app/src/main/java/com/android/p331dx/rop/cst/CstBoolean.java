package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import com.swift.sandhook.annotation.MethodReflectParams;

/* renamed from: com.android.dx.rop.cst.CstBoolean */
/* loaded from: classes.dex */
public final class CstBoolean extends CstLiteral32 {

    /* renamed from: b */
    public static final CstBoolean f10773b = new CstBoolean(false);

    /* renamed from: c */
    public static final CstBoolean f10774c = new CstBoolean(true);

    public CstBoolean(boolean z) {
        super(z ? 1 : 0);
    }

    /* renamed from: a */
    public static CstBoolean m33831a(boolean z) {
        return z ? f10774c : f10773b;
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return m33830r() ? "true" : "false";
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10898b;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return MethodReflectParams.BOOLEAN;
    }

    /* renamed from: r */
    public boolean m33830r() {
        return mo33800p() != 0;
    }

    public String toString() {
        return m33830r() ? "boolean{true}" : "boolean{false}";
    }

    /* renamed from: a */
    public static CstBoolean m33832a(int i) {
        if (i == 0) {
            return f10773b;
        }
        if (i == 1) {
            return f10774c;
        }
        throw new IllegalArgumentException("bogus value: " + i);
    }
}
