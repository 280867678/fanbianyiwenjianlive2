package p423f.p441y.p442e;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;
import p423f.p437x.p439c.C7234l;
import p423f.p441y.AbstractC7246a;

/* renamed from: f.y.e.a */
/* loaded from: classes2.dex */
public final class C7252a extends AbstractC7246a {
    @Override // p423f.p441y.AbstractC7249c
    /* renamed from: e */
    public int mo25045e(int i, int i2) {
        return ThreadLocalRandom.current().nextInt(i, i2);
    }

    @Override // p423f.p441y.AbstractC7246a
    /* renamed from: f */
    public Random mo25042f() {
        ThreadLocalRandom current = ThreadLocalRandom.current();
        C7234l.m30616d(current, "ThreadLocalRandom.current()");
        return current;
    }
}
