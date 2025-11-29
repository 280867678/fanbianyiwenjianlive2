package tencent.p463o5;

import com.shuyu.gsyvideoplayer.utils.NeuQuant;
import tencent.p120d5.Extractor;
import tencent.p120d5.ExtractorInput;
import tencent.p120d5.ExtractorOutput;
import tencent.p120d5.TrackOutput;
import tencent.p583s1.outline;
import tencent.p676v1.C5708a;
import tencent.p679v4.Format;
import tencent.p679v4.ParserException;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.o5.b */
/* loaded from: classes.dex */
public final class WavExtractor implements Extractor {

    /* renamed from: a */
    public ExtractorOutput f15462a;

    /* renamed from: b */
    public TrackOutput f15463b;

    /* renamed from: c */
    public AbstractC3664b f15464c;

    /* renamed from: d */
    public int f15465d = -1;

    /* renamed from: e */
    public long f15466e = -1;

    /* compiled from: WavExtractor.java */
    /* renamed from: tencent.o5.b$a */
    /* loaded from: classes.dex */
    public static final class C3663a implements AbstractC3664b {

        /* renamed from: m */
        public static final int[] f15467m = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: n */
        public static final int[] f15468n = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: a */
        public final ExtractorOutput f15469a;

        /* renamed from: b */
        public final TrackOutput f15470b;

        /* renamed from: c */
        public final WavHeader f15471c;

        /* renamed from: d */
        public final int f15472d;

        /* renamed from: e */
        public final byte[] f15473e;

        /* renamed from: f */
        public final ParsableByteArray f15474f;

        /* renamed from: g */
        public final int f15475g;

        /* renamed from: h */
        public final Format f15476h;

        /* renamed from: i */
        public int f15477i;

        /* renamed from: j */
        public long f15478j;

        /* renamed from: k */
        public int f15479k;

        /* renamed from: l */
        public long f15480l;

        public C3663a(ExtractorOutput iVar, TrackOutput tVar, WavHeader cVar) {
            this.f15469a = iVar;
            this.f15470b = tVar;
            this.f15471c = cVar;
            int max = Math.max(1, cVar.f15491c / 10);
            this.f15475g = max;
            byte[] bArr = cVar.f15494f;
            int length = bArr.length;
            byte b = bArr[0];
            byte b2 = bArr[1];
            int i = ((bArr[3] & NeuQuant.maxnetpos) << 8) | (bArr[2] & NeuQuant.maxnetpos);
            this.f15472d = i;
            int i2 = cVar.f15490b;
            int i3 = (((cVar.f15492d - (i2 * 4)) * 8) / (cVar.f15493e * i2)) + 1;
            if (i == i3) {
                int g = C6958m0.m622g(max, i);
                this.f15473e = new byte[cVar.f15492d * g];
                this.f15474f = new ParsableByteArray(i * 2 * i2 * g);
                int i4 = cVar.f15491c;
                int i5 = ((cVar.f15492d * i4) * 8) / i;
                Format.C5784b bVar = new Format.C5784b();
                bVar.f22234k = "audio/raw";
                bVar.f22229f = i5;
                bVar.f22230g = i5;
                bVar.f22235l = max * 2 * i2;
                bVar.f22247x = cVar.f15490b;
                bVar.f22248y = i4;
                bVar.f22249z = 2;
                this.f15476h = bVar.m2579a();
                return;
            }
            throw new ParserException(outline.m3607q(56, "Expected frames per block: ", i3, "; got: ", i));
        }

        @Override // tencent.p463o5.WavExtractor.AbstractC3664b
        /* renamed from: a */
        public void mo6419a(int i, long j) {
            this.f15469a.mo333a(new WavSeekMap(this.f15471c, this.f15472d, i, j));
            this.f15470b.mo297d(this.f15476h);
        }

