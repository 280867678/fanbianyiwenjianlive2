package com.google.android.exoplayer2.extractor.p337ts;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.Arrays;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.AdtsReader */
/* loaded from: classes.dex */
public final class AdtsReader implements ElementaryStreamReader {

    /* renamed from: a */
    public static final byte[] f15685a = {73, 68, 51};

    /* renamed from: b */
    public final boolean f15686b;

    /* renamed from: c */
    public final ParsableBitArray f15687c;

    /* renamed from: d */
    public final ParsableByteArray f15688d;
    @Nullable

    /* renamed from: e */
    public final String f15689e;

    /* renamed from: f */
    public String f15690f;

    /* renamed from: g */
    public TrackOutput f15691g;

    /* renamed from: h */
    public TrackOutput f15692h;

    /* renamed from: i */
    public int f15693i;

    /* renamed from: j */
    public int f15694j;

    /* renamed from: k */
    public int f15695k;

    /* renamed from: l */
    public boolean f15696l;

    /* renamed from: m */
    public boolean f15697m;

    /* renamed from: n */
    public int f15698n;

    /* renamed from: o */
    public int f15699o;

    /* renamed from: p */
    public int f15700p;

    /* renamed from: q */
    public boolean f15701q;

    /* renamed from: r */
    public long f15702r;

    /* renamed from: s */
    public int f15703s;

    /* renamed from: t */
    public long f15704t;

    /* renamed from: u */
    public TrackOutput f15705u;

    /* renamed from: v */
    public long f15706v;

    public AdtsReader(boolean z) {
        this(z, null);
    }

