package tencent.p092c9;

import java.util.Comparator;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: tencent.c9.n */
/* loaded from: classes.dex */
public abstract class ComparisonChain {

    /* renamed from: a */
    public static final ComparisonChain f6727a = new C1316a();

    /* renamed from: b */
    public static final ComparisonChain f6728b = new C1317b(-1);

    /* renamed from: c */
    public static final ComparisonChain f6729c = new C1317b(1);

    /* compiled from: ComparisonChain.java */
    /* renamed from: tencent.c9.n$a */
    /* loaded from: classes.dex */
    public static class C1316a extends ComparisonChain {
        public C1316a() {
            super(null);
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo9437a(int i, int i2) {
            return m9438f(i < i2 ? -1 : i > i2 ? 1 : 0);
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: b */
        public <T> ComparisonChain mo9436b(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator) {
            return m9438f(comparator.compare(t, t2));
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: c */
        public ComparisonChain mo9435c(boolean z, boolean z2) {
            return m9438f(z == z2 ? 0 : z ? 1 : -1);
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: d */
        public ComparisonChain mo9434d(boolean z, boolean z2) {
            return m9438f(z2 == z ? 0 : z2 ? 1 : -1);
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: e */
        public int mo9433e() {
            return 0;
        }

        /* renamed from: f */
        public ComparisonChain m9438f(int i) {
            if (i < 0) {
                return ComparisonChain.f6728b;
            }
            return i > 0 ? ComparisonChain.f6729c : ComparisonChain.f6727a;
        }
    }

    /* compiled from: ComparisonChain.java */
    /* renamed from: tencent.c9.n$b */
    /* loaded from: classes.dex */
    public static final class C1317b extends ComparisonChain {

        /* renamed from: d */
        public final int f6730d;

        public C1317b(int i) {
            super(null);
            this.f6730d = i;
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: a */
        public ComparisonChain mo9437a(int i, int i2) {
            return this;
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: b */
        public <T> ComparisonChain mo9436b(@NullableDecl T t, @NullableDecl T t2, @NullableDecl Comparator<T> comparator) {
            return this;
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: c */
        public ComparisonChain mo9435c(boolean z, boolean z2) {
            return this;
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: d */
        public ComparisonChain mo9434d(boolean z, boolean z2) {
            return this;
        }

        @Override // tencent.p092c9.ComparisonChain
        /* renamed from: e */
        public int mo9433e() {
            return this.f6730d;
        }
    }

    public ComparisonChain(C1316a aVar) {
    }

    /* renamed from: a */
    public abstract ComparisonChain mo9437a(int i, int i2);

    /* renamed from: b */
    public abstract <T> ComparisonChain mo9436b(@NullableDecl T t, @NullableDecl T t2, Comparator<T> comparator);

    /* renamed from: c */
    public abstract ComparisonChain mo9435c(boolean z, boolean z2);

    /* renamed from: d */
    public abstract ComparisonChain mo9434d(boolean z, boolean z2);

    /* renamed from: e */
    public abstract int mo9433e();
}