        @Override // tencent.p463o5.WavExtractor.AbstractC3664b
        /* renamed from: b */
        public void mo6418b(long j) {
            this.f15477i = 0;
            this.f15478j = j;
            this.f15479k = 0;
            this.f15480l = 0L;
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0042 A[LOOP:0: B:6:0x0027->B:13:0x0042, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
        /* JADX WARN: Removed duplicated region for block: B:37:0x0155  */
        /* JADX WARN: Removed duplicated region for block: B:45:0x0040 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:8:0x002a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003e -> B:12:0x0040). Please submit an issue!!! */
        @Override // tencent.p463o5.WavExtractor.AbstractC3664b
        /* renamed from: c */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo6417c(tencent.p120d5.ExtractorInput r19, long r20) {
            /*
                Method dump skipped, instructions count: 357
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: tencent.p463o5.WavExtractor.C3663a.mo6417c(tencent.d5.h, long):boolean");
        }

        /* renamed from: d */
        public final int m6421d(int i) {
            return i / (this.f15471c.f15490b * 2);
        }

        /* renamed from: e */
        public final void m6420e(int i) {
            long P = this.f15478j + C6958m0.m637P(this.f15480l, 1000000L, this.f15471c.f15491c);
            int i2 = i * 2 * this.f15471c.f15490b;
            this.f15470b.mo298c(P, 1, i2, this.f15479k - i2, null);
            this.f15480l += i;
            this.f15479k -= i2;
        }
    }

    /* compiled from: WavExtractor.java */
    /* renamed from: tencent.o5.b$b */
    /* loaded from: classes.dex */
    public interface AbstractC3664b {
        /* renamed from: a */
        void mo6419a(int i, long j);

        /* renamed from: b */
        void mo6418b(long j);

        /* renamed from: c */
        boolean mo6417c(ExtractorInput hVar, long j);
    }

    /* compiled from: WavExtractor.java */
    /* renamed from: tencent.o5.b$c */
    /* loaded from: classes.dex */
    public static final class C3665c implements AbstractC3664b {

        /* renamed from: a */
        public final ExtractorOutput f15481a;

        /* renamed from: b */
        public final TrackOutput f15482b;

        /* renamed from: c */
        public final WavHeader f15483c;

        /* renamed from: d */
        public final Format f15484d;

        /* renamed from: e */
        public final int f15485e;

        /* renamed from: f */
        public long f15486f;

        /* renamed from: g */
        public int f15487g;

        /* renamed from: h */
        public long f15488h;

        public C3665c(ExtractorOutput iVar, TrackOutput tVar, WavHeader cVar, String str, int i) {
            this.f15481a = iVar;
            this.f15482b = tVar;
            this.f15483c = cVar;
            int i2 = (cVar.f15490b * cVar.f15493e) / 8;
            if (cVar.f15492d == i2) {
                int i3 = cVar.f15491c * i2;
                int i4 = i3 * 8;
                int max = Math.max(i2, i3 / 10);
                this.f15485e = max;
                Format.C5784b bVar = new Format.C5784b();
                bVar.f22234k = str;
                bVar.f22229f = i4;
                bVar.f22230g = i4;
                bVar.f22235l = max;
                bVar.f22247x = cVar.f15490b;
                bVar.f22248y = cVar.f15491c;
                bVar.f22249z = i;
                this.f15484d = bVar.m2579a();
                return;
            }
            throw new ParserException(outline.m3607q(50, "Expected block size: ", i2, "; got: ", cVar.f15492d));
        }

        @Override // tencent.p463o5.WavExtractor.AbstractC3664b
        /* renamed from: a */
        public void mo6419a(int i, long j) {
            this.f15481a.mo333a(new WavSeekMap(this.f15483c, 1, i, j));
            this.f15482b.mo297d(this.f15484d);
        }

        @Override // tencent.p463o5.WavExtractor.AbstractC3664b
        /* renamed from: b */
        public void mo6418b(long j) {
            this.f15486f = j;
            this.f15487g = 0;
            this.f15488h = 0L;
        }

        @Override // tencent.p463o5.WavExtractor.AbstractC3664b
        /* renamed from: c */
        public boolean mo6417c(ExtractorInput hVar, long j) {
            int i;
            WavHeader cVar;
            int i2;
            int i3;
            long j2 = j;
            while (true) {
                i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i <= 0 || (i2 = this.f15487g) >= (i3 = this.f15485e)) {
                    break;
                }
                int f = this.f15482b.m9211f(hVar, (int) Math.min(i3 - i2, j2), true);
                if (f == -1) {
                    j2 = 0;
                } else {
                    this.f15487g += f;
                    j2 -= f;
                }
            }
            int i4 = this.f15483c.f15492d;
            int i5 = this.f15487g / i4;
            if (i5 > 0) {
                int i6 = i5 * i4;
                int i7 = this.f15487g - i6;
                this.f15482b.mo298c(this.f15486f + C6958m0.m637P(this.f15488h, 1000000L, cVar.f15491c), 1, i6, i7, null);
                this.f15488h += i5;
                this.f15487g = i7;
            }
            return i <= 0;
        }
    }

    static {
        C3662a aVar = C3662a.f15461a;
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: a */
    public void mo6425a(long j, long j2) {
        AbstractC3664b bVar = this.f15464c;
        if (bVar != null) {
            bVar.mo6418b(j2);
        }
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: c */
    public void mo6424c(ExtractorOutput iVar) {
        this.f15462a = iVar;
        this.f15463b = iVar.mo328q(0, 1);
        iVar.mo332g();
    }

    @Override // tencent.p120d5.Extractor
    /* renamed from: e */
    public boolean mo6423e(ExtractorInput hVar) {
        return C5708a.m2878o0(hVar) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c  */
    @Override // tencent.p120d5.Extractor
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int mo6422h(tencent.p120d5.ExtractorInput r17, tencent.p120d5.PositionHolder r18) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p463o5.WavExtractor.mo6422h(tencent.d5.h, tencent.d5.q):int");
    }

    @Override // tencent.p120d5.Extractor
    public void release() {
    }
}
