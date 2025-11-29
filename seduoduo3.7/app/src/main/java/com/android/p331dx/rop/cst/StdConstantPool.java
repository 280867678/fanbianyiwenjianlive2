package com.android.p331dx.rop.cst;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.MutabilityControl;

/* renamed from: com.android.dx.rop.cst.StdConstantPool */
/* loaded from: classes.dex */
public final class StdConstantPool extends MutabilityControl implements ConstantPool {

    /* renamed from: b */
    public final Constant[] f10841b;

    public StdConstantPool(int i) {
        super(i > 1);
        if (i >= 1) {
            this.f10841b = new Constant[i];
            return;
        }
        throw new IllegalArgumentException("size < 1");
    }

    /* renamed from: c */
    public static Constant m33755c(int i) {
        throw new ExceptionWithContext("invalid constant pool index " + Hex.m33308e(i));
    }

    @Override // com.android.p331dx.rop.cst.ConstantPool
    /* renamed from: a */
    public Constant mo33758a(int i) {
        try {
            return this.f10841b[i];
        } catch (IndexOutOfBoundsException unused) {
            m33755c(i);
            throw null;
        }
    }

    @Override // com.android.p331dx.rop.cst.ConstantPool
    /* renamed from: b */
    public Constant mo33756b(int i) {
        if (i == 0) {
            return null;
        }
        return get(i);
    }

    @Override // com.android.p331dx.rop.cst.ConstantPool
    public Constant get(int i) {
        try {
            Constant constant = this.f10841b[i];
            if (constant != null) {
                return constant;
            }
            m33755c(i);
            throw null;
        } catch (IndexOutOfBoundsException unused) {
            m33755c(i);
            throw null;
        }
    }

    @Override // com.android.p331dx.rop.cst.ConstantPool
    public int size() {
        return this.f10841b.length;
    }

    /* renamed from: a */
    public void m33757a(int i, Constant constant) {
        int i2;
        Constant constant2;
        m33272k();
        boolean z = constant != null && constant.mo33768a();
        if (i >= 1) {
            if (z) {
                Constant[] constantArr = this.f10841b;
                if (i != constantArr.length - 1) {
                    constantArr[i + 1] = null;
                } else {
                    throw new IllegalArgumentException("(n == size - 1) && cst.isCategory2()");
                }
            }
            if (constant != null) {
                Constant[] constantArr2 = this.f10841b;
                if (constantArr2[i] == null && (constant2 = constantArr2[i - 1]) != null && constant2.mo33768a()) {
                    this.f10841b[i2] = null;
                }
            }
            this.f10841b[i] = constant;
            return;
        }
        throw new IllegalArgumentException("n < 1");
    }
}
