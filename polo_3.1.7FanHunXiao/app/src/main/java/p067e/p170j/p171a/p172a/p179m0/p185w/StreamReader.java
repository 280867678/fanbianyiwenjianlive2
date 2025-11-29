package p067e.p170j.p171a.p172a.p179m0.p185w;

import com.google.android.exoplayer2.Format;
import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.TrackOutput;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.w.i */
/* loaded from: classes.dex */
public abstract class StreamReader {

    /* renamed from: a */
    public final OggPacket f14425a = new OggPacket();

    /* renamed from: b */
    public TrackOutput f14426b;

    /* renamed from: c */
    public ExtractorOutput f14427c;

    /* renamed from: d */
    public OggSeeker f14428d;

    /* renamed from: e */
    public long f14429e;

    /* renamed from: f */
    public long f14430f;

    /* renamed from: g */
    public long f14431g;

    /* renamed from: h */
    public int f14432h;

    /* renamed from: i */
    public int f14433i;

    /* renamed from: j */
    public C4446b f14434j;

    /* renamed from: k */
    public long f14435k;

    /* renamed from: l */
    public boolean f14436l;

    /* renamed from: m */
    public boolean f14437m;

    /* compiled from: StreamReader.java */
    /* renamed from: e.j.a.a.m0.w.i$b */
    /* loaded from: classes.dex */
    public static class C4446b {

        /* renamed from: a */
        public Format f14438a;

        /* renamed from: b */
        public OggSeeker f14439b;
    }

    /* compiled from: StreamReader.java */
    /* renamed from: e.j.a.a.m0.w.i$c */
    /* loaded from: classes.dex */
    public static final class C4447c implements OggSeeker {
        public C4447c() {
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
        /* renamed from: a */
        public long mo8007a(ExtractorInput hVar) throws IOException, InterruptedException {
            return -1L;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
        /* renamed from: c */
        public long mo8006c(long j) {
            return 0L;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
        /* renamed from: d */
        public SeekMap mo8005d() {
            return new SeekMap.C4410b(-9223372036854775807L);
        }
    }

    /* renamed from: a */
    public abstract long mo7997a(ParsableByteArray vVar);

    /* renamed from: a */
    public void m8010a(ExtractorOutput iVar, TrackOutput qVar) {
        this.f14427c = iVar;
        this.f14426b = qVar;
        mo7994a(true);
    }

    /* renamed from: a */
    public abstract boolean mo7995a(ParsableByteArray vVar, long j, C4446b bVar) throws IOException, InterruptedException;

    /* renamed from: b */
    public final int m8008b(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        long a = this.f14428d.mo8007a(hVar);
        if (a >= 0) {
            nVar.f13873a = a;
            return 1;
        }
        if (a < -1) {
            mo7992c(-(a + 2));
        }
        if (!this.f14436l) {
            this.f14427c.mo7091a(this.f14428d.mo8005d());
            this.f14436l = true;
        }
        if (this.f14435k > 0 || this.f14425a.m8023a(hVar)) {
            this.f14435k = 0L;
            ParsableByteArray b = this.f14425a.m8022b();
            long a2 = mo7997a(b);
            if (a2 >= 0) {
                long j = this.f14431g;
                if (j + a2 >= this.f14429e) {
                    long a3 = m8014a(j);
                    this.f14426b.mo7421a(b, b.m6118d());
                    this.f14426b.mo7426a(a3, 1, b.m6118d(), 0, null);
                    this.f14429e = -1L;
                }
            }
            this.f14431g += a2;
            return 0;
        }
        this.f14432h = 3;
        return -1;
    }

    /* renamed from: c */
    public void mo7992c(long j) {
        this.f14431g = j;
    }

    /* renamed from: a */
    public void mo7994a(boolean z) {
        if (z) {
            this.f14434j = new C4446b();
            this.f14430f = 0L;
            this.f14432h = 0;
        } else {
            this.f14432h = 1;
        }
        this.f14429e = -1L;
        this.f14431g = 0L;
    }

    /* renamed from: a */
    public final void m8013a(long j, long j2) {
        this.f14425a.m8021c();
        if (j == 0) {
            mo7994a(!this.f14436l);
        } else if (this.f14432h != 0) {
            this.f14429e = this.f14428d.mo8006c(j2);
            this.f14432h = 2;
        }
    }

    /* renamed from: a */
    public final int m8011a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        int i = this.f14432h;
        if (i == 0) {
            return m8012a(hVar);
        }
        if (i == 1) {
            hVar.mo8289c((int) this.f14430f);
            this.f14432h = 2;
            return 0;
        } else if (i == 2) {
            return m8008b(hVar, nVar);
        } else {
            throw new IllegalStateException();
        }
    }

    /* renamed from: b */
    public long m8009b(long j) {
        return (this.f14433i * j) / 1000000;
    }

    /* renamed from: a */
    public final int m8012a(ExtractorInput hVar) throws IOException, InterruptedException {
        boolean z = true;
        while (z) {
            if (!this.f14425a.m8023a(hVar)) {
                this.f14432h = 3;
                return -1;
            }
            this.f14435k = hVar.getPosition() - this.f14430f;
            z = mo7995a(this.f14425a.m8022b(), this.f14430f, this.f14434j);
            if (z) {
                this.f14430f = hVar.getPosition();
            }
        }
        Format format = this.f14434j.f14438a;
        this.f14433i = format.f3264v;
        if (!this.f14437m) {
            this.f14426b.mo7242a(format);
            this.f14437m = true;
        }
        OggSeeker gVar = this.f14434j.f14439b;
        if (gVar != null) {
            this.f14428d = gVar;
        } else if (hVar.mo8298a() == -1) {
            this.f14428d = new C4447c();
        } else {
            OggPageHeader a = this.f14425a.m8025a();
            this.f14428d = new DefaultOggSeeker(this.f14430f, hVar.mo8298a(), this, a.f14418e + a.f14419f, a.f14416c, (a.f14415b & 4) != 0);
        }
        this.f14434j = null;
        this.f14432h = 2;
        this.f14425a.m8020d();
        return 0;
    }

    /* renamed from: a */
    public long m8014a(long j) {
        return (j * 1000000) / this.f14433i;
    }
}
