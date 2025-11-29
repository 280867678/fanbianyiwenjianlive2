package kotlin.random;

import kotlin.AbstractC19148ah;
import kotlin.AbstractC19199c;
import kotlin.AbstractC19741t;
import kotlin.DeprecationLevel;
import kotlin.internal.C19484l;
import kotlin.jvm.AbstractC19542c;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.internal.C19599u;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b'\u0018\u0000 \u00182\u00020\u0001:\u0002\u0017\u0018B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H&J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J$\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\u00042\b\b\u0002\u0010\f\u001a\u00020\u0004H\u0016J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u0004H\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0004H\u0016J\u0010\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\u0018\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0016H\u0016J\u0018\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00162\u0006\u0010\u0010\u001a\u00020\u0016H\u0016¨\u0006\u0019"}, m10020e = {"Lkotlin/random/Random;", "", "()V", "nextBits", "", "bitCount", "nextBoolean", "", "nextBytes", "", "array", "fromIndex", "toIndex", "size", "nextDouble", "", "until", "from", "nextFloat", "", "nextInt", "nextLong", "", "Companion", "Default", "kotlin-stdlib"})
/* renamed from: kotlin.random.e */
/* loaded from: classes3.dex */
public abstract class AbstractC19648e {

    /* renamed from: b */
    public static final C19650b f60209b = new C19650b(null);

    /* renamed from: c */
    private static final AbstractC19648e f60210c = C19484l.f60043a.m10990a();
    @AbstractC19542c
    @AbstractC21186d

    /* renamed from: a */
    public static final C19649a f60208a = C19649a.f60211c;

    /* renamed from: a */
    public abstract int mo10356a(int i);

    /* renamed from: b */
    public int mo10355b() {
        return mo10356a(32);
    }

    /* renamed from: b */
    public int mo10386b(int i) {
        return mo10391a(0, i);
    }

    /* renamed from: a */
    public int mo10391a(int i, int i2) {
        int i3;
        int b;
        int i4;
        C19651f.m10371b(i, i2);
        int i5 = i2 - i;
        if (i5 > 0 || i5 == Integer.MIN_VALUE) {
            if (((-i5) & i5) == i5) {
                i3 = mo10356a(C19651f.m10372b(i5));
            } else {
                do {
                    b = mo10355b() >>> 1;
                    i4 = b % i5;
                } while ((b - i4) + (i5 - 1) < 0);
                i3 = i4;
            }
            return i + i3;
        }
        while (true) {
            int b2 = mo10355b();
            if (i <= b2 && i2 > b2) {
                return b2;
            }
        }
    }

    /* renamed from: c */
    public long mo10385c() {
        return (mo10355b() << 32) + mo10355b();
    }

    /* renamed from: a */
    public long mo10390a(long j) {
        return mo10389a(0L, j);
    }

    /* renamed from: a */
    public long mo10389a(long j, long j2) {
        long j3;
        long c;
        long j4;
        int b;
        C19651f.m10376a(j, j2);
        long j5 = j2 - j;
        if (j5 > 0) {
            if (((-j5) & j5) == j5) {
                int i = (int) j5;
                int i2 = (int) (j5 >>> 32);
                if (i != 0) {
                    b = mo10356a(C19651f.m10372b(i));
                } else if (i2 == 1) {
                    b = mo10355b();
                } else {
                    j3 = (mo10356a(C19651f.m10372b(i2)) << 32) + mo10355b();
                }
                j3 = b & 4294967295L;
            } else {
                do {
                    c = mo10385c() >>> 1;
                    j4 = c % j5;
                } while ((c - j4) + (j5 - 1) < 0);
                j3 = j4;
            }
            return j + j3;
        }
        while (true) {
            long c2 = mo10385c();
            if (j <= c2 && j2 > c2) {
                return c2;
            }
        }
    }

    /* renamed from: d */
    public boolean mo10383d() {
        return mo10356a(1) != 0;
    }

    /* renamed from: e */
    public double mo10382e() {
        return C19647d.m10399a(mo10356a(26), mo10356a(27));
    }

