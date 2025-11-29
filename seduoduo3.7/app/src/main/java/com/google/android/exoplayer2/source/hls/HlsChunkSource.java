package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.DataChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import com.lody.virtual.helper.memory.SKWinNTUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* loaded from: classes.dex */
public class HlsChunkSource {

    /* renamed from: a */
    public final HlsExtractorFactory f17258a;

    /* renamed from: b */
    public final DataSource f17259b;

    /* renamed from: c */
    public final DataSource f17260c;

    /* renamed from: d */
    public final TimestampAdjusterProvider f17261d;

    /* renamed from: e */
    public final Uri[] f17262e;

    /* renamed from: f */
    public final Format[] f17263f;

    /* renamed from: g */
    public final HlsPlaylistTracker f17264g;

    /* renamed from: h */
    public final TrackGroup f17265h;
    @Nullable

    /* renamed from: i */
    public final List<Format> f17266i;

    /* renamed from: k */
    public boolean f17268k;
    @Nullable

    /* renamed from: m */
    public IOException f17270m;
    @Nullable

    /* renamed from: n */
    public Uri f17271n;

    /* renamed from: o */
    public boolean f17272o;

    /* renamed from: p */
    public ExoTrackSelection f17273p;

    /* renamed from: r */
    public boolean f17275r;

    /* renamed from: j */
    public final FullSegmentEncryptionKeyCache f17267j = new FullSegmentEncryptionKeyCache(4);

    /* renamed from: l */
    public byte[] f17269l = Util.f19582f;

    /* renamed from: q */
    public long f17274q = -9223372036854775807L;

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class EncryptionKeyChunk extends DataChunk {

        /* renamed from: l */
        public byte[] f17276l;

        public EncryptionKeyChunk(DataSource dataSource, DataSpec dataSpec, Format format, int i, @Nullable Object obj, byte[] bArr) {
            super(dataSource, dataSpec, 3, format, i, obj, bArr);
        }

        @Override // com.google.android.exoplayer2.source.chunk.DataChunk
        /* renamed from: a */
        public void mo27585a(byte[] bArr, int i) {
            this.f17276l = Arrays.copyOf(bArr, i);
        }

        @Nullable
        /* renamed from: h */
        public byte[] m27584h() {
            return this.f17276l;
        }
    }

    /* loaded from: classes.dex */
    public static final class HlsChunkHolder {
        @Nullable

        /* renamed from: a */
        public Chunk f17277a;

        /* renamed from: b */
        public boolean f17278b;
        @Nullable

        /* renamed from: c */
        public Uri f17279c;

        public HlsChunkHolder() {
            m27583a();
        }

