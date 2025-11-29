package defpackage;

import java.util.Collections;

/* compiled from: ValueCallbackKeyframeAnimation.java */
/* renamed from: p0  reason: default package */
/* loaded from: classes.dex */
public class p0<K, A> extends a0<K, A> {
    public p0(g3<A> g3Var) {
        super(Collections.emptyList());
        new f3();
        a(g3Var);
    }

    @Override // defpackage.a0
    float a() {
        return 1.0f;
    }

    @Override // defpackage.a0
    A a(e3<K> e3Var, float f) {
        return d();
    }

    @Override // defpackage.a0
    public A d() {
        return this.e.a(0.0f, 0.0f, null, null, c(), c(), c());
    }

    @Override // defpackage.a0
    public void e() {
        if (this.e != null) {
            super.e();
        }
    }
}
