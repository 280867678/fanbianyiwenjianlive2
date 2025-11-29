package com.android.p331dx.ssa;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.ssa.SsaInsn;
import com.android.p331dx.util.Hex;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.android.dx.ssa.PhiInsn */
/* loaded from: classes.dex */
public final class PhiInsn extends SsaInsn {

    /* renamed from: c */
    public final int f11000c;

    /* renamed from: d */
    public final ArrayList<Operand> f11001d = new ArrayList<>();

    /* renamed from: e */
    public RegisterSpecList f11002e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.android.dx.ssa.PhiInsn$Operand */
    /* loaded from: classes.dex */
    public static class Operand {

        /* renamed from: a */
        public RegisterSpec f11003a;

        /* renamed from: b */
        public final int f11004b;

        /* renamed from: c */
        public final int f11005c;

        public Operand(RegisterSpec registerSpec, int i, int i2) {
            this.f11003a = registerSpec;
            this.f11004b = i;
            this.f11005c = i2;
        }
    }

    /* renamed from: com.android.dx.ssa.PhiInsn$Visitor */
    /* loaded from: classes.dex */
    public interface Visitor {
        /* renamed from: a */
        void mo33376a(PhiInsn phiInsn);
    }

    public PhiInsn(RegisterSpec registerSpec, SsaBasicBlock ssaBasicBlock) {
        super(registerSpec, ssaBasicBlock);
        this.f11000c = registerSpec.m33959j();
    }

    /* renamed from: a */
    public void m33615a(SsaMethod ssaMethod) {
        Iterator<Operand> it = this.f11001d.iterator();
        while (it.hasNext()) {
            Operand next = it.next();
            next.f11003a = next.f11003a.m33972a(ssaMethod.m33491c(next.f11003a.m33959j()).m33522l().getType());
        }
        this.f11002e = null;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: a */
    public boolean mo33535a() {
        return false;
    }

    /* renamed from: b */
    public void m33613b(RegisterSpec registerSpec) {
        ArrayList arrayList = new ArrayList();
        Iterator<Operand> it = this.f11001d.iterator();
        while (it.hasNext()) {
            Operand next = it.next();
            if (next.f11003a.m33959j() == registerSpec.m33959j()) {
                arrayList.add(next);
            }
        }
        this.f11001d.removeAll(arrayList);
        this.f11002e = null;
    }

    /* renamed from: c */
    public int m33612c(int i) {
        return this.f11001d.get(i).f11004b;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: j */
    public Rop mo33524j() {
        return null;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: k */
    public Insn mo33523k() {
        return null;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: m */
    public RegisterSpecList mo33521m() {
        RegisterSpecList registerSpecList = this.f11002e;
        if (registerSpecList != null) {
            return registerSpecList;
        }
        if (this.f11001d.size() == 0) {
            return RegisterSpecList.f10535c;
        }
        int size = this.f11001d.size();
        this.f11002e = new RegisterSpecList(size);
        for (int i = 0; i < size; i++) {
            this.f11002e.m33948a(i, this.f11001d.get(i).f11003a);
        }
        this.f11002e.mo33273j();
        return this.f11002e;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: n */
    public boolean mo33520n() {
        return Optimizer.m33624b() && mo33525i() != null;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: q */
    public boolean mo33517q() {
        return true;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: r */
    public Insn mo33516r() {
        throw new IllegalArgumentException("Cannot convert phi insns to rop form");
    }

    /* renamed from: s */
    public int m33611s() {
        return this.f11000c;
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return m33614a((String) null);
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    public PhiInsn clone() {
        throw new UnsupportedOperationException("can't clone phi");
    }

    public PhiInsn(int i, SsaBasicBlock ssaBasicBlock) {
        super(RegisterSpec.m33978a(i, Type.f10906j), ssaBasicBlock);
        this.f11000c = i;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: b */
    public final void mo33527b(RegisterMapper registerMapper) {
        Iterator<Operand> it = this.f11001d.iterator();
        while (it.hasNext()) {
            Operand next = it.next();
            RegisterSpec registerSpec = next.f11003a;
            next.f11003a = registerMapper.mo33450a(registerSpec);
            if (registerSpec != next.f11003a) {
                m33526h().m33562g().m33503a(this, registerSpec, next.f11003a);
            }
        }
        this.f11002e = null;
    }

    /* renamed from: a */
    public void m33616a(TypeBearer typeBearer, LocalItem localItem) {
        m33531a(RegisterSpec.m33962f(m33522l().m33959j(), typeBearer, localItem));
    }

    /* renamed from: a */
    public void m33617a(RegisterSpec registerSpec, SsaBasicBlock ssaBasicBlock) {
        this.f11001d.add(new Operand(registerSpec, ssaBasicBlock.m33570c(), ssaBasicBlock.m33556m()));
        this.f11002e = null;
    }

    /* renamed from: a */
    public List<SsaBasicBlock> m33618a(int i, SsaMethod ssaMethod) {
        ArrayList arrayList = new ArrayList();
        Iterator<Operand> it = this.f11001d.iterator();
        while (it.hasNext()) {
            Operand next = it.next();
            if (next.f11003a.m33959j() == i) {
                arrayList.add(ssaMethod.m33492c().get(next.f11004b));
            }
        }
        return arrayList;
    }

    @Override // com.android.p331dx.ssa.SsaInsn
    /* renamed from: a */
    public void mo33529a(SsaInsn.Visitor visitor) {
        visitor.mo33412a(this);
    }

    /* renamed from: a */
    public final String m33614a(String str) {
        StringBuilder sb = new StringBuilder(80);
        sb.append(SourcePosition.f10762a);
        sb.append(": phi");
        if (str != null) {
            sb.append("(");
            sb.append(str);
            sb.append(")");
        }
        RegisterSpec l = m33522l();
        if (l == null) {
            sb.append(" .");
        } else {
            sb.append(" ");
            sb.append(l.mo33264c());
        }
        sb.append(" <-");
        int size = mo33521m().size();
        if (size == 0) {
            sb.append(" .");
        } else {
            for (int i = 0; i < size; i++) {
                sb.append(" ");
                sb.append(this.f11002e.get(i).mo33264c() + "[b=" + Hex.m33308e(this.f11001d.get(i).f11005c) + "]");
            }
        }
        return sb.toString();
    }
}
