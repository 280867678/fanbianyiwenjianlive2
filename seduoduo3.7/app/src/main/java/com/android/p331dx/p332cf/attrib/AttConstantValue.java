package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.cst.CstDouble;
import com.android.p331dx.rop.cst.CstFloat;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstLong;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.TypedConstant;

/* renamed from: com.android.dx.cf.attrib.AttConstantValue */
/* loaded from: classes.dex */
public final class AttConstantValue extends BaseAttribute {

    /* renamed from: b */
    public final TypedConstant f9280b;

    public AttConstantValue(TypedConstant typedConstant) {
        super("ConstantValue");
        if ((typedConstant instanceof CstString) || (typedConstant instanceof CstInteger) || (typedConstant instanceof CstLong) || (typedConstant instanceof CstFloat) || (typedConstant instanceof CstDouble)) {
            this.f9280b = typedConstant;
        } else if (typedConstant == null) {
            throw new NullPointerException("constantValue == null");
        } else {
            throw new IllegalArgumentException("bad type for constantValue");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return 8;
    }

    /* renamed from: b */
    public TypedConstant m35036b() {
        return this.f9280b;
    }
}
