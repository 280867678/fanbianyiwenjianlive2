package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.util.Pair;
import com.alibaba.fastjson.asm.Opcodes;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.util.Arrays;
import java.util.Collections;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.m */
/* loaded from: classes.dex */
public final class H262Reader implements ElementaryStreamReader {

    /* renamed from: q */
    public static final double[] f14600q = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: a */
    public String f14601a;

    /* renamed from: b */
    public TrackOutput f14602b;

    /* renamed from: c */
    public boolean f14603c;

    /* renamed from: d */
    public long f14604d;

    /* renamed from: e */
    public final UserDataReader f14605e;

    /* renamed from: f */
    public final ParsableByteArray f14606f;

    /* renamed from: g */
    public final boolean[] f14607g;

    /* renamed from: h */
    public final C4464a f14608h;

    /* renamed from: i */
    public final NalUnitTargetBuffer f14609i;

    /* renamed from: j */
    public long f14610j;

    /* renamed from: k */
    public boolean f14611k;

    /* renamed from: l */
    public long f14612l;

    /* renamed from: m */
    public long f14613m;

    /* renamed from: n */
    public long f14614n;

    /* renamed from: o */
    public boolean f14615o;

    /* renamed from: p */
    public boolean f14616p;

    public H262Reader() {
        this(null);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7855a() {
        NalUnitUtil.m6155a(this.f14607g);
        this.f14608h.m7894a();
        if (this.f14605e != null) {
            this.f14609i.m7844b();
        }
        this.f14610j = 0L;
        this.f14611k = false;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: b */
    public void mo7851b() {
    }

    public H262Reader(UserDataReader g0Var) {
        this.f14605e = g0Var;
        this.f14607g = new boolean[4];
        this.f14608h = new C4464a(128);
        if (g0Var != null) {
            this.f14609i = new NalUnitTargetBuffer(Opcodes.GETSTATIC, 128);
            this.f14606f = new ParsableByteArray();
            return;
        }
        this.f14609i = null;
        this.f14606f = null;
    }

    /* compiled from: H262Reader.java */
    /* renamed from: e.j.a.a.m0.y.m$a */
    /* loaded from: classes.dex */
    public static final class C4464a {

        /* renamed from: e */
        public static final byte[] f14617e = {0, 0, 1};

        /* renamed from: a */
        public boolean f14618a;

        /* renamed from: b */
        public int f14619b;

        /* renamed from: c */
        public int f14620c;

        /* renamed from: d */
        public byte[] f14621d;

        public C4464a(int i) {
            this.f14621d = new byte[i];
        }

        /* renamed from: a */
        public void m7894a() {
            this.f14618a = false;
            this.f14619b = 0;
            this.f14620c = 0;
        }

        /* renamed from: a */
        public boolean m7893a(int i, int i2) {
            if (this.f14618a) {
                this.f14619b -= i2;
                if (this.f14620c == 0 && i == 181) {
                    this.f14620c = this.f14619b;
                } else {
                    this.f14618a = false;
                    return true;
                }
            } else if (i == 179) {
                this.f14618a = true;
            }
            byte[] bArr = f14617e;
            m7892a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: a */
        public void m7892a(byte[] bArr, int i, int i2) {
            if (this.f14618a) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f14621d;
                int length = bArr2.length;
                int i4 = this.f14619b;
                if (length < i4 + i3) {
                    this.f14621d = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f14621d, this.f14619b, i3);
                this.f14619b += i3;
            }
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7853a(ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        dVar.m7940a();
        this.f14601a = dVar.m7939b();
        this.f14602b = iVar.mo7098a(dVar.m7938c(), 2);
        UserDataReader g0Var = this.f14605e;
        if (g0Var != null) {
            g0Var.m7923a(iVar, dVar);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7854a(long j, int i) {
        this.f14612l = j;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.ElementaryStreamReader
    /* renamed from: a */
    public void mo7852a(ParsableByteArray vVar) {
        int i;
        int c = vVar.m6120c();
        int d = vVar.m6118d();
        byte[] bArr = vVar.f16474a;
        this.f14610j += vVar.m6129a();
        this.f14602b.mo7421a(vVar, vVar.m6129a());
        while (true) {
            int a = NalUnitUtil.m6156a(bArr, c, d, this.f14607g);
            if (a == d) {
                break;
            }
            int i2 = a + 3;
            int i3 = vVar.f16474a[i2] & Constants.UNKNOWN;
            int i4 = a - c;
            boolean z = false;
            if (!this.f14603c) {
                if (i4 > 0) {
                    this.f14608h.m7892a(bArr, c, a);
                }
                if (this.f14608h.m7893a(i3, i4 < 0 ? -i4 : 0)) {
                    Pair<Format, Long> a2 = m7895a(this.f14608h, this.f14601a);
                    this.f14602b.mo7242a((Format) a2.first);
                    this.f14604d = ((Long) a2.second).longValue();
                    this.f14603c = true;
                }
            }
            if (this.f14605e != null) {
                if (i4 > 0) {
                    this.f14609i.m7845a(bArr, c, a);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f14609i.m7846a(i)) {
                    NalUnitTargetBuffer sVar = this.f14609i;
                    this.f14606f.m6124a(this.f14609i.f14739d, NalUnitUtil.m6152c(sVar.f14739d, sVar.f14740e));
                    this.f14605e.m7924a(this.f14614n, this.f14606f);
                }
                if (i3 == 178 && vVar.f16474a[a + 2] == 1) {
                    this.f14609i.m7843b(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = d - a;
                if (this.f14611k && this.f14616p && this.f14603c) {
                    this.f14602b.mo7426a(this.f14614n, this.f14615o ? 1 : 0, ((int) (this.f14610j - this.f14613m)) - i5, i5, null);
                }
                if (!this.f14611k || this.f14616p) {
                    this.f14613m = this.f14610j - i5;
                    long j = this.f14612l;
                    if (j == -9223372036854775807L) {
                        j = this.f14611k ? this.f14614n + this.f14604d : 0L;
                    }
                    this.f14614n = j;
                    this.f14615o = false;
                    this.f14612l = -9223372036854775807L;
                    this.f14611k = true;
                }
                if (i3 == 0) {
                    z = true;
                }
                this.f14616p = z;
            } else if (i3 == 184) {
                this.f14615o = true;
            }
            c = i2;
        }
        if (!this.f14603c) {
            this.f14608h.m7892a(bArr, c, d);
        }
        if (this.f14605e != null) {
            this.f14609i.m7845a(bArr, c, d);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006b  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair<Format, Long> m7895a(C4464a aVar, String str) {
        float f;
        int i;
        int i2;
        float f2;
        byte[] copyOf = Arrays.copyOf(aVar.f14621d, aVar.f14619b);
        int i3 = copyOf[4] & Constants.UNKNOWN;
        int i4 = copyOf[5] & Constants.UNKNOWN;
        int i5 = (i3 << 4) | (i4 >> 4);
        int i6 = ((i4 & 15) << 8) | (copyOf[6] & Constants.UNKNOWN);
        int i7 = (copyOf[7] & 240) >> 4;
        if (i7 == 2) {
            f2 = i6 * 4;
            i2 = i5 * 3;
        } else if (i7 == 3) {
            f2 = i6 * 16;
            i2 = i5 * 9;
        } else if (i7 != 4) {
            f = 1.0f;
            Format a = Format.m19265a(str, "video/mpeg2", (String) null, -1, -1, i5, i6, -1.0f, Collections.singletonList(copyOf), -1, f, (DrmInitData) null);
            long j = 0;
            i = (copyOf[7] & 15) - 1;
            if (i >= 0) {
                double[] dArr = f14600q;
                if (i < dArr.length) {
                    double d = dArr[i];
                    int i8 = aVar.f14620c + 9;
                    int i9 = (copyOf[i8] & 96) >> 5;
                    int i10 = copyOf[i8] & 31;
                    if (i9 != i10) {
                        double d2 = i9;
                        Double.isNaN(d2);
                        double d3 = i10 + 1;
                        Double.isNaN(d3);
                        d *= (d2 + 1.0d) / d3;
                    }
                    j = (long) (1000000.0d / d);
                }
            }
            return Pair.create(a, Long.valueOf(j));
        } else {
            f2 = i6 * 121;
            i2 = i5 * 100;
        }
        f = f2 / i2;
        Format a2 = Format.m19265a(str, "video/mpeg2", (String) null, -1, -1, i5, i6, -1.0f, Collections.singletonList(copyOf), -1, f, (DrmInitData) null);
        long j2 = 0;
        i = (copyOf[7] & 15) - 1;
        if (i >= 0) {
        }
        return Pair.create(a2, Long.valueOf(j2));
    }
}
