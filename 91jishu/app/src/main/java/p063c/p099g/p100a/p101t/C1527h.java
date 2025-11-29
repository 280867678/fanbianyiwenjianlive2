package p063c.p099g.p100a.p101t;

import java.io.File;

/* renamed from: c.g.a.t.g */
/* loaded from: classes.dex */
public class C1526g extends AbstractC1523e {

    /* renamed from: b */
    private final int f6982b;

    public C1526g(int i) {
        if (i > 0) {
            this.f6982b = i;
            return;
        }
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    @Override // p063c.p099g.p100a.p101t.AbstractC1523e
    /* renamed from: b */
    protected boolean mo20453b(File file, long j, int i) {
        return i <= this.f6982b;
    }
}
