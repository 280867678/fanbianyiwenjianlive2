package p067e.p170j.p171a.p172a.p179m0.p182t;

import com.flurry.android.Constants;
import com.google.android.exoplayer2.ParserException;
import java.io.IOException;
import java.util.ArrayDeque;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.m0.t.b */
/* loaded from: classes.dex */
public final class DefaultEbmlReader implements EbmlReader {

    /* renamed from: a */
    public final byte[] f13934a = new byte[8];

    /* renamed from: b */
    public final ArrayDeque<C4416b> f13935b = new ArrayDeque<>();

    /* renamed from: c */
    public final VarintReader f13936c = new VarintReader();

    /* renamed from: d */
    public EbmlReaderOutput f13937d;

    /* renamed from: e */
    public int f13938e;

    /* renamed from: f */
    public int f13939f;

    /* renamed from: g */
    public long f13940g;

    /* compiled from: DefaultEbmlReader.java */
    /* renamed from: e.j.a.a.m0.t.b$b */
    /* loaded from: classes.dex */
    public static final class C4416b {

        /* renamed from: a */
        public final int f13941a;

        /* renamed from: b */
        public final long f13942b;

        public C4416b(int i, long j) {
            this.f13941a = i;
            this.f13942b = j;
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReader
    /* renamed from: a */
    public void mo8241a(EbmlReaderOutput dVar) {
        this.f13937d = dVar;
    }

    /* renamed from: b */
    public final long m8247b(ExtractorInput hVar) throws IOException, InterruptedException {
        hVar.mo8290c();
        while (true) {
            hVar.mo8295a(this.f13934a, 0, 4);
            int a = VarintReader.m8194a(this.f13934a[0]);
            if (a != -1 && a <= 4) {
                int a2 = (int) VarintReader.m8192a(this.f13934a, a, false);
                if (this.f13937d.mo8210c(a2)) {
                    hVar.mo8289c(a);
                    return a2;
                }
            }
            hVar.mo8289c(1);
        }
    }

    /* renamed from: c */
    public final String m8245c(ExtractorInput hVar, int i) throws IOException, InterruptedException {
        if (i == 0) {
            return "";
        }
        byte[] bArr = new byte[i];
        hVar.readFully(bArr, 0, i);
        while (i > 0 && bArr[i - 1] == 0) {
            i--;
        }
        return new String(bArr, 0, i);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReader
    public void reset() {
        this.f13938e = 0;
        this.f13935b.clear();
        this.f13936c.m8191b();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p182t.EbmlReader
    /* renamed from: a */
    public boolean mo8242a(ExtractorInput hVar) throws IOException, InterruptedException {
        Assertions.m6341b(this.f13937d != null);
        while (true) {
            if (this.f13935b.isEmpty() || hVar.getPosition() < this.f13935b.peek().f13942b) {
                if (this.f13938e == 0) {
                    long a = this.f13936c.m8193a(hVar, true, false, 4);
                    if (a == -2) {
                        a = m8247b(hVar);
                    }
                    if (a == -1) {
                        return false;
                    }
                    this.f13939f = (int) a;
                    this.f13938e = 1;
                }
                if (this.f13938e == 1) {
                    this.f13940g = this.f13936c.m8193a(hVar, false, true, 8);
                    this.f13938e = 2;
                }
                int b = this.f13937d.mo8211b(this.f13939f);
                if (b == 0) {
                    hVar.mo8289c((int) this.f13940g);
                    this.f13938e = 0;
                } else if (b == 1) {
                    long position = hVar.getPosition();
                    this.f13935b.push(new C4416b(this.f13939f, this.f13940g + position));
                    this.f13937d.mo8213a(this.f13939f, position, this.f13940g);
                    this.f13938e = 0;
                    return true;
                } else if (b == 2) {
                    long j = this.f13940g;
                    if (j <= 8) {
                        this.f13937d.mo8214a(this.f13939f, m8246b(hVar, (int) j));
                        this.f13938e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid integer size: " + this.f13940g);
                } else if (b == 3) {
                    long j2 = this.f13940g;
                    if (j2 <= 2147483647L) {
                        this.f13937d.mo8212a(this.f13939f, m8245c(hVar, (int) j2));
                        this.f13938e = 0;
                        return true;
                    }
                    throw new ParserException("String element size: " + this.f13940g);
                } else if (b == 4) {
                    this.f13937d.mo8215a(this.f13939f, (int) this.f13940g, hVar);
                    this.f13938e = 0;
                    return true;
                } else if (b == 5) {
                    long j3 = this.f13940g;
                    if (j3 == 4 || j3 == 8) {
                        this.f13937d.mo8216a(this.f13939f, m8248a(hVar, (int) this.f13940g));
                        this.f13938e = 0;
                        return true;
                    }
                    throw new ParserException("Invalid float size: " + this.f13940g);
                } else {
                    throw new ParserException("Invalid element type " + b);
                }
            } else {
                this.f13937d.mo8217a(this.f13935b.pop().f13941a);
                return true;
            }
        }
    }

    /* renamed from: b */
    public final long m8246b(ExtractorInput hVar, int i) throws IOException, InterruptedException {
        hVar.readFully(this.f13934a, 0, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j = (j << 8) | (this.f13934a[i2] & Constants.UNKNOWN);
        }
        return j;
    }

    /* renamed from: a */
    public final double m8248a(ExtractorInput hVar, int i) throws IOException, InterruptedException {
        long b = m8246b(hVar, i);
        if (i == 4) {
            return Float.intBitsToFloat((int) b);
        }
        return Double.longBitsToDouble(b);
    }
}