    /* renamed from: a */
    public double mo10393a(double d) {
        return mo10392a(0.0d, d);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public double mo10392a(double r7, double r9) {
        /*
            r6 = this;
            kotlin.random.C19651f.m10380a(r7, r9)
            double r0 = r9 - r7
            boolean r2 = java.lang.Double.isInfinite(r0)
            if (r2 == 0) goto L44
            boolean r2 = java.lang.Double.isInfinite(r7)
            r3 = 1
            r4 = 0
            if (r2 != 0) goto L1b
            boolean r2 = java.lang.Double.isNaN(r7)
            if (r2 != 0) goto L1b
            r2 = 1
            goto L1c
        L1b:
            r2 = 0
        L1c:
            if (r2 == 0) goto L44
            boolean r2 = java.lang.Double.isInfinite(r9)
            if (r2 != 0) goto L2b
            boolean r2 = java.lang.Double.isNaN(r9)
            if (r2 != 0) goto L2b
            goto L2c
        L2b:
            r3 = 0
        L2c:
            if (r3 == 0) goto L44
            double r0 = r6.mo10382e()
            r2 = 2
            double r2 = (double) r2
            java.lang.Double.isNaN(r2)
            double r4 = r9 / r2
            java.lang.Double.isNaN(r2)
            double r2 = r7 / r2
            double r4 = r4 - r2
            double r0 = r0 * r4
            double r7 = r7 + r0
            double r7 = r7 + r0
            goto L4b
        L44:
            double r2 = r6.mo10382e()
            double r2 = r2 * r0
            double r7 = r7 + r2
        L4b:
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 < 0) goto L59
            kotlin.jvm.internal.v r7 = kotlin.jvm.internal.C19600v.f60160a
            double r7 = r7.m10569d()
            double r7 = java.lang.Math.nextAfter(r9, r7)
        L59:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.random.AbstractC19648e.mo10392a(double, double):double");
    }

    /* renamed from: f */
    public float mo10381f() {
        return mo10356a(24) / 16777216;
    }

    /* renamed from: a */
    public static /* synthetic */ byte[] m10396a(AbstractC19648e eVar, byte[] bArr, int i, int i2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                i = 0;
            }
            if ((i3 & 4) != 0) {
                i2 = bArr.length;
            }
            return eVar.mo10387a(bArr, i, i2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: nextBytes");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
    @org.jetbrains.annotations.AbstractC21186d
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public byte[] mo10387a(@org.jetbrains.annotations.AbstractC21186d byte[] r7, int r8, int r9) {
        /*
            r6 = this;
            java.lang.String r0 = "array"
            kotlin.jvm.internal.C19563ae.m10736f(r7, r0)
            int r0 = r7.length
            r1 = 0
            r2 = 1
            if (r8 >= 0) goto Lb
            goto L15
        Lb:
            if (r0 < r8) goto L15
            int r0 = r7.length
            if (r9 >= 0) goto L11
            goto L15
        L11:
            if (r0 < r9) goto L15
            r0 = 1
            goto L16
        L15:
            r0 = 0
        L16:
            java.lang.String r3 = "fromIndex ("
            if (r0 == 0) goto L87
            if (r8 > r9) goto L1d
            goto L1e
        L1d:
            r2 = 0
        L1e:
            if (r2 == 0) goto L5f
            int r0 = r9 - r8
            int r0 = r0 / 4
            r2 = r8
            r8 = 0
        L26:
            if (r8 >= r0) goto L49
            int r3 = r6.mo10355b()
            byte r4 = (byte) r3
            r7[r2] = r4
            int r4 = r2 + 1
            int r5 = r3 >>> 8
            byte r5 = (byte) r5
            r7[r4] = r5
            int r4 = r2 + 2
            int r5 = r3 >>> 16
            byte r5 = (byte) r5
            r7[r4] = r5
            int r4 = r2 + 3
            int r3 = r3 >>> 24
            byte r3 = (byte) r3
            r7[r4] = r3
            int r2 = r2 + 4
            int r8 = r8 + 1
            goto L26
        L49:
            int r9 = r9 - r2
            int r8 = r9 * 8
            int r8 = r6.mo10356a(r8)
        L50:
            if (r1 >= r9) goto L5e
            int r0 = r2 + r1
            int r3 = r1 * 8
            int r3 = r8 >>> r3
            byte r3 = (byte) r3
            r7[r0] = r3
            int r1 = r1 + 1
            goto L50
        L5e:
            return r7
        L5f:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r7.append(r3)
            r7.append(r8)
            java.lang.String r8 = ") must be not greater than toIndex ("
            r7.append(r8)
            r7.append(r9)
            java.lang.String r8 = ")."
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            throw r8
        L87:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r3)
            r0.append(r8)
            java.lang.String r8 = ") or toIndex ("
            r0.append(r8)
            r0.append(r9)
            java.lang.String r8 = ") are out of range: 0.."
            r0.append(r8)
            int r7 = r7.length
            r0.append(r7)
            r7 = 46
            r0.append(r7)
            java.lang.String r7 = r0.toString()
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            goto Lb9
        Lb8:
            throw r8
        Lb9:
            goto Lb8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.random.AbstractC19648e.mo10387a(byte[], int, int):byte[]");
    }

    @AbstractC21186d
    /* renamed from: a */
    public byte[] mo10388a(@AbstractC21186d byte[] array) {
        C19563ae.m10736f(array, "array");
        return mo10387a(array, 0, array.length);
    }

    @AbstractC21186d
    /* renamed from: c */
    public byte[] mo10384c(int i) {
        return mo10388a(new byte[i]);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0005\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J \u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\u0018\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001aH\u0016J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u001aH\u0016R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u0012\u0004\b\u0005\u0010\u0002R\u000e\u0010\u0006\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001b"}, m10020e = {"Lkotlin/random/Random$Default;", "Lkotlin/random/Random;", "()V", "Companion", "Lkotlin/random/Random$Companion;", "Companion$annotations", "defaultRandom", "nextBits", "", "bitCount", "nextBoolean", "", "nextBytes", "", "array", "fromIndex", "toIndex", "size", "nextDouble", "", "until", "from", "nextFloat", "", "nextInt", "nextLong", "", "kotlin-stdlib"})
    /* renamed from: kotlin.random.e$b */
    /* loaded from: classes3.dex */
    public static final class C19650b extends AbstractC19648e {
        @AbstractC19199c(m14071a = "Use Default companion object instead", m14069c = DeprecationLevel.HIDDEN)
        /* renamed from: a */
        public static /* synthetic */ void m10394a() {
        }

        private C19650b() {
        }

        public /* synthetic */ C19650b(C19599u uVar) {
            this();
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: a */
        public int mo10356a(int i) {
            return AbstractC19648e.f60210c.mo10356a(i);
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: b */
        public int mo10355b() {
            return AbstractC19648e.f60210c.mo10355b();
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: b */
        public int mo10386b(int i) {
            return AbstractC19648e.f60210c.mo10386b(i);
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: a */
        public int mo10391a(int i, int i2) {
            return AbstractC19648e.f60210c.mo10391a(i, i2);
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: c */
        public long mo10385c() {
            return AbstractC19648e.f60210c.mo10385c();
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: a */
        public long mo10390a(long j) {
            return AbstractC19648e.f60210c.mo10390a(j);
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: a */
        public long mo10389a(long j, long j2) {
            return AbstractC19648e.f60210c.mo10389a(j, j2);
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: d */
        public boolean mo10383d() {
            return AbstractC19648e.f60210c.mo10383d();
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: e */
        public double mo10382e() {
            return AbstractC19648e.f60210c.mo10382e();
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: a */
        public double mo10393a(double d) {
            return AbstractC19648e.f60210c.mo10393a(d);
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: a */
        public double mo10392a(double d, double d2) {
            return AbstractC19648e.f60210c.mo10392a(d, d2);
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: f */
        public float mo10381f() {
            return AbstractC19648e.f60210c.mo10381f();
        }

        @Override // kotlin.random.AbstractC19648e
        @AbstractC21186d
        /* renamed from: a */
        public byte[] mo10388a(@AbstractC21186d byte[] array) {
            C19563ae.m10736f(array, "array");
            return AbstractC19648e.f60210c.mo10388a(array);
        }

        @Override // kotlin.random.AbstractC19648e
        @AbstractC21186d
        /* renamed from: c */
        public byte[] mo10384c(int i) {
            return AbstractC19648e.f60210c.mo10384c(i);
        }

        @Override // kotlin.random.AbstractC19648e
        @AbstractC21186d
        /* renamed from: a */
        public byte[] mo10387a(@AbstractC21186d byte[] array, int i, int i2) {
            C19563ae.m10736f(array, "array");
            return AbstractC19648e.f60210c.mo10387a(array, i, i2);
        }
    }

    @AbstractC19199c(m14071a = "Use Default companion object instead", m14069c = DeprecationLevel.HIDDEN)
    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\u0006"}, m10020e = {"Lkotlin/random/Random$Companion;", "Lkotlin/random/Random;", "()V", "nextBits", "", "bitCount", "kotlin-stdlib"})
    /* renamed from: kotlin.random.e$a */
    /* loaded from: classes3.dex */
    public static final class C19649a extends AbstractC19648e {

        /* renamed from: c */
        public static final C19649a f60211c = new C19649a();

        private C19649a() {
        }

        @Override // kotlin.random.AbstractC19648e
        /* renamed from: a */
        public int mo10356a(int i) {
            return AbstractC19648e.f60209b.mo10356a(i);
        }
    }
}
