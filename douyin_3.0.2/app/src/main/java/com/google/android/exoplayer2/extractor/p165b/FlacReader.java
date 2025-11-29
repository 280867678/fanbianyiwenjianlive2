package com.google.android.exoplayer2.extractor.p165b;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.p165b.StreamReader;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.FlacStreamInfo;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import kotlin.jvm.internal.ByteCompanionObject;

/* renamed from: com.google.android.exoplayer2.extractor.b.b */
/* loaded from: classes.dex */
final class FlacReader extends StreamReader {

    /* renamed from: a */
    private static final byte f13874a = -1;

    /* renamed from: b */
    private static final byte f13875b = 3;

    /* renamed from: c */
    private static final int f13876c = 4;

    /* renamed from: d */
    private FlacStreamInfo f13877d;

    /* renamed from: e */
    private C2144a f13878e;

    /* renamed from: a */
    public static boolean m23216a(ParsableByteArray qVar) {
        return qVar.m20193b() >= 5 && qVar.m20182h() == 127 && qVar.m20173q() == 1179402563;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: a */
    public void mo23175a(boolean z) {
        super.mo23175a(z);
        if (z) {
            this.f13877d = null;
            this.f13878e = null;
        }
    }

    /* renamed from: a */
    private static boolean m23215a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: b */
    protected long mo23174b(ParsableByteArray qVar) {
        if (!m23215a(qVar.f18482a)) {
            return -1L;
        }
        return m23214c(qVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p165b.StreamReader
    /* renamed from: a */
    protected boolean mo23176a(ParsableByteArray qVar, long j, StreamReader.C2147a aVar) throws IOException, InterruptedException {
        byte[] bArr = qVar.f18482a;
        if (this.f13877d == null) {
            this.f13877d = new FlacStreamInfo(bArr, 17);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 9, qVar.m20191c());
            copyOfRange[4] = ByteCompanionObject.MIN_VALUE;
            aVar.f13934a = Format.m23780a(null, MimeTypes.f18399K, null, -1, this.f13877d.m20258b(), this.f13877d.f18380f, this.f13877d.f18379e, Collections.singletonList(copyOfRange), null, 0, null);
            return true;
        } else if ((bArr[0] & ByteCompanionObject.MAX_VALUE) == 3) {
            this.f13878e = new C2144a();
            this.f13878e.m23213a(qVar);
            return true;
        } else if (!m23215a(bArr)) {
            return true;
        } else {
            C2144a aVar2 = this.f13878e;
            if (aVar2 != null) {
                aVar2.m23212c(j);
                aVar.f13935b = this.f13878e;
            }
            return false;
        }
    }

    /* renamed from: c */
    private int m23214c(ParsableByteArray qVar) {
        int i = (qVar.f18482a[2] & 255) >> 4;
        switch (i) {
            case 1:
                return PsExtractor.f15100f;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
            case 7:
                qVar.m20188d(4);
                qVar.m20201F();
                int h = i == 6 ? qVar.m20182h() : qVar.m20181i();
                qVar.m20190c(0);
                return h + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i - 8);
            default:
                return -1;
        }
    }

    /* compiled from: FlacReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.b.b$a */
    /* loaded from: classes.dex */
    private class C2144a implements OggSeeker, SeekMap {

        /* renamed from: b */
        private static final int f13879b = 1;

        /* renamed from: c */
        private static final int f13880c = 18;

        /* renamed from: d */
        private long[] f13882d;

        /* renamed from: e */
        private long[] f13883e;

        /* renamed from: f */
        private long f13884f = -1;

        /* renamed from: g */
        private long f13885g = -1;

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: a */
        public boolean mo22955a() {
            return true;
        }

        @Override // com.google.android.exoplayer2.extractor.p165b.OggSeeker
        /* renamed from: c */
        public SeekMap mo23189c() {
            return this;
        }

        public C2144a() {
        }

        /* renamed from: c */
        public void m23212c(long j) {
            this.f13884f = j;
        }

        /* renamed from: a */
        public void m23213a(ParsableByteArray qVar) {
            qVar.m20188d(1);
            int m = qVar.m20177m() / 18;
            this.f13882d = new long[m];
            this.f13883e = new long[m];
            for (int i = 0; i < m; i++) {
                this.f13882d[i] = qVar.m20169u();
                this.f13883e[i] = qVar.m20169u();
                qVar.m20188d(2);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.p165b.OggSeeker
        /* renamed from: a */
        public long mo23190a(ExtractorInput fVar) throws IOException, InterruptedException {
            long j = this.f13885g;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f13885g = -1L;
            return j2;
        }

        @Override // com.google.android.exoplayer2.extractor.p165b.OggSeeker
        /* renamed from: a */
        public long mo23191a(long j) {
            long b = FlacReader.this.m23193b(j);
            this.f13885g = this.f13882d[C2493ab.m20354a(this.f13882d, b, true, true)];
            return b;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public SeekMap.C2158a mo22944b(long j) {
            int a = C2493ab.m20354a(this.f13882d, FlacReader.this.m23193b(j), true, true);
            long a2 = FlacReader.this.m23198a(this.f13882d[a]);
            SeekPoint nVar = new SeekPoint(a2, this.f13884f + this.f13883e[a]);
            if (a2 < j) {
                long[] jArr = this.f13882d;
                if (a != jArr.length - 1) {
                    int i = a + 1;
                    return new SeekMap.C2158a(nVar, new SeekPoint(FlacReader.this.m23198a(jArr[i]), this.f13884f + this.f13883e[i]));
                }
            }
            return new SeekMap.C2158a(nVar);
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public long mo22946b() {
            return FlacReader.this.f13877d.m20257c();
        }
    }
}
