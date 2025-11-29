package com.p042a.p043a;

import com.p042a.p043a.p044a.AbstractC2059ae;
import com.p042a.p043a.p044a.AbstractC2130i;
import com.p042a.p043a.p044a.AbstractC2171w;
import java.util.Random;

/* renamed from: com.a.a.n */
/* loaded from: classes2.dex */
public final class C2368n {

    /* renamed from: a */
    private final Random f4453a;

    public C2368n() {
        this.f4453a = new Random();
    }

    public C2368n(long j) {
        this.f4453a = new Random(j);
    }

    public C2368n(Random random) {
        this.f4453a = random;
    }

    /* renamed from: a */
    public Random m67918a() {
        return this.f4453a;
    }

    /* renamed from: a */
    public C2353g m67915a(long j) {
        if (j < 0) {
            throw new IllegalArgumentException();
        } else if (j == 0) {
            return C2353g.m68103a();
        } else {
            return m67909b().m68097a(j);
        }
    }

    /* renamed from: b */
    public C2358h m67908b(long j) {
        if (j < 0) {
            throw new IllegalArgumentException();
        } else if (j == 0) {
            return C2358h.m68052a();
        } else {
            return m67907c().m68030b(j);
        }
    }

    /* renamed from: c */
    public C2253d m67906c(long j) {
        if (j < 0) {
            throw new IllegalArgumentException();
        } else if (j == 0) {
            return C2253d.m68185a();
        } else {
            return m67905d().m68179a(j);
        }
    }

    /* renamed from: b */
    public C2353g m67909b() {
        return C2353g.m68090a(new AbstractC2171w() { // from class: com.a.a.n.1
            @Override // com.p042a.p043a.p044a.AbstractC2171w
            /* renamed from: a */
            public int mo67904a() {
                return C2368n.this.f4453a.nextInt();
            }
        });
    }

    /* renamed from: c */
    public C2358h m67907c() {
        return C2358h.m68041a(new AbstractC2059ae() { // from class: com.a.a.n.2
            @Override // com.p042a.p043a.p044a.AbstractC2059ae
            /* renamed from: a */
            public long mo67903a() {
                return C2368n.this.f4453a.nextLong();
            }
        });
    }

    /* renamed from: d */
    public C2253d m67905d() {
        return C2253d.m68173a(new AbstractC2130i() { // from class: com.a.a.n.3
            @Override // com.p042a.p043a.p044a.AbstractC2130i
            /* renamed from: a */
            public double mo67902a() {
                return C2368n.this.f4453a.nextDouble();
            }
        });
    }

    /* renamed from: a */
    public C2353g m67913a(long j, int i, int i2) {
        if (j < 0) {
            throw new IllegalArgumentException();
        } else if (j == 0) {
            return C2353g.m68103a();
        } else {
            return m67916a(i, i2).m68097a(j);
        }
    }

    /* renamed from: a */
    public C2358h m67911a(long j, long j2, long j3) {
        if (j < 0) {
            throw new IllegalArgumentException();
        } else if (j == 0) {
            return C2358h.m68052a();
        } else {
            return m67912a(j2, j3).m68030b(j);
        }
    }

    /* renamed from: a */
    public C2253d m67914a(long j, double d, double d2) {
        if (j < 0) {
            throw new IllegalArgumentException();
        } else if (j == 0) {
            return C2253d.m68185a();
        } else {
            return m67917a(d, d2).m68179a(j);
        }
    }

    /* renamed from: a */
    public C2353g m67916a(final int i, final int i2) {
        if (i < i2) {
            return C2353g.m68090a(new AbstractC2171w() { // from class: com.a.a.n.4

                /* renamed from: d */
                private final int f4460d;

                {
                    this.f4460d = i2 - i;
                }

                @Override // com.p042a.p043a.p044a.AbstractC2171w
                /* renamed from: a */
                public int mo67904a() {
                    if (this.f4460d >= 0) {
                        return i + C2368n.this.f4453a.nextInt(this.f4460d);
                    }
                    while (true) {
                        int nextInt = C2368n.this.f4453a.nextInt();
                        if (i < nextInt && nextInt < i2) {
                            return nextInt;
                        }
                    }
                }
            });
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public C2358h m67912a(final long j, final long j2) {
        if (j < j2) {
            return C2358h.m68041a(new AbstractC2059ae() { // from class: com.a.a.n.5

                /* renamed from: d */
                private final long f4464d;

                /* renamed from: e */
                private final long f4465e;

                {
                    this.f4464d = j2 - j;
                    this.f4465e = this.f4464d - 1;
                }

                @Override // com.p042a.p043a.p044a.AbstractC2059ae
                /* renamed from: a */
                public long mo67903a() {
                    long j3;
                    long j4;
                    long nextLong = C2368n.this.f4453a.nextLong();
                    long j5 = this.f4464d;
                    long j6 = this.f4465e;
                    if ((j5 & j6) == 0) {
                        j3 = nextLong & j6;
                        j4 = j;
                    } else if (j5 > 0) {
                        while (true) {
                            long j7 = nextLong >>> 1;
                            long j8 = this.f4465e + j7;
                            j3 = j7 % this.f4464d;
                            if (j8 - j3 >= 0) {
                                break;
                            }
                            nextLong = C2368n.this.f4453a.nextLong();
                        }
                        j4 = j;
                    } else {
                        while (true) {
                            if (j < nextLong && nextLong < j2) {
                                return nextLong;
                            }
                            nextLong = C2368n.this.f4453a.nextLong();
                        }
                    }
                    return j3 + j4;
                }
            });
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public C2253d m67917a(final double d, final double d2) {
        if (d < d2) {
            return C2253d.m68173a(new AbstractC2130i() { // from class: com.a.a.n.6

                /* renamed from: d */
                private final double f4469d;

                {
                    this.f4469d = d2 - d;
                }

                @Override // com.p042a.p043a.p044a.AbstractC2130i
                /* renamed from: a */
                public double mo67902a() {
                    double nextDouble = (C2368n.this.f4453a.nextDouble() * this.f4469d) + d;
                    double d3 = d2;
                    return nextDouble >= d3 ? Double.longBitsToDouble(Double.doubleToLongBits(d3) - 1) : nextDouble;
                }
            });
        }
        throw new IllegalArgumentException();
    }
}
