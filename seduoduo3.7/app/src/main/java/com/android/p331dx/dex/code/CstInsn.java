package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.code.CstInsn */
/* loaded from: classes.dex */
public final class CstInsn extends FixedSizeInsn {

    /* renamed from: e */
    public final Constant f9627e;

    /* renamed from: f */
    public int f9628f;

    /* renamed from: g */
    public int f9629g;

    public CstInsn(Dop dop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, Constant constant) {
        super(dop, sourcePosition, registerSpecList);
        if (constant != null) {
            this.f9627e = constant;
            this.f9628f = -1;
            this.f9629g = -1;
            return;
        }
        throw new NullPointerException("constant == null");
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34365a(Dop dop) {
        CstInsn cstInsn = new CstInsn(dop, m34528i(), m34527j(), this.f9627e);
        int i = this.f9628f;
        if (i >= 0) {
            cstInsn.m34554d(i);
        }
        int i2 = this.f9629g;
        if (i2 >= 0) {
            cstInsn.m34555c(i2);
        }
        return cstInsn;
    }

    /* renamed from: c */
    public void m34555c(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("index < 0");
        } else if (this.f9629g < 0) {
            this.f9629g = i;
        } else {
            throw new IllegalStateException("class index already set");
        }
    }

    /* renamed from: d */
    public void m34554d(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("index < 0");
        } else if (this.f9628f < 0) {
            this.f9628f = i;
        } else {
            throw new IllegalStateException("index already set");
        }
    }

    /* renamed from: n */
    public Constant m34553n() {
        return this.f9627e;
    }

    /* renamed from: o */
    public int m34552o() {
        int i = this.f9628f;
        if (i >= 0) {
            return i;
        }
        throw new IllegalStateException("index not yet set for " + this.f9627e);
    }

    /* renamed from: p */
    public boolean m34551p() {
        return this.f9628f >= 0;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: c */
    public String mo34450c() {
        if (!m34551p()) {
            return "";
        }
        StringBuilder sb = new StringBuilder(20);
        sb.append(m34553n().mo33763h());
        sb.append('@');
        int i = this.f9628f;
        if (i < 65536) {
            sb.append(Hex.m33308e(i));
        } else {
            sb.append(Hex.m33305h(i));
        }
        return sb.toString();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: d */
    public String mo34448d() {
        Constant constant = this.f9627e;
        if (constant instanceof CstString) {
            return ((CstString) constant).m33769q();
        }
        return constant.mo33264c();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        CstInsn cstInsn = new CstInsn(m34529h(), m34528i(), registerSpecList, this.f9627e);
        int i = this.f9628f;
        if (i >= 0) {
            cstInsn.m34554d(i);
        }
        int i2 = this.f9629g;
        if (i2 >= 0) {
            cstInsn.m34555c(i2);
        }
        return cstInsn;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        return this.f9627e.mo33264c();
    }
}
