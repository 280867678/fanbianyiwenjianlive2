package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import android.support.annotation.AbstractC0243q;
import com.airbnb.lottie.model.C2559a;
import com.airbnb.lottie.p053d.C2519e;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.airbnb.lottie.model.content.h */
/* loaded from: classes2.dex */
public class C2585h {

    /* renamed from: a */
    private final List<C2559a> f5028a = new ArrayList();

    /* renamed from: b */
    private PointF f5029b;

    /* renamed from: c */
    private boolean f5030c;

    public C2585h(PointF pointF, boolean z, List<C2559a> list) {
        this.f5029b = pointF;
        this.f5030c = z;
        this.f5028a.addAll(list);
    }

    public C2585h() {
    }

    /* renamed from: a */
    private void m67289a(float f, float f2) {
        if (this.f5029b == null) {
            this.f5029b = new PointF();
        }
        this.f5029b.set(f, f2);
    }

    /* renamed from: a */
    public PointF m67290a() {
        return this.f5029b;
    }

    /* renamed from: b */
    public boolean m67287b() {
        return this.f5030c;
    }

    /* renamed from: c */
    public List<C2559a> m67286c() {
        return this.f5028a;
    }

    /* renamed from: a */
    public void m67288a(C2585h hVar, C2585h hVar2, @AbstractC0243q(m72211a = 0.0d, m72210b = 1.0d) float f) {
        if (this.f5029b == null) {
            this.f5029b = new PointF();
        }
        this.f5030c = hVar.m67287b() || hVar2.m67287b();
        if (this.f5028a.isEmpty() || this.f5028a.size() == hVar.m67286c().size() || this.f5028a.size() == hVar2.m67286c().size()) {
            if (this.f5028a.isEmpty()) {
                for (int size = hVar.m67286c().size() - 1; size >= 0; size--) {
                    this.f5028a.add(new C2559a());
                }
            }
            PointF a = hVar.m67290a();
            PointF a2 = hVar2.m67290a();
            m67289a(C2519e.m67543a(a.x, a2.x, f), C2519e.m67543a(a.y, a2.y, f));
            for (int size2 = this.f5028a.size() - 1; size2 >= 0; size2--) {
                C2559a aVar = hVar.m67286c().get(size2);
                C2559a aVar2 = hVar2.m67286c().get(size2);
                PointF a3 = aVar.m67373a();
                PointF b = aVar.m67371b();
                PointF c = aVar.m67369c();
                PointF a4 = aVar2.m67373a();
                PointF b2 = aVar2.m67371b();
                PointF c2 = aVar2.m67369c();
                this.f5028a.get(size2).m67372a(C2519e.m67543a(a3.x, a4.x, f), C2519e.m67543a(a3.y, a4.y, f));
                this.f5028a.get(size2).m67370b(C2519e.m67543a(b.x, b2.x, f), C2519e.m67543a(b.y, b2.y, f));
                this.f5028a.get(size2).m67368c(C2519e.m67543a(c.x, c2.x, f), C2519e.m67543a(c.y, c2.y, f));
            }
            return;
        }
        throw new IllegalStateException("Curves must have the same number of control points. This: " + m67286c().size() + "\tShape 1: " + hVar.m67286c().size() + "\tShape 2: " + hVar2.m67286c().size());
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.f5028a.size() + "closed=" + this.f5030c + '}';
    }
}
