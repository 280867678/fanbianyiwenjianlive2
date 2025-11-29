package com.google.android.exoplayer2.extractor.mp4;

import android.support.p004v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.SeekPoint;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import p013c.p017b.p018a.p019a.p024e.p030f.C0881b;
import p013c.p017b.p018a.p019a.p024e.p030f.C0882c;

/* loaded from: classes.dex */
public final class Mp4Extractor implements Extractor, SeekMap {

    /* renamed from: a */
    public static final ExtractorsFactory f15482a = C0882c.f6765a;

    /* renamed from: b */
    public final int f15483b;

    /* renamed from: c */
    public final ParsableByteArray f15484c;

    /* renamed from: d */
    public final ParsableByteArray f15485d;

    /* renamed from: e */
    public final ParsableByteArray f15486e;

    /* renamed from: f */
    public final ParsableByteArray f15487f;

    /* renamed from: g */
    public final ArrayDeque<Atom.ContainerAtom> f15488g;

    /* renamed from: h */
    public final SefReader f15489h;

    /* renamed from: i */
    public final List<Metadata.Entry> f15490i;

    /* renamed from: j */
    public int f15491j;

    /* renamed from: k */
    public int f15492k;

    /* renamed from: l */
    public long f15493l;

    /* renamed from: m */
    public int f15494m;
    @Nullable

    /* renamed from: n */
    public ParsableByteArray f15495n;

    /* renamed from: o */
    public int f15496o;

    /* renamed from: p */
    public int f15497p;

    /* renamed from: q */
    public int f15498q;

    /* renamed from: r */
    public int f15499r;

    /* renamed from: s */
    public ExtractorOutput f15500s;

    /* renamed from: t */
    public Mp4Track[] f15501t;

    /* renamed from: u */
    public long[][] f15502u;

    /* renamed from: v */
    public int f15503v;

    /* renamed from: w */
    public long f15504w;

    /* renamed from: x */
    public int f15505x;
    @Nullable

    /* renamed from: y */
    public MotionPhotoMetadata f15506y;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class Mp4Track {

        /* renamed from: a */
        public final Track f15507a;

        /* renamed from: b */
        public final TrackSampleTable f15508b;

        /* renamed from: c */
        public final TrackOutput f15509c;

        /* renamed from: d */
        public int f15510d;

        public Mp4Track(Track track, TrackSampleTable trackSampleTable, TrackOutput trackOutput) {
            this.f15507a = track;
            this.f15508b = trackSampleTable;
            this.f15509c = trackOutput;
        }
    }

    public Mp4Extractor() {
        this(0);
    }

