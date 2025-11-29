package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.DefaultExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.Id3Decoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.hls.HlsChunkSource;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class HlsMediaChunk extends MediaChunk {

    /* renamed from: k */
    public static final AtomicInteger f17291k = new AtomicInteger();

    /* renamed from: A */
    public final ParsableByteArray f17292A;

    /* renamed from: B */
    public final boolean f17293B;

    /* renamed from: C */
    public final boolean f17294C;

    /* renamed from: D */
    public HlsMediaChunkExtractor f17295D;

    /* renamed from: E */
    public HlsSampleStreamWrapper f17296E;

    /* renamed from: F */
    public int f17297F;

    /* renamed from: G */
    public boolean f17298G;

    /* renamed from: H */
    public volatile boolean f17299H;

    /* renamed from: I */
    public boolean f17300I;

    /* renamed from: J */
    public ImmutableList<Integer> f17301J;

    /* renamed from: K */
    public boolean f17302K;

    /* renamed from: L */
    public boolean f17303L;

    /* renamed from: l */
    public final int f17304l;

    /* renamed from: m */
    public final int f17305m;

    /* renamed from: n */
    public final Uri f17306n;

    /* renamed from: o */
    public final boolean f17307o;

    /* renamed from: p */
    public final int f17308p;
    @Nullable

    /* renamed from: q */
    public final DataSource f17309q;
    @Nullable

    /* renamed from: r */
    public final DataSpec f17310r;
    @Nullable

    /* renamed from: s */
    public final HlsMediaChunkExtractor f17311s;

    /* renamed from: t */
    public final boolean f17312t;

    /* renamed from: u */
    public final boolean f17313u;

    /* renamed from: v */
    public final TimestampAdjuster f17314v;

    /* renamed from: w */
    public final HlsExtractorFactory f17315w;
    @Nullable

    /* renamed from: x */
    public final List<Format> f17316x;
    @Nullable

    /* renamed from: y */
    public final DrmInitData f17317y;

    /* renamed from: z */
    public final Id3Decoder f17318z;

    public HlsMediaChunk(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, DataSpec dataSpec, Format format, boolean z, @Nullable DataSource dataSource2, @Nullable DataSpec dataSpec2, boolean z2, Uri uri, @Nullable List<Format> list, int i, @Nullable Object obj, long j, long j2, long j3, int i2, boolean z3, int i3, boolean z4, boolean z5, TimestampAdjuster timestampAdjuster, @Nullable DrmInitData drmInitData, @Nullable HlsMediaChunkExtractor hlsMediaChunkExtractor, Id3Decoder id3Decoder, ParsableByteArray parsableByteArray, boolean z6) {
        super(dataSource, dataSpec, format, i, obj, j, j2, j3);
        this.f17293B = z;
        this.f17308p = i2;
        this.f17303L = z3;
        this.f17305m = i3;
        this.f17310r = dataSpec2;
        this.f17309q = dataSource2;
        this.f17298G = dataSpec2 != null;
        this.f17294C = z2;
        this.f17306n = uri;
        this.f17312t = z5;
        this.f17314v = timestampAdjuster;
        this.f17313u = z4;
        this.f17315w = hlsExtractorFactory;
        this.f17316x = list;
        this.f17317y = drmInitData;
        this.f17311s = hlsMediaChunkExtractor;
        this.f17318z = id3Decoder;
        this.f17292A = parsableByteArray;
        this.f17307o = z6;
        this.f17301J = ImmutableList.m18412o();
        this.f17304l = f17291k.getAndIncrement();
    }

    /* renamed from: a */
    public static HlsMediaChunk m27577a(HlsExtractorFactory hlsExtractorFactory, DataSource dataSource, Format format, long j, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.SegmentBaseHolder segmentBaseHolder, Uri uri, @Nullable List<Format> list, int i, @Nullable Object obj, boolean z, TimestampAdjusterProvider timestampAdjusterProvider, @Nullable HlsMediaChunk hlsMediaChunk, @Nullable byte[] bArr, @Nullable byte[] bArr2, boolean z2) {
        byte[] bArr3;
        boolean z3;
        boolean z4;
        DataSpec dataSpec;
        DataSource dataSource2;
        ParsableByteArray parsableByteArray;
        Id3Decoder id3Decoder;
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        byte[] bArr4;
        HlsMediaPlaylist.SegmentBase segmentBase = segmentBaseHolder.f17284a;
        DataSpec a = new DataSpec.Builder().m26005a(UriUtil.m25366b(hlsMediaPlaylist.f17551a, segmentBase.f17535a)).m26000b(segmentBase.f17543i).m26006a(segmentBase.f17544j).m26007a(segmentBaseHolder.f17287d ? 8 : 0).m26008a();
        boolean z5 = bArr != null;
        if (z5) {
            String str = segmentBase.f17542h;
            Assertions.m25717a(str);
            bArr3 = m27571a(str);
        } else {
            bArr3 = null;
        }
        DataSource a2 = m27572a(dataSource, bArr, bArr3);
        HlsMediaPlaylist.Segment segment = segmentBase.f17536b;
        if (segment != null) {
            boolean z6 = bArr2 != null;
            if (z6) {
                String str2 = segment.f17542h;
                Assertions.m25717a(str2);
                bArr4 = m27571a(str2);
            } else {
                bArr4 = null;
            }
            z4 = z6;
            z3 = z5;
            dataSpec = new DataSpec(UriUtil.m25366b(hlsMediaPlaylist.f17551a, segment.f17535a), segment.f17543i, segment.f17544j);
            dataSource2 = m27572a(dataSource, bArr2, bArr4);
        } else {
            z3 = z5;
            dataSource2 = null;
            dataSpec = null;
            z4 = false;
        }
        long j2 = j + segmentBase.f17539e;
        long j3 = j2 + segmentBase.f17537c;
        int i2 = hlsMediaPlaylist.f17515j + segmentBase.f17538d;
        if (hlsMediaChunk != null) {
            DataSpec dataSpec2 = hlsMediaChunk.f17310r;
            boolean z7 = dataSpec == dataSpec2 || (dataSpec != null && dataSpec2 != null && dataSpec.f19106a.equals(dataSpec2.f19106a) && dataSpec.f19112g == hlsMediaChunk.f17310r.f19112g);
            boolean z8 = uri.equals(hlsMediaChunk.f17306n) && hlsMediaChunk.f17300I;
            Id3Decoder id3Decoder2 = hlsMediaChunk.f17318z;
            id3Decoder = id3Decoder2;
            parsableByteArray = hlsMediaChunk.f17292A;
            hlsMediaChunkExtractor = (!z7 || !z8 || hlsMediaChunk.f17302K || hlsMediaChunk.f17305m != i2) ? null : hlsMediaChunk.f17295D;
        } else {
            id3Decoder = new Id3Decoder();
            parsableByteArray = new ParsableByteArray(10);
            hlsMediaChunkExtractor = null;
        }
        return new HlsMediaChunk(hlsExtractorFactory, a2, a, format, z3, dataSource2, dataSpec, z4, uri, list, i, obj, j2, j3, segmentBaseHolder.f17285b, segmentBaseHolder.f17286c, !segmentBaseHolder.f17287d, i2, segmentBase.f17545k, z, timestampAdjusterProvider.m27468a(i2), segmentBase.f17540f, hlsMediaChunkExtractor, id3Decoder, parsableByteArray, z2);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: b */
    public void mo25425b() {
        this.f17299H = true;
    }

    @Override // com.google.android.exoplayer2.source.chunk.MediaChunk
    /* renamed from: h */
    public boolean mo27570h() {
        return this.f17300I;
    }

    /* renamed from: i */
    public void m27569i() {
        this.f17302K = true;
    }

    /* renamed from: j */
    public boolean m27568j() {
        return this.f17303L;
    }

    /* renamed from: k */
    public final void m27567k() throws IOException {
        try {
            this.f17314v.m25381a(this.f17312t, this.f16954g);
            m27573a(this.f16956i, this.f16949b, this.f17293B);
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    /* renamed from: l */
    public final void m27566l() throws IOException {
        if (this.f17298G) {
            Assertions.m25717a(this.f17309q);
            Assertions.m25717a(this.f17310r);
            m27573a(this.f17309q, this.f17310r, this.f17294C);
            this.f17297F = 0;
            this.f17298G = false;
        }
    }

    /* renamed from: m */
    public void m27565m() {
        this.f17303L = true;
    }

    /* renamed from: a */
    public static boolean m27576a(@Nullable HlsMediaChunk hlsMediaChunk, Uri uri, HlsMediaPlaylist hlsMediaPlaylist, HlsChunkSource.SegmentBaseHolder segmentBaseHolder, long j) {
        if (hlsMediaChunk == null) {
            return false;
        }
        if (uri.equals(hlsMediaChunk.f17306n) && hlsMediaChunk.f17300I) {
            return false;
        }
        return !m27578a(segmentBaseHolder, hlsMediaPlaylist) || j + segmentBaseHolder.f17284a.f17539e < hlsMediaChunk.f16955h;
    }

    /* renamed from: a */
    public void m27575a(HlsSampleStreamWrapper hlsSampleStreamWrapper, ImmutableList<Integer> immutableList) {
        this.f17296E = hlsSampleStreamWrapper;
        this.f17301J = immutableList;
    }

    /* renamed from: a */
    public int m27580a(int i) {
        Assertions.m25710b(!this.f17307o);
        if (i >= this.f17301J.size()) {
            return 0;
        }
        return this.f17301J.get(i).intValue();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.Loadable
    /* renamed from: a */
    public void mo25426a() throws IOException {
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        Assertions.m25717a(this.f17296E);
        if (this.f17295D == null && (hlsMediaChunkExtractor = this.f17311s) != null && hlsMediaChunkExtractor.mo27473b()) {
            this.f17295D = this.f17311s;
            this.f17298G = false;
        }
        m27566l();
        if (!this.f17299H) {
            if (!this.f17313u) {
                m27567k();
            }
            this.f17300I = !this.f17299H;
        }
    }

    /* renamed from: a */
    public final void m27573a(DataSource dataSource, DataSpec dataSpec, boolean z) throws IOException {
        DataSpec dataSpec2;
        long position;
        long j;
        boolean z2 = false;
        if (z) {
            if (this.f17297F != 0) {
                z2 = true;
            }
            dataSpec2 = dataSpec;
        } else {
            dataSpec2 = dataSpec.m26012a(this.f17297F);
        }
        try {
            DefaultExtractorInput a = m27574a(dataSource, dataSpec2);
            if (z2) {
                a.mo29320c(this.f17297F);
            }
            do {
                try {
                    if (this.f17299H) {
                        break;
                    }
                } catch (EOFException e) {
                    if ((this.f16951d.f13925e & SKWinNTUtils.MEM_DECOMMIT) != 0) {
                        this.f17295D.mo27478a();
                        position = a.getPosition();
                        j = dataSpec.f19112g;
                    } else {
                        throw e;
                    }
                }
            } while (this.f17295D.mo27475a(a));
            position = a.getPosition();
            j = dataSpec.f19112g;
            this.f17297F = (int) (position - j);
        } finally {
            Util.m25341a(dataSource);
        }
    }

    /* renamed from: a */
    public final DefaultExtractorInput m27574a(DataSource dataSource, DataSpec dataSpec) throws IOException {
        HlsMediaChunkExtractor hlsMediaChunkExtractor;
        long j;
        DefaultExtractorInput defaultExtractorInput = new DefaultExtractorInput(dataSource, dataSpec.f19112g, dataSource.mo12514a(dataSpec));
        if (this.f17295D == null) {
            long a = m27579a(defaultExtractorInput);
            defaultExtractorInput.mo29319e();
            HlsMediaChunkExtractor hlsMediaChunkExtractor2 = this.f17311s;
            if (hlsMediaChunkExtractor2 != null) {
                hlsMediaChunkExtractor = hlsMediaChunkExtractor2.mo27471d();
            } else {
                hlsMediaChunkExtractor = this.f17315w.mo27581a(dataSpec.f19106a, this.f16951d, this.f17316x, this.f17314v, dataSource.mo12515a(), defaultExtractorInput);
            }
            this.f17295D = hlsMediaChunkExtractor;
            if (this.f17295D.mo27472c()) {
                HlsSampleStreamWrapper hlsSampleStreamWrapper = this.f17296E;
                if (a != -9223372036854775807L) {
                    j = this.f17314v.m25379b(a);
                } else {
                    j = this.f16954g;
                }
                hlsSampleStreamWrapper.m27513e(j);
            } else {
                this.f17296E.m27513e(0L);
            }
            this.f17296E.m27501p();
            this.f17295D.mo27474a(this.f17296E);
        }
        this.f17296E.m27536a(this.f17317y);
        return defaultExtractorInput;
    }

    /* renamed from: a */
    public final long m27579a(ExtractorInput extractorInput) throws IOException {
        extractorInput.mo29319e();
        try {
            this.f17292A.m25503d(10);
            extractorInput.mo29322b(this.f17292A.m25506c(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f17292A.m25478z() != 4801587) {
            return -9223372036854775807L;
        }
        this.f17292A.m25497g(3);
        int v = this.f17292A.m25482v();
        int i = v + 10;
        if (i > this.f17292A.m25508b()) {
            byte[] c = this.f17292A.m25506c();
            this.f17292A.m25503d(i);
            System.arraycopy(c, 0, this.f17292A.m25506c(), 0, 10);
        }
        extractorInput.mo29322b(this.f17292A.m25506c(), 10, v);
        Metadata a = this.f17318z.m28477a(this.f17292A.m25506c(), v);
        if (a == null) {
            return -9223372036854775807L;
        }
        int a2 = a.m28504a();
        for (int i2 = 0; i2 < a2; i2++) {
            Metadata.Entry a3 = a.m28503a(i2);
            if (a3 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a3;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f16281b)) {
                    System.arraycopy(privFrame.f16282c, 0, this.f17292A.m25506c(), 0, 8);
                    this.f17292A.m25499f(0);
                    this.f17292A.m25501e(8);
                    return this.f17292A.m25485s() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public static byte[] m27571a(String str) {
        if (Ascii.m19140a(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (bArr.length - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    /* renamed from: a */
    public static DataSource m27572a(DataSource dataSource, @Nullable byte[] bArr, @Nullable byte[] bArr2) {
        if (bArr == null) {
            return dataSource;
        }
        Assertions.m25717a(bArr2);
        return new Aes128DataSource(dataSource, bArr, bArr2);
    }

    /* renamed from: a */
    public static boolean m27578a(HlsChunkSource.SegmentBaseHolder segmentBaseHolder, HlsMediaPlaylist hlsMediaPlaylist) {
        HlsMediaPlaylist.SegmentBase segmentBase = segmentBaseHolder.f17284a;
        if (segmentBase instanceof HlsMediaPlaylist.Part) {
            return ((HlsMediaPlaylist.Part) segmentBase).f17528l || (segmentBaseHolder.f17286c == 0 && hlsMediaPlaylist.f17553c);
        }
        return hlsMediaPlaylist.f17553c;
    }
}
