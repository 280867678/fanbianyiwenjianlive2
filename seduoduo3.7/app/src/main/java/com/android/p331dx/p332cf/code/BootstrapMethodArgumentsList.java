package com.android.p331dx.p332cf.code;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstDouble;
import com.android.p331dx.rop.cst.CstFloat;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstLong;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.util.FixedSizeList;

/* renamed from: com.android.dx.cf.code.BootstrapMethodArgumentsList */
/* loaded from: classes.dex */
public class BootstrapMethodArgumentsList extends FixedSizeList {
    public BootstrapMethodArgumentsList(int i) {
        super(i);
    }

    /* renamed from: a */
    public void m34996a(int i, Constant constant) {
        if ((constant instanceof CstString) || (constant instanceof CstType) || (constant instanceof CstInteger) || (constant instanceof CstLong) || (constant instanceof CstFloat) || (constant instanceof CstDouble) || (constant instanceof CstMethodHandle) || (constant instanceof CstProtoRef)) {
            m33322a(i, (Object) constant);
            return;
        }
        Class<?> cls = constant.getClass();
        throw new IllegalArgumentException("bad type for bootstrap argument: " + cls);
    }

    public Constant get(int i) {
        return (Constant) m33318c(i);
    }
}
