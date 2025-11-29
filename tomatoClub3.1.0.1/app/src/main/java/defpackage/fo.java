package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: Spring.java */
/* renamed from: fo  reason: default package */
/* loaded from: classes2.dex */
public class fo {
    private static int o;
    private go a;
    private boolean b;
    private final String c;
    private double g;
    private double h;
    private final co n;
    private final b d = new b();
    private final b e = new b();
    private final b f = new b();
    private boolean i = true;
    private double j = 0.005d;
    private double k = 0.005d;
    private double l = 0.0d;
    private final CopyOnWriteArraySet<io> m = new CopyOnWriteArraySet<>();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Spring.java */
    /* renamed from: fo$b */
    /* loaded from: classes2.dex */
    public static class b {
        double a;
        double b;

        private b() {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public fo(co coVar) {
        if (coVar != null) {
            this.n = coVar;
            StringBuilder sb = new StringBuilder();
            sb.append("spring:");
            int i = o;
            o = i + 1;
            sb.append(i);
            this.c = sb.toString();
            a(go.c);
            return;
        }
        throw new IllegalArgumentException("Spring cannot be created outside of a BaseSpringSystem");
    }

    public fo a(go goVar) {
        if (goVar != null) {
            this.a = goVar;
            return this;
        }
        throw new IllegalArgumentException("springConfig is required");
    }

    public fo b(double d) {
        a(d, true);
        return this;
    }

    public String c() {
        return this.c;
    }

    public fo d(double d) {
        b bVar = this.d;
        if (d == bVar.b) {
            return this;
        }
        bVar.b = d;
        this.n.a(c());
        return this;
    }

    public boolean e() {
        return this.a.b > 0.0d && ((this.g < this.h && a() > this.h) || (this.g > this.h && a() < this.h));
    }

    public fo f() {
        b bVar = this.d;
        double d = bVar.a;
        this.h = d;
        this.f.a = d;
        bVar.b = 0.0d;
        return this;
    }

    public boolean g() {
        return !d() || !h();
    }

    public boolean h() {
        return this.i;
    }

    public double b() {
        return this.h;
    }

    public fo c(double d) {
        if (this.h == d && d()) {
            return this;
        }
        this.g = a();
        this.h = d;
        this.n.a(c());
        Iterator<io> it2 = this.m.iterator();
        while (it2.hasNext()) {
            it2.next().onSpringEndStateChange(this);
        }
        return this;
    }

    public fo a(double d, boolean z) {
        this.g = d;
        this.d.a = d;
        this.n.a(c());
        Iterator<io> it2 = this.m.iterator();
        while (it2.hasNext()) {
            it2.next().onSpringUpdate(this);
        }
        if (z) {
            f();
        }
        return this;
    }

    private void e(double d) {
        b bVar = this.d;
        b bVar2 = this.e;
        double d2 = 1.0d - d;
        bVar.a = (bVar.a * d) + (bVar2.a * d2);
        bVar.b = (bVar.b * d) + (bVar2.b * d2);
    }

    public boolean d() {
        return Math.abs(this.d.b) <= this.j && (a(this.d) <= this.k || this.a.b == 0.0d);
    }

    public double a() {
        return this.d.a;
    }

    private double a(b bVar) {
        return Math.abs(this.h - bVar.a);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(double d) {
        double d2;
        boolean z;
        boolean d3 = d();
        if (!d3 || !this.i) {
            double d4 = 0.064d;
            if (d <= 0.064d) {
                d4 = d;
            }
            this.l += d4;
            go goVar = this.a;
            double d5 = goVar.b;
            double d6 = goVar.a;
            b bVar = this.d;
            double d7 = bVar.a;
            double d8 = bVar.b;
            b bVar2 = this.f;
            double d9 = bVar2.a;
            double d10 = bVar2.b;
            boolean z2 = d3;
            while (true) {
                d2 = this.l;
                if (d2 < 0.001d) {
                    break;
                }
                this.l = d2 - 0.001d;
                if (this.l < 0.001d) {
                    b bVar3 = this.e;
                    bVar3.a = d7;
                    bVar3.b = d8;
                }
                double d11 = this.h;
                double d12 = ((d11 - d9) * d5) - (d6 * d8);
                double d13 = d8 + (d12 * 0.001d * 0.5d);
                double d14 = ((d11 - (((d8 * 0.001d) * 0.5d) + d7)) * d5) - (d6 * d13);
                double d15 = d8 + (d14 * 0.001d * 0.5d);
                double d16 = ((d11 - (d7 + ((d13 * 0.001d) * 0.5d))) * d5) - (d6 * d15);
                double d17 = d7 + (d15 * 0.001d);
                double d18 = d8 + (d16 * 0.001d);
                d7 += (d8 + ((d13 + d15) * 2.0d) + d18) * 0.16666666666666666d * 0.001d;
                d8 += (d12 + ((d14 + d16) * 2.0d) + (((d11 - d17) * d5) - (d6 * d18))) * 0.16666666666666666d * 0.001d;
                d9 = d17;
                d10 = d18;
            }
            b bVar4 = this.f;
            bVar4.a = d9;
            bVar4.b = d10;
            b bVar5 = this.d;
            bVar5.a = d7;
            bVar5.b = d8;
            if (d2 > 0.0d) {
                e(d2 / 0.001d);
            }
            boolean z3 = true;
            if (d() || (this.b && e())) {
                if (d5 > 0.0d) {
                    double d19 = this.h;
                    this.g = d19;
                    this.d.a = d19;
                } else {
                    this.h = this.d.a;
                    this.g = this.h;
                }
                d(0.0d);
                z2 = true;
            }
            if (this.i) {
                this.i = false;
                z = true;
            } else {
                z = false;
            }
            if (z2) {
                this.i = true;
            } else {
                z3 = false;
            }
            Iterator<io> it2 = this.m.iterator();
            while (it2.hasNext()) {
                io next = it2.next();
                if (z) {
                    next.onSpringActivate(this);
                }
                next.onSpringUpdate(this);
                if (z3) {
                    next.onSpringAtRest(this);
                }
            }
        }
    }

    public fo a(io ioVar) {
        if (ioVar != null) {
            this.m.add(ioVar);
            return this;
        }
        throw new IllegalArgumentException("newListener is required");
    }
}
