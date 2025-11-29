package com.google.android.exoplayer2.extractor.wav;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.WavUtil;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import p013c.p017b.p018a.p019a.p024e.p033i.C0890a;

/* loaded from: classes.dex */
public final class WavExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15999a = C0890a.f6773a;

    /* renamed from: b */
    public ExtractorOutput f16000b;

    /* renamed from: c */
    public TrackOutput f16001c;

    /* renamed from: d */
    public OutputWriter f16002d;

    /* renamed from: e */
    public int f16003e = -1;

    /* renamed from: f */
    public long f16004f = -1;

    /* loaded from: classes.dex */
    private interface OutputWriter {
        /* renamed from: a */
        void mo28727a(int i, long j) throws ParserException;

        /* renamed from: a */
        void mo28726a(long j);

        /* renamed from: a */
        boolean mo28725a(ExtractorInput extractorInput, long j) throws IOException;
    }

    /* renamed from: b */
    public static /* synthetic */ Extractor[] m28734b() {
        return new Extractor[]{new WavExtractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        return WavHeaderReader.m28724a(extractorInput) != null;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f16000b = extractorOutput;
        this.f16001c = extractorOutput.mo27185a(0, 1);
        extractorOutput.mo27186a();
    }

    /* loaded from: classes.dex */
    private static final class PassthroughOutputWriter implements OutputWriter {

        /* renamed from: a */
        public final ExtractorOutput f16019a;

        /* renamed from: b */
        public final TrackOutput f16020b;

        /* renamed from: c */
        public final WavHeader f16021c;

        /* renamed from: d */
        public final Format f16022d;

        /* renamed from: e */
        public final int f16023e;

        /* renamed from: f */
        public long f16024f;

        /* renamed from: g */
        public int f16025g;

        /* renamed from: h */
        public long f16026h;

        public PassthroughOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavHeader wavHeader, String str, int i) throws ParserException {
            this.f16019a = extractorOutput;
            this.f16020b = trackOutput;
            this.f16021c = wavHeader;
            int i2 = (wavHeader.f16028b * wavHeader.f16032f) / 8;
            int i3 = wavHeader.f16031e;
            if (i3 == i2) {
                int i4 = wavHeader.f16029c;
                int i5 = i4 * i2 * 8;
                this.f16023e = Math.max(i2, (i4 * i2) / 10);
                this.f16022d = new Format.Builder().m30504f(str).m30518b(i5).m30497j(i5).m30501h(this.f16023e).m30515c(wavHeader.f16028b).m30491m(wavHeader.f16029c).m30499i(i).m30531a();
                return;
            }
            StringBuilder sb = new StringBuilder(50);
            sb.append("Expected block size: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(i3);
            throw new ParserException(sb.toString());
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* renamed from: a */
        public void mo28726a(long j) {
            this.f16024f = j;
            this.f16025g = 0;
            this.f16026h = 0L;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* renamed from: a */
        public void mo28727a(int i, long j) {
            this.f16019a.mo27182a(new WavSeekMap(this.f16021c, 1, i, j));
            this.f16020b.mo27492a(this.f16022d);
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* renamed from: a */
        public boolean mo28725a(ExtractorInput extractorInput, long j) throws IOException {
            int i;
            WavHeader wavHeader;
            int i2;
            int i3;
            long j2 = j;
            while (true) {
                i = (j2 > 0L ? 1 : (j2 == 0L ? 0 : -1));
                if (i <= 0 || (i2 = this.f16025g) >= (i3 = this.f16023e)) {
                    break;
                }
                int a = this.f16020b.mo27490a((DataReader) extractorInput, (int) Math.min(i3 - i2, j2), true);
                if (a == -1) {
                    j2 = 0;
                } else {
                    this.f16025g += a;
                    j2 -= a;
                }
            }
            int i4 = this.f16021c.f16031e;
            int i5 = this.f16025g / i4;
            if (i5 > 0) {
                int i6 = i5 * i4;
                int i7 = this.f16025g - i6;
                this.f16020b.mo27486a(this.f16024f + Util.m25282c(this.f16026h, 1000000L, wavHeader.f16029c), 1, i6, i7, null);
                this.f16026h += i5;
                this.f16025g = i7;
            }
            return i <= 0;
        }
    }

    /* loaded from: classes.dex */
    private static final class ImaAdPcmOutputWriter implements OutputWriter {

        /* renamed from: a */
        public static final int[] f16005a = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};

        /* renamed from: b */
        public static final int[] f16006b = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, TbsListener.ErrorCode.NEEDDOWNLOAD_4, 157, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, 190, TbsListener.ErrorCode.DEXOPT_EXCEPTION, TbsListener.ErrorCode.RENAME_SUCCESS, 253, 279, TbsListener.ErrorCode.ERROR_CANLOADX5_RETURN_FALSE, 337, 371, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};

        /* renamed from: c */
        public final ExtractorOutput f16007c;

        /* renamed from: d */
        public final TrackOutput f16008d;

        /* renamed from: e */
        public final WavHeader f16009e;

        /* renamed from: f */
        public final int f16010f;

        /* renamed from: g */
        public final byte[] f16011g;

        /* renamed from: h */
        public final ParsableByteArray f16012h;

        /* renamed from: i */
        public final int f16013i;

        /* renamed from: j */
        public final Format f16014j;

        /* renamed from: k */
        public int f16015k;

        /* renamed from: l */
        public long f16016l;

        /* renamed from: m */
        public int f16017m;

        /* renamed from: n */
        public long f16018n;

        public ImaAdPcmOutputWriter(ExtractorOutput extractorOutput, TrackOutput trackOutput, WavHeader wavHeader) throws ParserException {
            this.f16007c = extractorOutput;
            this.f16008d = trackOutput;
            this.f16009e = wavHeader;
            this.f16013i = Math.max(1, wavHeader.f16029c / 10);
            ParsableByteArray parsableByteArray = new ParsableByteArray(wavHeader.f16033g);
            parsableByteArray.m25486r();
            this.f16010f = parsableByteArray.m25486r();
            int i = wavHeader.f16028b;
            int i2 = (((wavHeader.f16031e - (i * 4)) * 8) / (wavHeader.f16032f * i)) + 1;
            int i3 = this.f16010f;
            if (i3 == i2) {
                int a = Util.m25362a(this.f16013i, i3);
                this.f16011g = new byte[wavHeader.f16031e * a];
                this.f16012h = new ParsableByteArray(a * m28732a(this.f16010f, i));
                int i4 = ((wavHeader.f16029c * wavHeader.f16031e) * 8) / this.f16010f;
                this.f16014j = new Format.Builder().m30504f("audio/raw").m30518b(i4).m30497j(i4).m30501h(m28732a(this.f16013i, i)).m30515c(wavHeader.f16028b).m30491m(wavHeader.f16029c).m30499i(2).m30531a();
                return;
            }
            StringBuilder sb = new StringBuilder(56);
            sb.append("Expected frames per block: ");
            sb.append(i2);
            sb.append("; got: ");
            sb.append(i3);
            throw new ParserException(sb.toString());
        }

        /* renamed from: a */
        public static int m28732a(int i, int i2) {
            return i * 2 * i2;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* renamed from: a */
        public void mo28726a(long j) {
            this.f16015k = 0;
            this.f16016l = j;
            this.f16017m = 0;
            this.f16018n = 0L;
        }

        /* renamed from: b */
        public final int m28729b(int i) {
            return m28732a(i, this.f16009e.f16028b);
        }

        /* renamed from: c */
        public final void m28728c(int i) {
            long c = this.f16016l + Util.m25282c(this.f16018n, 1000000L, this.f16009e.f16029c);
            int b = m28729b(i);
            this.f16008d.mo27486a(c, 1, b, this.f16017m - b, null);
            this.f16018n += i;
            this.f16017m -= b;
        }

        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* renamed from: a */
        public void mo28727a(int i, long j) {
            this.f16007c.mo27182a(new WavSeekMap(this.f16009e, this.f16010f, i, j));
            this.f16008d.mo27492a(this.f16014j);
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0036 -> B:4:0x001c). Please submit an issue!!! */
        @Override // com.google.android.exoplayer2.extractor.wav.WavExtractor.OutputWriter
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean mo28725a(com.google.android.exoplayer2.extractor.ExtractorInput r7, long r8) throws java.io.IOException {
            /*
                r6 = this;
                int r0 = r6.f16013i
                int r1 = r6.f16017m
                int r1 = r6.m28733a(r1)
                int r0 = r0 - r1
                int r1 = r6.f16010f
                int r0 = com.google.android.exoplayer2.util.Util.m25362a(r0, r1)
                com.google.android.exoplayer2.extractor.wav.WavHeader r1 = r6.f16009e
                int r1 = r1.f16031e
                int r0 = r0 * r1
                r1 = 1
                r2 = 0
                int r4 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
                if (r4 != 0) goto L1e
            L1c:
                r2 = 1
                goto L1f
            L1e:
                r2 = 0
            L1f:
                if (r2 != 0) goto L3f
                int r3 = r6.f16015k
                if (r3 >= r0) goto L3f
                int r3 = r0 - r3
                long r3 = (long) r3
                long r3 = java.lang.Math.min(r3, r8)
                int r4 = (int) r3
                byte[] r3 = r6.f16011g
                int r5 = r6.f16015k
                int r3 = r7.read(r3, r5, r4)
                r4 = -1
                if (r3 != r4) goto L39
                goto L1c
            L39:
                int r4 = r6.f16015k
                int r4 = r4 + r3
                r6.f16015k = r4
                goto L1f
            L3f:
                int r7 = r6.f16015k
                com.google.android.exoplayer2.extractor.wav.WavHeader r8 = r6.f16009e
                int r8 = r8.f16031e
                int r7 = r7 / r8
                if (r7 <= 0) goto L79
                byte[] r8 = r6.f16011g
                com.google.android.exoplayer2.util.ParsableByteArray r9 = r6.f16012h
                r6.m28730a(r8, r7, r9)
                int r8 = r6.f16015k
                com.google.android.exoplayer2.extractor.wav.WavHeader r9 = r6.f16009e
                int r9 = r9.f16031e
                int r7 = r7 * r9
                int r8 = r8 - r7
                r6.f16015k = r8
                com.google.android.exoplayer2.util.ParsableByteArray r7 = r6.f16012h
                int r7 = r7.m25502e()
                com.google.android.exoplayer2.extractor.TrackOutput r8 = r6.f16008d
                com.google.android.exoplayer2.util.ParsableByteArray r9 = r6.f16012h
                r8.mo27488a(r9, r7)
                int r8 = r6.f16017m
                int r8 = r8 + r7
                r6.f16017m = r8
                int r7 = r6.f16017m
                int r7 = r6.m28733a(r7)
                int r8 = r6.f16013i
                if (r7 < r8) goto L79
                r6.m28728c(r8)
            L79:
                if (r2 == 0) goto L86
                int r7 = r6.f16017m
                int r7 = r6.m28733a(r7)
                if (r7 <= 0) goto L86
                r6.m28728c(r7)
            L86:
                return r2
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.wav.WavExtractor.ImaAdPcmOutputWriter.mo28725a(com.google.android.exoplayer2.extractor.ExtractorInput, long):boolean");
        }

        /* renamed from: a */
        public final void m28730a(byte[] bArr, int i, ParsableByteArray parsableByteArray) {
            for (int i2 = 0; i2 < i; i2++) {
                for (int i3 = 0; i3 < this.f16009e.f16028b; i3++) {
                    m28731a(bArr, i2, i3, parsableByteArray.m25506c());
                }
            }
            int b = m28729b(this.f16010f * i);
            parsableByteArray.m25499f(0);
            parsableByteArray.m25501e(b);
        }

        /* renamed from: a */
        public final void m28731a(byte[] bArr, int i, int i2, byte[] bArr2) {
            WavHeader wavHeader = this.f16009e;
            int i3 = wavHeader.f16031e;
            int i4 = wavHeader.f16028b;
            int i5 = (i * i3) + (i2 * 4);
            int i6 = (i4 * 4) + i5;
            int i7 = (i3 / i4) - 4;
            int i8 = (short) (((bArr[i5 + 1] & 255) << 8) | (bArr[i5] & 255));
            int min = Math.min(bArr[i5 + 2] & 255, 88);
            int i9 = f16006b[min];
            int i10 = ((i * this.f16010f * i4) + i2) * 2;
            bArr2[i10] = (byte) (i8 & 255);
            bArr2[i10 + 1] = (byte) (i8 >> 8);
            int i11 = i10;
            for (int i12 = 0; i12 < i7 * 2; i12++) {
                int i13 = bArr[((i12 / 8) * i4 * 4) + i6 + ((i12 / 2) % 4)] & 255;
                int i14 = i12 % 2 == 0 ? i13 & 15 : i13 >> 4;
                int i15 = ((((i14 & 7) * 2) + 1) * i9) >> 3;
                if ((i14 & 8) != 0) {
                    i15 = -i15;
                }
                i8 = Util.m25361a(i8 + i15, -32768, 32767);
                i11 += i4 * 2;
                bArr2[i11] = (byte) (i8 & 255);
                bArr2[i11 + 1] = (byte) (i8 >> 8);
                min = Util.m25361a(min + f16005a[i14], 0, f16006b.length - 1);
                i9 = f16006b[min];
            }
        }

        /* renamed from: a */
        public final int m28733a(int i) {
            return i / (this.f16009e.f16028b * 2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        OutputWriter outputWriter = this.f16002d;
        if (outputWriter != null) {
            outputWriter.mo28726a(j2);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        m28735a();
        if (this.f16002d == null) {
            WavHeader a = WavHeaderReader.m28724a(extractorInput);
            if (a != null) {
                int i = a.f16027a;
                if (i == 17) {
                    this.f16002d = new ImaAdPcmOutputWriter(this.f16000b, this.f16001c, a);
                } else if (i == 6) {
                    this.f16002d = new PassthroughOutputWriter(this.f16000b, this.f16001c, a, "audio/g711-alaw", -1);
                } else if (i == 7) {
                    this.f16002d = new PassthroughOutputWriter(this.f16000b, this.f16001c, a, "audio/g711-mlaw", -1);
                } else {
                    int a2 = WavUtil.m29605a(i, a.f16032f);
                    if (a2 != 0) {
                        this.f16002d = new PassthroughOutputWriter(this.f16000b, this.f16001c, a, "audio/raw", a2);
                    } else {
                        int i2 = a.f16027a;
                        StringBuilder sb = new StringBuilder(40);
                        sb.append("Unsupported WAV format type: ");
                        sb.append(i2);
                        throw new ParserException(sb.toString());
                    }
                }
            } else {
                throw new ParserException("Unsupported or unrecognized wav header.");
            }
        }
        if (this.f16003e == -1) {
            Pair<Long, Long> b = WavHeaderReader.m28723b(extractorInput);
            this.f16003e = ((Long) b.first).intValue();
            this.f16004f = ((Long) b.second).longValue();
            this.f16002d.mo28727a(this.f16003e, this.f16004f);
        } else if (extractorInput.getPosition() == 0) {
            extractorInput.mo29320c(this.f16003e);
        }
        Assertions.m25710b(this.f16004f != -1);
        return this.f16002d.mo28725a(extractorInput, this.f16004f - extractorInput.getPosition()) ? -1 : 0;
    }

    /* renamed from: a */
    public final void m28735a() {
        Assertions.m25712b(this.f16001c);
        Util.m25335a(this.f16000b);
    }
}