    /* renamed from: a */
    public static int m29024a(int i) {
        if (i != 1751476579) {
            return i != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    /* renamed from: a */
    public static /* synthetic */ Track m29022a(Track track) {
        return track;
    }

    /* renamed from: b */
    public static boolean m29017b(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1701082227 || i == 1835365473;
    }

    /* renamed from: c */
    public static boolean m29014c(int i) {
        return i == 1835296868 || i == 1836476516 || i == 1751411826 || i == 1937011556 || i == 1937011827 || i == 1937011571 || i == 1668576371 || i == 1701606260 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1953196132 || i == 1718909296 || i == 1969517665 || i == 1801812339 || i == 1768715124;
    }

    /* renamed from: e */
    public static /* synthetic */ Extractor[] m29007e() {
        return new Extractor[]{new Mp4Extractor()};
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        return Sniffer.m28984a(extractorInput, (this.f15483b & 2) != 0);
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public SeekMap.SeekPoints mo27344b(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        int b;
        Mp4Track[] mp4TrackArr = this.f15501t;
        Assertions.m25717a(mp4TrackArr);
        if (mp4TrackArr.length == 0) {
            return new SeekMap.SeekPoints(SeekPoint.f15093a);
        }
        int i = this.f15503v;
        if (i != -1) {
            TrackSampleTable trackSampleTable = this.f15501t[i].f15508b;
            int a = m29021a(trackSampleTable, j);
            if (a == -1) {
                return new SeekMap.SeekPoints(SeekPoint.f15093a);
            }
            long j6 = trackSampleTable.f15563f[a];
            j2 = trackSampleTable.f15560c[a];
            if (j6 >= j || a >= trackSampleTable.f15559b - 1 || (b = trackSampleTable.m28972b(j)) == -1 || b == a) {
                j5 = -1;
                j4 = -9223372036854775807L;
            } else {
                j4 = trackSampleTable.f15563f[b];
                j5 = trackSampleTable.f15560c[b];
            }
            j3 = j5;
            j = j6;
        } else {
            j2 = Long.MAX_VALUE;
            j3 = -1;
            j4 = -9223372036854775807L;
        }
        int i2 = 0;
        while (true) {
            Mp4Track[] mp4TrackArr2 = this.f15501t;
            if (i2 >= mp4TrackArr2.length) {
                break;
            }
            if (i2 != this.f15503v) {
                TrackSampleTable trackSampleTable2 = mp4TrackArr2[i2].f15508b;
                long a2 = m29020a(trackSampleTable2, j, j2);
                if (j4 != -9223372036854775807L) {
                    j3 = m29020a(trackSampleTable2, j4, j3);
                }
                j2 = a2;
            }
            i2++;
        }
        SeekPoint seekPoint = new SeekPoint(j, j2);
        if (j4 == -9223372036854775807L) {
            return new SeekMap.SeekPoints(seekPoint);
        }
        return new SeekMap.SeekPoints(seekPoint, new SeekPoint(j4, j3));
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: b */
    public boolean mo27345b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.SeekMap
    /* renamed from: c */
    public long mo27343c() {
        return this.f15504w;
    }

    /* renamed from: d */
    public final void m29010d() {
        this.f15491j = 0;
        this.f15494m = 0;
    }

    /* renamed from: f */
    public final void m29004f(long j) {
        Mp4Track[] mp4TrackArr;
        for (Mp4Track mp4Track : this.f15501t) {
            TrackSampleTable trackSampleTable = mp4Track.f15508b;
            int a = trackSampleTable.m28973a(j);
            if (a == -1) {
                a = trackSampleTable.m28972b(j);
            }
            mp4Track.f15510d = a;
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public Mp4Extractor(int i) {
        this.f15483b = i;
        this.f15491j = (i & 4) != 0 ? 3 : 0;
        this.f15489h = new SefReader();
        this.f15490i = new ArrayList();
        this.f15487f = new ParsableByteArray(16);
        this.f15488g = new ArrayDeque<>();
        this.f15484c = new ParsableByteArray(NalUnitUtil.f19495a);
        this.f15485d = new ParsableByteArray(4);
        this.f15486e = new ParsableByteArray();
        this.f15496o = -1;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15500s = extractorOutput;
    }

    /* renamed from: c */
    public final boolean m29012c(ExtractorInput extractorInput) throws IOException {
        Atom.ContainerAtom peek;
        if (this.f15494m == 0) {
            if (!extractorInput.mo29321b(this.f15487f.m25506c(), 0, 8, true)) {
                m29005f();
                return false;
            }
            this.f15494m = 8;
            this.f15487f.m25499f(0);
            this.f15493l = this.f15487f.m25479y();
            this.f15492k = this.f15487f.m25494j();
        }
        long j = this.f15493l;
        if (j == 1) {
            extractorInput.readFully(this.f15487f.m25506c(), 8, 8);
            this.f15494m += 8;
            this.f15493l = this.f15487f.m25519B();
        } else if (j == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && (peek = this.f15488g.peek()) != null) {
                length = peek.f15391b;
            }
            if (length != -1) {
                this.f15493l = (length - extractorInput.getPosition()) + this.f15494m;
            }
        }
        if (this.f15493l >= this.f15494m) {
            if (m29017b(this.f15492k)) {
                long position = extractorInput.getPosition();
                long j2 = this.f15493l;
                int i = this.f15494m;
                long j3 = (position + j2) - i;
                if (j2 != i && this.f15492k == 1835365473) {
                    m29016b(extractorInput);
                }
                this.f15488g.push(new Atom.ContainerAtom(this.f15492k, j3));
                if (this.f15493l == this.f15494m) {
                    m29009d(j3);
                } else {
                    m29010d();
                }
            } else if (m29014c(this.f15492k)) {
                Assertions.m25710b(this.f15494m == 8);
                Assertions.m25710b(this.f15493l <= 2147483647L);
                ParsableByteArray parsableByteArray = new ParsableByteArray((int) this.f15493l);
                System.arraycopy(this.f15487f.m25506c(), 0, parsableByteArray.m25506c(), 0, 8);
                this.f15495n = parsableByteArray;
                this.f15491j = 1;
            } else {
                m29006e(extractorInput.getPosition() - this.f15494m);
                this.f15495n = null;
                this.f15491j = 1;
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: e */
    public final void m29006e(long j) {
        if (this.f15492k == 1836086884) {
            int i = this.f15494m;
            this.f15506y = new MotionPhotoMetadata(0L, j, -9223372036854775807L, j + i, this.f15493l - i);
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        this.f15488g.clear();
        this.f15494m = 0;
        this.f15496o = -1;
        this.f15497p = 0;
        this.f15498q = 0;
        this.f15499r = 0;
        if (j == 0) {
            if (this.f15491j != 3) {
                m29010d();
                return;
            }
            this.f15489h.m28993a();
            this.f15490i.clear();
        } else if (this.f15501t != null) {
            m29004f(j2);
        }
    }

    /* renamed from: d */
    public final int m29008d(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        int a = this.f15489h.m28991a(extractorInput, positionHolder, this.f15490i);
        if (a == 1 && positionHolder.f15088a == 0) {
            m29010d();
        }
        return a;
    }

    /* renamed from: d */
    public final void m29009d(long j) throws ParserException {
        while (!this.f15488g.isEmpty() && this.f15488g.peek().f15391b == j) {
            Atom.ContainerAtom pop = this.f15488g.pop();
            if (pop.f15390a == 1836019574) {
                m29023a(pop);
                this.f15488g.clear();
                this.f15491j = 2;
            } else if (!this.f15488g.isEmpty()) {
                this.f15488g.peek().m29127a(pop);
            }
        }
        if (this.f15491j != 2) {
            m29010d();
        }
    }

    /* renamed from: f */
    public final void m29005f() {
        if (this.f15505x == 2 && (this.f15483b & 2) != 0) {
            ExtractorOutput extractorOutput = this.f15500s;
            Assertions.m25717a(extractorOutput);
            ExtractorOutput extractorOutput2 = extractorOutput;
            TrackOutput a = extractorOutput2.mo27185a(0, 4);
            MotionPhotoMetadata motionPhotoMetadata = this.f15506y;
            a.mo27492a(new Format.Builder().m30525a(motionPhotoMetadata == null ? null : new Metadata(motionPhotoMetadata)).m30531a());
            extractorOutput2.mo27186a();
            extractorOutput2.mo27182a(new SeekMap.Unseekable(-9223372036854775807L));
        }
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        while (true) {
            int i = this.f15491j;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        return m29011c(extractorInput, positionHolder);
                    }
                    if (i == 3) {
                        return m29008d(extractorInput, positionHolder);
                    }
                    throw new IllegalStateException();
                } else if (m29015b(extractorInput, positionHolder)) {
                    return 1;
                }
            } else if (!m29012c(extractorInput)) {
                return -1;
            }
        }
    }

    /* renamed from: a */
    public final void m29023a(Atom.ContainerAtom containerAtom) throws ParserException {
        Metadata metadata;
        Metadata metadata2;
        int i;
        List<TrackSampleTable> list;
        ArrayList arrayList;
        int i2;
        int i3;
        ArrayList arrayList2 = new ArrayList();
        boolean z = this.f15505x == 1;
        GaplessInfoHolder gaplessInfoHolder = new GaplessInfoHolder();
        Atom.LeafAtom e = containerAtom.m29124e(1969517665);
        if (e != null) {
            Pair<Metadata, Metadata> a = AtomParsers.m29119a(e);
            Metadata metadata3 = (Metadata) a.first;
            metadata = (Metadata) a.second;
            if (metadata3 != null) {
                gaplessInfoHolder.m29316a(metadata3);
            }
            metadata2 = metadata3;
        } else {
            metadata2 = null;
            metadata = null;
        }
        Atom.ContainerAtom d = containerAtom.m29125d(1835365473);
        Metadata b = d != null ? AtomParsers.m29107b(d) : null;
        List<TrackSampleTable> a2 = AtomParsers.m29121a(containerAtom, gaplessInfoHolder, -9223372036854775807L, (DrmInitData) null, (this.f15483b & 1) != 0, z, C0881b.f6764a);
        ExtractorOutput extractorOutput = this.f15500s;
        Assertions.m25717a(extractorOutput);
        ExtractorOutput extractorOutput2 = extractorOutput;
        int size = a2.size();
        int i4 = 0;
        int i5 = -1;
        long j = -9223372036854775807L;
        while (i4 < size) {
            TrackSampleTable trackSampleTable = a2.get(i4);
            if (trackSampleTable.f15559b == 0) {
                list = a2;
                i = size;
                arrayList = arrayList2;
            } else {
                Track track = trackSampleTable.f15558a;
                int i6 = i5;
                arrayList = arrayList2;
                long j2 = track.f15527e;
                if (j2 == -9223372036854775807L) {
                    j2 = trackSampleTable.f15565h;
                }
                long max = Math.max(j, j2);
                list = a2;
                i = size;
                Mp4Track mp4Track = new Mp4Track(track, trackSampleTable, extractorOutput2.mo27185a(i4, track.f15524b));
                Format.Builder a3 = track.f15528f.m30541a();
                a3.m30501h(trackSampleTable.f15562e + 30);
                if (track.f15524b == 2 && j2 > 0 && (i3 = trackSampleTable.f15559b) > 1) {
                    a3.m30530a(i3 / (((float) j2) / 1000000.0f));
                }
                MetadataUtil.m29036a(track.f15524b, gaplessInfoHolder, a3);
                int i7 = track.f15524b;
                Metadata[] metadataArr = new Metadata[2];
                metadataArr[0] = metadata;
                metadataArr[1] = this.f15490i.isEmpty() ? null : new Metadata(this.f15490i);
                MetadataUtil.m29035a(i7, metadata2, b, a3, metadataArr);
                mp4Track.f15509c.mo27492a(a3.m30531a());
                if (track.f15524b == 2) {
                    i2 = i6;
                    if (i2 == -1) {
                        i2 = arrayList.size();
                    }
                } else {
                    i2 = i6;
                }
                arrayList.add(mp4Track);
                i5 = i2;
                j = max;
            }
            i4++;
            arrayList2 = arrayList;
            a2 = list;
            size = i;
        }
        this.f15503v = i5;
        this.f15504w = j;
        this.f15501t = (Mp4Track[]) arrayList2.toArray(new Mp4Track[0]);
        this.f15502u = m29018a(this.f15501t);
        extractorOutput2.mo27186a();
        extractorOutput2.mo27182a(this);
    }

    /* renamed from: b */
    public final boolean m29015b(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        boolean z;
        long j = this.f15493l - this.f15494m;
        long position = extractorInput.getPosition() + j;
        ParsableByteArray parsableByteArray = this.f15495n;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.m25506c(), this.f15494m, (int) j);
            if (this.f15492k == 1718909296) {
                this.f15505x = m29019a(parsableByteArray);
            } else if (!this.f15488g.isEmpty()) {
                this.f15488g.peek().m29126a(new Atom.LeafAtom(this.f15492k, parsableByteArray));
            }
        } else if (j < PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            extractorInput.mo29320c((int) j);
        } else {
            positionHolder.f15088a = extractorInput.getPosition() + j;
            z = true;
            m29009d(position);
            return !z && this.f15491j != 2;
        }
        z = false;
        m29009d(position);
        if (!z) {
        }
    }

    /* renamed from: b */
    public final void m29016b(ExtractorInput extractorInput) throws IOException {
        this.f15486e.m25503d(8);
        extractorInput.mo29322b(this.f15486e.m25506c(), 0, 8);
        AtomParsers.m29117a(this.f15486e);
        extractorInput.mo29320c(this.f15486e.m25504d());
        extractorInput.mo29319e();
    }

    /* renamed from: c */
    public final int m29011c(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long position = extractorInput.getPosition();
        if (this.f15496o == -1) {
            this.f15496o = m29013c(position);
            if (this.f15496o == -1) {
                return -1;
            }
        }
        Mp4Track[] mp4TrackArr = this.f15501t;
        Util.m25335a(mp4TrackArr);
        Mp4Track mp4Track = mp4TrackArr[this.f15496o];
        TrackOutput trackOutput = mp4Track.f15509c;
        int i = mp4Track.f15510d;
        TrackSampleTable trackSampleTable = mp4Track.f15508b;
        long j = trackSampleTable.f15560c[i];
        int i2 = trackSampleTable.f15561d[i];
        long j2 = (j - position) + this.f15497p;
        if (j2 < 0 || j2 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            positionHolder.f15088a = j;
            return 1;
        }
        if (mp4Track.f15507a.f15529g == 1) {
            j2 += 8;
            i2 -= 8;
        }
        extractorInput.mo29320c((int) j2);
        Track track = mp4Track.f15507a;
        if (track.f15532j == 0) {
            if ("audio/ac4".equals(track.f15528f.f13932l)) {
                if (this.f15498q == 0) {
                    Ac4Util.m29895a(i2, this.f15486e);
                    trackOutput.mo27488a(this.f15486e, 7);
                    this.f15498q += 7;
                }
                i2 += 7;
            }
            while (true) {
                int i3 = this.f15498q;
                if (i3 >= i2) {
                    break;
                }
                int a = trackOutput.mo27490a((DataReader) extractorInput, i2 - i3, false);
                this.f15497p += a;
                this.f15498q += a;
                this.f15499r -= a;
            }
        } else {
            byte[] c = this.f15485d.m25506c();
            c[0] = 0;
            c[1] = 0;
            c[2] = 0;
            int i4 = mp4Track.f15507a.f15532j;
            int i5 = 4 - i4;
            while (this.f15498q < i2) {
                int i6 = this.f15499r;
                if (i6 == 0) {
                    extractorInput.readFully(c, i5, i4);
                    this.f15497p += i4;
                    this.f15485d.m25499f(0);
                    int j3 = this.f15485d.m25494j();
                    if (j3 >= 0) {
                        this.f15499r = j3;
                        this.f15484c.m25499f(0);
                        trackOutput.mo27488a(this.f15484c, 4);
                        this.f15498q += 4;
                        i2 += i5;
                    } else {
                        throw new ParserException("Invalid NAL length");
                    }
                } else {
                    int a2 = trackOutput.mo27490a((DataReader) extractorInput, i6, false);
                    this.f15497p += a2;
                    this.f15498q += a2;
                    this.f15499r -= a2;
                }
            }
        }
        TrackSampleTable trackSampleTable2 = mp4Track.f15508b;
        trackOutput.mo27486a(trackSampleTable2.f15563f[i], trackSampleTable2.f15564g[i], i2, 0, null);
        mp4Track.f15510d++;
        this.f15496o = -1;
        this.f15497p = 0;
        this.f15498q = 0;
        this.f15499r = 0;
        return 0;
    }

    /* renamed from: a */
    public static long[][] m29018a(Mp4Track[] mp4TrackArr) {
        long[][] jArr = new long[mp4TrackArr.length];
        int[] iArr = new int[mp4TrackArr.length];
        long[] jArr2 = new long[mp4TrackArr.length];
        boolean[] zArr = new boolean[mp4TrackArr.length];
        for (int i = 0; i < mp4TrackArr.length; i++) {
            jArr[i] = new long[mp4TrackArr[i].f15508b.f15559b];
            jArr2[i] = mp4TrackArr[i].f15508b.f15563f[0];
        }
        long j = 0;
        int i2 = 0;
        while (i2 < mp4TrackArr.length) {
            long j2 = Long.MAX_VALUE;
            int i3 = -1;
            for (int i4 = 0; i4 < mp4TrackArr.length; i4++) {
                if (!zArr[i4] && jArr2[i4] <= j2) {
                    j2 = jArr2[i4];
                    i3 = i4;
                }
            }
            int i5 = iArr[i3];
            jArr[i3][i5] = j;
            j += mp4TrackArr[i3].f15508b.f15561d[i5];
            int i6 = i5 + 1;
            iArr[i3] = i6;
            if (i6 < jArr[i3].length) {
                jArr2[i3] = mp4TrackArr[i3].f15508b.f15563f[i6];
            } else {
                zArr[i3] = true;
                i2++;
            }
        }
        return jArr;
    }

    /* renamed from: a */
    public static long m29020a(TrackSampleTable trackSampleTable, long j, long j2) {
        int a = m29021a(trackSampleTable, j);
        return a == -1 ? j2 : Math.min(trackSampleTable.f15560c[a], j2);
    }

    /* renamed from: a */
    public static int m29021a(TrackSampleTable trackSampleTable, long j) {
        int a = trackSampleTable.m28973a(j);
        return a == -1 ? trackSampleTable.m28972b(j) : a;
    }

    /* renamed from: a */
    public static int m29019a(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25499f(8);
        int a = m29024a(parsableByteArray.m25494j());
        if (a != 0) {
            return a;
        }
        parsableByteArray.m25497g(4);
        while (parsableByteArray.m25516a() > 0) {
            int a2 = m29024a(parsableByteArray.m25494j());
            if (a2 != 0) {
                return a2;
            }
        }
        return 0;
    }

    /* renamed from: c */
    public final int m29013c(long j) {
        int i = 0;
        long j2 = Long.MAX_VALUE;
        boolean z = true;
        long j3 = Long.MAX_VALUE;
        int i2 = -1;
        int i3 = -1;
        boolean z2 = true;
        long j4 = Long.MAX_VALUE;
        while (true) {
            Mp4Track[] mp4TrackArr = this.f15501t;
            Util.m25335a(mp4TrackArr);
            if (i >= mp4TrackArr.length) {
                break;
            }
            Mp4Track mp4Track = this.f15501t[i];
            int i4 = mp4Track.f15510d;
            TrackSampleTable trackSampleTable = mp4Track.f15508b;
            if (i4 != trackSampleTable.f15559b) {
                long j5 = trackSampleTable.f15560c[i4];
                long[][] jArr = this.f15502u;
                Util.m25335a(jArr);
                long j6 = jArr[i][i4];
                long j7 = j5 - j;
                boolean z3 = j7 < 0 || j7 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z3 && z2) || (z3 == z2 && j7 < j4)) {
                    z2 = z3;
                    i3 = i;
                    j4 = j7;
                    j3 = j6;
                }
                if (j6 < j2) {
                    z = z3;
                    i2 = i;
                    j2 = j6;
                }
            }
            i++;
        }
        return (j2 == Long.MAX_VALUE || !z || j3 < j2 + 10485760) ? i3 : i2;
    }
}