        /* renamed from: a */
        public void m27583a() {
            this.f17277a = null;
            this.f17278b = false;
            this.f17279c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @VisibleForTesting
    /* loaded from: classes.dex */
    public static final class HlsMediaPlaylistSegmentIterator extends BaseMediaChunkIterator {

        /* renamed from: d */
        public final List<HlsMediaPlaylist.SegmentBase> f17280d;

        /* renamed from: e */
        public final long f17281e;

        /* renamed from: f */
        public final String f17282f;

        public HlsMediaPlaylistSegmentIterator(String str, long j, List<HlsMediaPlaylist.SegmentBase> list) {
            super(0L, list.size() - 1);
            this.f17282f = str;
            this.f17281e = j;
            this.f17280d = list;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* renamed from: a */
        public long mo27040a() {
            m27912c();
            return this.f17281e + this.f17280d.get((int) m27911d()).f17539e;
        }

        @Override // com.google.android.exoplayer2.source.chunk.MediaChunkIterator
        /* renamed from: b */
        public long mo27039b() {
            m27912c();
            HlsMediaPlaylist.SegmentBase segmentBase = this.f17280d.get((int) m27911d());
            return this.f17281e + segmentBase.f17539e + segmentBase.f17537c;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class SegmentBaseHolder {

        /* renamed from: a */
        public final HlsMediaPlaylist.SegmentBase f17284a;

        /* renamed from: b */
        public final long f17285b;

        /* renamed from: c */
        public final int f17286c;

        /* renamed from: d */
        public final boolean f17287d;

        public SegmentBaseHolder(HlsMediaPlaylist.SegmentBase segmentBase, long j, int i) {
            this.f17284a = segmentBase;
            this.f17285b = j;
            this.f17286c = i;
            this.f17287d = (segmentBase instanceof HlsMediaPlaylist.Part) && ((HlsMediaPlaylist.Part) segmentBase).f17529m;
        }
    }

    public HlsChunkSource(HlsExtractorFactory hlsExtractorFactory, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, HlsDataSourceFactory hlsDataSourceFactory, @Nullable TransferListener transferListener, TimestampAdjusterProvider timestampAdjusterProvider, @Nullable List<Format> list) {
        this.f17258a = hlsExtractorFactory;
        this.f17264g = hlsPlaylistTracker;
        this.f17262e = uriArr;
        this.f17263f = formatArr;
        this.f17261d = timestampAdjusterProvider;
        this.f17266i = list;
        this.f17259b = hlsDataSourceFactory.mo27582a(1);
        if (transferListener != null) {
            this.f17259b.mo25724a(transferListener);
        }
        this.f17260c = hlsDataSourceFactory.mo27582a(3);
        this.f17265h = new TrackGroup(formatArr);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < uriArr.length; i++) {
            if ((formatArr[i].f13925e & SKWinNTUtils.MEM_DECOMMIT) == 0) {
                arrayList.add(Integer.valueOf(i));
            }
        }
        this.f17273p = new InitializationTrackSelection(this.f17265h, Ints.m17128a(arrayList));
    }

    /* renamed from: a */
    public TrackGroup m27606a() {
        return this.f17265h;
    }

    /* renamed from: b */
    public ExoTrackSelection m27589b() {
        return this.f17273p;
    }

    /* renamed from: c */
    public void m27587c() throws IOException {
        IOException iOException = this.f17270m;
        if (iOException == null) {
            Uri uri = this.f17271n;
            if (uri != null && this.f17275r) {
                this.f17264g.mo27375a(uri);
                return;
            }
            return;
        }
        throw iOException;
    }

    /* renamed from: d */
    public void m27586d() {
        this.f17270m = null;
    }

    @VisibleForTesting
    /* renamed from: b */
    public static List<HlsMediaPlaylist.SegmentBase> m27588b(HlsMediaPlaylist hlsMediaPlaylist, long j, int i) {
        int i2 = (int) (j - hlsMediaPlaylist.f17516k);
        if (i2 < 0 || hlsMediaPlaylist.f17523r.size() < i2) {
            return ImmutableList.m18412o();
        }
        ArrayList arrayList = new ArrayList();
        if (i2 < hlsMediaPlaylist.f17523r.size()) {
            if (i != -1) {
                HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.f17523r.get(i2);
                if (i == 0) {
                    arrayList.add(segment);
                } else if (i < segment.f17534m.size()) {
                    List<HlsMediaPlaylist.Part> list = segment.f17534m;
                    arrayList.addAll(list.subList(i, list.size()));
                }
                i2++;
            }
            List<HlsMediaPlaylist.Segment> list2 = hlsMediaPlaylist.f17523r;
            arrayList.addAll(list2.subList(i2, list2.size()));
            i = 0;
        }
        if (hlsMediaPlaylist.f17519n != -9223372036854775807L) {
            if (i == -1) {
                i = 0;
            }
            if (i < hlsMediaPlaylist.f17524s.size()) {
                List<HlsMediaPlaylist.Part> list3 = hlsMediaPlaylist.f17524s;
                arrayList.addAll(list3.subList(i, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    /* renamed from: a */
    public void m27591a(ExoTrackSelection exoTrackSelection) {
        this.f17273p = exoTrackSelection;
    }

    /* renamed from: a */
    public void m27590a(boolean z) {
        this.f17268k = z;
    }

    /* renamed from: a */
    public int m27597a(HlsMediaChunk hlsMediaChunk) {
        List<HlsMediaPlaylist.Part> list;
        if (hlsMediaChunk.f17308p == -1) {
            return 1;
        }
        HlsMediaPlaylist a = this.f17264g.mo27373a(this.f17262e[this.f17265h.m27965a(hlsMediaChunk.f16951d)], false);
        Assertions.m25717a(a);
        HlsMediaPlaylist hlsMediaPlaylist = a;
        int i = (int) (hlsMediaChunk.f16998j - hlsMediaPlaylist.f17516k);
        if (i < 0) {
            return 1;
        }
        if (i < hlsMediaPlaylist.f17523r.size()) {
            list = hlsMediaPlaylist.f17523r.get(i).f17534m;
        } else {
            list = hlsMediaPlaylist.f17524s;
        }
        if (hlsMediaChunk.f17308p >= list.size()) {
            return 2;
        }
        HlsMediaPlaylist.Part part = list.get(hlsMediaChunk.f17308p);
        if (part.f17529m) {
            return 0;
        }
        return Util.m25334a(Uri.parse(UriUtil.m25368a(hlsMediaPlaylist.f17551a, part.f17535a)), hlsMediaChunk.f16949b.f19106a) ? 1 : 2;
    }

    /* loaded from: classes.dex */
    private static final class InitializationTrackSelection extends BaseTrackSelection {

        /* renamed from: h */
        public int f17283h;

        public InitializationTrackSelection(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f17283h = mo26511a(trackGroup.m27966a(iArr[0]));
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* renamed from: a */
        public void mo26517a(long j, long j2, long j3, List<? extends MediaChunk> list, MediaChunkIterator[] mediaChunkIteratorArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (m26595b(this.f17283h, elapsedRealtime)) {
                for (int i = this.f18440b - 1; i >= 0; i--) {
                    if (!m26595b(i, elapsedRealtime)) {
                        this.f17283h = i;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        @Nullable
        /* renamed from: b */
        public Object mo26516b() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* renamed from: i */
        public int mo26515i() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.trackselection.ExoTrackSelection
        /* renamed from: a */
        public int mo26518a() {
            return this.f17283h;
        }
    }

    /* renamed from: a */
    public void m27604a(long j, long j2, List<HlsMediaChunk> list, boolean z, HlsChunkHolder hlsChunkHolder) {
        long j3;
        int i;
        Uri uri;
        HlsMediaChunk hlsMediaChunk = list.isEmpty() ? null : (HlsMediaChunk) Iterables.m18298b(list);
        int a = hlsMediaChunk == null ? -1 : this.f17265h.m27965a(hlsMediaChunk.f16951d);
        long j4 = j2 - j;
        long a2 = m27605a(j);
        if (hlsMediaChunk != null && !this.f17272o) {
            long d = hlsMediaChunk.m27903d();
            j4 = Math.max(0L, j4 - d);
            if (a2 != -9223372036854775807L) {
                a2 = Math.max(0L, a2 - d);
            }
        }
        this.f17273p.mo26517a(j, j4, a2, list, m27596a(hlsMediaChunk, j2));
        int g = this.f17273p.mo26534g();
        boolean z2 = a != g;
        Uri uri2 = this.f17262e[g];
        if (!this.f17264g.mo27367c(uri2)) {
            hlsChunkHolder.f17279c = uri2;
            this.f17275r &= uri2.equals(this.f17271n);
            this.f17271n = uri2;
            return;
        }
        HlsMediaPlaylist a3 = this.f17264g.mo27373a(uri2, true);
        Assertions.m25717a(a3);
        this.f17272o = a3.f17553c;
        m27594a(a3);
        long a4 = a3.f17513h - this.f17264g.mo27376a();
        Pair<Long, Integer> a5 = m27595a(hlsMediaChunk, z2, a3, a4, j2);
        long longValue = ((Long) a5.first).longValue();
        int intValue = ((Integer) a5.second).intValue();
        if (longValue >= a3.f17516k || hlsMediaChunk == null || !z2) {
            j3 = a4;
            uri = uri2;
            i = g;
        } else {
            Uri uri3 = this.f17262e[a];
            HlsMediaPlaylist a6 = this.f17264g.mo27373a(uri3, true);
            Assertions.m25717a(a6);
            j3 = a6.f17513h - this.f17264g.mo27376a();
            Pair<Long, Integer> a7 = m27595a(hlsMediaChunk, false, a6, j3, j2);
            longValue = ((Long) a7.first).longValue();
            intValue = ((Integer) a7.second).intValue();
            i = a;
            uri = uri3;
            a3 = a6;
        }
        if (longValue < a3.f17516k) {
            this.f17270m = new BehindLiveWindowException();
            return;
        }
        SegmentBaseHolder a8 = m27593a(a3, longValue, intValue);
        if (a8 == null) {
            if (!a3.f17520o) {
                hlsChunkHolder.f17279c = uri;
                this.f17275r &= uri.equals(this.f17271n);
                this.f17271n = uri;
                return;
            } else if (z || a3.f17523r.isEmpty()) {
                hlsChunkHolder.f17278b = true;
                return;
            } else {
                a8 = new SegmentBaseHolder((HlsMediaPlaylist.SegmentBase) Iterables.m18298b(a3.f17523r), (a3.f17516k + a3.f17523r.size()) - 1, -1);
            }
        }
        this.f17275r = false;
        this.f17271n = null;
        Uri a9 = m27592a(a3, a8.f17284a.f17536b);
        hlsChunkHolder.f17277a = m27601a(a9, i);
        if (hlsChunkHolder.f17277a == null) {
            Uri a10 = m27592a(a3, a8.f17284a);
            hlsChunkHolder.f17277a = m27601a(a10, i);
            if (hlsChunkHolder.f17277a == null) {
                boolean a11 = HlsMediaChunk.m27576a(hlsMediaChunk, uri, a3, a8, j3);
                if (!a11 || !a8.f17287d) {
                    hlsChunkHolder.f17277a = HlsMediaChunk.m27577a(this.f17258a, this.f17259b, this.f17263f[i], j3, a3, a8, uri, this.f17266i, this.f17273p.mo26515i(), this.f17273p.mo26516b(), this.f17268k, this.f17261d, hlsMediaChunk, this.f17267j.m27609a(a10), this.f17267j.m27609a(a9), a11);
                }
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static SegmentBaseHolder m27593a(HlsMediaPlaylist hlsMediaPlaylist, long j, int i) {
        int i2 = (int) (j - hlsMediaPlaylist.f17516k);
        if (i2 == hlsMediaPlaylist.f17523r.size()) {
            if (i == -1) {
                i = 0;
            }
            if (i < hlsMediaPlaylist.f17524s.size()) {
                return new SegmentBaseHolder(hlsMediaPlaylist.f17524s.get(i), j, i);
            }
            return null;
        }
        HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.f17523r.get(i2);
        if (i == -1) {
            return new SegmentBaseHolder(segment, j, -1);
        }
        if (i < segment.f17534m.size()) {
            return new SegmentBaseHolder(segment.f17534m.get(i), j, i);
        }
        int i3 = i2 + 1;
        if (i3 < hlsMediaPlaylist.f17523r.size()) {
            return new SegmentBaseHolder(hlsMediaPlaylist.f17523r.get(i3), j + 1, -1);
        }
        if (!hlsMediaPlaylist.f17524s.isEmpty()) {
            return new SegmentBaseHolder(hlsMediaPlaylist.f17524s.get(0), j + 1, 0);
        }
        return null;
    }

    /* renamed from: a */
    public void m27599a(Chunk chunk) {
        if (chunk instanceof EncryptionKeyChunk) {
            EncryptionKeyChunk encryptionKeyChunk = (EncryptionKeyChunk) chunk;
            this.f17269l = encryptionKeyChunk.m27866g();
            FullSegmentEncryptionKeyCache fullSegmentEncryptionKeyCache = this.f17267j;
            Uri uri = encryptionKeyChunk.f16949b.f19106a;
            byte[] h = encryptionKeyChunk.m27584h();
            Assertions.m25717a(h);
            fullSegmentEncryptionKeyCache.m27608a(uri, h);
        }
    }

    /* renamed from: a */
    public boolean m27598a(Chunk chunk, long j) {
        ExoTrackSelection exoTrackSelection = this.f17273p;
        return exoTrackSelection.mo26541a(exoTrackSelection.mo26509c(this.f17265h.m27965a(chunk.f16951d)), j);
    }

    /* renamed from: a */
    public boolean m27600a(Uri uri, long j) {
        int c;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.f17262e;
            if (i >= uriArr.length) {
                i = -1;
                break;
            } else if (uriArr[i].equals(uri)) {
                break;
            } else {
                i++;
            }
        }
        if (i == -1 || (c = this.f17273p.mo26509c(i)) == -1) {
            return true;
        }
        this.f17275r = uri.equals(this.f17271n) | this.f17275r;
        return j == -9223372036854775807L || this.f17273p.mo26541a(c, j);
    }

    /* renamed from: a */
    public MediaChunkIterator[] m27596a(@Nullable HlsMediaChunk hlsMediaChunk, long j) {
        int i;
        int a = hlsMediaChunk == null ? -1 : this.f17265h.m27965a(hlsMediaChunk.f16951d);
        MediaChunkIterator[] mediaChunkIteratorArr = new MediaChunkIterator[this.f17273p.length()];
        boolean z = false;
        int i2 = 0;
        while (i2 < mediaChunkIteratorArr.length) {
            int b = this.f17273p.mo26510b(i2);
            Uri uri = this.f17262e[b];
            if (!this.f17264g.mo27367c(uri)) {
                mediaChunkIteratorArr[i2] = MediaChunkIterator.f16999a;
                i = i2;
            } else {
                HlsMediaPlaylist a2 = this.f17264g.mo27373a(uri, z);
                Assertions.m25717a(a2);
                long a3 = a2.f17513h - this.f17264g.mo27376a();
                i = i2;
                Pair<Long, Integer> a4 = m27595a(hlsMediaChunk, b != a, a2, a3, j);
                mediaChunkIteratorArr[i] = new HlsMediaPlaylistSegmentIterator(a2.f17551a, a3, m27588b(a2, ((Long) a4.first).longValue(), ((Integer) a4.second).intValue()));
            }
            i2 = i + 1;
            z = false;
        }
        return mediaChunkIteratorArr;
    }

    /* renamed from: a */
    public int m27602a(long j, List<? extends MediaChunk> list) {
        if (this.f17270m != null || this.f17273p.length() < 2) {
            return list.size();
        }
        return this.f17273p.mo26539a(j, list);
    }

    /* renamed from: a */
    public boolean m27603a(long j, Chunk chunk, List<? extends MediaChunk> list) {
        if (this.f17270m != null) {
            return false;
        }
        return this.f17273p.mo26540a(j, chunk, list);
    }

    /* renamed from: a */
    public final Pair<Long, Integer> m27595a(@Nullable HlsMediaChunk hlsMediaChunk, boolean z, HlsMediaPlaylist hlsMediaPlaylist, long j, long j2) {
        List<HlsMediaPlaylist.Part> list;
        long j3;
        int i = -1;
        if (hlsMediaChunk == null || z) {
            long j4 = hlsMediaPlaylist.f17526u + j;
            if (hlsMediaChunk != null && !this.f17272o) {
                j2 = hlsMediaChunk.f16954g;
            }
            if (!hlsMediaPlaylist.f17520o && j2 >= j4) {
                return new Pair<>(Long.valueOf(hlsMediaPlaylist.f17516k + hlsMediaPlaylist.f17523r.size()), -1);
            }
            long j5 = j2 - j;
            int i2 = 0;
            int b = Util.m25292b((List<? extends Comparable<? super Long>>) hlsMediaPlaylist.f17523r, Long.valueOf(j5), true, !this.f17264g.mo27368c() || hlsMediaChunk == null);
            long j6 = b + hlsMediaPlaylist.f17516k;
            if (b >= 0) {
                HlsMediaPlaylist.Segment segment = hlsMediaPlaylist.f17523r.get(b);
                if (j5 < segment.f17539e + segment.f17537c) {
                    list = segment.f17534m;
                } else {
                    list = hlsMediaPlaylist.f17524s;
                }
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    }
                    HlsMediaPlaylist.Part part = list.get(i2);
                    if (j5 >= part.f17539e + part.f17537c) {
                        i2++;
                    } else if (part.f17528l) {
                        j6 += list == hlsMediaPlaylist.f17524s ? 1L : 0L;
                        i = i2;
                    }
                }
            }
            return new Pair<>(Long.valueOf(j6), Integer.valueOf(i));
        } else if (!hlsMediaChunk.mo27570h()) {
            return new Pair<>(Long.valueOf(hlsMediaChunk.f16998j), Integer.valueOf(hlsMediaChunk.f17308p));
        } else {
            if (hlsMediaChunk.f17308p == -1) {
                j3 = hlsMediaChunk.mo27864g();
            } else {
                j3 = hlsMediaChunk.f16998j;
            }
            Long valueOf = Long.valueOf(j3);
            int i3 = hlsMediaChunk.f17308p;
            if (i3 != -1) {
                i = i3 + 1;
            }
            return new Pair<>(valueOf, Integer.valueOf(i));
        }
    }

    /* renamed from: a */
    public final long m27605a(long j) {
        if (this.f17274q != -9223372036854775807L) {
            return this.f17274q - j;
        }
        return -9223372036854775807L;
    }

    /* renamed from: a */
    public final void m27594a(HlsMediaPlaylist hlsMediaPlaylist) {
        this.f17274q = hlsMediaPlaylist.f17520o ? -9223372036854775807L : hlsMediaPlaylist.m27408b() - this.f17264g.mo27376a();
    }

    @Nullable
    /* renamed from: a */
    public final Chunk m27601a(@Nullable Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] b = this.f17267j.m27607b(uri);
        if (b != null) {
            this.f17267j.m27608a(uri, b);
            return null;
        }
        return new EncryptionKeyChunk(this.f17260c, new DataSpec.Builder().m26005a(uri).m26007a(1).m26008a(), this.f17263f[i], this.f17273p.mo26515i(), this.f17273p.mo26516b(), this.f17269l);
    }

    @Nullable
    /* renamed from: a */
    public static Uri m27592a(HlsMediaPlaylist hlsMediaPlaylist, @Nullable HlsMediaPlaylist.SegmentBase segmentBase) {
        String str;
        if (segmentBase == null || (str = segmentBase.f17541g) == null) {
            return null;
        }
        return UriUtil.m25366b(hlsMediaPlaylist.f17551a, str);
    }
}