    /* renamed from: a */
    public static boolean m28906a(int i) {
        return (i & 65526) == 65520;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28829a() {
        m28894g();
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo28825b() {
    }

    /* renamed from: b */
    public final void m28902b(ParsableByteArray parsableByteArray) {
        if (parsableByteArray.m25516a() != 0) {
            this.f15687c.f19520a[0] = parsableByteArray.m25506c()[parsableByteArray.m25504d()];
            this.f15687c.m25527c(2);
            int a = this.f15687c.m25538a(4);
            int i = this.f15699o;
            if (i == -1 || a == i) {
                if (!this.f15697m) {
                    this.f15697m = true;
                    this.f15698n = this.f15700p;
                    this.f15699o = a;
                }
                m28891j();
                return;
            }
            m28894g();
        }
    }

    /* renamed from: c */
    public final void m28899c(ParsableByteArray parsableByteArray) {
        byte[] c = parsableByteArray.m25506c();
        int d = parsableByteArray.m25504d();
        int e = parsableByteArray.m25502e();
        while (d < e) {
            int i = d + 1;
            int i2 = c[d] & 255;
            if (this.f15695k != 512 || !m28907a((byte) -1, (byte) i2) || (!this.f15697m && !m28904a(parsableByteArray, i - 2))) {
                int i3 = this.f15695k;
                int i4 = i2 | i3;
                if (i4 == 329) {
                    this.f15695k = 768;
                } else if (i4 == 511) {
                    this.f15695k = 512;
                } else if (i4 == 836) {
                    this.f15695k = 1024;
                } else if (i4 == 1075) {
                    m28890k();
                    parsableByteArray.m25499f(i);
                    return;
                } else if (i3 != 256) {
                    this.f15695k = 256;
                    i--;
                }
                d = i;
            } else {
                this.f15700p = (i2 & 8) >> 3;
                boolean z = true;
                if ((i2 & 1) != 0) {
                    z = false;
                }
                this.f15696l = z;
                if (!this.f15697m) {
                    m28893h();
                } else {
                    m28891j();
                }
                parsableByteArray.m25499f(i);
                return;
            }
        }
        parsableByteArray.m25499f(d);
    }

    /* renamed from: d */
    public long m28898d() {
        return this.f15702r;
    }

    /* renamed from: e */
    public final void m28896e() throws ParserException {
        this.f15687c.m25527c(0);
        if (!this.f15701q) {
            int a = this.f15687c.m25538a(2) + 1;
            if (a != 2) {
                StringBuilder sb = new StringBuilder(61);
                sb.append("Detected audio object type: ");
                sb.append(a);
                sb.append(", but assuming AAC LC.");
                Log.m25592d("AdtsReader", sb.toString());
                a = 2;
            }
            this.f15687c.m25525d(5);
            byte[] a2 = AacUtil.m29910a(a, this.f15699o, this.f15687c.m25538a(3));
            AacUtil.Config a3 = AacUtil.m29906a(a2);
            Format a4 = new Format.Builder().m30513c(this.f15690f).m30504f("audio/mp4a-latm").m30522a(a3.f14522c).m30515c(a3.f14521b).m30491m(a3.f14520a).m30521a(Collections.singletonList(a2)).m30507e(this.f15689e).m30531a();
            this.f15702r = 1024000000 / a4.f13946z;
            this.f15691g.mo27492a(a4);
            this.f15701q = true;
        } else {
            this.f15687c.m25525d(10);
        }
        this.f15687c.m25525d(4);
        int a5 = (this.f15687c.m25538a(13) - 2) - 5;
        if (this.f15696l) {
            a5 -= 2;
        }
        m28905a(this.f15691g, this.f15702r, 0, a5);
    }

    /* renamed from: f */
    public final void m28895f() {
        this.f15692h.mo27488a(this.f15688d, 10);
        this.f15688d.m25499f(6);
        m28905a(this.f15692h, 0L, 10, this.f15688d.m25482v() + 10);
    }

    /* renamed from: g */
    public final void m28894g() {
        this.f15697m = false;
        m28892i();
    }

    /* renamed from: h */
    public final void m28893h() {
        this.f15693i = 1;
        this.f15694j = 0;
    }

    /* renamed from: i */
    public final void m28892i() {
        this.f15693i = 0;
        this.f15694j = 0;
        this.f15695k = 256;
    }

    /* renamed from: j */
    public final void m28891j() {
        this.f15693i = 3;
        this.f15694j = 0;
    }

    /* renamed from: k */
    public final void m28890k() {
        this.f15693i = 2;
        this.f15694j = f15685a.length;
        this.f15703s = 0;
        this.f15688d.m25499f(0);
    }

    public AdtsReader(boolean z, @Nullable String str) {
        this.f15687c = new ParsableBitArray(new byte[7]);
        this.f15688d = new ParsableByteArray(Arrays.copyOf(f15685a, 10));
        m28892i();
        this.f15698n = -1;
        this.f15699o = -1;
        this.f15702r = -9223372036854775807L;
        this.f15686b = z;
        this.f15689e = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28827a(ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        trackIdGenerator.m28745a();
        this.f15690f = trackIdGenerator.m28744b();
        this.f15691g = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 1);
        this.f15705u = this.f15691g;
        if (this.f15686b) {
            trackIdGenerator.m28745a();
            this.f15692h = extractorOutput.mo27185a(trackIdGenerator.m28743c(), 5);
            this.f15692h.mo27492a(new Format.Builder().m30513c(trackIdGenerator.m28744b()).m30504f("application/id3").m30531a());
            return;
        }
        this.f15692h = new DummyTrackOutput();
    }

    /* renamed from: d */
    public final void m28897d(ParsableByteArray parsableByteArray) {
        int min = Math.min(parsableByteArray.m25516a(), this.f15703s - this.f15694j);
        this.f15705u.mo27488a(parsableByteArray, min);
        this.f15694j += min;
        int i = this.f15694j;
        int i2 = this.f15703s;
        if (i == i2) {
            this.f15705u.mo27486a(this.f15704t, 1, i2, 0, null);
            this.f15704t += this.f15706v;
            m28892i();
        }
    }

    /* renamed from: b */
    public final boolean m28901b(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        if (parsableByteArray.m25516a() < i) {
            return false;
        }
        parsableByteArray.m25509a(bArr, 0, i);
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28828a(long j, int i) {
        this.f15704t = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p337ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo28826a(ParsableByteArray parsableByteArray) throws ParserException {
        m28900c();
        while (parsableByteArray.m25516a() > 0) {
            int i = this.f15693i;
            if (i == 0) {
                m28899c(parsableByteArray);
            } else if (i == 1) {
                m28902b(parsableByteArray);
            } else if (i != 2) {
                if (i == 3) {
                    if (m28903a(parsableByteArray, this.f15687c.f19520a, this.f15696l ? 7 : 5)) {
                        m28896e();
                    }
                } else if (i == 4) {
                    m28897d(parsableByteArray);
                } else {
                    throw new IllegalStateException();
                }
            } else if (m28903a(parsableByteArray, this.f15688d.m25506c(), 10)) {
                m28895f();
            }
        }
    }

    /* renamed from: c */
    public final void m28900c() {
        Assertions.m25717a(this.f15691g);
        Util.m25335a(this.f15705u);
        Util.m25335a(this.f15692h);
    }

    /* renamed from: a */
    public final boolean m28903a(ParsableByteArray parsableByteArray, byte[] bArr, int i) {
        int min = Math.min(parsableByteArray.m25516a(), i - this.f15694j);
        parsableByteArray.m25509a(bArr, this.f15694j, min);
        this.f15694j += min;
        return this.f15694j == i;
    }

    /* renamed from: a */
    public final void m28905a(TrackOutput trackOutput, long j, int i, int i2) {
        this.f15693i = 4;
        this.f15694j = i;
        this.f15705u = trackOutput;
        this.f15706v = j;
        this.f15703s = i2;
    }

    /* renamed from: a */
    public final boolean m28904a(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m25499f(i + 1);
        if (!m28901b(parsableByteArray, this.f15687c.f19520a, 1)) {
            return false;
        }
        this.f15687c.m25527c(4);
        int a = this.f15687c.m25538a(1);
        int i2 = this.f15698n;
        if (i2 != -1 && a != i2) {
            return false;
        }
        if (this.f15699o != -1) {
            if (!m28901b(parsableByteArray, this.f15687c.f19520a, 1)) {
                return true;
            }
            this.f15687c.m25527c(2);
            if (this.f15687c.m25538a(4) != this.f15699o) {
                return false;
            }
            parsableByteArray.m25499f(i + 2);
        }
        if (!m28901b(parsableByteArray, this.f15687c.f19520a, 4)) {
            return true;
        }
        this.f15687c.m25527c(14);
        int a2 = this.f15687c.m25538a(13);
        if (a2 < 7) {
            return false;
        }
        byte[] c = parsableByteArray.m25506c();
        int e = parsableByteArray.m25502e();
        int i3 = i + a2;
        if (i3 >= e) {
            return true;
        }
        if (c[i3] == -1) {
            int i4 = i3 + 1;
            if (i4 == e) {
                return true;
            }
            return m28907a((byte) -1, c[i4]) && ((c[i4] & 8) >> 3) == a;
        } else if (c[i3] != 73) {
            return false;
        } else {
            int i5 = i3 + 1;
            if (i5 == e) {
                return true;
            }
            if (c[i5] != 68) {
                return false;
            }
            int i6 = i3 + 2;
            return i6 == e || c[i6] == 51;
        }
    }

    /* renamed from: a */
    public final boolean m28907a(byte b, byte b2) {
        return m28906a(((b & 255) << 8) | (b2 & 255));
    }
}
