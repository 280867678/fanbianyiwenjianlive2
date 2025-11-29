package android.support.constraint.p012a;

import android.support.constraint.p012a.LinearSystem;
import android.support.constraint.p012a.SolverVariable;

/* renamed from: android.support.constraint.a.b */
/* loaded from: classes.dex */
public class ArrayRow implements LinearSystem.AbstractC0053a {

    /* renamed from: d */
    public final ArrayLinkedVariables f463d;

    /* renamed from: a */
    SolverVariable f460a = null;

    /* renamed from: b */
    float f461b = 0.0f;

    /* renamed from: c */
    boolean f462c = false;

    /* renamed from: e */
    boolean f464e = false;

    public ArrayRow(Cache cVar) {
        this.f463d = new ArrayLinkedVariables(this, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m25912a() {
        SolverVariable hVar = this.f460a;
        return hVar != null && (hVar.f528f == SolverVariable.EnumC0056a.UNRESTRICTED || this.f461b >= 0.0f);
    }

    public String toString() {
        return m25901b();
    }

    /* renamed from: b */
    String m25901b() {
        boolean z;
        float b;
        int i;
        String str = (this.f460a == null ? "0" : "" + this.f460a) + " = ";
        if (this.f461b != 0.0f) {
            str = str + this.f461b;
            z = true;
        } else {
            z = false;
        }
        int i2 = this.f463d.f248a;
        for (int i3 = 0; i3 < i2; i3++) {
            SolverVariable a = this.f463d.m26111a(i3);
            if (!(a == null || (b = this.f463d.m26100b(i3)) == 0.0f)) {
                String hVar = a.toString();
                if (!z) {
                    if (b < 0.0f) {
                        str = str + "- ";
                        b *= -1.0f;
                    }
                } else if (i > 0) {
                    str = str + " + ";
                } else {
                    str = str + " - ";
                    b *= -1.0f;
                }
                str = b == 1.0f ? str + hVar : str + b + " " + hVar;
                z = true;
            }
        }
        if (z) {
            return str;
        }
        return str + "0.0";
    }

    /* renamed from: c */
    public void m25896c() {
        this.f460a = null;
        this.f463d.m26113a();
        this.f461b = 0.0f;
        this.f464e = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m25908a(SolverVariable hVar) {
        return this.f463d.m26107a(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m25907a(SolverVariable hVar, int i) {
        this.f460a = hVar;
        float f = i;
        hVar.f526d = f;
        this.f461b = f;
        this.f464e = true;
        return this;
    }

    /* renamed from: b */
    public ArrayRow m25899b(SolverVariable hVar, int i) {
        if (i < 0) {
            this.f461b = i * (-1);
            this.f463d.m26106a(hVar, 1.0f);
        } else {
            this.f461b = i;
            this.f463d.m26106a(hVar, -1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m25906a(SolverVariable hVar, SolverVariable hVar2, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f461b = i;
        }
        if (!z) {
            this.f463d.m26106a(hVar, -1.0f);
            this.f463d.m26106a(hVar2, 1.0f);
        } else {
            this.f463d.m26106a(hVar, 1.0f);
            this.f463d.m26106a(hVar2, -1.0f);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public ArrayRow m25894c(SolverVariable hVar, int i) {
        this.f463d.m26106a(hVar, i);
        return this;
    }

    /* renamed from: a */
    public ArrayRow m25903a(SolverVariable hVar, SolverVariable hVar2, SolverVariable hVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f461b = i;
        }
        if (!z) {
            this.f463d.m26106a(hVar, -1.0f);
            this.f463d.m26106a(hVar2, 1.0f);
            this.f463d.m26106a(hVar3, 1.0f);
        } else {
            this.f463d.m26106a(hVar, 1.0f);
            this.f463d.m26106a(hVar2, -1.0f);
            this.f463d.m26106a(hVar3, -1.0f);
        }
        return this;
    }

    /* renamed from: b */
    public ArrayRow m25898b(SolverVariable hVar, SolverVariable hVar2, SolverVariable hVar3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.f461b = i;
        }
        if (!z) {
            this.f463d.m26106a(hVar, -1.0f);
            this.f463d.m26106a(hVar2, 1.0f);
            this.f463d.m26106a(hVar3, -1.0f);
        } else {
            this.f463d.m26106a(hVar, 1.0f);
            this.f463d.m26106a(hVar2, -1.0f);
            this.f463d.m26106a(hVar3, 1.0f);
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m25911a(float f, float f2, float f3, SolverVariable hVar, SolverVariable hVar2, SolverVariable hVar3, SolverVariable hVar4) {
        this.f461b = 0.0f;
        if (f2 == 0.0f || f == f3) {
            this.f463d.m26106a(hVar, 1.0f);
            this.f463d.m26106a(hVar2, -1.0f);
            this.f463d.m26106a(hVar4, 1.0f);
            this.f463d.m26106a(hVar3, -1.0f);
        } else if (f == 0.0f) {
            this.f463d.m26106a(hVar, 1.0f);
            this.f463d.m26106a(hVar2, -1.0f);
        } else if (f3 == 0.0f) {
            this.f463d.m26106a(hVar3, 1.0f);
            this.f463d.m26106a(hVar4, -1.0f);
        } else {
            float f4 = (f / f2) / (f3 / f2);
            this.f463d.m26106a(hVar, 1.0f);
            this.f463d.m26106a(hVar2, -1.0f);
            this.f463d.m26106a(hVar4, f4);
            this.f463d.m26106a(hVar3, -f4);
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m25905a(SolverVariable hVar, SolverVariable hVar2, int i, float f, SolverVariable hVar3, SolverVariable hVar4, int i2) {
        if (hVar2 == hVar3) {
            this.f463d.m26106a(hVar, 1.0f);
            this.f463d.m26106a(hVar4, 1.0f);
            this.f463d.m26106a(hVar2, -2.0f);
            return this;
        }
        if (f == 0.5f) {
            this.f463d.m26106a(hVar, 1.0f);
            this.f463d.m26106a(hVar2, -1.0f);
            this.f463d.m26106a(hVar3, -1.0f);
            this.f463d.m26106a(hVar4, 1.0f);
            if (i > 0 || i2 > 0) {
                this.f461b = (-i) + i2;
            }
        } else if (f <= 0.0f) {
            this.f463d.m26106a(hVar, -1.0f);
            this.f463d.m26106a(hVar2, 1.0f);
            this.f461b = i;
        } else if (f >= 1.0f) {
            this.f463d.m26106a(hVar3, -1.0f);
            this.f463d.m26106a(hVar4, 1.0f);
            this.f461b = i2;
        } else {
            float f2 = 1.0f - f;
            this.f463d.m26106a(hVar, f2 * 1.0f);
            this.f463d.m26106a(hVar2, f2 * (-1.0f));
            this.f463d.m26106a(hVar3, (-1.0f) * f);
            this.f463d.m26106a(hVar4, 1.0f * f);
            if (i > 0 || i2 > 0) {
                this.f461b = ((-i) * f2) + (i2 * f);
            }
        }
        return this;
    }

    /* renamed from: a */
    public ArrayRow m25909a(LinearSystem eVar, int i) {
        this.f463d.m26106a(eVar.m25890a(i, "ep"), 1.0f);
        this.f463d.m26106a(eVar.m25890a(i, "em"), -1.0f);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public ArrayRow m25904a(SolverVariable hVar, SolverVariable hVar2, SolverVariable hVar3, float f) {
        this.f463d.m26106a(hVar, -1.0f);
        this.f463d.m26106a(hVar2, 1.0f - f);
        this.f463d.m26106a(hVar3, f);
        return this;
    }

    /* renamed from: a */
    public ArrayRow m25902a(SolverVariable hVar, SolverVariable hVar2, SolverVariable hVar3, SolverVariable hVar4, float f) {
        this.f463d.m26106a(hVar, -1.0f);
        this.f463d.m26106a(hVar2, 1.0f);
        this.f463d.m26106a(hVar3, f);
        this.f463d.m26106a(hVar4, -f);
        return this;
    }

    /* renamed from: b */
    public ArrayRow m25897b(SolverVariable hVar, SolverVariable hVar2, SolverVariable hVar3, SolverVariable hVar4, float f) {
        this.f463d.m26106a(hVar3, 0.5f);
        this.f463d.m26106a(hVar4, 0.5f);
        this.f463d.m26106a(hVar, -0.5f);
        this.f463d.m26106a(hVar2, -0.5f);
        this.f461b = -f;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m25893d() {
        float f = this.f461b;
        if (f < 0.0f) {
            this.f461b = f * (-1.0f);
            this.f463d.m26101b();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m25910a(LinearSystem eVar) {
        boolean z;
        SolverVariable a = this.f463d.m26108a(eVar);
        if (a == null) {
            z = true;
        } else {
            m25895c(a);
            z = false;
        }
        if (this.f463d.f248a == 0) {
            this.f464e = true;
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public SolverVariable m25900b(SolverVariable hVar) {
        return this.f463d.m26102a((boolean[]) null, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m25895c(SolverVariable hVar) {
        SolverVariable hVar2 = this.f460a;
        if (hVar2 != null) {
            this.f463d.m26106a(hVar2, -1.0f);
            this.f460a = null;
        }
        float a = this.f463d.m26103a(hVar, true) * (-1.0f);
        this.f460a = hVar;
        if (a != 1.0f) {
            this.f461b /= a;
            this.f463d.m26112a(a);
        }
    }

    /* renamed from: e */
    public boolean m25892e() {
        return this.f460a == null && this.f461b == 0.0f && this.f463d.f248a == 0;
    }

    @Override // android.support.constraint.p012a.LinearSystem.AbstractC0053a
    /* renamed from: a */
    public SolverVariable mo25857a(LinearSystem eVar, boolean[] zArr) {
        return this.f463d.m26102a(zArr, (SolverVariable) null);
    }

    @Override // android.support.constraint.p012a.LinearSystem.AbstractC0053a
    /* renamed from: f */
    public void mo25855f() {
        this.f463d.m26113a();
        this.f460a = null;
        this.f461b = 0.0f;
    }

    @Override // android.support.constraint.p012a.LinearSystem.AbstractC0053a
    /* renamed from: a */
    public void mo25858a(LinearSystem.AbstractC0053a aVar) {
        if (aVar instanceof ArrayRow) {
            ArrayRow bVar = (ArrayRow) aVar;
            this.f460a = null;
            this.f463d.m26113a();
            for (int i = 0; i < bVar.f463d.f248a; i++) {
                this.f463d.m26105a(bVar.f463d.m26111a(i), bVar.f463d.m26100b(i), true);
            }
        }
    }

    @Override // android.support.constraint.p012a.LinearSystem.AbstractC0053a
    /* renamed from: d */
    public void mo25856d(SolverVariable hVar) {
        float f = 1.0f;
        if (hVar.f525c != 1) {
            if (hVar.f525c == 2) {
                f = 1000.0f;
            } else if (hVar.f525c == 3) {
                f = 1000000.0f;
            } else if (hVar.f525c == 4) {
                f = 1.0E9f;
            } else if (hVar.f525c == 5) {
                f = 1.0E12f;
            }
        }
        this.f463d.m26106a(hVar, f);
    }

    @Override // android.support.constraint.p012a.LinearSystem.AbstractC0053a
    /* renamed from: g */
    public SolverVariable mo25854g() {
        return this.f460a;
    }
}
