package tencent.p798z;

import java.util.ArrayList;
import java.util.Iterator;
import tencent.p583s1.outline;
import tencent.p767y.ConstraintAnchor;
import tencent.p767y.ConstraintWidget;
import tencent.p767y.ConstraintWidgetContainer;

/* renamed from: tencent.z.c */
/* loaded from: classes.dex */
public class ChainRun extends WidgetRun {

    /* renamed from: k */
    public ArrayList<WidgetRun> f26779k = new ArrayList<>();

    /* renamed from: l */
    public int f26780l;

    public ChainRun(ConstraintWidget dVar, int i) {
        super(dVar);
        ConstraintWidget dVar2;
        WidgetRun mVar;
        int i2;
        WidgetRun mVar2;
        this.f26822f = i;
        ConstraintWidget dVar3 = this.f26818b;
        ConstraintWidget q = dVar3.m1156q(i);
        while (true) {
            dVar3 = q;
            dVar2 = dVar3;
            if (dVar3 == null) {
                break;
            }
            q = dVar3.m1156q(this.f26822f);
        }
        this.f26818b = dVar2;
        ArrayList<WidgetRun> arrayList = this.f26779k;
        int i3 = this.f26822f;
        if (i3 == 0) {
            mVar = dVar2.f25683d;
        } else {
            mVar = i3 == 1 ? dVar2.f25685e : null;
        }
        arrayList.add(mVar);
        ConstraintWidget p = dVar2.m1157p(this.f26822f);
        while (p != null) {
            ArrayList<WidgetRun> arrayList2 = this.f26779k;
            int i4 = this.f26822f;
            if (i4 == 0) {
                mVar2 = p.f25683d;
            } else {
                mVar2 = i4 == 1 ? p.f25685e : null;
            }
            arrayList2.add(mVar2);
            p = p.m1157p(this.f26822f);
        }
        Iterator<WidgetRun> it = this.f26779k.iterator();
        while (it.hasNext()) {
            WidgetRun next = it.next();
            int i5 = this.f26822f;
            if (i5 == 0) {
                next.f26818b.f25679b = this;
            } else if (i5 == 1) {
                next.f26818b.f25681c = this;
            }
        }
        if ((this.f26822f == 0 && ((ConstraintWidgetContainer) this.f26818b.f25663M).f25737G0) && this.f26779k.size() > 1) {
            ArrayList<WidgetRun> arrayList3 = this.f26779k;
            this.f26818b = arrayList3.get(arrayList3.size() - 1).f26818b;
        }
        if (this.f26822f == 0) {
            i2 = this.f26818b.f25716t0;
        } else {
            i2 = this.f26818b.f25718u0;
        }
        this.f26780l = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:274:0x03f3, code lost:
        r10 = r10 - r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    @Override // tencent.p798z.WidgetRun, tencent.p798z.AbstractC7116d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo453a(tencent.p798z.AbstractC7116d r27) {
        /*
            Method dump skipped, instructions count: 1050
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p798z.ChainRun.mo453a(tencent.z.d):void");
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: d */
    public void mo450d() {
        Iterator<WidgetRun> it = this.f26779k.iterator();
        while (it.hasNext()) {
            it.next().mo450d();
        }
        int size = this.f26779k.size();
        if (size >= 1) {
            ConstraintWidget dVar = this.f26779k.get(0).f26818b;
            ConstraintWidget dVar2 = this.f26779k.get(size - 1).f26818b;
            if (this.f26822f == 0) {
                ConstraintAnchor cVar = dVar.f25649A;
                ConstraintAnchor cVar2 = dVar2.f25653C;
                DependencyNode i = m445i(cVar, 0);
                int c = cVar.m1181c();
                ConstraintWidget m = m471m();
                if (m != null) {
                    c = m.f25649A.m1181c();
                }
                if (i != null) {
                    DependencyNode fVar = this.f26824h;
                    fVar.f26800l.add(i);
                    fVar.f26794f = c;
                    i.f26799k.add(fVar);
                }
                DependencyNode i2 = m445i(cVar2, 0);
                int c2 = cVar2.m1181c();
                ConstraintWidget n = m470n();
                if (n != null) {
                    c2 = n.f25653C.m1181c();
                }
                if (i2 != null) {
                    DependencyNode fVar2 = this.f26825i;
                    fVar2.f26800l.add(i2);
                    fVar2.f26794f = -c2;
                    i2.f26799k.add(fVar2);
                }
            } else {
                ConstraintAnchor cVar3 = dVar.f25651B;
                ConstraintAnchor cVar4 = dVar2.f25654D;
                DependencyNode i3 = m445i(cVar3, 1);
                int c3 = cVar3.m1181c();
                ConstraintWidget m2 = m471m();
                if (m2 != null) {
                    c3 = m2.f25651B.m1181c();
                }
                if (i3 != null) {
                    DependencyNode fVar3 = this.f26824h;
                    fVar3.f26800l.add(i3);
                    fVar3.f26794f = c3;
                    i3.f26799k.add(fVar3);
                }
                DependencyNode i4 = m445i(cVar4, 1);
                int c4 = cVar4.m1181c();
                ConstraintWidget n2 = m470n();
                if (n2 != null) {
                    c4 = n2.f25654D.m1181c();
                }
                if (i4 != null) {
                    DependencyNode fVar4 = this.f26825i;
                    fVar4.f26800l.add(i4);
                    fVar4.f26794f = -c4;
                    i4.f26799k.add(fVar4);
                }
            }
            this.f26824h.f26789a = this;
            this.f26825i.f26789a = this;
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: e */
    public void mo449e() {
        for (int i = 0; i < this.f26779k.size(); i++) {
            this.f26779k.get(i).mo449e();
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: f */
    public void mo448f() {
        this.f26819c = null;
        Iterator<WidgetRun> it = this.f26779k.iterator();
        while (it.hasNext()) {
            it.next().mo448f();
        }
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: j */
    public long mo444j() {
        int size = this.f26779k.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            WidgetRun mVar = this.f26779k.get(i);
            j = mVar.f26825i.f26794f + mVar.mo444j() + j + mVar.f26824h.f26794f;
        }
        return j;
    }

    @Override // tencent.p798z.WidgetRun
    /* renamed from: k */
    public boolean mo443k() {
        int size = this.f26779k.size();
        for (int i = 0; i < size; i++) {
            if (!this.f26779k.get(i).mo443k()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: m */
    public final ConstraintWidget m471m() {
        for (int i = 0; i < this.f26779k.size(); i++) {
            ConstraintWidget dVar = this.f26779k.get(i).f26818b;
            if (dVar.f25686e0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    /* renamed from: n */
    public final ConstraintWidget m470n() {
        for (int size = this.f26779k.size() - 1; size >= 0; size--) {
            ConstraintWidget dVar = this.f26779k.get(size).f26818b;
            if (dVar.f25686e0 != 8) {
                return dVar;
            }
        }
        return null;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("ChainRun ");
        T.append(this.f26822f == 0 ? "horizontal : " : "vertical : ");
        String sb = T.toString();
        Iterator<WidgetRun> it = this.f26779k.iterator();
        while (it.hasNext()) {
            String D = outline.m3662D(sb, "<");
            sb = outline.m3662D(D + it.next(), "> ");
        }
        return sb;
    }
}
