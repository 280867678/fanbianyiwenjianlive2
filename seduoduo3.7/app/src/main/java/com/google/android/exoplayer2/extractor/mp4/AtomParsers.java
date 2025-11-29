package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.AvcConfig;
import com.google.android.exoplayer2.video.DolbyVisionConfig;
import com.google.android.exoplayer2.video.HevcConfig;
import com.google.common.base.Function;
import com.google.common.collect.ImmutableList;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class AtomParsers {

    /* renamed from: a */
    public static final byte[] f15395a = Util.m25278c("OpusHead");

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class ChunkIterator {

        /* renamed from: a */
        public final int f15396a;

        /* renamed from: b */
        public int f15397b;

        /* renamed from: c */
        public int f15398c;

        /* renamed from: d */
        public long f15399d;

        /* renamed from: e */
        public final boolean f15400e;

        /* renamed from: f */
        public final ParsableByteArray f15401f;

        /* renamed from: g */
        public final ParsableByteArray f15402g;

        /* renamed from: h */
        public int f15403h;

        /* renamed from: i */
        public int f15404i;

        public ChunkIterator(ParsableByteArray parsableByteArray, ParsableByteArray parsableByteArray2, boolean z) {
            this.f15402g = parsableByteArray;
            this.f15401f = parsableByteArray2;
            this.f15400e = z;
            parsableByteArray2.m25499f(12);
            this.f15396a = parsableByteArray2.m25520A();
            parsableByteArray.m25499f(12);
            this.f15404i = parsableByteArray.m25520A();
            Assertions.m25709b(parsableByteArray.m25494j() != 1 ? false : true, "first_chunk must be 1");
            this.f15397b = -1;
        }

        /* renamed from: a */
        public boolean m29094a() {
            int i = this.f15397b + 1;
            this.f15397b = i;
            if (i == this.f15396a) {
                return false;
            }
            this.f15399d = this.f15400e ? this.f15401f.m25519B() : this.f15401f.m25479y();
            if (this.f15397b == this.f15403h) {
                this.f15398c = this.f15402g.m25520A();
                this.f15402g.m25497g(4);
                int i2 = this.f15404i - 1;
                this.f15404i = i2;
                this.f15403h = i2 > 0 ? this.f15402g.m25520A() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public interface SampleSizeBox {
        /* renamed from: a */
        int mo29093a();

        /* renamed from: b */
        int mo29092b();

        /* renamed from: c */
        int mo29091c();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class StsdData {

        /* renamed from: a */
        public final TrackEncryptionBox[] f15405a;
        @Nullable

        /* renamed from: b */
        public Format f15406b;

        /* renamed from: c */
        public int f15407c;

        /* renamed from: d */
        public int f15408d = 0;

        public StsdData(int i) {
            this.f15405a = new TrackEncryptionBox[i];
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class StszSampleSizeBox implements SampleSizeBox {

        /* renamed from: a */
        public final int f15409a;

        /* renamed from: b */
        public final int f15410b;

        /* renamed from: c */
        public final ParsableByteArray f15411c;

        public StszSampleSizeBox(Atom.LeafAtom leafAtom, Format format) {
            this.f15411c = leafAtom.f15394b;
            this.f15411c.m25499f(12);
            int A = this.f15411c.m25520A();
            if ("audio/raw".equals(format.f13932l)) {
                int b = Util.m25306b(format.f13915A, format.f13945y);
                if (A == 0 || A % b != 0) {
                    StringBuilder sb = new StringBuilder(88);
                    sb.append("Audio sample size mismatch. stsd sample size: ");
                    sb.append(b);
                    sb.append(", stsz sample size: ");
                    sb.append(A);
                    Log.m25592d("AtomParsers", sb.toString());
                    A = b;
                }
            }
            this.f15409a = A == 0 ? -1 : A;
            this.f15410b = this.f15411c.m25520A();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        /* renamed from: a */
        public int mo29093a() {
            int i = this.f15409a;
            return i == -1 ? this.f15411c.m25520A() : i;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        /* renamed from: b */
        public int mo29092b() {
            return this.f15409a;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        /* renamed from: c */
        public int mo29091c() {
            return this.f15410b;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class Stz2SampleSizeBox implements SampleSizeBox {

        /* renamed from: a */
        public final ParsableByteArray f15412a;

        /* renamed from: b */
        public final int f15413b;

        /* renamed from: c */
        public final int f15414c;

        /* renamed from: d */
        public int f15415d;

        /* renamed from: e */
        public int f15416e;

        public Stz2SampleSizeBox(Atom.LeafAtom leafAtom) {
            this.f15412a = leafAtom.f15394b;
            this.f15412a.m25499f(12);
            this.f15414c = this.f15412a.m25520A() & 255;
            this.f15413b = this.f15412a.m25520A();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        /* renamed from: a */
        public int mo29093a() {
            int i = this.f15414c;
            if (i == 8) {
                return this.f15412a.m25481w();
            }
            if (i == 16) {
                return this.f15412a.m25518C();
            }
            int i2 = this.f15415d;
            this.f15415d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f15416e & 15;
            }
            this.f15416e = this.f15412a.m25481w();
            return (this.f15416e & TbsListener.ErrorCode.TPATCH_VERSION_FAILED) >> 4;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        /* renamed from: b */
        public int mo29092b() {
            return -1;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.SampleSizeBox
        /* renamed from: c */
        public int mo29091c() {
            return this.f15413b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static final class TkhdData {

        /* renamed from: a */
        public final int f15417a;

        /* renamed from: b */
        public final long f15418b;

        /* renamed from: c */
        public final int f15419c;

        public TkhdData(int i, long j, int i2) {
            this.f15417a = i;
            this.f15418b = j;
            this.f15419c = i2;
        }
    }

    /* renamed from: a */
    public static int m29123a(int i) {
        if (i == 1936684398) {
            return 1;
        }
        if (i == 1986618469) {
            return 2;
        }
        if (i == 1952807028 || i == 1935832172 || i == 1937072756 || i == 1668047728) {
            return 3;
        }
        return i == 1835365473 ? 5 : -1;
    }

    /* renamed from: a */
    public static List<TrackSampleTable> m29121a(Atom.ContainerAtom containerAtom, GaplessInfoHolder gaplessInfoHolder, long j, @Nullable DrmInitData drmInitData, boolean z, boolean z2, Function<Track, Track> function) throws ParserException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < containerAtom.f15393d.size(); i++) {
            Atom.ContainerAtom containerAtom2 = containerAtom.f15393d.get(i);
            if (containerAtom2.f15390a == 1953653099) {
                Atom.LeafAtom e = containerAtom.m29124e(1836476516);
                Assertions.m25717a(e);
                Track apply = function.apply(m29120a(containerAtom2, e, j, drmInitData, z, z2));
                if (apply != null) {
                    Atom.ContainerAtom d = containerAtom2.m29125d(1835297121);
                    Assertions.m25717a(d);
                    Atom.ContainerAtom d2 = d.m29125d(1835626086);
                    Assertions.m25717a(d2);
                    Atom.ContainerAtom d3 = d2.m29125d(1937007212);
                    Assertions.m25717a(d3);
                    arrayList.add(m29118a(apply, d3, gaplessInfoHolder));
                }
            }
        }
        return arrayList;
    }

    @Nullable
    /* renamed from: b */
    public static Metadata m29107b(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom e = containerAtom.m29124e(1751411826);
        Atom.LeafAtom e2 = containerAtom.m29124e(1801812339);
        Atom.LeafAtom e3 = containerAtom.m29124e(1768715124);
        if (e == null || e2 == null || e3 == null || m29103c(e.f15394b) != 1835299937) {
            return null;
        }
        ParsableByteArray parsableByteArray = e2.f15394b;
        parsableByteArray.m25499f(12);
        int j = parsableByteArray.m25494j();
        String[] strArr = new String[j];
        for (int i = 0; i < j; i++) {
            int j2 = parsableByteArray.m25494j();
            parsableByteArray.m25497g(4);
            strArr[i] = parsableByteArray.m25505c(j2 - 8);
        }
        ParsableByteArray parsableByteArray2 = e3.f15394b;
        parsableByteArray2.m25499f(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray2.m25516a() > 8) {
            int d = parsableByteArray2.m25504d();
            int j3 = parsableByteArray2.m25494j();
            int j4 = parsableByteArray2.m25494j() - 1;
            if (j4 < 0 || j4 >= strArr.length) {
                StringBuilder sb = new StringBuilder(52);
                sb.append("Skipped metadata with unknown key index: ");
                sb.append(j4);
                Log.m25592d("AtomParsers", sb.toString());
            } else {
                MdtaMetadataEntry a = MetadataUtil.m29029a(parsableByteArray2, d + j3, strArr[j4]);
                if (a != null) {
                    arrayList.add(a);
                }
            }
            parsableByteArray2.m25499f(d + j3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: c */
    public static int m29103c(ParsableByteArray parsableByteArray) {
        parsableByteArray.m25499f(16);
        return parsableByteArray.m25494j();
    }

    @Nullable
    /* renamed from: d */
    public static Metadata m29099d(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m25497g(12);
        while (parsableByteArray.m25504d() < i) {
            int d = parsableByteArray.m25504d();
            int j = parsableByteArray.m25494j();
            if (parsableByteArray.m25494j() != 1935766900) {
                parsableByteArray.m25499f(d + j);
            } else if (j < 14) {
                return null;
            } else {
                parsableByteArray.m25497g(5);
                int w = parsableByteArray.m25481w();
                if (w != 12 && w != 13) {
                    return null;
                }
                float f = w == 12 ? 240.0f : 120.0f;
                parsableByteArray.m25497g(1);
                return new Metadata(new SmtaMetadataEntry(f, parsableByteArray.m25481w()));
            }
        }
        return null;
    }

    @Nullable
    /* renamed from: e */
    public static Metadata m29096e(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m25497g(8);
        m29117a(parsableByteArray);
        while (parsableByteArray.m25504d() < i) {
            int d = parsableByteArray.m25504d();
            int j = parsableByteArray.m25494j();
            if (parsableByteArray.m25494j() == 1768715124) {
                parsableByteArray.m25499f(d);
                return m29105b(parsableByteArray, d + j);
            }
            parsableByteArray.m25499f(d + j);
        }
        return null;
    }

    /* renamed from: f */
    public static TkhdData m29095f(ParsableByteArray parsableByteArray) {
        boolean z;
        int i = 8;
        parsableByteArray.m25499f(8);
        int c = Atom.m29128c(parsableByteArray.m25494j());
        parsableByteArray.m25497g(c == 0 ? 8 : 16);
        int j = parsableByteArray.m25494j();
        parsableByteArray.m25497g(4);
        int d = parsableByteArray.m25504d();
        if (c == 0) {
            i = 4;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (parsableByteArray.m25506c()[d + i3] != -1) {
                z = false;
                break;
            } else {
                i3++;
            }
        }
        long j2 = -9223372036854775807L;
        if (z) {
            parsableByteArray.m25497g(i);
        } else {
            long y = c == 0 ? parsableByteArray.m25479y() : parsableByteArray.m25519B();
            if (y != 0) {
                j2 = y;
            }
        }
        parsableByteArray.m25497g(16);
        int j3 = parsableByteArray.m25494j();
        int j4 = parsableByteArray.m25494j();
        parsableByteArray.m25497g(4);
        int j5 = parsableByteArray.m25494j();
        int j6 = parsableByteArray.m25494j();
        if (j3 == 0 && j4 == 65536 && j5 == -65536 && j6 == 0) {
            i2 = 90;
        } else if (j3 == 0 && j4 == -65536 && j5 == 65536 && j6 == 0) {
            i2 = 270;
        } else if (j3 == -65536 && j4 == 0 && j5 == 0 && j6 == -65536) {
            i2 = 180;
        }
        return new TkhdData(j, j2, i2);
    }

    /* renamed from: c */
    public static float m29102c(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m25499f(i + 8);
        return parsableByteArray.m25520A() / parsableByteArray.m25520A();
    }

    @Nullable
    /* renamed from: c */
    public static byte[] m29101c(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            parsableByteArray.m25499f(i3);
            int j = parsableByteArray.m25494j();
            if (parsableByteArray.m25494j() == 1886547818) {
                return Arrays.copyOfRange(parsableByteArray.m25506c(), i3, j + i3);
            }
            i3 += j;
        }
        return null;
    }

    /* renamed from: e */
    public static long m29097e(ParsableByteArray parsableByteArray) {
        int i = 8;
        parsableByteArray.m25499f(8);
        if (Atom.m29128c(parsableByteArray.m25494j()) != 0) {
            i = 16;
        }
        parsableByteArray.m25497g(i);
        return parsableByteArray.m25479y();
    }

    /* renamed from: d */
    public static Pair<Long, String> m29100d(ParsableByteArray parsableByteArray) {
        int i = 8;
        parsableByteArray.m25499f(8);
        int c = Atom.m29128c(parsableByteArray.m25494j());
        parsableByteArray.m25497g(c == 0 ? 8 : 16);
        long y = parsableByteArray.m25479y();
        if (c == 0) {
            i = 4;
        }
        parsableByteArray.m25497g(i);
        int C = parsableByteArray.m25518C();
        StringBuilder sb = new StringBuilder(3);
        sb.append((char) (((C >> 10) & 31) + 96));
        sb.append((char) (((C >> 5) & 31) + 96));
        sb.append((char) ((C & 31) + 96));
        return Pair.create(Long.valueOf(y), sb.toString());
    }

    /* renamed from: a */
    public static Pair<Metadata, Metadata> m29119a(Atom.LeafAtom leafAtom) {
        ParsableByteArray parsableByteArray = leafAtom.f15394b;
        parsableByteArray.m25499f(8);
        Metadata metadata = null;
        Metadata metadata2 = null;
        while (parsableByteArray.m25516a() >= 8) {
            int d = parsableByteArray.m25504d();
            int j = parsableByteArray.m25494j();
            int j2 = parsableByteArray.m25494j();
            if (j2 == 1835365473) {
                parsableByteArray.m25499f(d);
                metadata = m29096e(parsableByteArray, d + j);
            } else if (j2 == 1936553057) {
                parsableByteArray.m25499f(d);
                metadata2 = m29099d(parsableByteArray, d + j);
            }
            parsableByteArray.m25499f(d + j);
        }
        return Pair.create(metadata, metadata2);
    }

    @Nullable
    /* renamed from: d */
    public static Pair<Integer, TrackEncryptionBox> m29098d(ParsableByteArray parsableByteArray, int i, int i2) {
        Pair<Integer, TrackEncryptionBox> b;
        int d = parsableByteArray.m25504d();
        while (d - i < i2) {
            parsableByteArray.m25499f(d);
            int j = parsableByteArray.m25494j();
            Assertions.m25709b(j > 0, "childAtomSize should be positive");
            if (parsableByteArray.m25494j() == 1936289382 && (b = m29104b(parsableByteArray, d, j)) != null) {
                return b;
            }
            d += j;
        }
        return null;
    }

    /* renamed from: a */
    public static void m29117a(ParsableByteArray parsableByteArray) {
        int d = parsableByteArray.m25504d();
        parsableByteArray.m25497g(4);
        if (parsableByteArray.m25494j() != 1751411826) {
            d += 4;
        }
        parsableByteArray.m25499f(d);
    }

    @Nullable
    /* renamed from: b */
    public static Metadata m29105b(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m25497g(8);
        ArrayList arrayList = new ArrayList();
        while (parsableByteArray.m25504d() < i) {
            Metadata.Entry b = MetadataUtil.m29027b(parsableByteArray);
            if (b != null) {
                arrayList.add(b);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    @Nullable
    /* renamed from: a */
    public static Track m29120a(Atom.ContainerAtom containerAtom, Atom.LeafAtom leafAtom, long j, @Nullable DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long j2;
        Atom.LeafAtom leafAtom2;
        long[] jArr;
        long[] jArr2;
        Atom.ContainerAtom d;
        Pair<long[], long[]> a;
        Atom.ContainerAtom d2 = containerAtom.m29125d(1835297121);
        Assertions.m25717a(d2);
        Atom.ContainerAtom containerAtom2 = d2;
        Atom.LeafAtom e = containerAtom2.m29124e(1751411826);
        Assertions.m25717a(e);
        int a2 = m29123a(m29103c(e.f15394b));
        if (a2 == -1) {
            return null;
        }
        Atom.LeafAtom e2 = containerAtom.m29124e(1953196132);
        Assertions.m25717a(e2);
        TkhdData f = m29095f(e2.f15394b);
        long j3 = -9223372036854775807L;
        if (j == -9223372036854775807L) {
            j2 = f.f15418b;
            leafAtom2 = leafAtom;
        } else {
            leafAtom2 = leafAtom;
            j2 = j;
        }
        long e3 = m29097e(leafAtom2.f15394b);
        if (j2 != -9223372036854775807L) {
            j3 = Util.m25282c(j2, 1000000L, e3);
        }
        long j4 = j3;
        Atom.ContainerAtom d3 = containerAtom2.m29125d(1835626086);
        Assertions.m25717a(d3);
        Atom.ContainerAtom d4 = d3.m29125d(1937007212);
        Assertions.m25717a(d4);
        Atom.LeafAtom e4 = containerAtom2.m29124e(1835296868);
        Assertions.m25717a(e4);
        Pair<Long, String> d5 = m29100d(e4.f15394b);
        Atom.LeafAtom e5 = d4.m29124e(1937011556);
        Assertions.m25717a(e5);
        StsdData a3 = m29109a(e5.f15394b, f.f15417a, f.f15419c, (String) d5.second, drmInitData, z2);
        if (z || (d = containerAtom.m29125d(1701082227)) == null || (a = m29122a(d)) == null) {
            jArr2 = null;
            jArr = null;
        } else {
            jArr2 = (long[]) a.first;
            jArr = (long[]) a.second;
        }
        if (a3.f15406b == null) {
            return null;
        }
        return new Track(f.f15417a, a2, ((Long) d5.first).longValue(), e3, j4, a3.f15406b, a3.f15408d, a3.f15405a, a3.f15407c, jArr2, jArr);
    }

    @Nullable
    /* renamed from: b */
    public static Pair<Integer, TrackEncryptionBox> m29104b(ParsableByteArray parsableByteArray, int i, int i2) {
        int i3 = i + 8;
        boolean z = false;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            parsableByteArray.m25499f(i3);
            int j = parsableByteArray.m25494j();
            int j2 = parsableByteArray.m25494j();
            if (j2 == 1718775137) {
                num = Integer.valueOf(parsableByteArray.m25494j());
            } else if (j2 == 1935894637) {
                parsableByteArray.m25497g(4);
                str = parsableByteArray.m25505c(4);
            } else if (j2 == 1935894633) {
                i4 = i3;
                i5 = j;
            }
            i3 += j;
        }
        if (!"cenc".equals(str) && !"cbc1".equals(str) && !"cens".equals(str) && !"cbcs".equals(str)) {
            return null;
        }
        Assertions.m25711b(num, "frma atom is mandatory");
        if (i4 != -1) {
            z = true;
        }
        Assertions.m25709b(z, "schi atom is mandatory");
        TrackEncryptionBox a = m29110a(parsableByteArray, i4, i5, str);
        Assertions.m25711b(a, "tenc atom is mandatory");
        return Pair.create(num, a);
    }

    /* renamed from: b */
    public static int m29106b(ParsableByteArray parsableByteArray) {
        int w = parsableByteArray.m25481w();
        int i = w & 127;
        while ((w & 128) == 128) {
            w = parsableByteArray.m25481w();
            i = (i << 7) | (w & 127);
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:117:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0131  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.extractor.mp4.TrackSampleTable m29118a(com.google.android.exoplayer2.extractor.mp4.Track r36, com.google.android.exoplayer2.extractor.mp4.Atom.ContainerAtom r37, com.google.android.exoplayer2.extractor.GaplessInfoHolder r38) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 1311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.AtomParsers.m29118a(com.google.android.exoplayer2.extractor.mp4.Track, com.google.android.exoplayer2.extractor.mp4.Atom$ContainerAtom, com.google.android.exoplayer2.extractor.GaplessInfoHolder):com.google.android.exoplayer2.extractor.mp4.TrackSampleTable");
    }

    /* renamed from: a */
    public static StsdData m29109a(ParsableByteArray parsableByteArray, int i, int i2, String str, @Nullable DrmInitData drmInitData, boolean z) throws ParserException {
        int i3;
        parsableByteArray.m25499f(12);
        int j = parsableByteArray.m25494j();
        StsdData stsdData = new StsdData(j);
        for (int i4 = 0; i4 < j; i4++) {
            int d = parsableByteArray.m25504d();
            int j2 = parsableByteArray.m25494j();
            Assertions.m25709b(j2 > 0, "childAtomSize should be positive");
            int j3 = parsableByteArray.m25494j();
            if (j3 == 1635148593 || j3 == 1635148595 || j3 == 1701733238 || j3 == 1831958048 || j3 == 1836070006 || j3 == 1752589105 || j3 == 1751479857 || j3 == 1932670515 || j3 == 1211250227 || j3 == 1987063864 || j3 == 1987063865 || j3 == 1635135537 || j3 == 1685479798 || j3 == 1685479729 || j3 == 1685481573 || j3 == 1685481521) {
                i3 = d;
                m29114a(parsableByteArray, j3, i3, j2, i, i2, drmInitData, stsdData, i4);
            } else if (j3 == 1836069985 || j3 == 1701733217 || j3 == 1633889587 || j3 == 1700998451 || j3 == 1633889588 || j3 == 1685353315 || j3 == 1685353317 || j3 == 1685353320 || j3 == 1685353324 || j3 == 1935764850 || j3 == 1935767394 || j3 == 1819304813 || j3 == 1936684916 || j3 == 1953984371 || j3 == 778924082 || j3 == 778924083 || j3 == 1835557169 || j3 == 1835560241 || j3 == 1634492771 || j3 == 1634492791 || j3 == 1970037111 || j3 == 1332770163 || j3 == 1716281667) {
                i3 = d;
                m29112a(parsableByteArray, j3, d, j2, i, str, z, drmInitData, stsdData, i4);
            } else {
                if (j3 == 1414810956 || j3 == 1954034535 || j3 == 2004251764 || j3 == 1937010800 || j3 == 1664495672) {
                    m29113a(parsableByteArray, j3, d, j2, i, str, stsdData);
                } else if (j3 == 1835365492) {
                    m29111a(parsableByteArray, j3, d, i, stsdData);
                } else if (j3 == 1667329389) {
                    stsdData.f15406b = new Format.Builder().m30503g(i).m30504f("application/x-camera-motion").m30531a();
                }
                i3 = d;
            }
            parsableByteArray.m25499f(i3 + j2);
        }
        return stsdData;
    }

    /* renamed from: a */
    public static void m29113a(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, String str, StsdData stsdData) {
        parsableByteArray.m25499f(i2 + 8 + 8);
        String str2 = "application/ttml+xml";
        ImmutableList immutableList = null;
        long j = Long.MAX_VALUE;
        if (i != 1414810956) {
            if (i == 1954034535) {
                int i5 = (i3 - 8) - 8;
                byte[] bArr = new byte[i5];
                parsableByteArray.m25509a(bArr, 0, i5);
                immutableList = ImmutableList.m18417b(bArr);
                str2 = "application/x-quicktime-tx3g";
            } else if (i == 2004251764) {
                str2 = "application/x-mp4-vtt";
            } else if (i == 1937010800) {
                j = 0;
            } else if (i == 1664495672) {
                stsdData.f15408d = 1;
                str2 = "application/x-mp4-cea-608";
            } else {
                throw new IllegalStateException();
            }
        }
        stsdData.f15406b = new Format.Builder().m30503g(i4).m30504f(str2).m30507e(str).m30528a(j).m30521a(immutableList).m30531a();
    }

    /* renamed from: a */
    public static void m29114a(ParsableByteArray parsableByteArray, int i, int i2, int i3, int i4, int i5, @Nullable DrmInitData drmInitData, StsdData stsdData, int i6) throws ParserException {
        DrmInitData drmInitData2;
        List<byte[]> list;
        String str;
        List<byte[]> list2;
        String str2;
        String str3;
        String str4;
        int i7 = i2;
        int i8 = i3;
        DrmInitData drmInitData3 = drmInitData;
        parsableByteArray.m25499f(i7 + 8 + 8);
        parsableByteArray.m25497g(16);
        int C = parsableByteArray.m25518C();
        int C2 = parsableByteArray.m25518C();
        parsableByteArray.m25497g(50);
        int d = parsableByteArray.m25504d();
        String str5 = null;
        int i9 = i;
        if (i9 == 1701733238) {
            Pair<Integer, TrackEncryptionBox> d2 = m29098d(parsableByteArray, i7, i8);
            if (d2 != null) {
                i9 = ((Integer) d2.first).intValue();
                drmInitData3 = drmInitData3 == null ? null : drmInitData3.m29489a(((TrackEncryptionBox) d2.second).f15535b);
                stsdData.f15405a[i6] = (TrackEncryptionBox) d2.second;
            }
            parsableByteArray.m25499f(d);
        }
        int i10 = -1;
        float f = 1.0f;
        List<byte[]> list3 = null;
        String str6 = i9 == 1831958048 ? "video/mpeg" : i9 == 1211250227 ? "video/3gpp" : null;
        boolean z = false;
        byte[] bArr = null;
        while (true) {
            if (d - i7 >= i8) {
                drmInitData2 = drmInitData3;
                list = list3;
                break;
            }
            parsableByteArray.m25499f(d);
            int d3 = parsableByteArray.m25504d();
            drmInitData2 = drmInitData3;
            int j = parsableByteArray.m25494j();
            if (j == 0) {
                list = list3;
                if (parsableByteArray.m25504d() - i7 == i8) {
                    break;
                }
            } else {
                list = list3;
            }
            Assertions.m25709b(j > 0, "childAtomSize should be positive");
            int j2 = parsableByteArray.m25494j();
            if (j2 == 1635148611) {
                Assertions.m25710b(str6 == null);
                parsableByteArray.m25499f(d3 + 8);
                AvcConfig b = AvcConfig.m25252b(parsableByteArray);
                list2 = b.f19592a;
                stsdData.f15407c = b.f19593b;
                if (!z) {
                    f = b.f19596e;
                }
                str2 = b.f19597f;
                str = "video/avc";
            } else if (j2 == 1752589123) {
                Assertions.m25710b(str6 == null);
                parsableByteArray.m25499f(d3 + 8);
                HevcConfig a = HevcConfig.m25191a(parsableByteArray);
                list2 = a.f19665a;
                stsdData.f15407c = a.f19666b;
                str2 = a.f19667c;
                str = "video/hevc";
            } else {
                if (j2 == 1685480259 || j2 == 1685485123) {
                    DolbyVisionConfig a2 = DolbyVisionConfig.m25213a(parsableByteArray);
                    if (a2 != null) {
                        str5 = a2.f19640c;
                        str4 = "video/dolby-vision";
                        str3 = str4;
                        str6 = str3;
                    } else {
                        str3 = str6;
                        str6 = str3;
                    }
                } else if (j2 == 1987076931) {
                    Assertions.m25710b(str6 == null);
                    str4 = i9 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                    str3 = str4;
                    str6 = str3;
                } else if (j2 == 1635135811) {
                    Assertions.m25710b(str6 == null);
                    str3 = "video/av01";
                    str6 = str3;
                } else if (j2 == 1681012275) {
                    Assertions.m25710b(str6 == null);
                    str6 = "video/3gpp";
                } else if (j2 == 1702061171) {
                    Assertions.m25710b(str6 == null);
                    Pair<String, byte[]> a3 = m29116a(parsableByteArray, d3);
                    str = (String) a3.first;
                    byte[] bArr2 = (byte[]) a3.second;
                    list3 = bArr2 != null ? ImmutableList.m18417b(bArr2) : list;
                    str6 = str;
                    d += j;
                    i7 = i2;
                    i8 = i3;
                    drmInitData3 = drmInitData2;
                } else {
                    if (j2 == 1885434736) {
                        f = m29102c(parsableByteArray, d3);
                        list3 = list;
                        z = true;
                    } else if (j2 == 1937126244) {
                        bArr = m29101c(parsableByteArray, d3, j);
                    } else if (j2 == 1936995172) {
                        int w = parsableByteArray.m25481w();
                        parsableByteArray.m25497g(3);
                        if (w == 0) {
                            int w2 = parsableByteArray.m25481w();
                            if (w2 == 0) {
                                list3 = list;
                                i10 = 0;
                            } else if (w2 == 1) {
                                list3 = list;
                                i10 = 1;
                            } else if (w2 == 2) {
                                list3 = list;
                                i10 = 2;
                            } else if (w2 == 3) {
                                list3 = list;
                                i10 = 3;
                            }
                        }
                    }
                    d += j;
                    i7 = i2;
                    i8 = i3;
                    drmInitData3 = drmInitData2;
                }
                list3 = list;
                d += j;
                i7 = i2;
                i8 = i3;
                drmInitData3 = drmInitData2;
            }
            str5 = str2;
            list3 = list2;
            str6 = str;
            d += j;
            i7 = i2;
            i8 = i3;
            drmInitData3 = drmInitData2;
        }
        if (str6 != null) {
            stsdData.f15406b = new Format.Builder().m30503g(i4).m30504f(str6).m30522a(str5).m30485p(C).m30506f(C2).m30519b(f).m30493l(i5).m30520a(bArr).m30487o(i10).m30521a(list).m30526a(drmInitData2).m30531a();
        }
    }

    /* renamed from: a */
    public static void m29111a(ParsableByteArray parsableByteArray, int i, int i2, int i3, StsdData stsdData) {
        parsableByteArray.m25499f(i2 + 8 + 8);
        if (i == 1835365492) {
            parsableByteArray.m25484t();
            String t = parsableByteArray.m25484t();
            if (t != null) {
                stsdData.f15406b = new Format.Builder().m30503g(i3).m30504f(t).m30531a();
            }
        }
    }

    @Nullable
    /* renamed from: a */
    public static Pair<long[], long[]> m29122a(Atom.ContainerAtom containerAtom) {
        Atom.LeafAtom e = containerAtom.m29124e(1701606260);
        if (e == null) {
            return null;
        }
        ParsableByteArray parsableByteArray = e.f15394b;
        parsableByteArray.m25499f(8);
        int c = Atom.m29128c(parsableByteArray.m25494j());
        int A = parsableByteArray.m25520A();
        long[] jArr = new long[A];
        long[] jArr2 = new long[A];
        for (int i = 0; i < A; i++) {
            jArr[i] = c == 1 ? parsableByteArray.m25519B() : parsableByteArray.m25479y();
            jArr2[i] = c == 1 ? parsableByteArray.m25485s() : parsableByteArray.m25494j();
            if (parsableByteArray.m25483u() == 1) {
                parsableByteArray.m25497g(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014c  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m29112a(com.google.android.exoplayer2.util.ParsableByteArray r20, int r21, int r22, int r23, int r24, java.lang.String r25, boolean r26, @androidx.annotation.Nullable com.google.android.exoplayer2.drm.DrmInitData r27, com.google.android.exoplayer2.extractor.mp4.AtomParsers.StsdData r28, int r29) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 765
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.AtomParsers.m29112a(com.google.android.exoplayer2.util.ParsableByteArray, int, int, int, int, java.lang.String, boolean, com.google.android.exoplayer2.drm.DrmInitData, com.google.android.exoplayer2.extractor.mp4.AtomParsers$StsdData, int):void");
    }

    /* renamed from: a */
    public static int m29115a(ParsableByteArray parsableByteArray, int i, int i2) {
        int d = parsableByteArray.m25504d();
        while (d - i < i2) {
            parsableByteArray.m25499f(d);
            int j = parsableByteArray.m25494j();
            Assertions.m25709b(j > 0, "childAtomSize should be positive");
            if (parsableByteArray.m25494j() == 1702061171) {
                return d;
            }
            d += j;
        }
        return -1;
    }

    /* renamed from: a */
    public static Pair<String, byte[]> m29116a(ParsableByteArray parsableByteArray, int i) {
        parsableByteArray.m25499f(i + 8 + 4);
        parsableByteArray.m25497g(1);
        m29106b(parsableByteArray);
        parsableByteArray.m25497g(2);
        int w = parsableByteArray.m25481w();
        if ((w & 128) != 0) {
            parsableByteArray.m25497g(2);
        }
        if ((w & 64) != 0) {
            parsableByteArray.m25497g(parsableByteArray.m25518C());
        }
        if ((w & 32) != 0) {
            parsableByteArray.m25497g(2);
        }
        parsableByteArray.m25497g(1);
        m29106b(parsableByteArray);
        String a = MimeTypes.m25582a(parsableByteArray.m25481w());
        if ("audio/mpeg".equals(a) || "audio/vnd.dts".equals(a) || "audio/vnd.dts.hd".equals(a)) {
            return Pair.create(a, null);
        }
        parsableByteArray.m25497g(12);
        parsableByteArray.m25497g(1);
        int b = m29106b(parsableByteArray);
        byte[] bArr = new byte[b];
        parsableByteArray.m25509a(bArr, 0, b);
        return Pair.create(a, bArr);
    }

    @Nullable
    /* renamed from: a */
    public static TrackEncryptionBox m29110a(ParsableByteArray parsableByteArray, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            parsableByteArray.m25499f(i5);
            int j = parsableByteArray.m25494j();
            if (parsableByteArray.m25494j() == 1952804451) {
                int c = Atom.m29128c(parsableByteArray.m25494j());
                parsableByteArray.m25497g(1);
                if (c == 0) {
                    parsableByteArray.m25497g(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int w = parsableByteArray.m25481w();
                    i4 = (w & TbsListener.ErrorCode.TPATCH_VERSION_FAILED) >> 4;
                    i3 = w & 15;
                }
                boolean z = parsableByteArray.m25481w() == 1;
                int w2 = parsableByteArray.m25481w();
                byte[] bArr2 = new byte[16];
                parsableByteArray.m25509a(bArr2, 0, bArr2.length);
                if (z && w2 == 0) {
                    int w3 = parsableByteArray.m25481w();
                    bArr = new byte[w3];
                    parsableByteArray.m25509a(bArr, 0, w3);
                }
                return new TrackEncryptionBox(z, str, w2, bArr2, i4, i3, bArr);
            }
            i5 += j;
        }
    }

    /* renamed from: a */
    public static boolean m29108a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[Util.m25361a(4, 0, length)] && jArr[Util.m25361a(jArr.length - 4, 0, length)] < j3 && j3 <= j;
    }
}
