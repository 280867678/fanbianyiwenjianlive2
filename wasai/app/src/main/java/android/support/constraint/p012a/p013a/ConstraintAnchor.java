package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.Cache;
import android.support.constraint.p012a.SolverVariable;

/* renamed from: android.support.constraint.a.a.e */
/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: a */
    final ConstraintWidget f279a;

    /* renamed from: b */
    final EnumC0048c f280b;

    /* renamed from: c */
    ConstraintAnchor f281c;

    /* renamed from: f */
    SolverVariable f284f;

    /* renamed from: g */
    private ResolutionAnchor f285g = new ResolutionAnchor(this);

    /* renamed from: d */
    public int f282d = 0;

    /* renamed from: e */
    int f283e = -1;

    /* renamed from: h */
    private EnumC0047b f286h = EnumC0047b.NONE;

    /* renamed from: i */
    private EnumC0046a f287i = EnumC0046a.RELAXED;

    /* renamed from: j */
    private int f288j = 0;

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: android.support.constraint.a.a.e$a */
    /* loaded from: classes.dex */
    public enum EnumC0046a {
        RELAXED,
        STRICT
    }

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: android.support.constraint.a.a.e$b */
    /* loaded from: classes.dex */
    public enum EnumC0047b {
        NONE,
        STRONG,
        WEAK
    }

    /* compiled from: ConstraintAnchor.java */
    /* renamed from: android.support.constraint.a.a.e$c */
    /* loaded from: classes.dex */
    public enum EnumC0048c {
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

    /* renamed from: a */
    public ResolutionAnchor m26079a() {
        return this.f285g;
    }

    public ConstraintAnchor(ConstraintWidget fVar, EnumC0048c cVar) {
        this.f279a = fVar;
        this.f280b = cVar;
    }

    /* renamed from: b */
    public SolverVariable m26074b() {
        return this.f284f;
    }

    /* renamed from: a */
    public void m26075a(Cache cVar) {
        SolverVariable hVar = this.f284f;
        if (hVar == null) {
            this.f284f = new SolverVariable(SolverVariable.EnumC0056a.UNRESTRICTED, null);
        } else {
            hVar.m25847b();
        }
    }

    /* renamed from: c */
    public ConstraintWidget m26073c() {
        return this.f279a;
    }

    /* renamed from: d */
    public EnumC0048c m26072d() {
        return this.f280b;
    }

    /* renamed from: e */
    public int m26071e() {
        ConstraintAnchor eVar;
        if (this.f279a.m26013l() == 8) {
            return 0;
        }
        if (this.f283e <= -1 || (eVar = this.f281c) == null || eVar.f279a.m26013l() != 8) {
            return this.f282d;
        }
        return this.f283e;
    }

    /* renamed from: f */
    public EnumC0047b m26070f() {
        return this.f286h;
    }

    /* renamed from: g */
    public ConstraintAnchor m26069g() {
        return this.f281c;
    }

    /* renamed from: h */
    public int m26068h() {
        return this.f288j;
    }

    /* renamed from: i */
    public void m26067i() {
        this.f281c = null;
        this.f282d = 0;
        this.f283e = -1;
        this.f286h = EnumC0047b.STRONG;
        this.f288j = 0;
        this.f287i = EnumC0046a.RELAXED;
        this.f285g.mo25929b();
    }

    /* renamed from: a */
    public boolean m26076a(ConstraintAnchor eVar, int i, EnumC0047b bVar, int i2) {
        return m26077a(eVar, i, -1, bVar, i2, false);
    }

    /* renamed from: a */
    public boolean m26077a(ConstraintAnchor eVar, int i, int i2, EnumC0047b bVar, int i3, boolean z) {
        if (eVar == null) {
            this.f281c = null;
            this.f282d = 0;
            this.f283e = -1;
            this.f286h = EnumC0047b.NONE;
            this.f288j = 2;
            return true;
        } else if (!z && !m26078a(eVar)) {
            return false;
        } else {
            this.f281c = eVar;
            if (i > 0) {
                this.f282d = i;
            } else {
                this.f282d = 0;
            }
            this.f283e = i2;
            this.f286h = bVar;
            this.f288j = i3;
            return true;
        }
    }

    /* renamed from: j */
    public boolean m26066j() {
        return this.f281c != null;
    }

    /* renamed from: a */
    public boolean m26078a(ConstraintAnchor eVar) {
        if (eVar == null) {
            return false;
        }
        EnumC0048c d = eVar.m26072d();
        EnumC0048c cVar = this.f280b;
        if (d == cVar) {
            return cVar != EnumC0048c.BASELINE || (eVar.m26073c().m25990z() && m26073c().m25990z());
        }
        switch (this.f280b) {
            case CENTER:
                return (d == EnumC0048c.BASELINE || d == EnumC0048c.CENTER_X || d == EnumC0048c.CENTER_Y) ? false : true;
            case LEFT:
            case RIGHT:
                boolean z = d == EnumC0048c.LEFT || d == EnumC0048c.RIGHT;
                return eVar.m26073c() instanceof Guideline ? z || d == EnumC0048c.CENTER_X : z;
            case TOP:
            case BOTTOM:
                boolean z2 = d == EnumC0048c.TOP || d == EnumC0048c.BOTTOM;
                return eVar.m26073c() instanceof Guideline ? z2 || d == EnumC0048c.CENTER_Y : z2;
            case BASELINE:
            case CENTER_X:
            case CENTER_Y:
            case NONE:
                return false;
            default:
                throw new AssertionError(this.f280b.name());
        }
    }

    public String toString() {
        return this.f279a.m26011m() + ":" + this.f280b.toString();
    }
}
