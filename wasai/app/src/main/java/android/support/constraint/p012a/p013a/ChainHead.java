package android.support.constraint.p012a.p013a;

import android.support.constraint.p012a.p013a.ConstraintWidget;
import java.util.ArrayList;

/* renamed from: android.support.constraint.a.a.d */
/* loaded from: classes.dex */
public class ChainHead {

    /* renamed from: a */
    protected ConstraintWidget f262a;

    /* renamed from: b */
    protected ConstraintWidget f263b;

    /* renamed from: c */
    protected ConstraintWidget f264c;

    /* renamed from: d */
    protected ConstraintWidget f265d;

    /* renamed from: e */
    protected ConstraintWidget f266e;

    /* renamed from: f */
    protected ConstraintWidget f267f;

    /* renamed from: g */
    protected ConstraintWidget f268g;

    /* renamed from: h */
    protected ArrayList<ConstraintWidget> f269h;

    /* renamed from: i */
    protected int f270i;

    /* renamed from: j */
    protected int f271j;

    /* renamed from: k */
    protected float f272k = 0.0f;

    /* renamed from: l */
    protected boolean f273l;

    /* renamed from: m */
    protected boolean f274m;

    /* renamed from: n */
    protected boolean f275n;

    /* renamed from: o */
    private int f276o;

    /* renamed from: p */
    private boolean f277p;

    /* renamed from: q */
    private boolean f278q;

    public ChainHead(ConstraintWidget fVar, int i, boolean z) {
        this.f277p = false;
        this.f262a = fVar;
        this.f276o = i;
        this.f277p = z;
    }

    /* renamed from: a */
    private static boolean m26081a(ConstraintWidget fVar, int i) {
        return fVar.m26013l() != 8 && fVar.f310C[i] == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT && (fVar.f360g[i] == 0 || fVar.f360g[i] == 3);
    }

    /* renamed from: b */
    private void m26080b() {
        int i = this.f276o * 2;
        boolean z = false;
        ConstraintWidget fVar = this.f262a;
        ConstraintWidget fVar2 = fVar;
        boolean z2 = false;
        while (!z2) {
            this.f270i++;
            fVar = null;
            fVar.f339af[this.f276o] = null;
            fVar.f338ae[this.f276o] = null;
            if (fVar.m26013l() != 8) {
                if (this.f263b == null) {
                    this.f263b = fVar;
                }
                this.f265d = fVar;
                if (fVar.f310C[this.f276o] == ConstraintWidget.EnumC0050a.MATCH_CONSTRAINT && (fVar.f360g[this.f276o] == 0 || fVar.f360g[this.f276o] == 3 || fVar.f360g[this.f276o] == 2)) {
                    this.f271j++;
                    float f = fVar.f337ad[this.f276o];
                    if (f > 0.0f) {
                        this.f272k += fVar.f337ad[this.f276o];
                    }
                    if (m26081a(fVar, this.f276o)) {
                        if (f < 0.0f) {
                            this.f273l = true;
                        } else {
                            this.f274m = true;
                        }
                        if (this.f269h == null) {
                            this.f269h = new ArrayList<>();
                        }
                        this.f269h.add(fVar);
                    }
                    if (this.f267f == null) {
                        this.f267f = fVar;
                    }
                    ConstraintWidget fVar3 = this.f268g;
                    if (fVar3 != null) {
                        fVar3.f338ae[this.f276o] = fVar;
                    }
                    this.f268g = fVar;
                }
            }
            if (fVar2 != fVar) {
                fVar2.f339af[this.f276o] = fVar;
            }
            ConstraintAnchor eVar = fVar.f308A[i + 1].f281c;
            if (eVar != null) {
                ConstraintWidget fVar4 = eVar.f279a;
                if (fVar4.f308A[i].f281c != null && fVar4.f308A[i].f281c.f279a == fVar) {
                    fVar = fVar4;
                }
            }
            if (fVar == null) {
                fVar = fVar;
                z2 = true;
            }
            fVar2 = fVar;
        }
        this.f264c = fVar;
        if (this.f276o != 0 || !this.f277p) {
            this.f266e = this.f262a;
        } else {
            this.f266e = this.f264c;
        }
        if (this.f274m && this.f273l) {
            z = true;
        }
        this.f275n = z;
    }

    /* renamed from: a */
    public void m26082a() {
        if (!this.f278q) {
            m26080b();
        }
        this.f278q = true;
    }
}
