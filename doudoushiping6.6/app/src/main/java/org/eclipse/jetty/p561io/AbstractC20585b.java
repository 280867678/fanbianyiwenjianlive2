package org.eclipse.jetty.p561io;

import org.eclipse.jetty.p561io.Buffers;
import org.eclipse.jetty.p561io.p562a.C20565c;
import org.eclipse.jetty.p561io.p562a.C20566d;

/* renamed from: org.eclipse.jetty.io.b */
/* loaded from: classes.dex */
public abstract class AbstractC20585b implements Buffers {

    /* renamed from: a */
    protected final Buffers.Type f63947a;

    /* renamed from: b */
    protected final int f63948b;

    /* renamed from: c */
    protected final Buffers.Type f63949c;

    /* renamed from: d */
    protected final int f63950d;

    /* renamed from: e */
    protected final Buffers.Type f63951e;

    public AbstractC20585b(Buffers.Type type, int i, Buffers.Type type2, int i2, Buffers.Type type3) {
        this.f63947a = type;
        this.f63948b = i;
        this.f63949c = type2;
        this.f63950d = i2;
        this.f63951e = type3;
    }

    /* renamed from: a */
    public int m5492a() {
        return this.f63950d;
    }

    /* renamed from: b */
    public int m5489b() {
        return this.f63948b;
    }

    /* renamed from: org.eclipse.jetty.io.b$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C205861 {

        /* renamed from: a */
        static final /* synthetic */ int[] f63952a = new int[Buffers.Type.values().length];

        static {
            try {
                f63952a[Buffers.Type.BYTE_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63952a[Buffers.Type.DIRECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63952a[Buffers.Type.INDIRECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: c */
    public final AbstractC20592e m5487c() {
        int i = C205861.f63952a[this.f63947a.ordinal()];
        if (i == 1) {
            return new C20599j(this.f63948b);
        }
        if (i == 2) {
            return new C20565c(this.f63948b);
        }
        if (i == 3) {
            return new C20566d(this.f63948b);
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public final AbstractC20592e m5486d() {
        int i = C205861.f63952a[this.f63949c.ordinal()];
        if (i == 1) {
            return new C20599j(this.f63950d);
        }
        if (i == 2) {
            return new C20565c(this.f63950d);
        }
        if (i == 3) {
            return new C20566d(this.f63950d);
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public final AbstractC20592e m5491a(int i) {
        int i2 = C205861.f63952a[this.f63951e.ordinal()];
        if (i2 == 1) {
            return new C20599j(i);
        }
        if (i2 == 2) {
            return new C20565c(i);
        }
        if (i2 == 3) {
            return new C20566d(i);
        }
        throw new IllegalStateException();
    }

    /* renamed from: a */
    public final boolean m5490a(AbstractC20592e eVar) {
        if (eVar.mo5364B() == this.f63948b) {
            int i = C205861.f63952a[this.f63947a.ordinal()];
            if (i == 1) {
                return (eVar instanceof C20599j) && !(eVar instanceof C20566d);
            }
            if (i == 2) {
                return eVar instanceof C20565c;
            }
            if (i == 3) {
                return eVar instanceof C20566d;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m5488b(AbstractC20592e eVar) {
        if (eVar.mo5364B() == this.f63950d) {
            int i = C205861.f63952a[this.f63949c.ordinal()];
            if (i == 1) {
                return (eVar instanceof C20599j) && !(eVar instanceof C20566d);
            }
            if (i == 2) {
                return eVar instanceof C20565c;
            }
            if (i == 3) {
                return eVar instanceof C20566d;
            }
        }
        return false;
    }

    public String toString() {
        return String.format("%s [%d,%d]", getClass().getSimpleName(), Integer.valueOf(this.f63948b), Integer.valueOf(this.f63950d));
    }
}
