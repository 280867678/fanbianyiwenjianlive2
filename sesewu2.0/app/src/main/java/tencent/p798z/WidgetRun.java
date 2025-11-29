package tencent.p798z;

import tencent.p767y.ConstraintAnchor;
import tencent.p767y.ConstraintWidget;

/* renamed from: tencent.z.m */
/* loaded from: classes.dex */
public abstract class WidgetRun implements AbstractC7116d {

    /* renamed from: a */
    public int f26817a;

    /* renamed from: b */
    public ConstraintWidget f26818b;

    /* renamed from: c */
    public RunGroup f26819c;

    /* renamed from: d */
    public ConstraintWidget.EnumC6848a f26820d;

    /* renamed from: e */
    public DimensionDependency f26821e = new DimensionDependency(this);

    /* renamed from: f */
    public int f26822f = 0;

    /* renamed from: g */
    public boolean f26823g = false;

    /* renamed from: h */
    public DependencyNode f26824h = new DependencyNode(this);

    /* renamed from: i */
    public DependencyNode f26825i = new DependencyNode(this);

    /* renamed from: j */
    public EnumC7118a f26826j = EnumC7118a.NONE;

    /* compiled from: WidgetRun.java */
    /* renamed from: tencent.z.m$a */
    /* loaded from: classes.dex */
    public enum EnumC7118a {
        NONE,
        START,
        END,
        CENTER
    }

    public WidgetRun(ConstraintWidget dVar) {
        this.f26818b = dVar;
    }

    @Override // tencent.p798z.AbstractC7116d
    /* renamed from: a */
    public void mo453a(AbstractC7116d dVar) {
    }

    /* renamed from: b */
    public final void m452b(DependencyNode fVar, DependencyNode fVar2, int i) {
        fVar.f26800l.add(fVar2);
        fVar.f26794f = i;
        fVar2.f26799k.add(fVar);
    }

    /* renamed from: c */
    public final void m451c(DependencyNode fVar, DependencyNode fVar2, int i, DimensionDependency gVar) {
        fVar.f26800l.add(fVar2);
        fVar.f26800l.add(this.f26821e);
        fVar.f26796h = i;
        fVar.f26797i = gVar;
        fVar2.f26799k.add(fVar);
        gVar.f26799k.add(fVar);
    }

    /* renamed from: d */
    public abstract void mo450d();

    /* renamed from: e */
    public abstract void mo449e();

    /* renamed from: f */
    public abstract void mo448f();

    /* renamed from: g */
    public final int m447g(int i, int i2) {
        int i3;
        if (i2 == 0) {
            ConstraintWidget dVar = this.f26818b;
            int i4 = dVar.f25703n;
            i3 = Math.max(dVar.f25701m, i);
            if (i4 > 0) {
                i3 = Math.min(i4, i);
            }
            if (i3 == i) {
                return i;
            }
        } else {
            ConstraintWidget dVar2 = this.f26818b;
            int i5 = dVar2.f25709q;
            i3 = Math.max(dVar2.f25707p, i);
            if (i5 > 0) {
                i3 = Math.min(i5, i);
            }
            if (i3 == i) {
                return i;
            }
        }
        return i3;
    }

    /* renamed from: h */
    public final DependencyNode m446h(ConstraintAnchor cVar) {
        ConstraintAnchor cVar2 = cVar.f25635d;
        if (cVar2 == null) {
            return null;
        }
        ConstraintWidget dVar = cVar2.f25633b;
        int ordinal = cVar2.f25634c.ordinal();
        if (ordinal == 1) {
            return dVar.f25683d.f26824h;
        }
        if (ordinal == 2) {
            return dVar.f25685e.f26824h;
        }
        if (ordinal == 3) {
            return dVar.f25683d.f26825i;
        }
        if (ordinal == 4) {
            return dVar.f25685e.f26825i;
        }
        if (ordinal != 5) {
            return null;
        }
        return dVar.f25685e.f26815k;
    }

    /* renamed from: i */
    public final DependencyNode m445i(ConstraintAnchor cVar, int i) {
        ConstraintAnchor cVar2 = cVar.f25635d;
        if (cVar2 == null) {
            return null;
        }
        ConstraintWidget dVar = cVar2.f25633b;
        WidgetRun mVar = i == 0 ? dVar.f25683d : dVar.f25685e;
        int ordinal = cVar2.f25634c.ordinal();
        if (ordinal == 1 || ordinal == 2) {
            return mVar.f26824h;
        }
        if (ordinal == 3 || ordinal == 4) {
            return mVar.f26825i;
        }
        return null;
    }

    /* renamed from: j */
    public long mo444j() {
        DimensionDependency gVar = this.f26821e;
        if (gVar.f26798j) {
            return gVar.f26795g;
        }
        return 0L;
    }

    /* renamed from: k */
    public abstract boolean mo443k();

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0053, code lost:
        if (r10.f26817a == 3) goto L48;
     */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m442l(tencent.p767y.ConstraintAnchor r13, tencent.p767y.ConstraintAnchor r14, int r15) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p798z.WidgetRun.m442l(tencent.y.c, tencent.y.c, int):void");
    }
}
