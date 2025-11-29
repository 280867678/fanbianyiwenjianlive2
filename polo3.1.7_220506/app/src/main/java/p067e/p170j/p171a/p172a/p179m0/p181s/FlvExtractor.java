package p067e.p170j.p171a.p172a.p179m0.p181s;

import java.io.IOException;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.s.c */
/* loaded from: classes.dex */
public final class FlvExtractor implements Extractor {

    /* renamed from: p */
    public static final int f13911p = C4643i0.m6238b("FLV");

    /* renamed from: f */
    public ExtractorOutput f13917f;

    /* renamed from: i */
    public int f13920i;

    /* renamed from: j */
    public int f13921j;

    /* renamed from: k */
    public int f13922k;

    /* renamed from: l */
    public long f13923l;

    /* renamed from: m */
    public boolean f13924m;

    /* renamed from: n */
    public AudioTagPayloadReader f13925n;

    /* renamed from: o */
    public VideoTagPayloadReader f13926o;

    /* renamed from: a */
    public final ParsableByteArray f13912a = new ParsableByteArray(4);

    /* renamed from: b */
    public final ParsableByteArray f13913b = new ParsableByteArray(9);

    /* renamed from: c */
    public final ParsableByteArray f13914c = new ParsableByteArray(11);

    /* renamed from: d */
    public final ParsableByteArray f13915d = new ParsableByteArray();

    /* renamed from: e */
    public final ScriptTagPayloadReader f13916e = new ScriptTagPayloadReader();

    /* renamed from: g */
    public int f13918g = 1;

    /* renamed from: h */
    public long f13919h = -9223372036854775807L;

    static {
        C4413a aVar = C4413a.f13906a;
    }

    /* renamed from: b */
    public static /* synthetic */ Extractor[] m8266b() {
        return new Extractor[]{new FlvExtractor()};
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        hVar.mo8295a(this.f13912a.f16474a, 0, 3);
        this.f13912a.m6115e(0);
        if (this.f13912a.m6095x() != f13911p) {
            return false;
        }
        hVar.mo8295a(this.f13912a.f16474a, 0, 2);
        this.f13912a.m6115e(0);
        if ((this.f13912a.m6132A() & 250) != 0) {
            return false;
        }
        hVar.mo8295a(this.f13912a.f16474a, 0, 4);
        this.f13912a.m6115e(0);
        int i = this.f13912a.m6110i();
        hVar.mo8290c();
        hVar.mo8297a(i);
        hVar.mo8295a(this.f13912a.f16474a, 0, 4);
        this.f13912a.m6115e(0);
        return this.f13912a.m6110i() == 0;
    }

    /* renamed from: c */
    public final boolean m8264c(ExtractorInput hVar) throws IOException, InterruptedException {
        boolean z = false;
        if (!hVar.mo8294a(this.f13913b.f16474a, 0, 9, true)) {
            return false;
        }
        this.f13913b.m6115e(0);
        this.f13913b.m6113f(4);
        int u = this.f13913b.m6098u();
        boolean z2 = (u & 4) != 0;
        if ((u & 1) != 0) {
            z = true;
        }
        if (z2 && this.f13925n == null) {
            this.f13925n = new AudioTagPayloadReader(this.f13917f.mo7098a(8, 1));
        }
        if (z && this.f13926o == null) {
            this.f13926o = new VideoTagPayloadReader(this.f13917f.mo7098a(9, 2));
        }
        this.f13917f.mo7100a();
        this.f13920i = (this.f13913b.m6110i() - 9) + 4;
        this.f13918g = 2;
        return true;
    }

    /* renamed from: d */
    public final boolean m8263d(ExtractorInput hVar) throws IOException, InterruptedException {
        boolean z = true;
        if (this.f13921j == 8 && this.f13925n != null) {
            m8267a();
            this.f13925n.m19177a(m8265b(hVar), this.f13919h + this.f13923l);
        } else if (this.f13921j == 9 && this.f13926o != null) {
            m8267a();
            this.f13926o.m19177a(m8265b(hVar), this.f13919h + this.f13923l);
        } else if (this.f13921j != 18 || this.f13924m) {
            hVar.mo8289c(this.f13922k);
            z = false;
        } else {
            this.f13916e.m19177a(m8265b(hVar), this.f13923l);
            long a = this.f13916e.m8260a();
            if (a != -9223372036854775807L) {
                this.f13917f.mo7091a(new SeekMap.C4410b(a));
                this.f13924m = true;
            }
        }
        this.f13920i = 4;
        this.f13918g = 2;
        return z;
    }

    /* renamed from: e */
    public final boolean m8262e(ExtractorInput hVar) throws IOException, InterruptedException {
        if (!hVar.mo8294a(this.f13914c.f16474a, 0, 11, true)) {
            return false;
        }
        this.f13914c.m6115e(0);
        this.f13921j = this.f13914c.m6098u();
        this.f13922k = this.f13914c.m6095x();
        this.f13923l = this.f13914c.m6095x();
        this.f13923l = ((this.f13914c.m6098u() << 24) | this.f13923l) * 1000;
        this.f13914c.m6113f(3);
        this.f13918g = 4;
        return true;
    }

    /* renamed from: f */
    public final void m8261f(ExtractorInput hVar) throws IOException, InterruptedException {
        hVar.mo8289c(this.f13920i);
        this.f13920i = 0;
        this.f13918g = 3;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    /* renamed from: b */
    public final ParsableByteArray m8265b(ExtractorInput hVar) throws IOException, InterruptedException {
        if (this.f13922k > this.f13915d.m6122b()) {
            ParsableByteArray vVar = this.f13915d;
            vVar.m6124a(new byte[Math.max(vVar.m6122b() * 2, this.f13922k)], 0);
        } else {
            this.f13915d.m6115e(0);
        }
        this.f13915d.m6117d(this.f13922k);
        hVar.readFully(this.f13915d.f16474a, 0, this.f13922k);
        return this.f13915d;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f13917f = iVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f13918g = 1;
        this.f13919h = -9223372036854775807L;
        this.f13920i = 0;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        while (true) {
            int i = this.f13918g;
            if (i != 1) {
                if (i == 2) {
                    m8261f(hVar);
                } else if (i != 3) {
                    if (i != 4) {
                        throw new IllegalStateException();
                    } else if (m8263d(hVar)) {
                        return 0;
                    }
                } else if (!m8262e(hVar)) {
                    return -1;
                }
            } else if (!m8264c(hVar)) {
                return -1;
            }
        }
    }

    /* renamed from: a */
    public final void m8267a() {
        if (!this.f13924m) {
            this.f13917f.mo7091a(new SeekMap.C4410b(-9223372036854775807L));
            this.f13924m = true;
        }
        if (this.f13919h == -9223372036854775807L) {
            this.f13919h = this.f13916e.m8260a() == -9223372036854775807L ? -this.f13923l : 0L;
        }
    }
}
