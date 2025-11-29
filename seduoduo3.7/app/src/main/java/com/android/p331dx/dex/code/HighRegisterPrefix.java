package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.util.AnnotatedOutput;

/* renamed from: com.android.dx.dex.code.HighRegisterPrefix */
/* loaded from: classes.dex */
public final class HighRegisterPrefix extends VariableSizeInsn {

    /* renamed from: e */
    public SimpleInsn[] f9873e;

    public HighRegisterPrefix(SourcePosition sourcePosition, RegisterSpecList registerSpecList) {
        super(sourcePosition, registerSpecList);
        if (registerSpecList.size() != 0) {
            this.f9873e = null;
            return;
        }
        throw new IllegalArgumentException("registers.size() == 0");
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        return null;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public void mo34364a(AnnotatedOutput annotatedOutput) {
        m34505n();
        for (SimpleInsn simpleInsn : this.f9873e) {
            simpleInsn.mo34364a(annotatedOutput);
        }
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: b */
    public int mo34363b() {
        m34505n();
        int i = 0;
        for (SimpleInsn simpleInsn : this.f9873e) {
            i += simpleInsn.mo34363b();
        }
        return i;
    }

    /* renamed from: n */
    public final void m34505n() {
        if (this.f9873e == null) {
            RegisterSpecList j = m34527j();
            int size = j.size();
            this.f9873e = new SimpleInsn[size];
            int i = 0;
            for (int i2 = 0; i2 < size; i2++) {
                RegisterSpec registerSpec = j.get(i2);
                this.f9873e[i2] = m34506a(registerSpec, i);
                i += registerSpec.m33980a();
            }
        }
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new HighRegisterPrefix(m34528i(), registerSpecList);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34376a(boolean z) {
        RegisterSpecList j = m34527j();
        int size = j.size();
        StringBuilder sb = new StringBuilder(100);
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RegisterSpec registerSpec = j.get(i2);
            SimpleInsn a = m34506a(registerSpec, i);
            if (i2 != 0) {
                sb.append('\n');
            }
            sb.append(a.mo34376a(z));
            i += registerSpec.m33980a();
        }
        return sb.toString();
    }

    /* renamed from: a */
    public static SimpleInsn m34506a(RegisterSpec registerSpec, int i) {
        return DalvInsn.m34538a(SourcePosition.f10762a, RegisterSpec.m33978a(i, registerSpec.getType()), registerSpec);
    }
}
