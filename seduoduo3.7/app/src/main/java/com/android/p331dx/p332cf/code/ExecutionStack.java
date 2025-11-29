package com.android.p331dx.p332cf.code;

import com.android.dex.util.ExceptionWithContext;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.MutabilityControl;

/* renamed from: com.android.dx.cf.code.ExecutionStack */
/* loaded from: classes.dex */
public final class ExecutionStack extends MutabilityControl {

    /* renamed from: b */
    public final TypeBearer[] f9350b;

    /* renamed from: c */
    public final boolean[] f9351c;

    /* renamed from: d */
    public int f9352d;

    public ExecutionStack(int i) {
        super(i != 0);
        this.f9350b = new TypeBearer[i];
        this.f9351c = new boolean[i];
        this.f9352d = 0;
    }

    /* renamed from: a */
    public void m34950a(ExceptionWithContext exceptionWithContext) {
        int i = this.f9352d - 1;
        int i2 = 0;
        while (i2 <= i) {
            exceptionWithContext.m35148a("stack[" + (i2 == i ? "top0" : Hex.m33308e(i - i2)) + "]: " + m34946b(this.f9350b[i2]));
            i2++;
        }
    }

    /* renamed from: b */
    public void m34947b(Type type) {
        if (this.f9352d != 0) {
            m33272k();
            Type p = type.m33719p();
            for (int i = 0; i < this.f9352d; i++) {
                TypeBearer[] typeBearerArr = this.f9350b;
                if (typeBearerArr[i] == type) {
                    typeBearerArr[i] = p;
                }
            }
        }
    }

    /* renamed from: c */
    public TypeBearer m34944c(int i) {
        if (i >= 0) {
            int i2 = this.f9352d;
            if (i < i2) {
                return this.f9350b[(i2 - i) - 1];
            }
            m34945b("underflow");
            throw null;
        }
        throw new IllegalArgumentException("n < 0");
    }

    /* renamed from: d */
    public boolean m34943d(int i) {
        if (i >= 0) {
            int i2 = this.f9352d;
            if (i < i2) {
                return this.f9351c[(i2 - i) - 1];
            }
            throw new SimException("stack: underflow");
        }
        throw new IllegalArgumentException("n < 0");
    }

    /* renamed from: e */
    public Type m34942e(int i) {
        return m34944c(i).getType();
    }

    /* renamed from: q */
    public void m34941q() {
        m33272k();
        for (int i = 0; i < this.f9352d; i++) {
            this.f9350b[i] = null;
            this.f9351c[i] = false;
        }
        this.f9352d = 0;
    }

    /* renamed from: r */
    public ExecutionStack m34940r() {
        ExecutionStack executionStack = new ExecutionStack(this.f9350b.length);
        TypeBearer[] typeBearerArr = this.f9350b;
        System.arraycopy(typeBearerArr, 0, executionStack.f9350b, 0, typeBearerArr.length);
        boolean[] zArr = this.f9351c;
        System.arraycopy(zArr, 0, executionStack.f9351c, 0, zArr.length);
        executionStack.f9352d = this.f9352d;
        return executionStack;
    }

    /* renamed from: s */
    public TypeBearer m34939s() {
        m33272k();
        TypeBearer c = m34944c(0);
        TypeBearer[] typeBearerArr = this.f9350b;
        int i = this.f9352d;
        typeBearerArr[i - 1] = null;
        this.f9351c[i - 1] = false;
        this.f9352d = i - c.getType().m33723h();
        return c;
    }

    public int size() {
        return this.f9352d;
    }

    /* renamed from: t */
    public void m34938t() {
        m33272k();
        this.f9351c[this.f9352d] = true;
    }

    /* renamed from: a */
    public void m34948a(TypeBearer typeBearer) {
        m33272k();
        try {
            TypeBearer f = typeBearer.mo33707f();
            int h = f.getType().m33723h();
            int i = this.f9352d;
            int i2 = i + h;
            TypeBearer[] typeBearerArr = this.f9350b;
            if (i2 <= typeBearerArr.length) {
                if (h == 2) {
                    typeBearerArr[i] = null;
                    this.f9352d = i + 1;
                }
                TypeBearer[] typeBearerArr2 = this.f9350b;
                int i3 = this.f9352d;
                typeBearerArr2[i3] = f;
                this.f9352d = i3 + 1;
                return;
            }
            m34945b("overflow");
            throw null;
        } catch (NullPointerException unused) {
            throw new NullPointerException("type == null");
        }
    }

    /* renamed from: b */
    public static String m34946b(TypeBearer typeBearer) {
        return typeBearer == null ? "<invalid>" : typeBearer.toString();
    }

    /* renamed from: b */
    public static TypeBearer m34945b(String str) {
        throw new SimException("stack: " + str);
    }

    /* renamed from: a */
    public void m34951a(int i, TypeBearer typeBearer) {
        m33272k();
        try {
            TypeBearer f = typeBearer.mo33707f();
            int i2 = (this.f9352d - i) - 1;
            TypeBearer typeBearer2 = this.f9350b[i2];
            if (typeBearer2 == null || typeBearer2.getType().m33723h() != f.getType().m33723h()) {
                m34945b("incompatible substitution: " + m34946b(typeBearer2) + " -> " + m34946b(f));
                throw null;
            }
            this.f9350b[i2] = f;
        } catch (NullPointerException unused) {
            throw new NullPointerException("type == null");
        }
    }

    /* renamed from: a */
    public ExecutionStack m34949a(ExecutionStack executionStack) {
        try {
            return Merger.m34882a(this, executionStack);
        } catch (SimException e) {
            e.m35148a("underlay stack:");
            m34950a(e);
            e.m35148a("overlay stack:");
            executionStack.m34950a(e);
            throw e;
        }
    }
}
