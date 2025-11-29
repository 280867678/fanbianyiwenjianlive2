package tencent.p215g5;

import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.SeekMap;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.g5.c */
/* loaded from: classes.dex */
public final class FlvExtractor implements Extractor {

    /* renamed from: f */
    public ExtractorOutput f9626f;

    /* renamed from: h */
    public boolean f9628h;

    /* renamed from: i */
    public long f9629i;

    /* renamed from: j */
    public int f9630j;

    /* renamed from: k */
    public int f9631k;

    /* renamed from: l */
    public int f9632l;

    /* renamed from: m */
    public long f9633m;

    /* renamed from: n */
    public boolean f9634n;

    /* renamed from: o */
    public AudioTagPayloadReader f9635o;

    /* renamed from: p */
    public VideoTagPayloadReader f9636p;

    /* renamed from: a */
    public final ParsableByteArray f9621a = new ParsableByteArray(4);

    /* renamed from: b */
    public final ParsableByteArray f9622b = new ParsableByteArray(9);

    /* renamed from: c */
    public final ParsableByteArray f9623c = new ParsableByteArray(11);

    /* renamed from: d */
    public final ParsableByteArray f9624d = new ParsableByteArray();

    /* renamed from: e */
    public final ScriptTagPayloadReader f9625e = new ScriptTagPayloadReader();

    /* renamed from: g */
    public int f9627g = 1;

    static {
        C2097a aVar = C2097a.f9616a;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        if (j == 0) {
            this.f9627g = 1;
            this.f9628h = false;
        } else {
            this.f9627g = 3;
        }
        this.f9630j = 0;
    }

    @RequiresNonNull({"extractorOutput"})
    /* renamed from: b */
    public final void m8490b() {
        if (!this.f9634n) {
            this.f9626f.mo333a(new SeekMap.C1491b(-9223372036854775807L, 0L));
            this.f9634n = true;
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f9626f = iVar;
    }

    /* renamed from: d */
    public final ParsableByteArray m8489d(ExtractorInput hVar) {
        int i = this.f9632l;
        ParsableByteArray b0Var = this.f9624d;
        byte[] bArr = b0Var.f26283a;
        if (i > bArr.length) {
            b0Var.f26283a = new byte[Math.max(bArr.length * 2, i)];
            b0Var.f26285c = 0;
            b0Var.f26284b = 0;
        } else {
            b0Var.m732E(0);
        }
        this.f9624d.m733D(this.f9632l);
        hVar.readFully(this.f9624d.f26283a, 0, this.f9632l);
        return this.f9624d;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        hVar.mo8335r(this.f9621a.f26283a, 0, 3);
        this.f9621a.m732E(0);
        if (this.f9621a.m709v() != 4607062) {
            return false;
        }
        hVar.mo8335r(this.f9621a.f26283a, 0, 2);
        this.f9621a.m732E(0);
        if ((this.f9621a.m706y() & 250) != 0) {
            return false;
        }
        hVar.mo8335r(this.f9621a.f26283a, 0, 4);
        this.f9621a.m732E(0);
        int f = this.f9621a.m725f();
        hVar.mo8339j();
        hVar.mo8334s(f);
        hVar.mo8335r(this.f9621a.f26283a, 0, 4);
        this.f9621a.m732E(0);
        return this.f9621a.m725f() == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0009 A[SYNTHETIC] */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo6422h(tencent.p120d5.ExtractorInput r17, tencent.p120d5.PositionHolder r18) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p215g5.FlvExtractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
