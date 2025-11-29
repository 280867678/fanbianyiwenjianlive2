package com.p042a.p043a.p045b;

import com.p042a.p043a.p044a.AbstractC2045ab;
import com.p042a.p043a.p044a.AbstractC2116f;
import com.p042a.p043a.p044a.AbstractC2157t;
import com.p042a.p043a.p046c.C2249f;
import java.util.Arrays;
import java.util.Iterator;

/* renamed from: com.a.a.b.c */
/* loaded from: classes2.dex */
final class C2223c {

    /* renamed from: a */
    static final int f4144a = 4;

    /* renamed from: b */
    static final int f4145b = 16;

    /* renamed from: c */
    static final int f4146c = 8;

    /* renamed from: d */
    private static final int f4147d = 30;

    private C2223c() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.a.a.b.c$d */
    /* loaded from: classes2.dex */
    public static abstract class AbstractC2230d<E, T_ARR, T_CONS> implements Iterable<E> {

        /* renamed from: a */
        final int f4154a;

        /* renamed from: b */
        int f4155b;

        /* renamed from: c */
        int f4156c;

        /* renamed from: d */
        long[] f4157d;

        /* renamed from: e */
        T_ARR f4158e;

        /* renamed from: f */
        T_ARR[] f4159f;

        /* renamed from: a */
        protected abstract int mo68229a(T_ARR t_arr);

        /* renamed from: c */
        protected abstract T_ARR mo68225c(int i);

        /* renamed from: d */
        protected abstract T_ARR[] mo68222d(int i);

        @Override // java.lang.Iterable
        public abstract Iterator<E> iterator();

        AbstractC2230d(int i) {
            if (i >= 0) {
                this.f4154a = Math.max(4, 32 - Integer.numberOfLeadingZeros(i - 1));
                this.f4158e = mo68225c(1 << this.f4154a);
                return;
            }
            throw new IllegalArgumentException("Illegal Capacity: " + i);
        }

        AbstractC2230d() {
            this.f4154a = 4;
            this.f4158e = mo68225c(1 << this.f4154a);
        }

        /* renamed from: b */
        public boolean m68227b() {
            return this.f4156c == 0 && this.f4155b == 0;
        }

        /* renamed from: c */
        public long m68226c() {
            int i = this.f4156c;
            return i == 0 ? this.f4155b : this.f4157d[i] + this.f4155b;
        }

        /* renamed from: f */
        int m68218f(int i) {
            int i2;
            if (i == 0 || i == 1) {
                i2 = this.f4154a;
            } else {
                i2 = Math.min((this.f4154a + i) - 1, 30);
            }
            return 1 << i2;
        }

        /* renamed from: d */
        long m68223d() {
            int i = this.f4156c;
            if (i == 0) {
                return mo68229a(this.f4158e);
            }
            return mo68229a(this.f4159f[i]) + this.f4157d[i];
        }

        /* renamed from: a */
        private void m68230a() {
            if (this.f4159f == null) {
                this.f4159f = mo68222d(8);
                this.f4157d = new long[8];
                this.f4159f[0] = this.f4158e;
            }
        }

