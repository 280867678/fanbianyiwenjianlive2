package tencent.p246h5;

import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.SeekMap;
import tencent.p120d5.SeekPoint;
import tencent.p120d5.TrackOutput;

/* renamed from: tencent.h5.d */
/* loaded from: classes.dex */
public final class StartOffsetExtractorOutput implements ExtractorOutput {

    /* renamed from: a */
    public final long f10115a;

    /* renamed from: b */
    public final ExtractorOutput f10116b;

    /* compiled from: StartOffsetExtractorOutput.java */
    /* renamed from: tencent.h5.d$a */
    /* loaded from: classes.dex */
    public class C2235a implements SeekMap {

        /* renamed from: a */
        public final /* synthetic */ SeekMap f10117a;

        public C2235a(SeekMap rVar) {
            this.f10117a = rVar;
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: f */
        public boolean mo6414f() {
            return this.f10117a.mo6414f();
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: g */
        public SeekMap.C1490a mo6413g(long j) {
            SeekMap.C1490a g = this.f10117a.mo6413g(j);
            SeekPoint sVar = g.f7290a;
            long j2 = sVar.f7295a;
            long j3 = sVar.f7296b;
            long j4 = StartOffsetExtractorOutput.this.f10115a;
            SeekPoint sVar2 = new SeekPoint(j2, j3 + j4);
            SeekPoint sVar3 = g.f7291b;
            return new SeekMap.C1490a(sVar2, new SeekPoint(sVar3.f7295a, sVar3.f7296b + j4));
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: i */
        public long mo6412i() {
            return this.f10117a.mo6412i();
        }
    }

    public StartOffsetExtractorOutput(long j, ExtractorOutput iVar) {
        this.f10115a = j;
        this.f10116b = iVar;
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: a */
    public void mo333a(SeekMap rVar) {
        this.f10116b.mo333a(new C2235a(rVar));
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: g */
    public void mo332g() {
        this.f10116b.mo332g();
    }

    @Override // tencent.p120d5.ExtractorOutput
    /* renamed from: q */
    public TrackOutput mo328q(int i, int i2) {
        return this.f10116b.mo328q(i, i2);
    }
}
