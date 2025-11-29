package com.google.android.exoplayer2.source;

import android.os.Looper;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.lody.virtual.remote.InstalledAppInfo;
import java.io.IOException;
import p013c.p017b.p018a.p019a.p040j.C0952m;

/* loaded from: classes.dex */
public class SampleQueue implements TrackOutput {

    /* renamed from: A */
    public boolean f16771A;
    @Nullable

    /* renamed from: B */
    public Format f16772B;
    @Nullable

    /* renamed from: C */
    public Format f16773C;

    /* renamed from: D */
    public int f16774D;

    /* renamed from: E */
    public boolean f16775E;

    /* renamed from: F */
    public boolean f16776F;

    /* renamed from: G */
    public long f16777G;

    /* renamed from: H */
    public boolean f16778H;

    /* renamed from: a */
    public final SampleDataQueue f16779a;
    @Nullable

    /* renamed from: d */
    public final DrmSessionManager f16782d;
    @Nullable

    /* renamed from: e */
    public final DrmSessionEventListener.EventDispatcher f16783e;
    @Nullable

    /* renamed from: f */
    public final Looper f16784f;
    @Nullable

    /* renamed from: g */
    public UpstreamFormatChangedListener f16785g;
    @Nullable

    /* renamed from: h */
    public Format f16786h;
    @Nullable

    /* renamed from: i */
    public DrmSession f16787i;

    /* renamed from: k */
    public int[] f16789k;

    /* renamed from: l */
    public long[] f16790l;

    /* renamed from: m */
    public int[] f16791m;

    /* renamed from: n */
    public int[] f16792n;

    /* renamed from: o */
    public long[] f16793o;

    /* renamed from: p */
    public TrackOutput.CryptoData[] f16794p;

    /* renamed from: q */
    public int f16795q;

    /* renamed from: r */
    public int f16796r;

    /* renamed from: s */
    public int f16797s;

    /* renamed from: t */
    public int f16798t;

    /* renamed from: x */
    public boolean f16802x;

    /* renamed from: b */
    public final SampleExtrasHolder f16780b = new SampleExtrasHolder();

    /* renamed from: j */
    public int f16788j = 1000;

    /* renamed from: c */
    public final SpannedData<SharedSampleMetadata> f16781c = new SpannedData<>(C0952m.f6874a);

    /* renamed from: u */
    public long f16799u = Long.MIN_VALUE;

    /* renamed from: v */
    public long f16800v = Long.MIN_VALUE;

    /* renamed from: w */
    public long f16801w = Long.MIN_VALUE;

    /* renamed from: z */
    public boolean f16804z = true;