        /* renamed from: c */
        final void m68224c(long j) {
            int i;
            long d = m68223d();
            if (j > d) {
                m68230a();
                int i2 = this.f4156c;
                while (true) {
                    i2++;
                    if (j > d) {
                        T_ARR[] t_arrArr = this.f4159f;
                        if (i2 >= t_arrArr.length) {
                            int length = t_arrArr.length * 2;
                            this.f4159f = (T_ARR[]) Arrays.copyOf(t_arrArr, length);
                            this.f4157d = Arrays.copyOf(this.f4157d, length);
                        }
                        int f = m68218f(i2);
                        this.f4159f[i2] = mo68225c(f);
                        long[] jArr = this.f4157d;
                        jArr[i2] = jArr[i2 - 1] + mo68229a(this.f4159f[i]);
                        d += f;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: e */
        void m68220e() {
            m68224c(m68223d() + 1);
        }

        /* renamed from: d */
        int m68221d(long j) {
            if (this.f4156c == 0) {
                if (j < this.f4155b) {
                    return 0;
                }
                throw new IndexOutOfBoundsException(Long.toString(j));
            } else if (j < m68226c()) {
                for (int i = 0; i <= this.f4156c; i++) {
                    if (j < this.f4157d[i] + mo68229a(this.f4159f[i])) {
                        return i;
                    }
                }
                throw new IndexOutOfBoundsException(Long.toString(j));
            } else {
                throw new IndexOutOfBoundsException(Long.toString(j));
            }
        }

        /* renamed from: a */
        void m68228a(T_ARR t_arr, int i) {
            long j = i;
            long c = m68226c() + j;
            if (c > mo68229a(t_arr) || c < j) {
                throw new IndexOutOfBoundsException("does not fit");
            } else if (this.f4156c == 0) {
                System.arraycopy(this.f4158e, 0, t_arr, i, this.f4155b);
            } else {
                int i2 = i;
                for (int i3 = 0; i3 < this.f4156c; i3++) {
                    T_ARR[] t_arrArr = this.f4159f;
                    System.arraycopy(t_arrArr[i3], 0, t_arr, i2, mo68229a(t_arrArr[i3]));
                    i2 += mo68229a(this.f4159f[i3]);
                }
                int i4 = this.f4155b;
                if (i4 > 0) {
                    System.arraycopy(this.f4158e, 0, t_arr, i2, i4);
                }
            }
        }

        /* renamed from: f */
        public T_ARR m68219f() {
            long c = m68226c();
            C2221a.m68257a(c);
            T_ARR c2 = mo68225c((int) c);
            m68228a(c2, 0);
            return c2;
        }

        /* renamed from: g */
        void m68217g() {
            if (this.f4155b == mo68229a(this.f4158e)) {
                m68230a();
                int i = this.f4156c;
                int i2 = i + 1;
                T_ARR[] t_arrArr = this.f4159f;
                if (i2 >= t_arrArr.length || t_arrArr[i + 1] == null) {
                    m68220e();
                }
                this.f4155b = 0;
                this.f4156c++;
                this.f4158e = this.f4159f[this.f4156c];
            }
        }

        /* renamed from: h */
        public void m68216h() {
            T_ARR[] t_arrArr = this.f4159f;
            if (t_arrArr != null) {
                this.f4158e = t_arrArr[0];
                this.f4159f = null;
                this.f4157d = null;
            }
            this.f4155b = 0;
            this.f4156c = 0;
        }
    }

    /* renamed from: com.a.a.b.c$b */
    /* loaded from: classes2.dex */
    static class C2226b extends AbstractC2230d<Integer, int[], AbstractC2157t> implements AbstractC2157t {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C2226b() {
        }

        C2226b(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: b */
        public int[][] mo68222d(int i) {
            return new int[i];
        }

        /* renamed from: e */
        public int[] mo68225c(int i) {
            return new int[i];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo68229a(int[] iArr) {
            return iArr.length;
        }

        @Override // com.p042a.p043a.p044a.AbstractC2157t
        /* renamed from: a */
        public void mo68241a(int i) {
            m68217g();
            int i2 = this.f4155b;
            this.f4155b = i2 + 1;
            ((int[]) this.f4158e)[i2] = i;
        }

        /* renamed from: a */
        public int m68240a(long j) {
            int d = m68221d(j);
            if (this.f4156c == 0 && d == 0) {
                return ((int[]) this.f4158e)[(int) j];
            }
            return ((int[][]) this.f4159f)[d][(int) (j - this.f4157d[d])];
        }

        /* renamed from: a */
        public C2249f.AbstractC2251b iterator() {
            return new C2249f.AbstractC2251b() { // from class: com.a.a.b.c.b.1

                /* renamed from: a */
                long f4150a = 0;

                @Override // com.p042a.p043a.p046c.C2249f.AbstractC2251b
                /* renamed from: a */
                public int mo68056a() {
                    C2226b bVar = C2226b.this;
                    long j = this.f4150a;
                    this.f4150a = 1 + j;
                    return bVar.m68240a(j);
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f4150a < C2226b.this.m68226c();
                }
            };
        }
    }

    /* renamed from: com.a.a.b.c$c */
    /* loaded from: classes2.dex */
    static class C2228c extends AbstractC2230d<Long, long[], AbstractC2045ab> implements AbstractC2045ab {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C2228c() {
        }

        C2228c(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public long[][] mo68222d(int i) {
            return new long[i];
        }

        /* renamed from: b */
        public long[] mo68225c(int i) {
            return new long[i];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo68229a(long[] jArr) {
            return jArr.length;
        }

        @Override // com.p042a.p043a.p044a.AbstractC2045ab
        /* renamed from: a */
        public void mo68234a(long j) {
            m68217g();
            int i = this.f4155b;
            this.f4155b = i + 1;
            ((long[]) this.f4158e)[i] = j;
        }

        /* renamed from: b */
        public long m68231b(long j) {
            int d = m68221d(j);
            if (this.f4156c == 0 && d == 0) {
                return ((long[]) this.f4158e)[(int) j];
            }
            return ((long[][]) this.f4159f)[d][(int) (j - this.f4157d[d])];
        }

        /* renamed from: a */
        public C2249f.AbstractC2252c iterator() {
            return new C2249f.AbstractC2252c() { // from class: com.a.a.b.c.c.1

                /* renamed from: a */
                long f4152a = 0;

                @Override // com.p042a.p043a.p046c.C2249f.AbstractC2252c
                /* renamed from: a */
                public long mo68005a() {
                    C2228c cVar = C2228c.this;
                    long j = this.f4152a;
                    this.f4152a = 1 + j;
                    return cVar.m68231b(j);
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f4152a < C2228c.this.m68226c();
                }
            };
        }
    }

    /* renamed from: com.a.a.b.c$a */
    /* loaded from: classes2.dex */
    static class C2224a extends AbstractC2230d<Double, double[], AbstractC2116f> implements AbstractC2116f {
        /* JADX INFO: Access modifiers changed from: package-private */
        public C2224a() {
        }

        C2224a(int i) {
            super(i);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public double[][] mo68222d(int i) {
            return new double[i];
        }

        /* renamed from: b */
        public double[] mo68225c(int i) {
            return new double[i];
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a  reason: avoid collision after fix types in other method */
        public int mo68229a(double[] dArr) {
            return dArr.length;
        }

        @Override // com.p042a.p043a.p044a.AbstractC2116f
        /* renamed from: a */
        public void mo68247a(double d) {
            m68217g();
            int i = this.f4155b;
            this.f4155b = i + 1;
            ((double[]) this.f4158e)[i] = d;
        }

        /* renamed from: a */
        public double m68245a(long j) {
            int d = m68221d(j);
            if (this.f4156c == 0 && d == 0) {
                return ((double[]) this.f4158e)[(int) j];
            }
            return ((double[][]) this.f4159f)[d][(int) (j - this.f4157d[d])];
        }

        /* renamed from: a */
        public C2249f.AbstractC2250a iterator() {
            return new C2249f.AbstractC2250a() { // from class: com.a.a.b.c.a.1

                /* renamed from: a */
                long f4148a = 0;

                @Override // com.p042a.p043a.p046c.C2249f.AbstractC2250a
                /* renamed from: a */
                public double mo68125a() {
                    C2224a aVar = C2224a.this;
                    long j = this.f4148a;
                    this.f4148a = 1 + j;
                    return aVar.m68245a(j);
                }

                @Override // java.util.Iterator
                public boolean hasNext() {
                    return this.f4148a < C2224a.this.m68226c();
                }
            };
        }
    }
}
