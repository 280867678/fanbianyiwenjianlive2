package p426f.p444y.p445e;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p426f.p440x.p442c.C7603l;
import p426f.p444y.AbstractC7616a;

/* renamed from: f.y.e.a */
/* loaded from: classes2.dex */
public final class C7622a extends AbstractC7616a {
    @Override // p426f.p444y.AbstractC7619c
    /* renamed from: e */
    public int mo1939e(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // p426f.p444y.AbstractC7616a
    /* renamed from: f */
    public Random mo1938f() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        C7603l.m1981d(current, "ThreadLocalRandom.current()");
        return current;
    }
}
