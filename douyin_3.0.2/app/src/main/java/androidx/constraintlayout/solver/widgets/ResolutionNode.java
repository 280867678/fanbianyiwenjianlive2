package androidx.constraintlayout.solver.widgets;

import java.util.HashSet;
import java.util.Iterator;

/* renamed from: androidx.constraintlayout.solver.widgets.n */
/* loaded from: classes.dex */
public class ResolutionNode {

    /* renamed from: o */
    public static final int f2285o = 0;

    /* renamed from: p */
    public static final int f2286p = 1;

    /* renamed from: q */
    public static final int f2287q = 2;

    /* renamed from: n */
    HashSet<ResolutionNode> f2288n = new HashSet<>(2);

    /* renamed from: r */
    int f2289r = 0;

    /* renamed from: a */
    public void mo36748a() {
    }

    /* renamed from: a */
    public void mo36747a(ResolutionDimension mVar) {
    }

    /* renamed from: a */
    public void m36746a(ResolutionNode nVar) {
        this.f2288n.add(nVar);
    }

    /* renamed from: b */
    public void mo36745b() {
        this.f2289r = 0;
        this.f2288n.clear();
    }

    /* renamed from: e */
    public void m36744e() {
        this.f2289r = 0;
        Iterator<ResolutionNode> it = this.f2288n.iterator();
        while (it.hasNext()) {
            it.next().m36744e();
        }
    }

    /* renamed from: f */
    public void m36743f() {
        if (this instanceof ResolutionAnchor) {
            this.f2289r = 0;
        }
        Iterator<ResolutionNode> it = this.f2288n.iterator();
        while (it.hasNext()) {
            it.next().m36743f();
        }
    }

    /* renamed from: g */
    public void m36742g() {
        this.f2289r = 1;
        Iterator<ResolutionNode> it = this.f2288n.iterator();
        while (it.hasNext()) {
            it.next().mo36748a();
        }
    }

    /* renamed from: h */
    public boolean m36741h() {
        return this.f2289r == 1;
    }
}