    /* renamed from: y */
    public boolean f16803y = true;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SampleExtrasHolder {

        /* renamed from: a */
        public int f16805a;

        /* renamed from: b */
        public long f16806b;
        @Nullable

        /* renamed from: c */
        public TrackOutput.CryptoData f16807c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class SharedSampleMetadata {

        /* renamed from: a */
        public final Format f16808a;

        /* renamed from: b */
        public final DrmSessionManager.DrmSessionReference f16809b;

        public SharedSampleMetadata(Format format, DrmSessionManager.DrmSessionReference drmSessionReference) {
            this.f16808a = format;
            this.f16809b = drmSessionReference;
        }
    }

    /* loaded from: classes.dex */
    public interface UpstreamFormatChangedListener {
        /* renamed from: a */
        void mo27183a(Format format);
    }

    public SampleQueue(Allocator allocator, @Nullable Looper looper, @Nullable DrmSessionManager drmSessionManager, @Nullable DrmSessionEventListener.EventDispatcher eventDispatcher) {
        this.f16784f = looper;
        this.f16782d = drmSessionManager;
        this.f16783e = eventDispatcher;
        this.f16779a = new SampleDataQueue(allocator);
        int i = this.f16788j;
        this.f16789k = new int[i];
        this.f16790l = new long[i];
        this.f16793o = new long[i];
        this.f16792n = new int[i];
        this.f16791m = new int[i];
        this.f16794p = new TrackOutput.CryptoData[i];
    }

    /* renamed from: a */
    public static SampleQueue m28041a(Allocator allocator) {
        return new SampleQueue(allocator, null, null, null);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public /* synthetic */ int mo27490a(DataReader dataReader, int i, boolean z) throws IOException {
        return p013c.p017b.p018a.p019a.p024e.TrackOutput.m35958a(this, dataReader, i, z);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public /* synthetic */ void mo27488a(ParsableByteArray parsableByteArray, int i) {
        p013c.p017b.p018a.p019a.p024e.TrackOutput.m35957a(this, parsableByteArray, i);
    }

    @CallSuper
    /* renamed from: b */
    public void m28033b(boolean z) {
        this.f16779a.m28062b();
        this.f16795q = 0;
        this.f16796r = 0;
        this.f16797s = 0;
        this.f16798t = 0;
        this.f16803y = true;
        this.f16799u = Long.MIN_VALUE;
        this.f16800v = Long.MIN_VALUE;
        this.f16801w = Long.MIN_VALUE;
        this.f16802x = false;
        this.f16781c.m27975a();
        if (z) {
            this.f16772B = null;
            this.f16773C = null;
            this.f16804z = true;
        }
    }

    /* renamed from: c */
    public final void m28031c(int i) {
        this.f16779a.m28060b(m28037b(i));
    }

    /* renamed from: d */
    public final void m28026d(long j) {
        this.f16799u = j;
    }

    /* renamed from: e */
    public final int m28025e() {
        return this.f16796r;
    }

    /* renamed from: f */
    public final synchronized long m28023f() {
        return this.f16795q == 0 ? Long.MIN_VALUE : this.f16793o[this.f16797s];
    }

    /* renamed from: g */
    public final synchronized long m28021g() {
        return this.f16801w;
    }

    /* renamed from: h */
    public final synchronized long m28019h() {
        return Math.max(this.f16800v, m28027d(this.f16798t));
    }

    /* renamed from: i */
    public final void m28016i(int i) {
        this.f16774D = i;
    }

    @Nullable
    /* renamed from: j */
    public final synchronized Format m28015j() {
        return this.f16804z ? null : this.f16773C;
    }

    /* renamed from: k */
    public final int m28014k() {
        return this.f16796r + this.f16795q;
    }

    /* renamed from: l */
    public final boolean m28013l() {
        return this.f16798t != this.f16795q;
    }

    /* renamed from: m */
    public final void m28012m() {
        this.f16771A = true;
    }

    /* renamed from: n */
    public final synchronized boolean m28011n() {
        return this.f16802x;
    }

    @CallSuper
    /* renamed from: o */
    public void m28010o() throws IOException {
        DrmSession drmSession = this.f16787i;
        if (drmSession != null && drmSession.getState() == 1) {
            DrmSession.DrmSessionException d = this.f16787i.mo29459d();
            Assertions.m25717a(d);
            throw d;
        }
    }

    /* renamed from: p */
    public final synchronized int m28009p() {
        return m28013l() ? this.f16789k[m28024e(this.f16798t)] : this.f16774D;
    }

    @CallSuper
    /* renamed from: q */
    public void m28008q() {
        m28032c();
        m28006s();
    }

    @CallSuper
    /* renamed from: r */
    public void m28007r() {
        m28033b(true);
        m28006s();
    }

    /* renamed from: s */
    public final void m28006s() {
        DrmSession drmSession = this.f16787i;
        if (drmSession != null) {
            drmSession.mo29461b(this.f16783e);
            this.f16787i = null;
            this.f16786h = null;
        }
    }

    /* renamed from: t */
    public final void m28005t() {
        m28033b(false);
    }

    /* renamed from: u */
    public final synchronized void m28004u() {
        this.f16798t = 0;
        this.f16779a.m28057c();
    }

    /* renamed from: v */
    public final void m28003v() {
        this.f16778H = true;
    }

    /* renamed from: a */
    public static SampleQueue m28040a(Allocator allocator, Looper looper, DrmSessionManager drmSessionManager, DrmSessionEventListener.EventDispatcher eventDispatcher) {
        Assertions.m25717a(looper);
        Assertions.m25717a(drmSessionManager);
        Assertions.m25717a(eventDispatcher);
        return new SampleQueue(allocator, looper, drmSessionManager, eventDispatcher);
    }

    /* renamed from: c */
    public final void m28032c() {
        this.f16779a.m28071a(m28053a());
    }

    /* renamed from: d */
    public final void m28028d() {
        this.f16779a.m28071a(m28038b());
    }

    /* renamed from: e */
    public final int m28024e(int i) {
        int i2 = this.f16797s + i;
        int i3 = this.f16788j;
        return i2 < i3 ? i2 : i2 - i3;
    }

    /* renamed from: f */
    public final boolean m28022f(int i) {
        DrmSession drmSession = this.f16787i;
        return drmSession == null || drmSession.getState() == 4 || ((this.f16792n[i] & InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE) == 0 && this.f16787i.mo29462b());
    }

    /* renamed from: g */
    public final synchronized boolean m28020g(int i) {
        m28004u();
        if (i >= this.f16796r && i <= this.f16796r + this.f16795q) {
            this.f16799u = Long.MIN_VALUE;
            this.f16798t = i - this.f16796r;
            return true;
        }
        return false;
    }

    /* renamed from: h */
    public final synchronized void m28018h(int i) {
        boolean z;
        if (i >= 0) {
            try {
                if (this.f16798t + i <= this.f16795q) {
                    z = true;
                    Assertions.m25714a(z);
                    this.f16798t += i;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        z = false;
        Assertions.m25714a(z);
        this.f16798t += i;
    }

    /* renamed from: i */
    public final int m28017i() {
        return this.f16796r + this.f16798t;
    }

    /* renamed from: c */
    public final void m28030c(long j) {
        if (this.f16777G != j) {
            this.f16777G = j;
            m28012m();
        }
    }

    /* renamed from: d */
    public final long m28027d(int i) {
        long j = Long.MIN_VALUE;
        if (i == 0) {
            return Long.MIN_VALUE;
        }
        int e = m28024e(i - 1);
        for (int i2 = 0; i2 < i; i2++) {
            j = Math.max(j, this.f16793o[e]);
            if ((this.f16792n[e] & 1) != 0) {
                break;
            }
            e--;
            if (e == -1) {
                e = this.f16788j - 1;
            }
        }
        return j;
    }

    /* renamed from: c */
    public final synchronized boolean m28029c(Format format) {
        this.f16804z = false;
        if (Util.m25334a(format, this.f16773C)) {
            return false;
        }
        if (this.f16781c.m27969c() || !this.f16781c.m27971b().f16808a.equals(format)) {
            this.f16773C = format;
        } else {
            this.f16773C = this.f16781c.m27971b().f16808a;
        }
        this.f16775E = MimeTypes.m25580a(this.f16773C.f13932l, this.f16773C.f13929i);
        this.f16776F = false;
        return true;
    }

    @CallSuper
    /* renamed from: a */
    public synchronized boolean m28039a(boolean z) {
        boolean z2 = true;
        if (!m28013l()) {
            if (!z && !this.f16802x && (this.f16773C == null || this.f16773C == this.f16786h)) {
                z2 = false;
            }
            return z2;
        } else if (this.f16781c.m27968c(m28017i()).f16808a != this.f16786h) {
            return true;
        } else {
            return m28022f(m28024e(this.f16798t));
        }
    }

    @CallSuper
    /* renamed from: a */
    public int m28045a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, int i, boolean z) {
        boolean z2 = false;
        int a = m28044a(formatHolder, decoderInputBuffer, (i & 2) != 0, z, this.f16780b);
        if (a == -4 && !decoderInputBuffer.m29593f()) {
            if ((i & 1) != 0) {
                z2 = true;
            }
            if ((i & 4) == 0) {
                if (z2) {
                    this.f16779a.m28070a(decoderInputBuffer, this.f16780b);
                } else {
                    this.f16779a.m28059b(decoderInputBuffer, this.f16780b);
                }
            }
            if (!z2) {
                this.f16798t++;
            }
        }
        return a;
    }

    /* renamed from: b */
    public final synchronized boolean m28035b(long j, boolean z) {
        m28004u();
        int e = m28024e(this.f16798t);
        if (m28013l() && j >= this.f16793o[e] && (j <= this.f16801w || z)) {
            int a = m28051a(e, this.f16795q - this.f16798t, j, true);
            if (a == -1) {
                return false;
            }
            this.f16799u = j;
            this.f16798t += a;
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public final synchronized int m28048a(long j, boolean z) {
        int e = m28024e(this.f16798t);
        if (m28013l() && j >= this.f16793o[e]) {
            if (j <= this.f16801w || !z) {
                int a = m28051a(e, this.f16795q - this.f16798t, j, true);
                if (a == -1) {
                    return 0;
                }
                return a;
            }
            return this.f16795q - this.f16798t;
        }
        return 0;
    }

    /* renamed from: b */
    public final void m28034b(long j, boolean z, boolean z2) {
        this.f16779a.m28071a(m28047a(j, z, z2));
    }

    /* renamed from: a */
    public final void m28042a(@Nullable UpstreamFormatChangedListener upstreamFormatChangedListener) {
        this.f16785g = upstreamFormatChangedListener;
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public final void mo27492a(Format format) {
        Format b = mo27482b(format);
        this.f16771A = false;
        this.f16772B = format;
        boolean c = m28029c(b);
        UpstreamFormatChangedListener upstreamFormatChangedListener = this.f16785g;
        if (upstreamFormatChangedListener != null && c) {
            upstreamFormatChangedListener.mo27183a(b);
        }
    }

    @CallSuper
    /* renamed from: b */
    public Format mo27482b(Format format) {
        return (this.f16777G == 0 || format.f13936p == Long.MAX_VALUE) ? format : format.m30541a().m30528a(format.f13936p + this.f16777G).m30531a();
    }

    /* renamed from: b */
    public synchronized long m28038b() {
        if (this.f16798t == 0) {
            return -1L;
        }
        return m28052a(this.f16798t);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public final int mo27489a(DataReader dataReader, int i, boolean z, int i2) throws IOException {
        return this.f16779a.m28064a(dataReader, i, z);
    }

    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    public final void mo27487a(ParsableByteArray parsableByteArray, int i, int i2) {
        this.f16779a.m28063a(parsableByteArray, i);
    }

    /* renamed from: b */
    public final long m28037b(int i) {
        int e;
        int k = m28014k() - i;
        boolean z = false;
        Assertions.m25714a(k >= 0 && k <= this.f16795q - this.f16798t);
        this.f16795q -= k;
        this.f16801w = Math.max(this.f16800v, m28027d(this.f16795q));
        if (k == 0 && this.f16802x) {
            z = true;
        }
        this.f16802x = z;
        this.f16781c.m27974a(i);
        int i2 = this.f16795q;
        if (i2 == 0) {
            return 0L;
        }
        return this.f16790l[m28024e(i2 - 1)] + this.f16791m[e];
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    @Override // com.google.android.exoplayer2.extractor.TrackOutput
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo27486a(long r12, int r14, int r15, int r16, @androidx.annotation.Nullable com.google.android.exoplayer2.extractor.TrackOutput.CryptoData r17) {
        /*
            r11 = this;
            r8 = r11
            boolean r0 = r8.f16771A
            if (r0 == 0) goto Lf
            com.google.android.exoplayer2.Format r0 = r8.f16772B
            com.google.android.exoplayer2.util.Assertions.m25712b(r0)
            com.google.android.exoplayer2.Format r0 = (com.google.android.exoplayer2.Format) r0
            r11.mo27492a(r0)
        Lf:
            r0 = r14 & 1
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L17
            r3 = 1
            goto L18
        L17:
            r3 = 0
        L18:
            boolean r4 = r8.f16803y
            if (r4 == 0) goto L21
            if (r3 != 0) goto L1f
            return
        L1f:
            r8.f16803y = r1
        L21:
            long r4 = r8.f16777G
            long r4 = r4 + r12
            boolean r6 = r8.f16775E
            if (r6 == 0) goto L61
            long r6 = r8.f16799u
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 >= 0) goto L2f
            return
        L2f:
            if (r0 != 0) goto L61
            boolean r0 = r8.f16776F
            if (r0 != 0) goto L5d
            com.google.android.exoplayer2.Format r0 = r8.f16773C
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r6 = java.lang.String.valueOf(r0)
            int r6 = r6.length()
            int r6 = r6 + 50
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r6)
            java.lang.String r6 = "Overriding unexpected non-sync sample for format: "
            r7.append(r6)
            r7.append(r0)
            java.lang.String r0 = r7.toString()
            java.lang.String r6 = "SampleQueue"
            com.google.android.exoplayer2.util.Log.m25592d(r6, r0)
            r8.f16776F = r2
        L5d:
            r0 = r14 | 1
            r6 = r0
            goto L62
        L61:
            r6 = r14
        L62:
            boolean r0 = r8.f16778H
            if (r0 == 0) goto L73
            if (r3 == 0) goto L72
            boolean r0 = r11.m28050a(r4)
            if (r0 != 0) goto L6f
            goto L72
        L6f:
            r8.f16778H = r1
            goto L73
        L72:
            return
        L73:
            com.google.android.exoplayer2.source.SampleDataQueue r0 = r8.f16779a
            long r0 = r0.m28073a()
            r7 = r15
            long r2 = (long) r7
            long r0 = r0 - r2
            r2 = r16
            long r2 = (long) r2
            long r9 = r0 - r2
            r0 = r11
            r1 = r4
            r3 = r6
            r4 = r9
            r6 = r15
            r7 = r17
            r0.m28049a(r1, r3, r4, r6, r7)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.SampleQueue.mo27486a(long, int, int, int, com.google.android.exoplayer2.extractor.TrackOutput$CryptoData):void");
    }

    /* renamed from: b */
    public final int m28036b(long j) {
        int i = this.f16795q;
        int e = m28024e(i - 1);
        while (i > this.f16798t && this.f16793o[e] >= j) {
            i--;
            e--;
            if (e == -1) {
                e = this.f16788j - 1;
            }
        }
        return i;
    }

    /* renamed from: a */
    public final synchronized int m28044a(FormatHolder formatHolder, DecoderInputBuffer decoderInputBuffer, boolean z, boolean z2, SampleExtrasHolder sampleExtrasHolder) {
        decoderInputBuffer.f14852d = false;
        if (!m28013l()) {
            if (!z2 && !this.f16802x) {
                if (this.f16773C == null || (!z && this.f16773C == this.f16786h)) {
                    return -3;
                }
                Format format = this.f16773C;
                Assertions.m25717a(format);
                m28046a(format, formatHolder);
                return -5;
            }
            decoderInputBuffer.m29594e(4);
            return -4;
        }
        Format format2 = this.f16781c.m27968c(m28017i()).f16808a;
        if (!z && format2 == this.f16786h) {
            int e = m28024e(this.f16798t);
            if (!m28022f(e)) {
                decoderInputBuffer.f14852d = true;
                return -3;
            }
            decoderInputBuffer.m29594e(this.f16792n[e]);
            decoderInputBuffer.f14853e = this.f16793o[e];
            if (decoderInputBuffer.f14853e < this.f16799u) {
                decoderInputBuffer.m29599b(Integer.MIN_VALUE);
            }
            sampleExtrasHolder.f16805a = this.f16791m[e];
            sampleExtrasHolder.f16806b = this.f16790l[e];
            sampleExtrasHolder.f16807c = this.f16794p[e];
            return -4;
        }
        m28046a(format2, formatHolder);
        return -5;
    }

    /* renamed from: a */
    public final synchronized long m28047a(long j, boolean z, boolean z2) {
        if (this.f16795q != 0 && j >= this.f16793o[this.f16797s]) {
            int a = m28051a(this.f16797s, (!z2 || this.f16798t == this.f16795q) ? this.f16795q : this.f16798t + 1, j, z);
            if (a == -1) {
                return -1L;
            }
            return m28052a(a);
        }
        return -1L;
    }

    /* renamed from: a */
    public final synchronized long m28053a() {
        if (this.f16795q == 0) {
            return -1L;
        }
        return m28052a(this.f16795q);
    }

    /* renamed from: a */
    public final synchronized void m28049a(long j, int i, long j2, int i2, @Nullable TrackOutput.CryptoData cryptoData) {
        DrmSessionManager.DrmSessionReference drmSessionReference;
        if (this.f16795q > 0) {
            int e = m28024e(this.f16795q - 1);
            Assertions.m25714a(this.f16790l[e] + ((long) this.f16791m[e]) <= j2);
        }
        this.f16802x = (536870912 & i) != 0;
        this.f16801w = Math.max(this.f16801w, j);
        int e2 = m28024e(this.f16795q);
        this.f16793o[e2] = j;
        this.f16790l[e2] = j2;
        this.f16791m[e2] = i2;
        this.f16792n[e2] = i;
        this.f16794p[e2] = cryptoData;
        this.f16789k[e2] = this.f16774D;
        if (this.f16781c.m27969c() || !this.f16781c.m27971b().f16808a.equals(this.f16773C)) {
            if (this.f16782d != null) {
                DrmSessionManager drmSessionManager = this.f16782d;
                Looper looper = this.f16784f;
                Assertions.m25717a(looper);
                drmSessionReference = drmSessionManager.mo29466b(looper, this.f16783e, this.f16773C);
            } else {
                drmSessionReference = DrmSessionManager.DrmSessionReference.f14972a;
            }
            SpannedData<SharedSampleMetadata> spannedData = this.f16781c;
            int k = m28014k();
            Format format = this.f16773C;
            Assertions.m25717a(format);
            spannedData.m27973a(k, new SharedSampleMetadata(format, drmSessionReference));
        }
        this.f16795q++;
        if (this.f16795q == this.f16788j) {
            int i3 = this.f16788j + 1000;
            int[] iArr = new int[i3];
            long[] jArr = new long[i3];
            long[] jArr2 = new long[i3];
            int[] iArr2 = new int[i3];
            int[] iArr3 = new int[i3];
            TrackOutput.CryptoData[] cryptoDataArr = new TrackOutput.CryptoData[i3];
            int i4 = this.f16788j - this.f16797s;
            System.arraycopy(this.f16790l, this.f16797s, jArr, 0, i4);
            System.arraycopy(this.f16793o, this.f16797s, jArr2, 0, i4);
            System.arraycopy(this.f16792n, this.f16797s, iArr2, 0, i4);
            System.arraycopy(this.f16791m, this.f16797s, iArr3, 0, i4);
            System.arraycopy(this.f16794p, this.f16797s, cryptoDataArr, 0, i4);
            System.arraycopy(this.f16789k, this.f16797s, iArr, 0, i4);
            int i5 = this.f16797s;
            System.arraycopy(this.f16790l, 0, jArr, i4, i5);
            System.arraycopy(this.f16793o, 0, jArr2, i4, i5);
            System.arraycopy(this.f16792n, 0, iArr2, i4, i5);
            System.arraycopy(this.f16791m, 0, iArr3, i4, i5);
            System.arraycopy(this.f16794p, 0, cryptoDataArr, i4, i5);
            System.arraycopy(this.f16789k, 0, iArr, i4, i5);
            this.f16790l = jArr;
            this.f16793o = jArr2;
            this.f16792n = iArr2;
            this.f16791m = iArr3;
            this.f16794p = cryptoDataArr;
            this.f16789k = iArr;
            this.f16797s = 0;
            this.f16788j = i3;
        }
    }

    /* renamed from: a */
    public final synchronized boolean m28050a(long j) {
        boolean z = true;
        if (this.f16795q == 0) {
            if (j <= this.f16800v) {
                z = false;
            }
            return z;
        } else if (m28019h() >= j) {
            return false;
        } else {
            m28037b(this.f16796r + m28036b(j));
            return true;
        }
    }

    /* renamed from: a */
    public final void m28046a(Format format, FormatHolder formatHolder) {
        boolean z = this.f16786h == null;
        DrmInitData drmInitData = z ? null : this.f16786h.f13935o;
        this.f16786h = format;
        DrmInitData drmInitData2 = format.f13935o;
        DrmSessionManager drmSessionManager = this.f16782d;
        formatHolder.f13978b = drmSessionManager != null ? format.m30539a(drmSessionManager.mo29467a(format)) : format;
        formatHolder.f13977a = this.f16787i;
        if (this.f16782d != null) {
            if (z || !Util.m25334a(drmInitData, drmInitData2)) {
                DrmSession drmSession = this.f16787i;
                DrmSessionManager drmSessionManager2 = this.f16782d;
                Looper looper = this.f16784f;
                Assertions.m25717a(looper);
                this.f16787i = drmSessionManager2.mo29468a(looper, this.f16783e, format);
                formatHolder.f13977a = this.f16787i;
                if (drmSession != null) {
                    drmSession.mo29461b(this.f16783e);
                }
            }
        }
    }

    /* renamed from: a */
    public final int m28051a(int i, int i2, long j, boolean z) {
        int i3 = i;
        int i4 = -1;
        for (int i5 = 0; i5 < i2 && this.f16793o[i3] <= j; i5++) {
            if (!z || (this.f16792n[i3] & 1) != 0) {
                if (this.f16793o[i3] == j) {
                    return i5;
                }
                i4 = i5;
            }
            i3++;
            if (i3 == this.f16788j) {
                i3 = 0;
            }
        }
        return i4;
    }

    /* renamed from: a */
    public final long m28052a(int i) {
        int i2;
        this.f16800v = Math.max(this.f16800v, m28027d(i));
        this.f16795q -= i;
        this.f16796r += i;
        this.f16797s += i;
        int i3 = this.f16797s;
        int i4 = this.f16788j;
        if (i3 >= i4) {
            this.f16797s = i3 - i4;
        }
        this.f16798t -= i;
        if (this.f16798t < 0) {
            this.f16798t = 0;
        }
        this.f16781c.m27970b(this.f16796r);
        if (this.f16795q != 0) {
            return this.f16790l[this.f16797s];
        }
        int i5 = this.f16797s;
        if (i5 == 0) {
            i5 = this.f16788j;
        }
        return this.f16790l[i5 - 1] + this.f16791m[i2];
    }
}
