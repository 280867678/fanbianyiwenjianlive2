package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.ssa.RegisterMapper;
import com.android.p331dx.util.AnnotatedOutput;
import com.android.p331dx.util.Hex;
import com.android.p331dx.util.TwoColumnOutput;
import java.util.BitSet;

/* renamed from: com.android.dx.dex.code.DalvInsn */
/* loaded from: classes.dex */
public abstract class DalvInsn {

    /* renamed from: a */
    public int f9637a;

    /* renamed from: b */
    public final Dop f9638b;

    /* renamed from: c */
    public final SourcePosition f9639c;

    /* renamed from: d */
    public final RegisterSpecList f9640d;

    public DalvInsn(Dop dop, SourcePosition sourcePosition, RegisterSpecList registerSpecList) {
        if (dop == null) {
            throw new NullPointerException("opcode == null");
        } else if (sourcePosition == null) {
            throw new NullPointerException("position == null");
        } else if (registerSpecList != null) {
            this.f9637a = -1;
            this.f9638b = dop;
            this.f9639c = sourcePosition;
            this.f9640d = registerSpecList;
        } else {
            throw new NullPointerException("registers == null");
        }
    }

    /* renamed from: a */
    public static SimpleInsn m34538a(SourcePosition sourcePosition, RegisterSpec registerSpec, RegisterSpec registerSpec2) {
        Dop dop;
        boolean z = true;
        if (registerSpec.m33980a() != 1) {
            z = false;
        }
        boolean x = registerSpec.getType().m33711x();
        int j = registerSpec.m33959j();
        if ((registerSpec2.m33959j() | j) < 16) {
            if (x) {
                dop = Dops.f9799j;
            } else {
                dop = z ? Dops.f9769d : Dops.f9784g;
            }
        } else if (j < 256) {
            if (x) {
                dop = Dops.f9804k;
            } else {
                dop = z ? Dops.f9774e : Dops.f9789h;
            }
        } else if (x) {
            dop = Dops.f9809l;
        } else {
            dop = z ? Dops.f9779f : Dops.f9794i;
        }
        return new SimpleInsn(dop, sourcePosition, RegisterSpecList.m33945a(registerSpec, registerSpec2));
    }

    /* renamed from: a */
    public abstract DalvInsn mo34365a(Dop dop);

    /* renamed from: a */
    public abstract DalvInsn mo34370a(RegisterSpecList registerSpecList);

    /* renamed from: a */
    public abstract String mo34372a();

    /* renamed from: a */
    public abstract String mo34376a(boolean z);

    /* renamed from: a */
    public abstract void mo34364a(AnnotatedOutput annotatedOutput);

    /* renamed from: b */
    public abstract int mo34363b();

    /* renamed from: b */
    public abstract DalvInsn mo34362b(int i);

    /* renamed from: b */
    public DalvInsn m34535b(BitSet bitSet) {
        if (!m34525l() || bitSet.get(0)) {
            return null;
        }
        RegisterSpec registerSpec = this.f9640d.get(0);
        return m34538a(this.f9639c, registerSpec, registerSpec.m33967c(0));
    }

    /* renamed from: c */
    public DalvInsn m34534c(BitSet bitSet) {
        return mo34370a(this.f9640d.m33947a(0, m34525l(), bitSet));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    /* JADX WARN: Type inference failed for: r4v1, types: [com.android.dx.rop.code.RegisterSpecList] */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.BitSet] */
    /* renamed from: d */
    public final int m34533d(BitSet bitSet) {
        ?? l = m34525l();
        int size = this.f9640d.size();
        int i = 0;
        int a = (l == 0 || bitSet.get(0)) ? 0 : this.f9640d.get(0).m33980a();
        while (l < size) {
            if (!bitSet.get(l)) {
                i += this.f9640d.get(l).m33980a();
            }
            l++;
        }
        return Math.max(i, a);
    }

    /* renamed from: e */
    public final int m34532e() {
        int i = this.f9637a;
        if (i >= 0) {
            return i;
        }
        throw new RuntimeException("address not yet known");
    }

    /* renamed from: f */
    public DalvInsn m34531f() {
        return mo34370a(this.f9640d.m33947a(0, m34525l(), (BitSet) null));
    }

    /* renamed from: g */
    public final int m34530g() {
        return m34532e() + mo34363b();
    }

    /* renamed from: h */
    public final Dop m34529h() {
        return this.f9638b;
    }

    /* renamed from: i */
    public final SourcePosition m34528i() {
        return this.f9639c;
    }

    /* renamed from: j */
    public final RegisterSpecList m34527j() {
        return this.f9640d;
    }

    /* renamed from: k */
    public final boolean m34526k() {
        return this.f9637a >= 0;
    }

    /* renamed from: l */
    public final boolean m34525l() {
        return this.f9638b.m34510g();
    }

    /* renamed from: m */
    public final String m34524m() {
        int i = this.f9637a;
        return i != -1 ? String.format("%04x", Integer.valueOf(i)) : Hex.m33305h(System.identityHashCode(this));
    }

    public final String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder(100);
        sb.append(m34524m());
        sb.append(' ');
        sb.append(this.f9639c);
        sb.append(": ");
        sb.append(this.f9638b.m34514c());
        if (this.f9640d.size() != 0) {
            sb.append(this.f9640d.m33321a(" ", ", ", (String) null));
            z = true;
        } else {
            z = false;
        }
        String a = mo34372a();
        if (a != null) {
            if (z) {
                sb.append(',');
            }
            sb.append(' ');
            sb.append(a);
        }
        return sb.toString();
    }

    /* renamed from: c */
    public String mo34450c() {
        throw new UnsupportedOperationException("Not supported.");
    }

    /* renamed from: d */
    public String mo34448d() {
        throw new UnsupportedOperationException("Not supported.");
    }

    /* renamed from: a */
    public DalvInsn m34536a(BitSet bitSet) {
        RegisterSpecList registerSpecList = this.f9640d;
        boolean z = bitSet.get(0);
        if (m34525l()) {
            bitSet.set(0);
        }
        RegisterSpecList a = registerSpecList.m33941a(bitSet);
        if (m34525l()) {
            bitSet.set(0, z);
        }
        if (a.size() == 0) {
            return null;
        }
        return new HighRegisterPrefix(this.f9639c, a);
    }

    /* renamed from: a */
    public final String m34537a(String str, int i, boolean z) {
        String a = mo34376a(z);
        if (a == null) {
            return null;
        }
        String str2 = str + m34524m() + ": ";
        int length = str2.length();
        return TwoColumnOutput.m33261a(str2, length, "", a, i == 0 ? a.length() : i - length);
    }

    /* renamed from: a */
    public final void m34539a(int i) {
        if (i >= 0) {
            this.f9637a = i;
            return;
        }
        throw new IllegalArgumentException("address < 0");
    }

    /* renamed from: a */
    public DalvInsn mo34453a(RegisterMapper registerMapper) {
        return mo34370a(registerMapper.m33606a(m34527j()));
    }
}
