package tencent.p370l5;

import java.util.Arrays;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.FlacFrameReader;
import tencent.p120d5.FlacSeekTableSeekMap;
import tencent.p120d5.FlacStreamMetadata;
import tencent.p120d5.SeekMap;
import tencent.p370l5.StreamReader;
import tencent.p676v1.C5708a;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.l5.c */
/* loaded from: classes.dex */
public final class FlacReader extends StreamReader {

    /* renamed from: n */
    public FlacStreamMetadata f13089n;

    /* renamed from: o */
    public C3036a f13090o;

    /* compiled from: FlacReader.java */
    /* renamed from: tencent.l5.c$a */
    /* loaded from: classes.dex */
    public static final class C3036a implements OggSeeker {

        /* renamed from: a */
        public FlacStreamMetadata f13091a;

        /* renamed from: b */
        public FlacStreamMetadata.C1489a f13092b;

        /* renamed from: c */
        public long f13093c = -1;

        /* renamed from: d */
        public long f13094d = -1;

        public C3036a(FlacStreamMetadata mVar, FlacStreamMetadata.C1489a aVar) {
            this.f13091a = mVar;
            this.f13092b = aVar;
        }

        @Override // tencent.p370l5.OggSeeker
        /* renamed from: a */
        public SeekMap mo7240a() {
            C5817h0.m2426r(this.f13093c != -1);
            return new FlacSeekTableSeekMap(this.f13091a, this.f13093c);
        }

        @Override // tencent.p370l5.OggSeeker
        /* renamed from: b */
        public long mo7239b(ExtractorInput hVar) {
            long j = this.f13094d;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f13094d = -1L;
            return j2;
        }

        @Override // tencent.p370l5.OggSeeker
        /* renamed from: c */
        public void mo7238c(long j) {
            long[] jArr = this.f13092b.f7279a;
            this.f13094d = jArr[C6958m0.m623f(jArr, j, true, true)];
        }
    }

    @Override // tencent.p370l5.StreamReader
    /* renamed from: c */
    public long mo7236c(ParsableByteArray b0Var) {
        byte[] bArr = b0Var.f26283a;
        if (!(bArr[0] == -1)) {
            return -1L;
        }
        int i = (bArr[2] & 255) >> 4;
        if (i == 6 || i == 7) {
            b0Var.m731F(4);
            b0Var.m705z();
        }
        int c = FlacFrameReader.m9225c(b0Var, i);
        b0Var.m732E(0);
        return c;
    }

    @Override // tencent.p370l5.StreamReader
    @EnsuresNonNullIf(expression = {"#3.format"}, result = false)
    /* renamed from: d */
    public boolean mo7235d(ParsableByteArray b0Var, long j, StreamReader.C3038b bVar) {
        byte[] bArr = b0Var.f26283a;
        FlacStreamMetadata mVar = this.f13089n;
        if (mVar == null) {
            FlacStreamMetadata mVar2 = new FlacStreamMetadata(bArr, 17);
            this.f13089n = mVar2;
            bVar.f13126a = mVar2.m9219e(Arrays.copyOfRange(bArr, 9, b0Var.f26285c), null);
            return true;
        } else if ((bArr[0] & Byte.MAX_VALUE) == 3) {
            FlacStreamMetadata.C1489a u0 = C5708a.m2866u0(b0Var);
            FlacStreamMetadata b = mVar.m9222b(u0);
            this.f13089n = b;
            this.f13090o = new C3036a(b, u0);
            return true;
        } else {
            if (!(bArr[0] == -1)) {
                return true;
            }
            C3036a aVar = this.f13090o;
            if (aVar != null) {
                aVar.f13093c = j;
                bVar.f13127b = aVar;
            }
            Objects.requireNonNull(bVar.f13126a);
            return false;
        }
    }

    @Override // tencent.p370l5.StreamReader
    /* renamed from: e */
    public void mo7234e(boolean z) {
        super.mo7234e(z);
        if (z) {
            this.f13089n = null;
            this.f13090o = null;
        }
    }
}
