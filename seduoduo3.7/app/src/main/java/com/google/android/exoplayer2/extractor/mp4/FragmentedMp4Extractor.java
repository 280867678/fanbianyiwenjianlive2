package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac4Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.CeaUtil;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageEncoder;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Function;
import com.lody.virtual.remote.InstalledAppInfo;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p013c.p017b.p018a.p019a.p024e.p030f.C0880a;

/* loaded from: classes.dex */
public class FragmentedMp4Extractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15430a = C0880a.f6763a;

    /* renamed from: b */
    public static final byte[] f15431b = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* renamed from: c */
    public static final Format f15432c = new Format.Builder().m30504f("application/x-emsg").m30531a();

    /* renamed from: A */
    public long f15433A;

    /* renamed from: B */
    public long f15434B;
    @Nullable

    /* renamed from: C */
    public TrackBundle f15435C;

    /* renamed from: D */
    public int f15436D;

    /* renamed from: E */
    public int f15437E;

    /* renamed from: F */
    public int f15438F;

    /* renamed from: G */
    public boolean f15439G;

    /* renamed from: H */
    public ExtractorOutput f15440H;

    /* renamed from: I */
    public TrackOutput[] f15441I;

    /* renamed from: J */
    public TrackOutput[] f15442J;

    /* renamed from: K */
    public boolean f15443K;

    /* renamed from: d */
    public final int f15444d;
    @Nullable

    /* renamed from: e */
    public final Track f15445e;

    /* renamed from: f */
    public final List<Format> f15446f;

    /* renamed from: g */
    public final SparseArray<TrackBundle> f15447g;

    /* renamed from: h */
    public final ParsableByteArray f15448h;

    /* renamed from: i */
    public final ParsableByteArray f15449i;

    /* renamed from: j */
    public final ParsableByteArray f15450j;

    /* renamed from: k */
    public final byte[] f15451k;

    /* renamed from: l */
    public final ParsableByteArray f15452l;
    @Nullable

    /* renamed from: m */
    public final TimestampAdjuster f15453m;

    /* renamed from: n */
    public final EventMessageEncoder f15454n;

    /* renamed from: o */
    public final ParsableByteArray f15455o;

    /* renamed from: p */
    public final ArrayDeque<Atom.ContainerAtom> f15456p;

    /* renamed from: q */
    public final ArrayDeque<MetadataSampleInfo> f15457q;
    @Nullable

    /* renamed from: r */
    public final TrackOutput f15458r;

    /* renamed from: s */
    public int f15459s;

    /* renamed from: t */
    public int f15460t;

    /* renamed from: u */
    public long f15461u;

    /* renamed from: v */
    public int f15462v;
    @Nullable

    /* renamed from: w */
    public ParsableByteArray f15463w;

    /* renamed from: x */
    public long f15464x;

    /* renamed from: y */
    public int f15465y;

    /* renamed from: z */
    public long f15466z;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes.dex */
    public @interface Flags {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class MetadataSampleInfo {

        /* renamed from: a */
        public final long f15467a;

        /* renamed from: b */
        public final int f15468b;

        public MetadataSampleInfo(long j, int i) {
            this.f15467a = j;
            this.f15468b = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TrackBundle {

        /* renamed from: a */
        public final TrackOutput f15469a;

        /* renamed from: d */
        public TrackSampleTable f15472d;

        /* renamed from: e */
        public DefaultSampleValues f15473e;

        /* renamed from: f */
        public int f15474f;

        /* renamed from: g */
        public int f15475g;

        /* renamed from: h */
        public int f15476h;

        /* renamed from: i */
        public int f15477i;

        /* renamed from: l */
        public boolean f15480l;

        /* renamed from: b */
        public final TrackFragment f15470b = new TrackFragment();

        /* renamed from: c */
        public final ParsableByteArray f15471c = new ParsableByteArray();

        /* renamed from: j */
        public final ParsableByteArray f15478j = new ParsableByteArray(1);

        /* renamed from: k */
        public final ParsableByteArray f15479k = new ParsableByteArray();

        public TrackBundle(TrackOutput trackOutput, TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.f15469a = trackOutput;
            this.f15472d = trackSampleTable;
            this.f15473e = defaultSampleValues;
            m29044a(trackSampleTable, defaultSampleValues);
        }

        /* renamed from: b */
        public long m29043b() {
            if (!this.f15480l) {
                return this.f15472d.f15560c[this.f15474f];
            }
            return this.f15470b.f15545g[this.f15476h];
        }

        /* renamed from: c */
        public long m29042c() {
            if (!this.f15480l) {
                return this.f15472d.f15563f[this.f15474f];
            }
            return this.f15470b.m28979a(this.f15474f);
        }

        /* renamed from: d */
        public int m29041d() {
            if (!this.f15480l) {
                return this.f15472d.f15561d[this.f15474f];
            }
            return this.f15470b.f15547i[this.f15474f];
        }

        @Nullable
        /* renamed from: e */
        public TrackEncryptionBox m29040e() {
            if (!this.f15480l) {
                return null;
            }
            DefaultSampleValues defaultSampleValues = this.f15470b.f15539a;
            Util.m25335a(defaultSampleValues);
            int i = defaultSampleValues.f15420a;
            TrackEncryptionBox trackEncryptionBox = this.f15470b.f15553o;
            TrackEncryptionBox a = trackEncryptionBox != null ? trackEncryptionBox : this.f15472d.f15558a.m28982a(i);
            if (a == null || !a.f15534a) {
                return null;
            }
            return a;
        }

        /* renamed from: f */
        public boolean m29039f() {
            this.f15474f++;
            if (!this.f15480l) {
                return false;
            }
            this.f15475g++;
            int i = this.f15475g;
            int[] iArr = this.f15470b.f15546h;
            int i2 = this.f15476h;
            if (i != iArr[i2]) {
                return true;
            }
            this.f15476h = i2 + 1;
            this.f15475g = 0;
            return false;
        }

        /* renamed from: g */
        public void m29038g() {
            this.f15470b.m28980a();
            this.f15474f = 0;
            this.f15476h = 0;
            this.f15475g = 0;
            this.f15477i = 0;
            this.f15480l = false;
        }

        /* renamed from: h */
        public void m29037h() {
            TrackEncryptionBox e = m29040e();
            if (e != null) {
                ParsableByteArray parsableByteArray = this.f15470b.f15554p;
                int i = e.f15537d;
                if (i != 0) {
                    parsableByteArray.m25497g(i);
                }
                if (this.f15470b.m28974c(this.f15474f)) {
                    parsableByteArray.m25497g(parsableByteArray.m25518C() * 6);
                }
            }
        }

        /* renamed from: a */
        public void m29044a(TrackSampleTable trackSampleTable, DefaultSampleValues defaultSampleValues) {
            this.f15472d = trackSampleTable;
            this.f15473e = defaultSampleValues;
            this.f15469a.mo27492a(trackSampleTable.f15558a.f15528f);
            m29038g();
        }

        /* renamed from: a */
        public void m29047a(DrmInitData drmInitData) {
            Track track = this.f15472d.f15558a;
            DefaultSampleValues defaultSampleValues = this.f15470b.f15539a;
            Util.m25335a(defaultSampleValues);
            TrackEncryptionBox a = track.m28982a(defaultSampleValues.f15420a);
            this.f15469a.mo27492a(this.f15472d.f15558a.f15528f.m30541a().m30526a(drmInitData.m29489a(a != null ? a.f15535b : null)).m30531a());
        }

        /* renamed from: a */
        public void m29048a(long j) {
            int i = this.f15474f;
            while (true) {
                TrackFragment trackFragment = this.f15470b;
                if (i < trackFragment.f15544f && trackFragment.m28979a(i) < j) {
                    if (this.f15470b.f15550l[i]) {
                        this.f15477i = i;
                    }
                    i++;
                } else {
                    return;
                }
            }
        }

        /* renamed from: a */
        public int m29050a() {
            int i;
            if (!this.f15480l) {
                i = this.f15472d.f15564g[this.f15474f];
            } else {
                i = this.f15470b.f15550l[this.f15474f] ? 1 : 0;
            }
            return m29040e() != null ? i | InstalledAppInfo.FLAG_ENABLED_XPOSED_MODULE : i;
        }

        /* renamed from: a */
        public int m29049a(int i, int i2) {
            ParsableByteArray parsableByteArray;
            int i3;
            TrackEncryptionBox e = m29040e();
            if (e == null) {
                return 0;
            }
            int i4 = e.f15537d;
            if (i4 != 0) {
                parsableByteArray = this.f15470b.f15554p;
                i3 = i4;
            } else {
                byte[] bArr = e.f15538e;
                Util.m25335a(bArr);
                byte[] bArr2 = bArr;
                this.f15479k.m25510a(bArr2, bArr2.length);
                parsableByteArray = this.f15479k;
                i3 = bArr2.length;
            }
            boolean c = this.f15470b.m28974c(this.f15474f);
            boolean z = c || i2 != 0;
            this.f15478j.m25506c()[0] = (byte) ((z ? 128 : 0) | i3);
            this.f15478j.m25499f(0);
            this.f15469a.mo27487a(this.f15478j, 1, 1);
            this.f15469a.mo27487a(parsableByteArray, i3, 1);
            if (!z) {
                return i3 + 1;
            }
            if (!c) {
                this.f15471c.m25503d(8);
                byte[] c2 = this.f15471c.m25506c();
                c2[0] = 0;
                c2[1] = 1;
                c2[2] = (byte) ((i2 >> 8) & 255);
                c2[3] = (byte) (i2 & 255);
                c2[4] = (byte) ((i >> 24) & 255);
                c2[5] = (byte) ((i >> 16) & 255);
                c2[6] = (byte) ((i >> 8) & 255);
                c2[7] = (byte) (i & 255);
                this.f15469a.mo27487a(this.f15471c, 8, 1);
                return i3 + 1 + 8;
            }
            ParsableByteArray parsableByteArray2 = this.f15470b.f15554p;
            int C = parsableByteArray2.m25518C();
            parsableByteArray2.m25497g(-2);
            int i5 = (C * 6) + 2;
            if (i2 != 0) {
                this.f15471c.m25503d(i5);
                byte[] c3 = this.f15471c.m25506c();
                parsableByteArray2.m25509a(c3, 0, i5);
                int i6 = (((c3[2] & 255) << 8) | (c3[3] & 255)) + i2;
                c3[2] = (byte) ((i6 >> 8) & 255);
                c3[3] = (byte) (i6 & 255);
                parsableByteArray2 = this.f15471c;
            }
            this.f15469a.mo27487a(parsableByteArray2, i5, 1);
            return i3 + 1 + i5;
        }
    }

    public FragmentedMp4Extractor() {
        this(0);
    }

    /* renamed from: b */
    public static boolean m29065b(int i) {
        return i == 1836019574 || i == 1953653099 || i == 1835297121 || i == 1835626086 || i == 1937007212 || i == 1836019558 || i == 1953653094 || i == 1836475768 || i == 1701082227;
    }

    /* renamed from: c */
    public static boolean m29057c(int i) {
        return i == 1751411826 || i == 1835296868 || i == 1836476516 || i == 1936286840 || i == 1937011556 || i == 1937011827 || i == 1668576371 || i == 1937011555 || i == 1937011578 || i == 1937013298 || i == 1937007471 || i == 1668232756 || i == 1937011571 || i == 1952867444 || i == 1952868452 || i == 1953196132 || i == 1953654136 || i == 1953658222 || i == 1886614376 || i == 1935763834 || i == 1935763823 || i == 1936027235 || i == 1970628964 || i == 1935828848 || i == 1936158820 || i == 1701606260 || i == 1835362404 || i == 1701671783;
    }

    /* renamed from: c */
    public static /* synthetic */ Extractor[] m29058c() {
        return new Extractor[]{new FragmentedMp4Extractor()};
    }

    /* renamed from: d */
    public static Pair<Integer, DefaultSampleValues> m29052d(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25499f(12);
        return Pair.create(Integer.valueOf(parsableByteArray.m25494j()), new DefaultSampleValues(parsableByteArray.m25494j() - 1, parsableByteArray.m25494j(), parsableByteArray.m25494j(), parsableByteArray.m25494j()));
    }

    @Nullable
    /* renamed from: a */
    public Track m29075a(@Nullable Track track) {
        return track;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        return Sniffer.m28985a(extractorInput);
    }

    /* renamed from: b */
    public final boolean m29063b(ExtractorInput extractorInput) throws IOException {
        if (this.f15462v == 0) {
            if (!extractorInput.mo29321b(this.f15455o.m25506c(), 0, 8, true)) {
                return false;
            }
            this.f15462v = 8;
            this.f15455o.m25499f(0);
            this.f15461u = this.f15455o.m25479y();
            this.f15460t = this.f15455o.m25494j();
        }
        long j = this.f15461u;
        if (j == 1) {
            extractorInput.readFully(this.f15455o.m25506c(), 8, 8);
            this.f15462v += 8;
            this.f15461u = this.f15455o.m25519B();
        } else if (j == 0) {
            long length = extractorInput.getLength();
            if (length == -1 && !this.f15456p.isEmpty()) {
                length = this.f15456p.peek().f15391b;
            }
            if (length != -1) {
                this.f15461u = (length - extractorInput.getPosition()) + this.f15462v;
            }
        }
        if (this.f15461u >= this.f15462v) {
            long position = extractorInput.getPosition() - this.f15462v;
            int i = this.f15460t;
            if ((i == 1836019558 || i == 1835295092) && !this.f15443K) {
                this.f15440H.mo27182a(new SeekMap.Unseekable(this.f15433A, position));
                this.f15443K = true;
            }
            if (this.f15460t == 1836019558) {
                int size = this.f15447g.size();
                for (int i2 = 0; i2 < size; i2++) {
                    TrackFragment trackFragment = this.f15447g.valueAt(i2).f15470b;
                    trackFragment.f15540b = position;
                    trackFragment.f15542d = position;
                    trackFragment.f15541c = position;
                }
            }
            int i3 = this.f15460t;
            if (i3 == 1835295092) {
                this.f15435C = null;
                this.f15464x = position + this.f15461u;
                this.f15459s = 2;
                return true;
            }
            if (m29065b(i3)) {
                long position2 = (extractorInput.getPosition() + this.f15461u) - 8;
                this.f15456p.push(new Atom.ContainerAtom(this.f15460t, position2));
                if (this.f15461u == this.f15462v) {
                    m29064b(position2);
                } else {
                    m29086a();
                }
            } else if (m29057c(this.f15460t)) {
                if (this.f15462v == 8) {
                    long j2 = this.f15461u;
                    if (j2 <= 2147483647L) {
                        ParsableByteArray parsableByteArray = new ParsableByteArray((int) j2);
                        System.arraycopy(this.f15455o.m25506c(), 0, parsableByteArray.m25506c(), 0, 8);
                        this.f15463w = parsableByteArray;
                        this.f15459s = 1;
                    } else {
                        throw new ParserException("Leaf atom with length > 2147483647 (unsupported).");
                    }
                } else {
                    throw new ParserException("Leaf atom defines extended atom size (unsupported).");
                }
            } else if (this.f15461u <= 2147483647L) {
                this.f15463w = null;
                this.f15459s = 1;
            } else {
                throw new ParserException("Skipping atom with length > 2147483647 (unsupported).");
            }
            return true;
        }
        throw new ParserException("Atom size less than header length (unsupported).");
    }

    /* renamed from: e */
    public final boolean m29051e(ExtractorInput extractorInput) throws IOException {
        int i;
        TrackBundle trackBundle = this.f15435C;
        if (trackBundle == null) {
            trackBundle = m29083a(this.f15447g);
            if (trackBundle == null) {
                int position = (int) (this.f15464x - extractorInput.getPosition());
                if (position >= 0) {
                    extractorInput.mo29320c(position);
                    m29086a();
                    return false;
                }
                throw new ParserException("Offset to end of mdat was negative.");
            }
            int b = (int) (trackBundle.m29043b() - extractorInput.getPosition());
            if (b < 0) {
                Log.m25592d("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                b = 0;
            }
            extractorInput.mo29320c(b);
            this.f15435C = trackBundle;
        }
        int i2 = 4;
        int i3 = 1;
        if (this.f15459s == 3) {
            this.f15436D = trackBundle.m29041d();
            if (trackBundle.f15474f < trackBundle.f15477i) {
                extractorInput.mo29320c(this.f15436D);
                trackBundle.m29037h();
                if (!trackBundle.m29039f()) {
                    this.f15435C = null;
                }
                this.f15459s = 3;
                return true;
            }
            if (trackBundle.f15472d.f15558a.f15529g == 1) {
                this.f15436D -= 8;
                extractorInput.mo29320c(8);
            }
            if ("audio/ac4".equals(trackBundle.f15472d.f15558a.f15528f.f13932l)) {
                this.f15437E = trackBundle.m29049a(this.f15436D, 7);
                Ac4Util.m29895a(this.f15436D, this.f15452l);
                trackBundle.f15469a.mo27488a(this.f15452l, 7);
                this.f15437E += 7;
            } else {
                this.f15437E = trackBundle.m29049a(this.f15436D, 0);
            }
            this.f15436D += this.f15437E;
            this.f15459s = 4;
            this.f15438F = 0;
        }
        Track track = trackBundle.f15472d.f15558a;
        TrackOutput trackOutput = trackBundle.f15469a;
        long c = trackBundle.m29042c();
        TimestampAdjuster timestampAdjuster = this.f15453m;
        if (timestampAdjuster != null) {
            c = timestampAdjuster.m25382a(c);
        }
        long j = c;
        if (track.f15532j == 0) {
            while (true) {
                int i4 = this.f15437E;
                int i5 = this.f15436D;
                if (i4 >= i5) {
                    break;
                }
                this.f15437E += trackOutput.mo27490a((DataReader) extractorInput, i5 - i4, false);
            }
        } else {
            byte[] c2 = this.f15449i.m25506c();
            c2[0] = 0;
            c2[1] = 0;
            c2[2] = 0;
            int i6 = track.f15532j;
            int i7 = i6 + 1;
            int i8 = 4 - i6;
            while (this.f15437E < this.f15436D) {
                int i9 = this.f15438F;
                if (i9 == 0) {
                    extractorInput.readFully(c2, i8, i7);
                    this.f15449i.m25499f(0);
                    int j2 = this.f15449i.m25494j();
                    if (j2 >= i3) {
                        this.f15438F = j2 - 1;
                        this.f15448h.m25499f(0);
                        trackOutput.mo27488a(this.f15448h, i2);
                        trackOutput.mo27488a(this.f15449i, i3);
                        this.f15439G = this.f15442J.length > 0 && NalUnitUtil.m25561a(track.f15528f.f13932l, c2[i2]);
                        this.f15437E += 5;
                        this.f15436D += i8;
                    } else {
                        throw new ParserException("Invalid NAL length");
                    }
                } else {
                    if (this.f15439G) {
                        this.f15450j.m25503d(i9);
                        extractorInput.readFully(this.f15450j.m25506c(), 0, this.f15438F);
                        trackOutput.mo27488a(this.f15450j, this.f15438F);
                        i = this.f15438F;
                        int c3 = NalUnitUtil.m25553c(this.f15450j.m25506c(), this.f15450j.m25502e());
                        this.f15450j.m25499f("video/hevc".equals(track.f15528f.f13932l) ? 1 : 0);
                        this.f15450j.m25501e(c3);
                        CeaUtil.m29381a(j, this.f15450j, this.f15442J);
                    } else {
                        i = trackOutput.mo27490a((DataReader) extractorInput, i9, false);
                    }
                    this.f15437E += i;
                    this.f15438F -= i;
                    i2 = 4;
                    i3 = 1;
                }
            }
        }
        int a = trackBundle.m29050a();
        TrackEncryptionBox e = trackBundle.m29040e();
        trackOutput.mo27486a(j, a, this.f15436D, 0, e != null ? e.f15536c : null);
        m29084a(j);
        if (!trackBundle.m29039f()) {
            this.f15435C = null;
        }
        this.f15459s = 3;
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public FragmentedMp4Extractor(int i) {
        this(i, null);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15440H = extractorOutput;
        m29086a();
        m29066b();
        Track track = this.f15445e;
        if (track != null) {
            this.f15447g.put(0, new TrackBundle(extractorOutput.mo27185a(0, track.f15524b), new TrackSampleTable(this.f15445e, new long[0], new int[0], 0, new long[0], new int[0], 0L), new DefaultSampleValues(0, 0, 0, 0)));
            this.f15440H.mo27186a();
        }
    }

    /* renamed from: c */
    public final void m29056c(ExtractorInput extractorInput) throws IOException {
        int i = ((int) this.f15461u) - this.f15462v;
        ParsableByteArray parsableByteArray = this.f15463w;
        if (parsableByteArray != null) {
            extractorInput.readFully(parsableByteArray.m25506c(), 8, i);
            m29077a(new Atom.LeafAtom(this.f15460t, parsableByteArray), extractorInput.getPosition());
        } else {
            extractorInput.mo29320c(i);
        }
        m29064b(extractorInput.getPosition());
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster) {
        this(i, timestampAdjuster, null, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track) {
        this(i, timestampAdjuster, track, Collections.emptyList());
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track, List<Format> list) {
        this(i, timestampAdjuster, track, list, null);
    }

    public FragmentedMp4Extractor(int i, @Nullable TimestampAdjuster timestampAdjuster, @Nullable Track track, List<Format> list, @Nullable TrackOutput trackOutput) {
        this.f15444d = i;
        this.f15453m = timestampAdjuster;
        this.f15445e = track;
        this.f15446f = Collections.unmodifiableList(list);
        this.f15458r = trackOutput;
        this.f15454n = new EventMessageEncoder();
        this.f15455o = new ParsableByteArray(16);
        this.f15448h = new ParsableByteArray(NalUnitUtil.f19495a);
        this.f15449i = new ParsableByteArray(5);
        this.f15450j = new ParsableByteArray();
        this.f15451k = new byte[16];
        this.f15452l = new ParsableByteArray(this.f15451k);
        this.f15456p = new ArrayDeque<>();
        this.f15457q = new ArrayDeque<>();
        this.f15447g = new SparseArray<>();
        this.f15433A = -9223372036854775807L;
        this.f15466z = -9223372036854775807L;
        this.f15434B = -9223372036854775807L;
        this.f15440H = ExtractorOutput.f15059a;
        this.f15441I = new TrackOutput[0];
        this.f15442J = new TrackOutput[0];
    }

    /* renamed from: c */
    public final void m29055c(Atom.ContainerAtom containerAtom) throws ParserException {
        boolean z = true;
        int i = 0;
        Assertions.m25709b(this.f15445e == null, "Unexpected moov box.");
        DrmInitData a = m29067a(containerAtom.f15392c);
        Atom.ContainerAtom d = containerAtom.m29125d(1836475768);
        Assertions.m25717a(d);
        Atom.ContainerAtom containerAtom2 = d;
        SparseArray<DefaultSampleValues> sparseArray = new SparseArray<>();
        long j = -9223372036854775807L;
        int size = containerAtom2.f15392c.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom.LeafAtom leafAtom = containerAtom2.f15392c.get(i2);
            int i3 = leafAtom.f15390a;
            if (i3 == 1953654136) {
                Pair<Integer, DefaultSampleValues> d2 = m29052d(leafAtom.f15394b);
                sparseArray.put(((Integer) d2.first).intValue(), (DefaultSampleValues) d2.second);
            } else if (i3 == 1835362404) {
                j = m29060b(leafAtom.f15394b);
            }
        }
        List<TrackSampleTable> a2 = AtomParsers.m29121a(containerAtom, new GaplessInfoHolder(), j, a, (this.f15444d & 16) != 0, false, (Function<Track, Track>) new Function() { // from class: c.b.a.a.e.f.d
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return FragmentedMp4Extractor.this.m29075a((Track) obj);
            }
        });
        int size2 = a2.size();
        if (this.f15447g.size() == 0) {
            while (i < size2) {
                TrackSampleTable trackSampleTable = a2.get(i);
                Track track = trackSampleTable.f15558a;
                this.f15447g.put(track.f15523a, new TrackBundle(this.f15440H.mo27185a(i, track.f15524b), trackSampleTable, m29082a(sparseArray, track.f15523a)));
                this.f15433A = Math.max(this.f15433A, track.f15527e);
                i++;
            }
            this.f15440H.mo27186a();
            return;
        }
        if (this.f15447g.size() != size2) {
            z = false;
        }
        Assertions.m25710b(z);
        while (i < size2) {
            TrackSampleTable trackSampleTable2 = a2.get(i);
            Track track2 = trackSampleTable2.f15558a;
            this.f15447g.get(track2.f15523a).m29044a(trackSampleTable2, m29082a(sparseArray, track2.f15523a));
            i++;
        }
    }

    /* renamed from: d */
    public final void m29053d(ExtractorInput extractorInput) throws IOException {
        int size = this.f15447g.size();
        TrackBundle trackBundle = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            TrackFragment trackFragment = this.f15447g.valueAt(i).f15470b;
            if (trackFragment.f15555q) {
                long j2 = trackFragment.f15542d;
                if (j2 < j) {
                    trackBundle = this.f15447g.valueAt(i);
                    j = j2;
                }
            }
        }
        if (trackBundle == null) {
            this.f15459s = 3;
            return;
        }
        int position = (int) (j - extractorInput.getPosition());
        if (position >= 0) {
            extractorInput.mo29320c(position);
            trackBundle.f15470b.m28977a(extractorInput);
            return;
        }
        throw new ParserException("Offset to encryption data was negative.");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        int size = this.f15447g.size();
        for (int i = 0; i < size; i++) {
            this.f15447g.valueAt(i).m29038g();
        }
        this.f15457q.clear();
        this.f15465y = 0;
        this.f15466z = j2;
        this.f15456p.clear();
        m29086a();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        while (true) {
            int i = this.f15459s;
            if (i != 0) {
                if (i == 1) {
                    m29056c(extractorInput);
                } else if (i == 2) {
                    m29053d(extractorInput);
                } else if (m29051e(extractorInput)) {
                    return 0;
                }
            } else if (!m29063b(extractorInput)) {
                return -1;
            }
        }
    }

    /* renamed from: a */
    public final void m29086a() {
        this.f15459s = 0;
        this.f15462v = 0;
    }

    /* renamed from: a */
    public final void m29077a(Atom.LeafAtom leafAtom, long j) throws ParserException {
        if (!this.f15456p.isEmpty()) {
            this.f15456p.peek().m29126a(leafAtom);
            return;
        }
        int i = leafAtom.f15390a;
        if (i == 1936286840) {
            Pair<Long, ChunkIndex> a = m29071a(leafAtom.f15394b, j);
            this.f15434B = ((Long) a.first).longValue();
            this.f15440H.mo27182a((SeekMap) a.second);
            this.f15443K = true;
        } else if (i == 1701671783) {
            m29073a(leafAtom.f15394b);
        }
    }

    /* renamed from: a */
    public final void m29081a(Atom.ContainerAtom containerAtom) throws ParserException {
        int i = containerAtom.f15390a;
        if (i == 1836019574) {
            m29055c(containerAtom);
        } else if (i == 1836019558) {
            m29062b(containerAtom);
        } else if (!this.f15456p.isEmpty()) {
            this.f15456p.peek().m29127a(containerAtom);
        }
    }

    /* renamed from: c */
    public static long m29054c(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25499f(8);
        return Atom.m29128c(parsableByteArray.m25494j()) == 1 ? parsableByteArray.m25519B() : parsableByteArray.m25479y();
    }

    /* renamed from: a */
    public final DefaultSampleValues m29082a(SparseArray<DefaultSampleValues> sparseArray, int i) {
        if (sparseArray.size() == 1) {
            return sparseArray.valueAt(0);
        }
        DefaultSampleValues defaultSampleValues = sparseArray.get(i);
        Assertions.m25717a(defaultSampleValues);
        return defaultSampleValues;
    }

    /* renamed from: a */
    public final void m29073a(ParsableByteArray parsableByteArray) {
        long j;
        long j2;
        String str;
        String str2;
        long j3;
        long j4;
        TrackOutput[] trackOutputArr;
        if (this.f15441I.length != 0) {
            parsableByteArray.m25499f(8);
            int c = Atom.m29128c(parsableByteArray.m25494j());
            if (c == 0) {
                String t = parsableByteArray.m25484t();
                Assertions.m25717a(t);
                str2 = t;
                String t2 = parsableByteArray.m25484t();
                Assertions.m25717a(t2);
                str = t2;
                long y = parsableByteArray.m25479y();
                j4 = Util.m25282c(parsableByteArray.m25479y(), 1000000L, y);
                long j5 = this.f15434B;
                long j6 = j5 != -9223372036854775807L ? j5 + j4 : -9223372036854775807L;
                j2 = Util.m25282c(parsableByteArray.m25479y(), 1000L, y);
                j = parsableByteArray.m25479y();
                j3 = j6;
            } else if (c != 1) {
                StringBuilder sb = new StringBuilder(46);
                sb.append("Skipping unsupported emsg version: ");
                sb.append(c);
                Log.m25592d("FragmentedMp4Extractor", sb.toString());
                return;
            } else {
                long y2 = parsableByteArray.m25479y();
                j3 = Util.m25282c(parsableByteArray.m25519B(), 1000000L, y2);
                j2 = Util.m25282c(parsableByteArray.m25479y(), 1000L, y2);
                long y3 = parsableByteArray.m25479y();
                String t3 = parsableByteArray.m25484t();
                Assertions.m25717a(t3);
                str2 = t3;
                String t4 = parsableByteArray.m25484t();
                Assertions.m25717a(t4);
                str = t4;
                j = y3;
                j4 = -9223372036854775807L;
            }
            byte[] bArr = new byte[parsableByteArray.m25516a()];
            parsableByteArray.m25509a(bArr, 0, parsableByteArray.m25516a());
            ParsableByteArray parsableByteArray2 = new ParsableByteArray(this.f15454n.m28490a(new EventMessage(str2, str, j2, j, bArr)));
            int a = parsableByteArray2.m25516a();
            for (TrackOutput trackOutput : this.f15441I) {
                parsableByteArray2.m25499f(0);
                trackOutput.mo27488a(parsableByteArray2, a);
            }
            if (j3 == -9223372036854775807L) {
                this.f15457q.addLast(new MetadataSampleInfo(j4, a));
                this.f15465y += a;
                return;
            }
            TimestampAdjuster timestampAdjuster = this.f15453m;
            if (timestampAdjuster != null) {
                j3 = timestampAdjuster.m25382a(j3);
            }
            for (TrackOutput trackOutput2 : this.f15441I) {
                trackOutput2.mo27486a(j3, 1, a, 0, null);
            }
        }
    }

    /* renamed from: b */
    public final void m29064b(long j) throws ParserException {
        while (!this.f15456p.isEmpty() && this.f15456p.peek().f15391b == j) {
            m29081a(this.f15456p.pop());
        }
        m29086a();
    }

    /* renamed from: b */
    public final void m29062b(Atom.ContainerAtom containerAtom) throws ParserException {
        m29080a(containerAtom, this.f15447g, this.f15445e != null, this.f15444d, this.f15451k);
        DrmInitData a = m29067a(containerAtom.f15392c);
        if (a != null) {
            int size = this.f15447g.size();
            for (int i = 0; i < size; i++) {
                this.f15447g.valueAt(i).m29047a(a);
            }
        }
        if (this.f15466z != -9223372036854775807L) {
            int size2 = this.f15447g.size();
            for (int i2 = 0; i2 < size2; i2++) {
                this.f15447g.valueAt(i2).m29048a(this.f15466z);
            }
            this.f15466z = -9223372036854775807L;
        }
    }

    /* renamed from: b */
    public final void m29066b() {
        int i;
        this.f15441I = new TrackOutput[2];
        TrackOutput trackOutput = this.f15458r;
        if (trackOutput != null) {
            this.f15441I[0] = trackOutput;
            i = 1;
        } else {
            i = 0;
        }
        int i2 = 100;
        if ((this.f15444d & 4) != 0) {
            i++;
            this.f15441I[i] = this.f15440H.mo27185a(100, 5);
            i2 = 101;
        }
        this.f15441I = (TrackOutput[]) Util.m25312a(this.f15441I, i);
        for (TrackOutput trackOutput2 : this.f15441I) {
            trackOutput2.mo27492a(f15432c);
        }
        this.f15442J = new TrackOutput[this.f15446f.size()];
        for (int i3 = 0; i3 < this.f15442J.length; i3++) {
            i2++;
            TrackOutput a = this.f15440H.mo27185a(i2, 3);
            a.mo27492a(this.f15446f.get(i3));
            this.f15442J[i3] = a;
        }
    }

    /* renamed from: a */
    public static void m29080a(Atom.ContainerAtom containerAtom, SparseArray<TrackBundle> sparseArray, boolean z, int i, byte[] bArr) throws ParserException {
        int size = containerAtom.f15393d.size();
        for (int i2 = 0; i2 < size; i2++) {
            Atom.ContainerAtom containerAtom2 = containerAtom.f15393d.get(i2);
            if (containerAtom2.f15390a == 1953653094) {
                m29061b(containerAtom2, sparseArray, z, i, bArr);
            }
        }
    }

    /* renamed from: b */
    public static long m29060b(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25499f(8);
        return Atom.m29128c(parsableByteArray.m25494j()) == 0 ? parsableByteArray.m25479y() : parsableByteArray.m25519B();
    }

    /* renamed from: a */
    public static void m29079a(Atom.ContainerAtom containerAtom, TrackBundle trackBundle, int i) throws ParserException {
        List<Atom.LeafAtom> list = containerAtom.f15392c;
        int size = list.size();
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            Atom.LeafAtom leafAtom = list.get(i4);
            if (leafAtom.f15390a == 1953658222) {
                ParsableByteArray parsableByteArray = leafAtom.f15394b;
                parsableByteArray.m25499f(12);
                int A = parsableByteArray.m25520A();
                if (A > 0) {
                    i3 += A;
                    i2++;
                }
            }
        }
        trackBundle.f15476h = 0;
        trackBundle.f15475g = 0;
        trackBundle.f15474f = 0;
        trackBundle.f15470b.m28978a(i2, i3);
        int i5 = 0;
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            Atom.LeafAtom leafAtom2 = list.get(i7);
            if (leafAtom2.f15390a == 1953658222) {
                i5++;
                i6 = m29076a(trackBundle, i5, i, leafAtom2.f15394b, i6);
            }
        }
    }

    /* renamed from: b */
    public static void m29061b(Atom.ContainerAtom containerAtom, SparseArray<TrackBundle> sparseArray, boolean z, int i, byte[] bArr) throws ParserException {
        Atom.LeafAtom e = containerAtom.m29124e(1952868452);
        Assertions.m25717a(e);
        TrackBundle a = m29070a(e.f15394b, sparseArray, z);
        if (a != null) {
            TrackFragment trackFragment = a.f15470b;
            long j = trackFragment.f15556r;
            boolean z2 = trackFragment.f15557s;
            a.m29038g();
            a.f15480l = true;
            Atom.LeafAtom e2 = containerAtom.m29124e(1952867444);
            if (e2 == null || (i & 2) != 0) {
                trackFragment.f15556r = j;
                trackFragment.f15557s = z2;
            } else {
                trackFragment.f15556r = m29054c(e2.f15394b);
                trackFragment.f15557s = true;
            }
            m29079a(containerAtom, a, i);
            Track track = a.f15472d.f15558a;
            DefaultSampleValues defaultSampleValues = trackFragment.f15539a;
            Assertions.m25717a(defaultSampleValues);
            TrackEncryptionBox a2 = track.m28982a(defaultSampleValues.f15420a);
            Atom.LeafAtom e3 = containerAtom.m29124e(1935763834);
            if (e3 != null) {
                Assertions.m25717a(a2);
                m29074a(a2, e3.f15394b, trackFragment);
            }
            Atom.LeafAtom e4 = containerAtom.m29124e(1935763823);
            if (e4 != null) {
                m29069a(e4.f15394b, trackFragment);
            }
            Atom.LeafAtom e5 = containerAtom.m29124e(1936027235);
            if (e5 != null) {
                m29059b(e5.f15394b, trackFragment);
            }
            m29078a(containerAtom, a2 != null ? a2.f15535b : null, trackFragment);
            int size = containerAtom.f15392c.size();
            for (int i2 = 0; i2 < size; i2++) {
                Atom.LeafAtom leafAtom = containerAtom.f15392c.get(i2);
                if (leafAtom.f15390a == 1970628964) {
                    m29068a(leafAtom.f15394b, trackFragment, bArr);
                }
            }
        }
    }

    /* renamed from: a */
    public static void m29074a(TrackEncryptionBox trackEncryptionBox, ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        int i;
        int i2 = trackEncryptionBox.f15537d;
        parsableByteArray.m25499f(8);
        boolean z = true;
        if ((Atom.m29129b(parsableByteArray.m25494j()) & 1) == 1) {
            parsableByteArray.m25497g(8);
        }
        int w = parsableByteArray.m25481w();
        int A = parsableByteArray.m25520A();
        int i3 = trackFragment.f15544f;
        if (A <= i3) {
            if (w == 0) {
                boolean[] zArr = trackFragment.f15552n;
                i = 0;
                for (int i4 = 0; i4 < A; i4++) {
                    int w2 = parsableByteArray.m25481w();
                    i += w2;
                    zArr[i4] = w2 > i2;
                }
            } else {
                if (w <= i2) {
                    z = false;
                }
                i = (w * A) + 0;
                Arrays.fill(trackFragment.f15552n, 0, A, z);
            }
            Arrays.fill(trackFragment.f15552n, A, trackFragment.f15544f, false);
            if (i > 0) {
                trackFragment.m28975b(i);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder(78);
        sb.append("Saiz sample count ");
        sb.append(A);
        sb.append(" is greater than fragment sample count");
        sb.append(i3);
        throw new ParserException(sb.toString());
    }

    /* renamed from: a */
    public static void m29069a(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.m25499f(8);
        int j = parsableByteArray.m25494j();
        if ((Atom.m29129b(j) & 1) == 1) {
            parsableByteArray.m25497g(8);
        }
        int A = parsableByteArray.m25520A();
        if (A == 1) {
            trackFragment.f15542d += Atom.m29128c(j) == 0 ? parsableByteArray.m25479y() : parsableByteArray.m25519B();
            return;
        }
        StringBuilder sb = new StringBuilder(40);
        sb.append("Unexpected saio entry count: ");
        sb.append(A);
        throw new ParserException(sb.toString());
    }

    /* renamed from: b */
    public static void m29059b(ParsableByteArray parsableByteArray, TrackFragment trackFragment) throws ParserException {
        m29072a(parsableByteArray, 0, trackFragment);
    }

    @Nullable
    /* renamed from: a */
    public static TrackBundle m29070a(ParsableByteArray parsableByteArray, SparseArray<TrackBundle> sparseArray, boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        parsableByteArray.m25499f(8);
        int b = Atom.m29129b(parsableByteArray.m25494j());
        TrackBundle valueAt = z ? sparseArray.valueAt(0) : sparseArray.get(parsableByteArray.m25494j());
        if (valueAt == null) {
            return null;
        }
        if ((b & 1) != 0) {
            long B = parsableByteArray.m25519B();
            TrackFragment trackFragment = valueAt.f15470b;
            trackFragment.f15541c = B;
            trackFragment.f15542d = B;
        }
        DefaultSampleValues defaultSampleValues = valueAt.f15473e;
        if ((b & 2) != 0) {
            i = parsableByteArray.m25494j() - 1;
        } else {
            i = defaultSampleValues.f15420a;
        }
        if ((b & 8) != 0) {
            i2 = parsableByteArray.m25494j();
        } else {
            i2 = defaultSampleValues.f15421b;
        }
        if ((b & 16) != 0) {
            i3 = parsableByteArray.m25494j();
        } else {
            i3 = defaultSampleValues.f15422c;
        }
        if ((b & 32) != 0) {
            i4 = parsableByteArray.m25494j();
        } else {
            i4 = defaultSampleValues.f15423d;
        }
        valueAt.f15470b.f15539a = new DefaultSampleValues(i, i2, i3, i4);
        return valueAt;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m29076a(com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.TrackBundle r36, int r37, int r38, com.google.android.exoplayer2.util.ParsableByteArray r39, int r40) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 353
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor.m29076a(com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor$TrackBundle, int, int, com.google.android.exoplayer2.util.ParsableByteArray, int):int");
    }

    /* renamed from: a */
    public static int m29085a(int i) throws ParserException {
        if (i >= 0) {
            return i;
        }
        StringBuilder sb = new StringBuilder(38);
        sb.append("Unexpected negative value: ");
        sb.append(i);
        throw new ParserException(sb.toString());
    }

    /* renamed from: a */
    public static void m29068a(ParsableByteArray parsableByteArray, TrackFragment trackFragment, byte[] bArr) throws ParserException {
        parsableByteArray.m25499f(8);
        parsableByteArray.m25509a(bArr, 0, 16);
        if (Arrays.equals(bArr, f15431b)) {
            m29072a(parsableByteArray, 16, trackFragment);
        }
    }

    /* renamed from: a */
    public static void m29072a(ParsableByteArray parsableByteArray, int i, TrackFragment trackFragment) throws ParserException {
        parsableByteArray.m25499f(i + 8);
        int b = Atom.m29129b(parsableByteArray.m25494j());
        if ((b & 1) == 0) {
            boolean z = (b & 2) != 0;
            int A = parsableByteArray.m25520A();
            if (A == 0) {
                Arrays.fill(trackFragment.f15552n, 0, trackFragment.f15544f, false);
                return;
            }
            int i2 = trackFragment.f15544f;
            if (A == i2) {
                Arrays.fill(trackFragment.f15552n, 0, A, z);
                trackFragment.m28975b(parsableByteArray.m25516a());
                trackFragment.m28976a(parsableByteArray);
                return;
            }
            StringBuilder sb = new StringBuilder(80);
            sb.append("Senc sample count ");
            sb.append(A);
            sb.append(" is different from fragment sample count");
            sb.append(i2);
            throw new ParserException(sb.toString());
        }
        throw new ParserException("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* renamed from: a */
    public static void m29078a(Atom.ContainerAtom containerAtom, @Nullable String str, TrackFragment trackFragment) throws ParserException {
        byte[] bArr = null;
        ParsableByteArray parsableByteArray = null;
        ParsableByteArray parsableByteArray2 = null;
        for (int i = 0; i < containerAtom.f15392c.size(); i++) {
            Atom.LeafAtom leafAtom = containerAtom.f15392c.get(i);
            ParsableByteArray parsableByteArray3 = leafAtom.f15394b;
            int i2 = leafAtom.f15390a;
            if (i2 == 1935828848) {
                parsableByteArray3.m25499f(12);
                if (parsableByteArray3.m25494j() == 1936025959) {
                    parsableByteArray = parsableByteArray3;
                }
            } else if (i2 == 1936158820) {
                parsableByteArray3.m25499f(12);
                if (parsableByteArray3.m25494j() == 1936025959) {
                    parsableByteArray2 = parsableByteArray3;
                }
            }
        }
        if (!(parsableByteArray == null || parsableByteArray2 == null)) {
            parsableByteArray.m25499f(8);
            int c = Atom.m29128c(parsableByteArray.m25494j());
            parsableByteArray.m25497g(4);
            if (c == 1) {
                parsableByteArray.m25497g(4);
            }
            if (parsableByteArray.m25494j() == 1) {
                parsableByteArray2.m25499f(8);
                int c2 = Atom.m29128c(parsableByteArray2.m25494j());
                parsableByteArray2.m25497g(4);
                if (c2 == 1) {
                    if (parsableByteArray2.m25479y() == 0) {
                        throw new ParserException("Variable length description in sgpd found (unsupported)");
                    }
                } else if (c2 >= 2) {
                    parsableByteArray2.m25497g(4);
                }
                if (parsableByteArray2.m25479y() == 1) {
                    parsableByteArray2.m25497g(1);
                    int w = parsableByteArray2.m25481w();
                    int i3 = (w & TbsListener.ErrorCode.TPATCH_VERSION_FAILED) >> 4;
                    int i4 = w & 15;
                    boolean z = parsableByteArray2.m25481w() == 1;
                    if (z) {
                        int w2 = parsableByteArray2.m25481w();
                        byte[] bArr2 = new byte[16];
                        parsableByteArray2.m25509a(bArr2, 0, bArr2.length);
                        if (w2 == 0) {
                            int w3 = parsableByteArray2.m25481w();
                            bArr = new byte[w3];
                            parsableByteArray2.m25509a(bArr, 0, w3);
                        }
                        trackFragment.f15551m = true;
                        trackFragment.f15553o = new TrackEncryptionBox(z, str, w2, bArr2, i3, i4, bArr);
                        return;
                    }
                    return;
                }
                throw new ParserException("Entry count in sgpd != 1 (unsupported).");
            }
            throw new ParserException("Entry count in sbgp != 1 (unsupported).");
        }
    }

    /* renamed from: a */
    public static Pair<Long, ChunkIndex> m29071a(ParsableByteArray parsableByteArray, long j) throws ParserException {
        long j2;
        long j3;
        parsableByteArray.m25499f(8);
        int c = Atom.m29128c(parsableByteArray.m25494j());
        parsableByteArray.m25497g(4);
        long y = parsableByteArray.m25479y();
        if (c == 0) {
            j3 = parsableByteArray.m25479y();
            j2 = parsableByteArray.m25479y();
        } else {
            j3 = parsableByteArray.m25519B();
            j2 = parsableByteArray.m25519B();
        }
        long j4 = j + j2;
        long j5 = j3;
        long c2 = Util.m25282c(j5, 1000000L, y);
        parsableByteArray.m25497g(2);
        int C = parsableByteArray.m25518C();
        int[] iArr = new int[C];
        long[] jArr = new long[C];
        long[] jArr2 = new long[C];
        long[] jArr3 = new long[C];
        long j6 = j5;
        long j7 = c2;
        int i = 0;
        while (i < C) {
            int j8 = parsableByteArray.m25494j();
            if ((j8 & Integer.MIN_VALUE) == 0) {
                long y2 = parsableByteArray.m25479y();
                iArr[i] = j8 & Integer.MAX_VALUE;
                jArr[i] = j4;
                jArr3[i] = j7;
                j6 += y2;
                long[] jArr4 = jArr2;
                long[] jArr5 = jArr3;
                C = C;
                int[] iArr2 = iArr;
                jArr = jArr;
                j7 = Util.m25282c(j6, 1000000L, y);
                jArr4[i] = j7 - jArr5[i];
                parsableByteArray.m25497g(4);
                j4 += iArr2[i];
                i++;
                iArr = iArr2;
                jArr3 = jArr5;
                jArr2 = jArr4;
            } else {
                throw new ParserException("Unhandled indirect reference");
            }
        }
        return Pair.create(Long.valueOf(c2), new ChunkIndex(iArr, jArr, jArr2, jArr3));
    }

    /* renamed from: a */
    public final void m29084a(long j) {
        while (!this.f15457q.isEmpty()) {
            MetadataSampleInfo removeFirst = this.f15457q.removeFirst();
            this.f15465y -= removeFirst.f15468b;
            long j2 = removeFirst.f15467a + j;
            TimestampAdjuster timestampAdjuster = this.f15453m;
            if (timestampAdjuster != null) {
                j2 = timestampAdjuster.m25382a(j2);
            }
            for (TrackOutput trackOutput : this.f15441I) {
                trackOutput.mo27486a(j2, 1, removeFirst.f15468b, this.f15465y, null);
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static TrackBundle m29083a(SparseArray<TrackBundle> sparseArray) {
        int size = sparseArray.size();
        TrackBundle trackBundle = null;
        long j = Long.MAX_VALUE;
        for (int i = 0; i < size; i++) {
            TrackBundle valueAt = sparseArray.valueAt(i);
            if ((valueAt.f15480l || valueAt.f15474f != valueAt.f15472d.f15559b) && (!valueAt.f15480l || valueAt.f15476h != valueAt.f15470b.f15543e)) {
                long b = valueAt.m29043b();
                if (b < j) {
                    trackBundle = valueAt;
                    j = b;
                }
            }
        }
        return trackBundle;
    }

    @Nullable
    /* renamed from: a */
    public static DrmInitData m29067a(List<Atom.LeafAtom> list) {
        int size = list.size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            Atom.LeafAtom leafAtom = list.get(i);
            if (leafAtom.f15390a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] c = leafAtom.f15394b.m25506c();
                UUID c2 = PsshAtomUtil.m28998c(c);
                if (c2 == null) {
                    Log.m25592d("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(c2, "video/mp4", c));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }
}
