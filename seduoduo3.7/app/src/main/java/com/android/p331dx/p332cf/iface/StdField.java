package com.android.p331dx.p332cf.iface;

import com.android.p331dx.p332cf.attrib.AttConstantValue;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.cst.TypedConstant;

/* renamed from: com.android.dx.cf.iface.StdField */
/* loaded from: classes.dex */
public final class StdField extends StdMember implements Field {
    public StdField(CstType cstType, int i, CstNat cstNat, AttributeList attributeList) {
        super(cstType, i, cstNat, attributeList);
    }

    @Override // com.android.p331dx.p332cf.iface.Field
    /* renamed from: f */
    public TypedConstant mo34647f() {
        AttConstantValue attConstantValue = (AttConstantValue) getAttributes().mo34648a("ConstantValue");
        if (attConstantValue == null) {
            return null;
        }
        return attConstantValue.m35036b();
    }
}
