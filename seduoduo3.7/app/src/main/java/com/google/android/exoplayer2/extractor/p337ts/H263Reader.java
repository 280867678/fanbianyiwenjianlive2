package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.H263Reader */
/* loaded from: classes.dex */
public final class H263Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public static final float[] f15748a = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    @Nullable

    /* renamed from: b */
    public final UserDataReader f15749b;
    @Nullable

    /* renamed from: c */
    public final ParsableByteArray f15750c;

    /* renamed from: d */
    public final boolean[] f15751d;

    /* renamed from: e */
    public final CsdBuffer f15752e;
    @Nullable

    /* renamed from: f */
    public final NalUnitTargetBuffer f15753f;

    /* renamed from: g */
    public SampleReader f15754g;

    /* renamed from: h */
    public long f15755h;

    /* renamed from: i */
    public String f15756i;

    /* renamed from: j */
    public TrackOutput f15757j;

    /* renamed from: k */
    public boolean f15758k;

    /* renamed from: l */
    public long f15759l;

    public H263Reader() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        NalUnitUtil.m25556a(this.f15751d);
        this.f15752e.m28876a();
        SampleReader sampleReader = this.f15754g;
        if (sampleReader != null) {
            sampleReader.m28873a();
        }
        NalUnitTargetBuffer nalUnitTargetBuffer = this.f15753f;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.m28818b();
        }
        this.f15755h = 0L;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    public H263Reader(@Nullable UserDataReader userDataReader) {
        this.f15749b = userDataReader;
        this.f15751d = new boolean[4];
        this.f15752e = new CsdBuffer(128);
        if (userDataReader != null) {
            this.f15753f = new NalUnitTargetBuffer(178, 128);
            this.f15750c = new ParsableByteArray();
            return;
        }
        this.f15753f = null;
        this.f15750c = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.H263Reader$CsdBuffer */
    /* loaded from: classes.dex */
    public static final class CsdBuffer {

        /* renamed from: a */
        public static final byte[] f15760a = {0, 0, 1};

        /* renamed from: b */
        public boolean f15761b;

        /* renamed from: c */
        public int f15762c;

        /* renamed from: d */
        public int f15763d;

        /* renamed from: e */
        public int f15764e;

        /* renamed from: f */
        public byte[] f15765f;

        public CsdBuffer(int i) {
            this.f15765f = new byte[i];
        }

        /* renamed from: a */
        public void m28876a() {
            this.f15761b = false;
            this.f15763d = 0;
            this.f15762c = 0;
        }

        /* renamed from: a */
        public boolean m28875a(int i, int i2) {
            int i3 = this.f15762c;
            if (i3 != 0) {
                if (i3 != 1) {
                    if (i3 != 2) {
                        if (i3 != 3) {
                            if (i3 != 4) {
                                throw new IllegalStateException();
                            } else if (i == 179 || i == 181) {
                                this.f15763d -= i2;
                                this.f15761b = false;
                                return true;
                            }
                        } else if ((i & TbsListener.ErrorCode.TPATCH_VERSION_FAILED) != 32) {
                            Log.m25592d("H263Reader", "Unexpected start code value");
                            m28876a();
                        } else {
                            this.f15764e = this.f15763d;
                            this.f15762c = 4;
                        }
                    } else if (i > 31) {
                        Log.m25592d("H263Reader", "Unexpected start code value");
                        m28876a();
                    } else {
                        this.f15762c = 3;
                    }
                } else if (i != 181) {
                    Log.m25592d("H263Reader", "Unexpected start code value");
                    m28876a();
                } else {
                    this.f15762c = 2;
                }
            } else if (i == 176) {
                this.f15762c = 1;
                this.f15761b = true;
            }
            byte[] bArr = f15760a;
            m28874a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: a */
        public void m28874a(byte[] bArr, int i, int i2) {
            if (this.f15761b) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f15765f;
                int length = bArr2.length;
                int i4 = this.f15763d;
                if (length < i4 + i3) {
                    this.f15765f = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f15765f, this.f15763d, i3);
                this.f15763d += i3;
            }
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.H263Reader$SampleReader */
    /* loaded from: classes.dex */
    private static final class SampleReader {

        /* renamed from: a */
        public final TrackOutput f15766a;

        /* renamed from: b */
        public boolean f15767b;

        /* renamed from: c */
        public boolean f15768c;

        /* renamed from: d */
        public boolean f15769d;

        /* renamed from: e */
        public int f15770e;

        /* renamed from: f */
        public int f15771f;

        /* renamed from: g */
        public long f15772g;

        /* renamed from: h */
        public long f15773h;

        public SampleReader(TrackOutput trackOutput) {
            this.f15766a = trackOutput;
        }

        /* renamed from: a */
        public void m28873a() {
            this.f15767b = false;
            this.f15768c = false;
            this.f15769d = false;
            this.f15770e = -1;
        }

        /* renamed from: a */
        public void m28872a(int i, long j) {
            this.f15770e = i;
            this.f15769d = false;
            boolean z = true;
            this.f15767b = i == 182 || i == 179;
            if (i != 182) {
                z = false;
            }
            this.f15768c = z;
            this.f15771f = 0;
            this.f15773h = j;
        }

        /* renamed from: a */
        public void m28870a(byte[] bArr, int i, int i2) {
            if (this.f15768c) {
                int i3 = this.f15771f;
                int i4 = (i + 1) - i3;
                if (i4 < i2) {
                    this.f15769d = ((bArr[i4] & 192) >> 6) == 0;
                    this.f15768c = false;
                    return;
                }
                this.f15771f = i3 + (i2 - i);
            }
        }

        /* renamed from: a */
        public void m28871a(long j, int i, boolean z) {
            if (this.f15770e == 182 && z && this.f15767b) {
                boolean z2 = this.f15769d;
                this.f15766a.mo27486a(this.f15773h, z2 ? 1 : 0, (int) (j - this.f15772g), i, null);
            }
            if (this.f15770e != 179) {
                this.f15772g = j;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15756i = trackIdGenerator.m28744b();
        this.f15757j = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 2);
        this.f15754g = new SampleReader(this.f15757j);
        UserDataReader userDataReader = this.f15749b;
        if (userDataReader != null) {
            userDataReader.m28736a(extractorOutput, trackIdGenerator);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15759l = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        Assertions.m25712b(this.f15754g);
        Assertions.m25712b(this.f15757j);
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        byte[] c = parsableByteArray.m25506c();
        this.f15755h += parsableByteArray.m25516a();
        this.f15757j.mo27488a(parsableByteArray, parsableByteArray.m25516a());
        while (true) {
            int a = NalUnitUtil.m25557a(c, d, e, this.f15751d);
            if (a == e) {
                break;
            }
            int i = a + 3;
            int i2 = parsableByteArray.m25506c()[i] & 255;
            int i3 = a - d;
            int i4 = 0;
            if (!this.f15758k) {
                if (i3 > 0) {
                    this.f15752e.m28874a(c, d, a);
                }
                if (this.f15752e.m28875a(i2, i3 < 0 ? -i3 : 0)) {
                    TrackOutput trackOutput = this.f15757j;
                    CsdBuffer csdBuffer = this.f15752e;
                    int i5 = csdBuffer.f15764e;
                    String str = this.f15756i;
                    Assertions.m25717a(str);
                    trackOutput.mo27492a(m28877a(csdBuffer, i5, str));
                    this.f15758k = true;
                }
            }
            this.f15754g.m28870a(c, d, a);
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f15753f;
            if (nalUnitTargetBuffer != null) {
                if (i3 > 0) {
                    nalUnitTargetBuffer.m28819a(c, d, a);
                } else {
                    i4 = -i3;
                }
                if (this.f15753f.m28820a(i4)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f15753f;
                    int c2 = NalUnitUtil.m25553c(nalUnitTargetBuffer2.f15892d, nalUnitTargetBuffer2.f15893e);
                    ParsableByteArray parsableByteArray2 = this.f15750c;
                    Util.m25335a(parsableByteArray2);
                    parsableByteArray2.m25510a(this.f15753f.f15892d, c2);
                    UserDataReader userDataReader = this.f15749b;
                    Util.m25335a(userDataReader);
                    userDataReader.m28737a(this.f15759l, this.f15750c);
                }
                if (i2 == 178 && parsableByteArray.m25506c()[a + 2] == 1) {
                    this.f15753f.m28817b(i2);
                }
            }
            int i6 = e - a;
            this.f15754g.m28871a(this.f15755h - i6, i6, this.f15758k);
            this.f15754g.m28872a(i2, this.f15759l);
            d = i;
        }
        if (!this.f15758k) {
            this.f15752e.m28874a(c, d, e);
        }
        this.f15754g.m28870a(c, d, e);
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f15753f;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.m28819a(c, d, e);
        }
    }

    /* renamed from: a */
    public static Format m28877a(CsdBuffer csdBuffer, int i, String str) {
        byte[] copyOf = Arrays.copyOf(csdBuffer.f15765f, csdBuffer.f15763d);
        ParsableBitArray parsableBitArray = new ParsableBitArray(copyOf);
        parsableBitArray.m25523e(i);
        parsableBitArray.m25523e(4);
        parsableBitArray.m25521g();
        parsableBitArray.m25525d(8);
        if (parsableBitArray.m25522f()) {
            parsableBitArray.m25525d(4);
            parsableBitArray.m25525d(3);
        }
        int a = parsableBitArray.m25538a(4);
        float f = 1.0f;
        if (a == 15) {
            int a2 = parsableBitArray.m25538a(8);
            int a3 = parsableBitArray.m25538a(8);
            if (a3 == 0) {
                Log.m25592d("H263Reader", "Invalid aspect ratio");
            } else {
                f = a2 / a3;
            }
        } else {
            float[] fArr = f15748a;
            if (a < fArr.length) {
                f = fArr[a];
            } else {
                Log.m25592d("H263Reader", "Invalid aspect ratio");
            }
        }
        if (parsableBitArray.m25522f()) {
            parsableBitArray.m25525d(2);
            parsableBitArray.m25525d(1);
            if (parsableBitArray.m25522f()) {
                parsableBitArray.m25525d(15);
                parsableBitArray.m25521g();
                parsableBitArray.m25525d(15);
                parsableBitArray.m25521g();
                parsableBitArray.m25525d(15);
                parsableBitArray.m25521g();
                parsableBitArray.m25525d(3);
                parsableBitArray.m25525d(11);
                parsableBitArray.m25521g();
                parsableBitArray.m25525d(15);
                parsableBitArray.m25521g();
            }
        }
        if (parsableBitArray.m25538a(2) != 0) {
            Log.m25592d("H263Reader", "Unhandled video object layer shape");
        }
        parsableBitArray.m25521g();
        int a4 = parsableBitArray.m25538a(16);
        parsableBitArray.m25521g();
        if (parsableBitArray.m25522f()) {
            if (a4 == 0) {
                Log.m25592d("H263Reader", "Invalid vop_increment_time_resolution");
            } else {
                int i2 = 0;
                for (int i3 = a4 - 1; i3 > 0; i3 >>= 1) {
                    i2++;
                }
                parsableBitArray.m25525d(i2);
            }
        }
        parsableBitArray.m25521g();
        int a5 = parsableBitArray.m25538a(13);
        parsableBitArray.m25521g();
        int a6 = parsableBitArray.m25538a(13);
        parsableBitArray.m25521g();
        parsableBitArray.m25521g();
        return new Format.Builder().m30513c(str).m30504f("video/mp4v-es").m30485p(a5).m30506f(a6).m30519b(f).m30521a(Collections.singletonList(copyOf)).m30531a();
    }
}
