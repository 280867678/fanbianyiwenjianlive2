package b.b.b.w.z;

import b.b.b.k;
import b.b.b.l;
import b.b.b.n;
import b.b.b.o;
import b.b.b.q;
import b.b.b.y.c;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class f extends c {
    public static final Writer p = new a();
    public static final q q = new q("closed");
    public String n;
    public final List<l> m = new ArrayList();
    public l o = n.f2427a;

    /* loaded from: classes.dex */
    public static class a extends Writer {
        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            throw new AssertionError();
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
            throw new AssertionError();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            throw new AssertionError();
        }
    }

    public f() {
        super(p);
    }

    @Override // b.b.b.y.c
    public c A() {
        o oVar = new o();
        R(oVar);
        this.m.add(oVar);
        return this;
    }

    @Override // b.b.b.y.c
    public c C() {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        } else if (Q() instanceof k) {
            List<l> list = this.m;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // b.b.b.y.c
    public c D() {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        } else if (Q() instanceof o) {
            List<l> list = this.m;
            list.remove(list.size() - 1);
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // b.b.b.y.c
    public c E(String str) {
        if (this.m.isEmpty() || this.n != null) {
            throw new IllegalStateException();
        } else if (Q() instanceof o) {
            this.n = str;
            return this;
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // b.b.b.y.c
    public c G() {
        R(n.f2427a);
        return this;
    }

    @Override // b.b.b.y.c
    public c L(long j) {
        R(new q(Long.valueOf(j)));
        return this;
    }

    @Override // b.b.b.y.c
    public c M(Number number) {
        if (number == null) {
            R(n.f2427a);
            return this;
        }
        if (!this.f2564g) {
            double doubleValue = number.doubleValue();
            if (Double.isNaN(doubleValue) || Double.isInfinite(doubleValue)) {
                throw new IllegalArgumentException("JSON forbids NaN and infinities: " + number);
            }
        }
        R(new q(number));
        return this;
    }

    @Override // b.b.b.y.c
    public c N(String str) {
        if (str == null) {
            R(n.f2427a);
            return this;
        }
        R(new q(str));
        return this;
    }

    @Override // b.b.b.y.c
    public c O(boolean z) {
        R(new q(Boolean.valueOf(z)));
        return this;
    }

    public final l Q() {
        List<l> list = this.m;
        return list.get(list.size() - 1);
    }

    public final void R(l lVar) {
        if (this.n != null) {
            if (!(lVar instanceof n) || this.j) {
                ((o) Q()).a(this.n, lVar);
            }
            this.n = null;
        } else if (this.m.isEmpty()) {
            this.o = lVar;
        } else {
            l Q = Q();
            if (Q instanceof k) {
                ((k) Q).f2426b.add(lVar);
                return;
            }
            throw new IllegalStateException();
        }
    }

    @Override // b.b.b.y.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.m.isEmpty()) {
            this.m.add(q);
            return;
        }
        throw new IOException("Incomplete document");
    }

    @Override // b.b.b.y.c, java.io.Flushable
    public void flush() {
    }

    @Override // b.b.b.y.c
    public c z() {
        k kVar = new k();
        R(kVar);
        this.m.add(kVar);
        return this;
    }
}
