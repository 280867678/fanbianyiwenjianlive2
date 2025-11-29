package tencent.p805z6;

import java.util.Arrays;

/* renamed from: tencent.z6.p */
/* loaded from: classes.dex */
public final class FixedFrameRateEstimator {

    /* renamed from: c */
    public boolean f27295c;

    /* renamed from: e */
    public int f27297e;

    /* renamed from: a */
    public C7184a f27293a = new C7184a();

    /* renamed from: b */
    public C7184a f27294b = new C7184a();

    /* renamed from: d */
    public long f27296d = -9223372036854775807L;

    /* compiled from: FixedFrameRateEstimator.java */
    /* renamed from: tencent.z6.p$a */
    /* loaded from: classes.dex */
    public static final class C7184a {

        /* renamed from: a */
        public long f27298a;

        /* renamed from: b */
        public long f27299b;

        /* renamed from: c */
        public long f27300c;

        /* renamed from: d */
        public long f27301d;

        /* renamed from: e */
        public long f27302e;

        /* renamed from: f */
        public long f27303f;

        /* renamed from: g */
        public final boolean[] f27304g = new boolean[15];

        /* renamed from: h */
        public int f27305h;

        /* renamed from: a */
        public boolean m180a() {
            return this.f27301d > 15 && this.f27305h == 0;
        }

        /* renamed from: b */
        public void m179b(long j) {
            long j2 = this.f27301d;
            if (j2 == 0) {
                this.f27298a = j;
            } else if (j2 == 1) {
                long j3 = j - this.f27298a;
                this.f27299b = j3;
                this.f27303f = j3;
                this.f27302e = 1L;
            } else {
                long j4 = j - this.f27300c;
                int i = (int) (j2 % 15);
                if (Math.abs(j4 - this.f27299b) <= 1000000) {
                    this.f27302e++;
                    this.f27303f += j4;
                    boolean[] zArr = this.f27304g;
                    if (zArr[i]) {
                        zArr[i] = false;
                        this.f27305h--;
                    }
                } else {
                    boolean[] zArr2 = this.f27304g;
                    if (!zArr2[i]) {
                        zArr2[i] = true;
                        this.f27305h++;
                    }
                }
            }
            this.f27301d++;
            this.f27300c = j;
        }

        /* renamed from: c */
        public void m178c() {
            this.f27301d = 0L;
            this.f27302e = 0L;
            this.f27303f = 0L;
            this.f27305h = 0;
            Arrays.fill(this.f27304g, false);
        }
    }

    /* renamed from: a */
    public boolean m181a() {
        return this.f27293a.m180a();
    }
}
