package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.OddSpacer */
/* loaded from: classes.dex */
public final class OddSpacer extends VariableSizeInsn {
    public OddSpacer(SourcePosition sourcePosition) {
        super(sourcePosition, RegisterSpecList.f10535c);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        return null;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public void mo34364a(AnnotatedOutput annotatedOutput) {
        if (mo34363b() != 0) {
            annotatedOutput.writeShort(InsnFormat.m34503a(0, 0));
        }
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public int mo34363b() {
        return m34532e() & 1;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new OddSpacer(m34528i());
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34376a(boolean z) {
        if (mo34363b() == 0) {
            return null;
        }
        return "nop // spacer";
    }
}
