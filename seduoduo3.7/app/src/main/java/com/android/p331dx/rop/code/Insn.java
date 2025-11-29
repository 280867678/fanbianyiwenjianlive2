package com.android.p331dx.rop.code;

import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.ToHuman;

/* renamed from: com.android.dx.rop.code.Insn */
/* loaded from: classes.dex */
public abstract class Insn implements ToHuman {

    /* renamed from: a */
    public final Rop f10506a;

    /* renamed from: b */
    public final SourcePosition f10507b;

    /* renamed from: c */
    public final RegisterSpec f10508c;

    /* renamed from: d */
    public final RegisterSpecList f10509d;

    /* renamed from: com.android.dx.rop.code.Insn$BaseVisitor */
    /* loaded from: classes.dex */
    public static class BaseVisitor implements Visitor {
        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34016a(FillArrayDataInsn fillArrayDataInsn) {
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34015a(InvokePolymorphicInsn invokePolymorphicInsn) {
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34014a(PlainCstInsn plainCstInsn) {
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34013a(PlainInsn plainInsn) {
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34012a(SwitchInsn switchInsn) {
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34011a(ThrowingCstInsn throwingCstInsn) {
        }

        @Override // com.android.p331dx.rop.code.Insn.Visitor
        /* renamed from: a */
        public void mo34010a(ThrowingInsn throwingInsn) {
        }
    }

    /* renamed from: com.android.dx.rop.code.Insn$Visitor */
    /* loaded from: classes.dex */
    public interface Visitor {
        /* renamed from: a */
        void mo34016a(FillArrayDataInsn fillArrayDataInsn);

        /* renamed from: a */
        void mo34015a(InvokePolymorphicInsn invokePolymorphicInsn);

        /* renamed from: a */
        void mo34014a(PlainCstInsn plainCstInsn);

        /* renamed from: a */
        void mo34013a(PlainInsn plainInsn);

        /* renamed from: a */
        void mo34012a(SwitchInsn switchInsn);

        /* renamed from: a */
        void mo34011a(ThrowingCstInsn throwingCstInsn);

        /* renamed from: a */
        void mo34010a(ThrowingInsn throwingInsn);
    }

    public Insn(Rop rop, SourcePosition sourcePosition, RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        if (rop == null) {
            throw new NullPointerException("opcode == null");
        } else if (sourcePosition == null) {
            throw new NullPointerException("position == null");
        } else if (registerSpecList != null) {
            this.f10506a = rop;
            this.f10507b = sourcePosition;
            this.f10508c = registerSpec;
            this.f10509d = registerSpecList;
        } else {
            throw new NullPointerException("sources == null");
        }
    }

    /* renamed from: a */
    public abstract Insn mo33851a(RegisterSpec registerSpec, RegisterSpecList registerSpecList);

    /* renamed from: a */
    public abstract Insn mo33850a(Type type);

    /* renamed from: a */
    public abstract void mo33852a(Visitor visitor);

    /* renamed from: a */
    public final boolean m34025a() {
        return this.f10506a.m33919a();
    }

    /* renamed from: b */
    public abstract TypeList mo33848b();

    /* renamed from: b */
    public final String m34022b(String str) {
        StringBuilder sb = new StringBuilder(80);
        sb.append("Insn{");
        sb.append(this.f10507b);
        sb.append(' ');
        sb.append(this.f10506a);
        if (str != null) {
            sb.append(' ');
            sb.append(str);
        }
        sb.append(" :: ");
        RegisterSpec registerSpec = this.f10508c;
        if (registerSpec != null) {
            sb.append(registerSpec);
            sb.append(" <- ");
        }
        sb.append(this.f10509d);
        sb.append('}');
        return sb.toString();
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return m34023a(mo33847h());
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    /* renamed from: h */
    public String mo33847h() {
        return null;
    }

    public final int hashCode() {
        return System.identityHashCode(this);
    }

    /* renamed from: i */
    public final RegisterSpec m34021i() {
        RegisterSpec registerSpec;
        if (this.f10506a.m33916d() == 54) {
            registerSpec = this.f10509d.get(0);
        } else {
            registerSpec = this.f10508c;
        }
        if (registerSpec == null || registerSpec.m33961h() == null) {
            return null;
        }
        return registerSpec;
    }

    /* renamed from: j */
    public final Rop m34020j() {
        return this.f10506a;
    }

    /* renamed from: k */
    public final SourcePosition m34019k() {
        return this.f10507b;
    }

    /* renamed from: l */
    public final RegisterSpec m34018l() {
        return this.f10508c;
    }

    /* renamed from: m */
    public final RegisterSpecList m34017m() {
        return this.f10509d;
    }

    /* renamed from: n */
    public Insn mo33983n() {
        return this;
    }

    public String toString() {
        return m34022b(mo33847h());
    }

    /* renamed from: a */
    public static boolean m34024a(Object obj, Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: a */
    public boolean mo33854a(Insn insn) {
        return this.f10506a == insn.m34020j() && this.f10507b.equals(insn.m34019k()) && getClass() == insn.getClass() && m34024a(this.f10508c, insn.m34018l()) && m34024a(this.f10509d, insn.m34017m()) && StdTypeList.m33733b(mo33848b(), insn.mo33848b());
    }

    /* renamed from: a */
    public final String m34023a(String str) {
        StringBuilder sb = new StringBuilder(80);
        sb.append(this.f10507b);
        sb.append(": ");
        sb.append(this.f10506a.m33917c());
        if (str != null) {
            sb.append("(");
            sb.append(str);
            sb.append(")");
        }
        if (this.f10508c == null) {
            sb.append(" .");
        } else {
            sb.append(" ");
            sb.append(this.f10508c.mo33264c());
        }
        sb.append(" <-");
        int size = this.f10509d.size();
        if (size == 0) {
            sb.append(" .");
        } else {
            for (int i = 0; i < size; i++) {
                sb.append(" ");
                sb.append(this.f10509d.get(i).mo33264c());
            }
        }
        return sb.toString();
    }
}
