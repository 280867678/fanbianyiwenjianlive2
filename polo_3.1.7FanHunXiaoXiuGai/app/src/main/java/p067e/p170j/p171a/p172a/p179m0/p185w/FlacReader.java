package p067e.p170j.p171a.p172a.p179m0.p185w;

import com.alibaba.fastjson.asm.Opcodes;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p179m0.SeekMap;
import p067e.p170j.p171a.p172a.p179m0.SeekPoint;
import p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.FlacStreamInfo;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.w.c */
/* loaded from: classes.dex */
public final class FlacReader extends StreamReader {

    /* renamed from: n */
    public FlacStreamInfo f14398n;

    /* renamed from: o */
    public C4444a f14399o;

    /* renamed from: c */
    public static boolean m8031c(ParsableByteArray vVar) {
        return vVar.m6129a() >= 5 && vVar.m6098u() == 127 && vVar.m6096w() == 1179402563;
    }

    /* renamed from: b */
    public final int m8032b(ParsableByteArray vVar) {
        int i;
        int i2;
        int i3 = (vVar.f16474a[2] & Constants.UNKNOWN) >> 4;
        switch (i3) {
            case 1:
                return Opcodes.CHECKCAST;
            case 2:
            case 3:
            case 4:
            case 5:
                i = 576;
                i2 = i3 - 2;
                break;
            case 6:
            case 7:
                vVar.m6113f(4);
                vVar.m6131B();
                int u = i3 == 6 ? vVar.m6098u() : vVar.m6132A();
                vVar.m6115e(0);
                return u + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i = 256;
                i2 = i3 - 8;
                break;
            default:
                return -1;
        }
        return i << i2;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public void mo7994a(boolean z) {
        super.mo7994a(z);
        if (z) {
            this.f14398n = null;
            this.f14399o = null;
        }
    }

    /* compiled from: FlacReader.java */
    /* renamed from: e.j.a.a.m0.w.c$a */
    /* loaded from: classes.dex */
    public class C4444a implements OggSeeker, SeekMap {

        /* renamed from: a */
        public long[] f14400a;

        /* renamed from: b */
        public long[] f14401b;

        /* renamed from: c */
        public long f14402c = -1;

        /* renamed from: d */
        public long f14403d = -1;

        public C4444a() {
        }

        /* renamed from: a */
        public void m8030a(ParsableByteArray vVar) {
            vVar.m6113f(1);
            int x = vVar.m6095x() / 18;
            this.f14400a = new long[x];
            this.f14401b = new long[x];
            for (int i = 0; i < x; i++) {
                this.f14400a[i] = vVar.m6102q();
                this.f14401b[i] = vVar.m6102q();
                vVar.m6113f(2);
            }
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: b */
        public SeekMap.C4409a mo7801b(long j) {
            int b = C4643i0.m6235b(this.f14400a, FlacReader.this.m8009b(j), true, true);
            long a = FlacReader.this.m8014a(this.f14400a[b]);
            SeekPoint pVar = new SeekPoint(a, this.f14402c + this.f14401b[b]);
            if (a < j) {
                long[] jArr = this.f14400a;
                if (b != jArr.length - 1) {
                    int i = b + 1;
                    return new SeekMap.C4409a(pVar, new SeekPoint(FlacReader.this.m8014a(jArr[i]), this.f14402c + this.f14401b[i]));
                }
            }
            return new SeekMap.C4409a(pVar);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: b */
        public boolean mo7802b() {
            return true;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
        /* renamed from: c */
        public long mo8006c(long j) {
            long b = FlacReader.this.m8009b(j);
            this.f14403d = this.f14400a[C4643i0.m6235b(this.f14400a, b, true, true)];
            return b;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
        /* renamed from: d */
        public SeekMap mo8005d() {
            return this;
        }

        /* renamed from: d */
        public void m8029d(long j) {
            this.f14402c = j;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: c */
        public long mo7800c() {
            return FlacReader.this.f14398n.m6195b();
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.p185w.OggSeeker
        /* renamed from: a */
        public long mo8007a(ExtractorInput hVar) throws IOException, InterruptedException {
            long j = this.f14403d;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f14403d = -1L;
            return j2;
        }
    }

    /* renamed from: a */
    public static boolean m8033a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public long mo7997a(ParsableByteArray vVar) {
        if (!m8033a(vVar.f16474a)) {
            return -1L;
        }
        return m8032b(vVar);
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p185w.StreamReader
    /* renamed from: a */
    public boolean mo7995a(ParsableByteArray vVar, long j, StreamReader.C4446b bVar) throws IOException, InterruptedException {
        byte[] bArr = vVar.f16474a;
        if (this.f14398n == null) {
            this.f14398n = new FlacStreamInfo(bArr, 17);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 9, vVar.m6118d());
            copyOfRange[4] = Byte.MIN_VALUE;
            List singletonList = Collections.singletonList(copyOfRange);
            int a = this.f14398n.m6196a();
            FlacStreamInfo mVar = this.f14398n;
            bVar.f14438a = Format.m19261a((String) null, "audio/flac", (String) null, -1, a, mVar.f16439b, mVar.f16438a, singletonList, (DrmInitData) null, 0, (String) null);
            return true;
        } else if ((bArr[0] & Byte.MAX_VALUE) == 3) {
            this.f14399o = new C4444a();
            this.f14399o.m8030a(vVar);
            return true;
        } else if (!m8033a(bArr)) {
            return true;
        } else {
            C4444a aVar = this.f14399o;
            if (aVar != null) {
                aVar.m8029d(j);
                bVar.f14439b = this.f14399o;
            }
            return false;
        }
    }
}
