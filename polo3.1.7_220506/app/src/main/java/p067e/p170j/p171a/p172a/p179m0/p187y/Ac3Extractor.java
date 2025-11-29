package p067e.p170j.p171a.p172a.p179m0.p187y;

import java.io.IOException;
import p067e.p170j.p171a.p172a.p174i0.Ac3Util;
import p067e.p170j.p171a.p172a.p179m0.Extractor;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.PositionHolder;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.y.e */
/* loaded from: classes.dex */
public final class Ac3Extractor implements Extractor {

    /* renamed from: e */
    public static final int f14515e = C4643i0.m6238b("ID3");

    /* renamed from: a */
    public final long f14516a;

    /* renamed from: b */
    public final Ac3Reader f14517b;

    /* renamed from: c */
    public final ParsableByteArray f14518c;

    /* renamed from: d */
    public boolean f14519d;

    static {
        C4453a aVar = C4453a.f14469a;
    }

    public Ac3Extractor() {
        this(0L);
    }

    /* renamed from: a */
    public static /* synthetic */ Extractor[] m7941a() {
        return new Extractor[]{new Ac3Extractor()};
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    public void release() {
    }

    public Ac3Extractor(long j) {
        this.f14516a = j;
        this.f14517b = new Ac3Reader();
        this.f14518c = new ParsableByteArray(2786);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003b, code lost:
        if ((r4 - r3) < 8192) goto L_0x003e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x003d, code lost:
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0032, code lost:
        r8.mo8290c();
        r4 = r4 + 1;
     */
    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo7235a(ExtractorInput hVar) throws IOException, InterruptedException {
        ParsableByteArray vVar = new ParsableByteArray(10);
        int i = 0;
        while (true) {
            hVar.mo8295a(vVar.f16474a, 0, 10);
            vVar.m6115e(0);
            if (vVar.m6095x() != f14515e) {
                break;
            }
            vVar.m6113f(3);
            int t = vVar.m6099t();
            i += t + 10;
            hVar.mo8297a(t);
        }
        hVar.mo8290c();
        hVar.mo8297a(i);
        int i2 = i;
        while (true) {
            int i3 = 0;
            while (true) {
                hVar.mo8295a(vVar.f16474a, 0, 6);
                vVar.m6115e(0);
                if (vVar.m6132A() != 2935) {
                    break;
                }
                i3++;
                if (i3 >= 4) {
                    return true;
                }
                int a = Ac3Util.m8680a(vVar.f16474a);
                if (a == -1) {
                    return false;
                }
                hVar.mo8297a(a - 6);
            }
            hVar.mo8297a(i2);
        }
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7233a(ExtractorOutput iVar) {
        this.f14517b.mo7853a(iVar, new TsPayloadReader.C4463d(0, 1));
        iVar.mo7100a();
        iVar.mo7091a(new SeekMap.C4410b(-9223372036854775807L));
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public void mo7236a(long j, long j2) {
        this.f14519d = false;
        this.f14517b.mo7855a();
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.Extractor
    /* renamed from: a */
    public int mo7234a(ExtractorInput hVar, PositionHolder nVar) throws IOException, InterruptedException {
        int read = hVar.read(this.f14518c.f16474a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        this.f14518c.m6115e(0);
        this.f14518c.m6117d(read);
        if (!this.f14519d) {
            this.f14517b.mo7854a(this.f14516a, 4);
            this.f14519d = true;
        }
        this.f14517b.mo7852a(this.f14518c);
        return 0;
    }
}
