package com.google.android.exoplayer2.extractor.p337ts;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.ts.H262Reader */
/* loaded from: classes.dex */
public final class H262Reader implements ElementaryStreamReader {

    /* renamed from: a */
    public static final double[] f15726a = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};

    /* renamed from: b */
    public String f15727b;

    /* renamed from: c */
    public TrackOutput f15728c;
    @Nullable

    /* renamed from: d */
    public final UserDataReader f15729d;
    @Nullable

    /* renamed from: e */
    public final ParsableByteArray f15730e;
    @Nullable

    /* renamed from: f */
    public final NalUnitTargetBuffer f15731f;

    /* renamed from: g */
    public final boolean[] f15732g;

    /* renamed from: h */
    public final CsdBuffer f15733h;

    /* renamed from: i */
    public long f15734i;

    /* renamed from: j */
    public boolean f15735j;

    /* renamed from: k */
    public boolean f15736k;

    /* renamed from: l */
    public long f15737l;

    /* renamed from: m */
    public long f15738m;

    /* renamed from: n */
    public long f15739n;

    /* renamed from: o */
    public long f15740o;

    /* renamed from: p */
    public boolean f15741p;

    /* renamed from: q */
    public boolean f15742q;

    public H262Reader() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        NalUnitUtil.m25556a(this.f15732g);
        this.f15733h.m28880a();
        NalUnitTargetBuffer nalUnitTargetBuffer = this.f15731f;
        if (nalUnitTargetBuffer != null) {
            nalUnitTargetBuffer.m28818b();
        }
        this.f15734i = 0L;
        this.f15735j = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    public H262Reader(@Nullable UserDataReader userDataReader) {
        this.f15729d = userDataReader;
        this.f15732g = new boolean[4];
        this.f15733h = new CsdBuffer(128);
        if (userDataReader != null) {
            this.f15731f = new NalUnitTargetBuffer(178, 128);
            this.f15730e = new ParsableByteArray();
            return;
        }
        this.f15731f = null;
        this.f15730e = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer */
    /* loaded from: classes.dex */
    public static final class CsdBuffer {

        /* renamed from: a */
        public static final byte[] f15743a = {0, 0, 1};

        /* renamed from: b */
        public boolean f15744b;

        /* renamed from: c */
        public int f15745c;

        /* renamed from: d */
        public int f15746d;

        /* renamed from: e */
        public byte[] f15747e;

        public CsdBuffer(int i) {
            this.f15747e = new byte[i];
        }

        /* renamed from: a */
        public void m28880a() {
            this.f15744b = false;
            this.f15745c = 0;
            this.f15746d = 0;
        }

        /* renamed from: a */
        public boolean m28879a(int i, int i2) {
            if (this.f15744b) {
                this.f15745c -= i2;
                if (this.f15746d == 0 && i == 181) {
                    this.f15746d = this.f15745c;
                } else {
                    this.f15744b = false;
                    return true;
                }
            } else if (i == 179) {
                this.f15744b = true;
            }
            byte[] bArr = f15743a;
            m28878a(bArr, 0, bArr.length);
            return false;
        }

        /* renamed from: a */
        public void m28878a(byte[] bArr, int i, int i2) {
            if (this.f15744b) {
                int i3 = i2 - i;
                byte[] bArr2 = this.f15747e;
                int length = bArr2.length;
                int i4 = this.f15745c;
                if (length < i4 + i3) {
                    this.f15747e = Arrays.copyOf(bArr2, (i4 + i3) * 2);
                }
                System.arraycopy(bArr, i, this.f15747e, this.f15745c, i3);
                this.f15745c += i3;
            }
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15727b = trackIdGenerator.m28744b();
        this.f15728c = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 2);
        UserDataReader userDataReader = this.f15729d;
        if (userDataReader != null) {
            userDataReader.m28736a(extractorOutput, trackIdGenerator);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15738m = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) {
        int i;
        Assertions.m25712b(this.f15728c);
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        byte[] c = parsableByteArray.m25506c();
        this.f15734i += parsableByteArray.m25516a();
        this.f15728c.mo27488a(parsableByteArray, parsableByteArray.m25516a());
        while (true) {
            int a = NalUnitUtil.m25557a(c, d, e, this.f15732g);
            if (a == e) {
                break;
            }
            int i2 = a + 3;
            int i3 = parsableByteArray.m25506c()[i2] & 255;
            int i4 = a - d;
            boolean z = false;
            if (!this.f15736k) {
                if (i4 > 0) {
                    this.f15733h.m28878a(c, d, a);
                }
                if (this.f15733h.m28879a(i3, i4 < 0 ? -i4 : 0)) {
                    CsdBuffer csdBuffer = this.f15733h;
                    String str = this.f15727b;
                    Assertions.m25717a(str);
                    Pair<Format, Long> a2 = m28881a(csdBuffer, str);
                    this.f15728c.mo27492a((Format) a2.first);
                    this.f15737l = ((Long) a2.second).longValue();
                    this.f15736k = true;
                }
            }
            NalUnitTargetBuffer nalUnitTargetBuffer = this.f15731f;
            if (nalUnitTargetBuffer != null) {
                if (i4 > 0) {
                    nalUnitTargetBuffer.m28819a(c, d, a);
                    i = 0;
                } else {
                    i = -i4;
                }
                if (this.f15731f.m28820a(i)) {
                    NalUnitTargetBuffer nalUnitTargetBuffer2 = this.f15731f;
                    int c2 = NalUnitUtil.m25553c(nalUnitTargetBuffer2.f15892d, nalUnitTargetBuffer2.f15893e);
                    ParsableByteArray parsableByteArray2 = this.f15730e;
                    Util.m25335a(parsableByteArray2);
                    parsableByteArray2.m25510a(this.f15731f.f15892d, c2);
                    UserDataReader userDataReader = this.f15729d;
                    Util.m25335a(userDataReader);
                    userDataReader.m28737a(this.f15740o, this.f15730e);
                }
                if (i3 == 178 && parsableByteArray.m25506c()[a + 2] == 1) {
                    this.f15731f.m28817b(i3);
                }
            }
            if (i3 == 0 || i3 == 179) {
                int i5 = e - a;
                if (this.f15735j && this.f15742q && this.f15736k) {
                    this.f15728c.mo27486a(this.f15740o, this.f15741p ? 1 : 0, ((int) (this.f15734i - this.f15739n)) - i5, i5, null);
                }
                if (!this.f15735j || this.f15742q) {
                    this.f15739n = this.f15734i - i5;
                    long j = this.f15738m;
                    if (j == -9223372036854775807L) {
                        j = this.f15735j ? this.f15740o + this.f15737l : 0L;
                    }
                    this.f15740o = j;
                    this.f15741p = false;
                    this.f15738m = -9223372036854775807L;
                    this.f15735j = true;
                }
                if (i3 == 0) {
                    z = true;
                }
                this.f15742q = z;
            } else if (i3 == 184) {
                this.f15741p = true;
            }
            d = i2;
        }
        if (!this.f15736k) {
            this.f15733h.m28878a(c, d, e);
        }
        NalUnitTargetBuffer nalUnitTargetBuffer3 = this.f15731f;
        if (nalUnitTargetBuffer3 != null) {
            nalUnitTargetBuffer3.m28819a(c, d, e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0075  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static android.util.Pair<com.google.android.exoplayer2.Format, java.lang.Long> m28881a(com.google.android.exoplayer2.extractor.p337ts.H262Reader.CsdBuffer r8, java.lang.String r9) {
        /*
            byte[] r0 = r8.f15747e
            int r1 = r8.f15745c
            byte[] r0 = java.util.Arrays.copyOf(r0, r1)
            r1 = 4
            r2 = r0[r1]
            r2 = r2 & 255(0xff, float:3.57E-43)
            r3 = 5
            r4 = r0[r3]
            r4 = r4 & 255(0xff, float:3.57E-43)
            r5 = 6
            r5 = r0[r5]
            r5 = r5 & 255(0xff, float:3.57E-43)
            int r2 = r2 << r1
            int r6 = r4 >> 4
            r2 = r2 | r6
            r4 = r4 & 15
            int r4 = r4 << 8
            r4 = r4 | r5
            r5 = 7
            r6 = r0[r5]
            r6 = r6 & 240(0xf0, float:3.36E-43)
            int r6 = r6 >> r1
            r7 = 2
            if (r6 == r7) goto L3d
            r7 = 3
            if (r6 == r7) goto L37
            if (r6 == r1) goto L31
            r1 = 1065353216(0x3f800000, float:1.0)
            goto L44
        L31:
            int r1 = r4 * 121
            float r1 = (float) r1
            int r6 = r2 * 100
            goto L42
        L37:
            int r1 = r4 * 16
            float r1 = (float) r1
            int r6 = r2 * 9
            goto L42
        L3d:
            int r1 = r4 * 4
            float r1 = (float) r1
            int r6 = r2 * 3
        L42:
            float r6 = (float) r6
            float r1 = r1 / r6
        L44:
            com.google.android.exoplayer2.Format$Builder r6 = new com.google.android.exoplayer2.Format$Builder
            r6.<init>()
            com.google.android.exoplayer2.Format$Builder r9 = r6.m30513c(r9)
            java.lang.String r6 = "video/mpeg2"
            com.google.android.exoplayer2.Format$Builder r9 = r9.m30504f(r6)
            com.google.android.exoplayer2.Format$Builder r9 = r9.m30485p(r2)
            com.google.android.exoplayer2.Format$Builder r9 = r9.m30506f(r4)
            com.google.android.exoplayer2.Format$Builder r9 = r9.m30519b(r1)
            java.util.List r1 = java.util.Collections.singletonList(r0)
            com.google.android.exoplayer2.Format$Builder r9 = r9.m30521a(r1)
            com.google.android.exoplayer2.Format r9 = r9.m30531a()
            r1 = 0
            r4 = r0[r5]
            r4 = r4 & 15
            int r4 = r4 + (-1)
            if (r4 < 0) goto L9d
            double[] r5 = com.google.android.exoplayer2.extractor.p337ts.H262Reader.f15726a
            int r6 = r5.length
            if (r4 >= r6) goto L9d
            r1 = r5[r4]
            int r8 = r8.f15746d
            int r8 = r8 + 9
            r4 = r0[r8]
            r4 = r4 & 96
            int r3 = r4 >> 5
            r8 = r0[r8]
            r8 = r8 & 31
            if (r3 == r8) goto L96
            double r3 = (double) r3
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r3 = r3 + r5
            int r8 = r8 + 1
            double r5 = (double) r8
            double r3 = r3 / r5
            double r1 = r1 * r3
        L96:
            r3 = 4696837146684686336(0x412e848000000000, double:1000000.0)
            double r3 = r3 / r1
            long r1 = (long) r3
        L9d:
            java.lang.Long r8 = java.lang.Long.valueOf(r1)
            android.util.Pair r8 = android.util.Pair.create(r9, r8)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.p337ts.H262Reader.m28881a(com.google.android.exoplayer2.extractor.ts.H262Reader$CsdBuffer, java.lang.String):android.util.Pair");
    }
}
