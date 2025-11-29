package com.android.p331dx.p332cf.code;

import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import java.util.ArrayList;

/* renamed from: com.android.dx.cf.code.BaseMachine */
/* loaded from: classes.dex */
public abstract class BaseMachine implements Machine {

    /* renamed from: a */
    public final Prototype f9301a;

    /* renamed from: b */
    public TypeBearer[] f9302b;

    /* renamed from: c */
    public int f9303c;

    /* renamed from: d */
    public Type f9304d;

    /* renamed from: e */
    public int f9305e;

    /* renamed from: f */
    public Constant f9306f;

    /* renamed from: g */
    public int f9307g;

    /* renamed from: h */
    public SwitchList f9308h;

    /* renamed from: i */
    public ArrayList<Constant> f9309i;

    /* renamed from: j */
    public int f9310j;

    /* renamed from: k */
    public boolean f9311k;

    /* renamed from: l */
    public RegisterSpec f9312l;

    /* renamed from: m */
    public TypeBearer[] f9313m;

    /* renamed from: n */
    public int f9314n;

    public BaseMachine(Prototype prototype) {
        if (prototype != null) {
            this.f9301a = prototype;
            this.f9302b = new TypeBearer[10];
            this.f9313m = new TypeBearer[6];
            mo34898a();
            return;
        }
        throw new NullPointerException("prototype == null");
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34898a() {
        this.f9303c = 0;
        this.f9304d = null;
        this.f9305e = 0;
        this.f9306f = null;
        this.f9307g = 0;
        this.f9308h = null;
        this.f9309i = null;
        this.f9310j = -1;
        this.f9311k = false;
        this.f9312l = null;
        this.f9314n = -1;
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: b */
    public Prototype mo34885b() {
        return this.f9301a;
    }

    /* renamed from: c */
    public final int m35014c() {
        return this.f9303c;
    }

    /* renamed from: d */
    public final void m35012d() {
        this.f9314n = 0;
    }

    /* renamed from: e */
    public final SwitchList m35010e() {
        return this.f9308h;
    }

    /* renamed from: f */
    public final Constant m35009f() {
        return this.f9306f;
    }

    /* renamed from: g */
    public final int m35008g() {
        return this.f9305e;
    }

    /* renamed from: h */
    public final int m35007h() {
        return this.f9307g;
    }

    /* renamed from: i */
    public final Type m35006i() {
        return this.f9304d;
    }

    /* renamed from: j */
    public final ArrayList<Constant> m35005j() {
        return this.f9309i;
    }

    /* renamed from: k */
    public final int m35004k() {
        return this.f9310j;
    }

    /* renamed from: l */
    public final int m35003l() {
        int i = this.f9314n;
        if (i >= 0) {
            return i;
        }
        throw new SimException("results never set");
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: b */
    public final void mo34883b(Frame frame, int i) {
        mo34898a();
        this.f9302b[0] = frame.m34927b().get(i);
        this.f9303c = 1;
        this.f9310j = i;
    }

    /* renamed from: c */
    public final TypeBearer m35013c(int i) {
        if (i < this.f9303c) {
            try {
                return this.f9302b[i];
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IllegalArgumentException("n < 0");
            }
        } else {
            throw new IllegalArgumentException("n >= argCount");
        }
    }

    /* renamed from: d */
    public final TypeBearer m35011d(int i) {
        if (i < this.f9314n) {
            try {
                return this.f9313m[i];
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IllegalArgumentException("n < 0");
            }
        } else {
            throw new IllegalArgumentException("n >= resultCount");
        }
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: b */
    public final void mo34884b(int i) {
        this.f9305e = i;
    }

    /* renamed from: b */
    public final RegisterSpec m35015b(boolean z) {
        if (this.f9312l == null) {
            return null;
        }
        if (this.f9314n != 1) {
            StringBuilder sb = new StringBuilder();
            sb.append("local target with ");
            sb.append(this.f9314n == 0 ? "no" : "multiple");
            sb.append(" results");
            throw new SimException(sb.toString());
        }
        TypeBearer typeBearer = this.f9313m[0];
        Type type = typeBearer.getType();
        Type type2 = this.f9312l.getType();
        if (type == type2) {
            if (z) {
                return this.f9312l.m33972a(typeBearer);
            }
            return this.f9312l;
        } else if (Merger.m34880a(type2, type)) {
            if (type2 == Type.f10915s) {
                this.f9312l = this.f9312l.m33972a(typeBearer);
            }
            return this.f9312l;
        } else {
            m35017a(type, type2);
            throw null;
        }
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34895a(Frame frame, int i) {
        ExecutionStack c = frame.m34925c();
        mo34898a();
        if (i > this.f9302b.length) {
            this.f9302b = new TypeBearer[i + 10];
        }
        for (int i2 = i - 1; i2 >= 0; i2--) {
            this.f9302b[i2] = c.m34939s();
        }
        this.f9303c = i;
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public void mo34894a(Frame frame, Prototype prototype) {
        StdTypeList d = prototype.m33743d();
        int size = d.size();
        mo34895a(frame, size);
        for (int i = 0; i < size; i++) {
            if (!Merger.m34880a(d.getType(i), this.f9302b[i])) {
                throw new SimException("at stack depth " + ((size - 1) - i) + ", expected type " + d.getType(i).mo33264c() + " but found " + this.f9302b[i].getType().mo33264c());
            }
        }
    }

    /* renamed from: b */
    public final void m35016b(TypeBearer typeBearer) {
        if (typeBearer != null) {
            this.f9313m[0] = typeBearer;
            this.f9314n = 1;
            return;
        }
        throw new NullPointerException("result == null");
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34893a(Frame frame, Type type) {
        mo34895a(frame, 1);
        if (!Merger.m34880a(type, this.f9302b[0])) {
            throw new SimException("expected type " + type.mo33264c() + " but found " + this.f9302b[0].getType().mo33264c());
        }
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34892a(Frame frame, Type type, Type type2) {
        mo34895a(frame, 2);
        if (!Merger.m34880a(type, this.f9302b[0])) {
            throw new SimException("expected type " + type.mo33264c() + " but found " + this.f9302b[0].getType().mo33264c());
        } else if (!Merger.m34880a(type2, this.f9302b[1])) {
            throw new SimException("expected type " + type2.mo33264c() + " but found " + this.f9302b[1].getType().mo33264c());
        }
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34891a(Frame frame, Type type, Type type2, Type type3) {
        mo34895a(frame, 3);
        if (!Merger.m34880a(type, this.f9302b[0])) {
            throw new SimException("expected type " + type.mo33264c() + " but found " + this.f9302b[0].getType().mo33264c());
        } else if (!Merger.m34880a(type2, this.f9302b[1])) {
            throw new SimException("expected type " + type2.mo33264c() + " but found " + this.f9302b[1].getType().mo33264c());
        } else if (!Merger.m34880a(type3, this.f9302b[2])) {
            throw new SimException("expected type " + type3.mo33264c() + " but found " + this.f9302b[2].getType().mo33264c());
        }
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34886a(boolean z) {
        this.f9311k = z;
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34888a(Type type) {
        this.f9304d = type;
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34889a(Constant constant) {
        if (constant != null) {
            this.f9306f = constant;
            return;
        }
        throw new NullPointerException("cst == null");
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34897a(int i) {
        this.f9307g = i;
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34890a(SwitchList switchList) {
        if (switchList != null) {
            this.f9308h = switchList;
            return;
        }
        throw new NullPointerException("cases == null");
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34887a(ArrayList<Constant> arrayList) {
        this.f9309i = arrayList;
    }

    @Override // com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    public final void mo34896a(int i, Type type, LocalItem localItem) {
        this.f9312l = RegisterSpec.m33962f(i, type, localItem);
    }

    /* renamed from: a */
    public final void m35018a(TypeBearer typeBearer) {
        if (typeBearer != null) {
            TypeBearer[] typeBearerArr = this.f9313m;
            int i = this.f9314n;
            typeBearerArr[i] = typeBearer;
            this.f9314n = i + 1;
            return;
        }
        throw new NullPointerException("result == null");
    }

    /* renamed from: a */
    public final void m35019a(Frame frame) {
        int i = this.f9314n;
        if (i < 0) {
            throw new SimException("results never set");
        } else if (i != 0) {
            if (this.f9312l != null) {
                frame.m34927b().mo34871a(m35015b(false));
                return;
            }
            ExecutionStack c = frame.m34925c();
            for (int i2 = 0; i2 < this.f9314n; i2++) {
                if (this.f9311k) {
                    c.m34938t();
                }
                c.m34948a(this.f9313m[i2]);
            }
        }
    }

    /* renamed from: a */
    public static void m35017a(TypeBearer typeBearer, TypeBearer typeBearer2) {
        throw new SimException("local variable type mismatch: attempt to set or access a value of type " + typeBearer.mo33264c() + " using a local variable of type " + typeBearer2.mo33264c() + ". This is symptomatic of .class transformation tools that ignore local variable information.");
    }
}
