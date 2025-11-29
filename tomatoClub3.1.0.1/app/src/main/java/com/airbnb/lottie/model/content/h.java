package com.airbnb.lottie.model.content;

import android.graphics.PointF;
import android.support.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeData.java */
/* loaded from: classes.dex */
public class h {
    private final List<s0> a = new ArrayList();
    private PointF b;
    private boolean c;

    public h(PointF pointF, boolean z, List<s0> list) {
        this.b = pointF;
        this.c = z;
        this.a.addAll(list);
    }

    private void a(float f, float f2) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.b.set(f, f2);
    }

    public PointF b() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public String toString() {
        return "ShapeData{numCurves=" + this.a.size() + "closed=" + this.c + '}';
    }

    public List<s0> a() {
        return this.a;
    }

    public void a(h hVar, h hVar2, @FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (this.b == null) {
            this.b = new PointF();
        }
        this.c = hVar.c() || hVar2.c();
        if (this.a.isEmpty() || this.a.size() == hVar.a().size() || this.a.size() == hVar2.a().size()) {
            if (this.a.isEmpty()) {
                for (int size = hVar.a().size() - 1; size >= 0; size--) {
                    this.a.add(new s0());
                }
            }
            PointF b = hVar.b();
            PointF b2 = hVar2.b();
            a(c3.c(b.x, b2.x, f), c3.c(b.y, b2.y, f));
            for (int size2 = this.a.size() - 1; size2 >= 0; size2--) {
                s0 s0Var = hVar.a().get(size2);
                s0 s0Var2 = hVar2.a().get(size2);
                PointF a = s0Var.a();
                PointF b3 = s0Var.b();
                PointF c = s0Var.c();
                PointF a2 = s0Var2.a();
                PointF b4 = s0Var2.b();
                PointF c2 = s0Var2.c();
                this.a.get(size2).a(c3.c(a.x, a2.x, f), c3.c(a.y, a2.y, f));
                this.a.get(size2).b(c3.c(b3.x, b4.x, f), c3.c(b3.y, b4.y, f));
                this.a.get(size2).c(c3.c(c.x, c2.x, f), c3.c(c.y, c2.y, f));
            }
            return;
        }
        throw new IllegalStateException("Curves must have the same number of control points. This: " + a().size() + "\tShape 1: " + hVar.a().size() + "\tShape 2: " + hVar2.a().size());
    }

    public h() {
    }
}
