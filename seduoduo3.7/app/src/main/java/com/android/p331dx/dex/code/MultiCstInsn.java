package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.dex.code.MultiCstInsn */
/* loaded from: classes.dex */
public final class MultiCstInsn extends FixedSizeInsn {

    /* renamed from: e */
    public final Constant[] f9893e;

    /* renamed from: f */
    public final int[] f9894f;

    /* renamed from: g */
    public int f9895g;

    public MultiCstInsn(Dop dop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, Constant[] constantArr) {
        super(dop, sourcePosition, registerSpecList);
        if (constantArr != null) {
            this.f9893e = constantArr;
            this.f9894f = new int[constantArr.length];
            int i = 0;
            while (true) {
                int[] iArr = this.f9894f;
                if (i >= iArr.length) {
                    this.f9895g = -1;
                    return;
                } else if (constantArr[i] != null) {
                    iArr[i] = -1;
                    i++;
                } else {
                    throw new NullPointerException("constants[i] == null");
                }
            }
        } else {
            throw new NullPointerException("constants == null");
        }
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34365a(Dop dop) {
        return new MultiCstInsn(dop, m34528i(), m34527j(), this.f9893e, this.f9894f, this.f9895g);
    }

    /* renamed from: c */
    public Constant m34449c(int i) {
        return this.f9893e[i];
    }

    /* renamed from: d */
    public int m34447d(int i) {
        if (m34446e(i)) {
            return this.f9894f[i];
        }
        throw new IllegalStateException("index not yet set for constant " + i + " value = " + this.f9893e[i]);
    }

    /* renamed from: e */
    public boolean m34446e(int i) {
        return this.f9894f[i] != -1;
    }

    /* renamed from: f */
    public void m34445f(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("index < 0");
        } else if (!m34443o()) {
            this.f9895g = i;
        } else {
            throw new IllegalStateException("class index already set");
        }
    }

    /* renamed from: n */
    public int m34444n() {
        return this.f9893e.length;
    }

    /* renamed from: o */
    public boolean m34443o() {
        return this.f9895g != -1;
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public DalvInsn mo34370a(RegisterSpecList registerSpecList) {
        return new MultiCstInsn(m34529h(), m34528i(), registerSpecList, this.f9893e, this.f9894f, this.f9895g);
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: c */
    public String mo34450c() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.f9893e.length; i++) {
            if (!m34446e(i)) {
                return "";
            }
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(m34449c(i).mo33763h());
            sb.append('@');
            int d = m34447d(i);
            if (d < 65536) {
                sb.append(Hex.m33308e(d));
            } else {
                sb.append(Hex.m33305h(d));
            }
        }
        return sb.toString();
    }

    /* renamed from: a */
    public void m34451a(int i, int i2) {
        if (i2 < 0) {
            throw new IllegalArgumentException("index < 0");
        } else if (!m34446e(i)) {
            this.f9894f[i] = i2;
        } else {
            throw new IllegalStateException("index already set");
        }
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: d */
    public String mo34448d() {
        return mo34372a();
    }

    @Override // com.android.p331dx.dex.code.DalvInsn
    /* renamed from: a */
    public String mo34372a() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.f9893e.length; i++) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append(this.f9893e[i].mo33264c());
        }
        return sb.toString();
    }

    public MultiCstInsn(Dop dop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, Constant[] constantArr, int[] iArr, int i) {
        super(dop, sourcePosition, registerSpecList);
        this.f9893e = constantArr;
        this.f9894f = iArr;
        this.f9895g = i;
    }
}
