package com.google.android.exoplayer2.extractor.p185b;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.p185b.StreamReader;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.util.C2855ab;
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
    private static final byte f15900a = -1;

    /* renamed from: b */
    private static final byte f15901b = 3;

    /* renamed from: c */
    private static final int f15902c = 4;

    /* renamed from: d */
    private FlacStreamInfo f15903d;

    /* renamed from: e */
    private C2506a f15904e;

    /* renamed from: a */
    public static boolean m25801a(ParsableByteArray qVar) {
        return qVar.m22778b() >= 5 && qVar.m22767h() == 127 && qVar.m22758q() == 1179402563;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: a */
    public void mo25760a(boolean z) {
        super.mo25760a(z);
        if (z) {
            this.f15903d = null;
            this.f15904e = null;
        }
    }

    /* renamed from: a */
    private static boolean m25800a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: b */
    protected long mo25759b(ParsableByteArray qVar) {
        if (!m25800a(qVar.f20508a)) {
            return -1L;
        }
        return m25799c(qVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p185b.StreamReader
    /* renamed from: a */
    protected boolean mo25761a(ParsableByteArray qVar, long j, StreamReader.C2509a aVar) throws IOException, InterruptedException {
        byte[] bArr = qVar.f20508a;
        if (this.f15903d == null) {
            this.f15903d = new FlacStreamInfo(bArr, 17);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 9, qVar.m22776c());
            copyOfRange[4] = ByteCompanionObject.MIN_VALUE;
            aVar.f15960a = Format.m26365a(null, MimeTypes.f20425K, null, -1, this.f15903d.m22843b(), this.f15903d.f20406f, this.f15903d.f20405e, Collections.singletonList(copyOfRange), null, 0, null);
            return true;
        } else if ((bArr[0] & ByteCompanionObject.MAX_VALUE) == 3) {
            this.f15904e = new C2506a();
            this.f15904e.m25798a(qVar);
            return true;
        } else if (!m25800a(bArr)) {
            return true;
        } else {
            C2506a aVar2 = this.f15904e;
            if (aVar2 != null) {
                aVar2.m25797c(j);
                aVar.f15961b = this.f15904e;
            }
            return false;
        }
    }

    /* renamed from: c */
    private int m25799c(ParsableByteArray qVar) {
        int i = (qVar.f20508a[2] & 255) >> 4;
        switch (i) {
            case 1:
                return PsExtractor.f17126f;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i - 2);
            case 6:
            case 7:
                qVar.m22773d(4);
                qVar.m22786F();
                int h = i == 6 ? qVar.m22767h() : qVar.m22766i();
                qVar.m22775c(0);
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
    private class C2506a implements OggSeeker, SeekMap {

        /* renamed from: b */
        private static final int f15905b = 1;

        /* renamed from: c */
        private static final int f15906c = 18;

        /* renamed from: d */
        private long[] f15908d;

        /* renamed from: e */
        private long[] f15909e;

        /* renamed from: f */
        private long f15910f = -1;

        /* renamed from: g */
        private long f15911g = -1;

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: a */
        public boolean mo25540a() {
            return true;
        }

        @Override // com.google.android.exoplayer2.extractor.p185b.OggSeeker
        /* renamed from: c */
        public SeekMap mo25774c() {
            return this;
        }

        public C2506a() {
        }

        /* renamed from: c */
        public void m25797c(long j) {
            this.f15910f = j;
        }

        /* renamed from: a */
        public void m25798a(ParsableByteArray qVar) {
            qVar.m22773d(1);
            int m = qVar.m22762m() / 18;
            this.f15908d = new long[m];
            this.f15909e = new long[m];
            for (int i = 0; i < m; i++) {
                this.f15908d[i] = qVar.m22754u();
                this.f15909e[i] = qVar.m22754u();
                qVar.m22773d(2);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.p185b.OggSeeker
        /* renamed from: a */
        public long mo25775a(ExtractorInput fVar) throws IOException, InterruptedException {
            long j = this.f15911g;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f15911g = -1L;
            return j2;
        }

        @Override // com.google.android.exoplayer2.extractor.p185b.OggSeeker
        /* renamed from: a */
        public long mo25776a(long j) {
            long b = FlacReader.this.m25778b(j);
            this.f15911g = this.f15908d[C2855ab.m22939a(this.f15908d, b, true, true)];
            return b;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public SeekMap.C2520a mo25529b(long j) {
            int a = C2855ab.m22939a(this.f15908d, FlacReader.this.m25778b(j), true, true);
            long a2 = FlacReader.this.m25783a(this.f15908d[a]);
            SeekPoint nVar = new SeekPoint(a2, this.f15910f + this.f15909e[a]);
            if (a2 < j) {
                long[] jArr = this.f15908d;
                if (a != jArr.length - 1) {
                    int i = a + 1;
                    return new SeekMap.C2520a(nVar, new SeekPoint(FlacReader.this.m25783a(jArr[i]), this.f15910f + this.f15909e[i]));
                }
            }
            return new SeekMap.C2520a(nVar);
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public long mo25531b() {
            return FlacReader.this.f15903d.m22842c();
        }
    }
}
