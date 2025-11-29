package p421f.p439y.p440e;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p421f.p435x.p437c.C7261l;
import p421f.p439y.AbstractC7273a;

/* renamed from: f.y.e.a */
/* loaded from: classes2.dex */
public final class C7279a extends AbstractC7273a {
    @Override // p421f.p439y.AbstractC7276c
    /* renamed from: e */
    public int mo1822e(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // p421f.p439y.AbstractC7273a
    /* renamed from: f */
    public Random mo1821f() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        C7261l.m1864d(current, "ThreadLocalRandom.current()");
        return current;
    }
}
