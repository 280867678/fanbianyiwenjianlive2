package defpackage;

import android.support.annotation.FloatRange;
import android.support.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BaseKeyframeAnimation.java */
/* renamed from: a0  reason: default package */
/* loaded from: classes.dex */
public abstract class a0<K, A> {
    private final List<? extends e3<K>> c;
    @Nullable
    protected g3<A> e;
    @Nullable
    private e3<K> f;
    final List<a> a = new ArrayList();
    private boolean b = false;
    private float d = 0.0f;

    /* compiled from: BaseKeyframeAnimation.java */
    /* renamed from: a0$a */
    /* loaded from: classes.dex */
    public interface a {
        void a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a0(List<? extends e3<K>> list) {
        this.c = list;
    }

    private e3<K> g() {
        List<? extends e3<K>> list;
        e3<K> e3Var = this.f;
        if (e3Var != null && e3Var.a(this.d)) {
            return this.f;
        }
        e3<K> e3Var2 = this.c.get(list.size() - 1);
        if (this.d < e3Var2.b()) {
            for (int size = this.c.size() - 1; size >= 0; size--) {
                e3Var2 = this.c.get(size);
                if (e3Var2.a(this.d)) {
                    break;
                }
            }
        }
        this.f = e3Var2;
        return e3Var2;
    }

    private float h() {
        e3<K> g = g();
        if (g.c()) {
            return 0.0f;
        }
        return g.d.getInterpolation(b());
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    private float i() {
        if (this.c.isEmpty()) {
            return 0.0f;
        }
        return this.c.get(0).b();
    }

    abstract A a(e3<K> e3Var, float f);

    public void a(a aVar) {
        this.a.add(aVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public float b() {
        if (this.b) {
            return 0.0f;
        }
        e3<K> g = g();
        if (g.c()) {
            return 0.0f;
        }
        return (this.d - g.b()) / (g.a() - g.b());
    }

    public float c() {
        return this.d;
    }

    public A d() {
        return a(g(), h());
    }

    public void e() {
        for (int i = 0; i < this.a.size(); i++) {
            this.a.get(i).a();
        }
    }

    public void f() {
        this.b = true;
    }

    public void a(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        if (f < i()) {
            f = i();
        } else if (f > a()) {
            f = a();
        }
        if (f != this.d) {
            this.d = f;
            e();
        }
    }

    @FloatRange(from = 0.0d, to = 1.0d)
    float a() {
        if (this.c.isEmpty()) {
            return 1.0f;
        }
        List<? extends e3<K>> list = this.c;
        return list.get(list.size() - 1).a();
    }

    public void a(@Nullable g3<A> g3Var) {
        g3<A> g3Var2 = this.e;
        if (g3Var2 != null) {
            g3Var2.a((a0<?, ?>) null);
        }
        this.e = g3Var;
        if (g3Var != null) {
            g3Var.a((a0<?, ?>) this);
        }
    }
}
