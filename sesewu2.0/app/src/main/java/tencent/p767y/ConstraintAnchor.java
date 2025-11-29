package tencent.p767y;

import java.util.HashSet;
import java.util.Iterator;
import tencent.p736x.SolverVariable;

/* renamed from: tencent.y.c */
/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: b */
    public final ConstraintWidget f25633b;

    /* renamed from: c */
    public final EnumC6847a f25634c;

    /* renamed from: d */
    public ConstraintAnchor f25635d;

    /* renamed from: g */
    public SolverVariable f25638g;

    /* renamed from: a */
    public HashSet<ConstraintAnchor> f25632a = null;

    /* renamed from: e */
    public int f25636e = 0;

    /* renamed from: f */
    public int f25637f = -1;

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: tencent.y.c$a */
    /* loaded from: classes.dex */
    public enum EnumC6847a {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    public ConstraintAnchor(ConstraintWidget dVar, EnumC6847a aVar) {
        this.f25633b = dVar;
        this.f25634c = aVar;
    }

    /* renamed from: a */
    public boolean m1183a(ConstraintAnchor cVar, int i) {
        return m1182b(cVar, i, -1, false);
    }

    /* renamed from: b */
    public boolean m1182b(ConstraintAnchor cVar, int i, int i2, boolean z) {
        if (cVar == null) {
            m1176h();
            return true;
        } else if (!z && !m1177g(cVar)) {
            return false;
        } else {
            this.f25635d = cVar;
            if (cVar.f25632a == null) {
                cVar.f25632a = new HashSet<>();
            }
            this.f25635d.f25632a.add(this);
            if (i > 0) {
                this.f25636e = i;
            } else {
                this.f25636e = 0;
            }
            this.f25637f = i2;
            return true;
        }
    }

    /* renamed from: c */
    public int m1181c() {
        ConstraintAnchor cVar;
        if (this.f25633b.f25686e0 == 8) {
            return 0;
        }
        int i = this.f25637f;
        return (i <= -1 || (cVar = this.f25635d) == null || cVar.f25633b.f25686e0 != 8) ? this.f25636e : i;
    }

    /* renamed from: d */
    public final ConstraintAnchor m1180d() {
        switch (this.f25634c.ordinal()) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return this.f25633b.f25653C;
            case 2:
                return this.f25633b.f25654D;
            case 3:
                return this.f25633b.f25649A;
            case 4:
                return this.f25633b.f25651B;
            default:
                throw new AssertionError(this.f25634c.name());
        }
    }

    /* renamed from: e */
    public boolean m1179e() {
        HashSet<ConstraintAnchor> hashSet = this.f25632a;
        if (hashSet == null) {
            return false;
        }
        Iterator<ConstraintAnchor> it = hashSet.iterator();
        while (it.hasNext()) {
            if (it.next().m1180d().m1178f()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: f */
    public boolean m1178f() {
        return this.f25635d != null;
    }

    /* renamed from: g */
    public boolean m1177g(ConstraintAnchor cVar) {
        EnumC6847a aVar = EnumC6847a.CENTER_Y;
        EnumC6847a aVar2 = EnumC6847a.CENTER_X;
        EnumC6847a aVar3 = EnumC6847a.BASELINE;
        boolean z = false;
        if (cVar == null) {
            return false;
        }
        EnumC6847a aVar4 = cVar.f25634c;
        EnumC6847a aVar5 = this.f25634c;
        if (aVar4 == aVar5) {
            return aVar5 != aVar3 || (cVar.f25633b.f25725y && this.f25633b.f25725y);
        }
        switch (aVar5.ordinal()) {
            case 0:
            case 5:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z2 = aVar4 == EnumC6847a.LEFT || aVar4 == EnumC6847a.RIGHT;
                if (!(cVar.f25633b instanceof Guideline)) {
                    return z2;
                }
                if (z2 || aVar4 == aVar2) {
                    z = true;
                }
                return z;
            case 2:
            case 4:
                boolean z3 = aVar4 == EnumC6847a.TOP || aVar4 == EnumC6847a.BOTTOM;
                if (!(cVar.f25633b instanceof Guideline)) {
                    return z3;
                }
                if (z3 || aVar4 == aVar) {
                    z = true;
                }
                return z;
            case 6:
                return (aVar4 == aVar3 || aVar4 == aVar2 || aVar4 == aVar) ? false : true;
            default:
                throw new AssertionError(this.f25634c.name());
        }
    }

    /* renamed from: h */
    public void m1176h() {
        HashSet<ConstraintAnchor> hashSet;
        ConstraintAnchor cVar = this.f25635d;
        if (!(cVar == null || (hashSet = cVar.f25632a) == null)) {
            hashSet.remove(this);
        }
        this.f25635d = null;
        this.f25636e = 0;
        this.f25637f = -1;
    }

    /* renamed from: i */
    public void m1175i() {
        SolverVariable gVar = this.f25638g;
        if (gVar == null) {
            this.f25638g = new SolverVariable(SolverVariable.EnumC6323a.UNRESTRICTED);
        } else {
            gVar.m1662c();
        }
    }

    /* renamed from: j */
    public void m1174j(int i) {
        if (m1178f()) {
            this.f25637f = i;
        }
    }

    public String toString() {
        return this.f25633b.f25688f0 + ":" + this.f25634c.toString();
    }
}
