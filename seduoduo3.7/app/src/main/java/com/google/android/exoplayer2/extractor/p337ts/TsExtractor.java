package com.google.android.exoplayer2.extractor.p337ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.p337ts.TsPayloadReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import com.google.android.exoplayer2.util.Util;
import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p013c.p017b.p018a.p019a.p024e.p032h.C0889e;

/* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor */
/* loaded from: classes.dex */
public final class TsExtractor implements Extractor {

    /* renamed from: a */
    public static final ExtractorsFactory f15960a = C0889e.f6772a;

    /* renamed from: b */
    public final int f15961b;

    /* renamed from: c */
    public final int f15962c;

    /* renamed from: d */
    public final List<TimestampAdjuster> f15963d;

    /* renamed from: e */
    public final ParsableByteArray f15964e;

    /* renamed from: f */
    public final SparseIntArray f15965f;

    /* renamed from: g */
    public final TsPayloadReader.Factory f15966g;

    /* renamed from: h */
    public final SparseArray<TsPayloadReader> f15967h;

    /* renamed from: i */
    public final SparseBooleanArray f15968i;

    /* renamed from: j */
    public final SparseBooleanArray f15969j;

    /* renamed from: k */
    public final TsDurationReader f15970k;

    /* renamed from: l */
    public TsBinarySearchSeeker f15971l;

    /* renamed from: m */
    public ExtractorOutput f15972m;

    /* renamed from: n */
    public int f15973n;

    /* renamed from: o */
    public boolean f15974o;

    /* renamed from: p */
    public boolean f15975p;

    /* renamed from: q */
    public boolean f15976q;

    /* renamed from: r */
    public TsPayloadReader f15977r;

    /* renamed from: s */
    public int f15978s;

    /* renamed from: t */
    public int f15979t;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$Mode */
    /* loaded from: classes.dex */
    public @interface Mode {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$PatReader */
    /* loaded from: classes.dex */
    public class PatReader implements SectionPayloadReader {

        /* renamed from: a */
        public final ParsableBitArray f15980a = new ParsableBitArray(new byte[4]);

        public PatReader() {
        }

        @Override // com.google.android.exoplayer2.extractor.p337ts.SectionPayloadReader
        /* renamed from: a */
        public void mo28753a(ParsableByteArray parsableByteArray) {
            if (parsableByteArray.m25481w() == 0 && (parsableByteArray.m25481w() & 128) != 0) {
                parsableByteArray.m25497g(6);
                int a = parsableByteArray.m25516a() / 4;
                for (int i = 0; i < a; i++) {
                    parsableByteArray.m25512a(this.f15980a, 4);
                    int a2 = this.f15980a.m25538a(16);
                    this.f15980a.m25525d(3);
                    if (a2 == 0) {
                        this.f15980a.m25525d(13);
                    } else {
                        int a3 = this.f15980a.m25538a(13);
                        if (TsExtractor.this.f15967h.get(a3) == null) {
                            TsExtractor.this.f15967h.put(a3, new SectionReader(new PmtReader(a3)));
                            TsExtractor.m28761d(TsExtractor.this);
                        }
                    }
                }
                if (TsExtractor.this.f15961b != 2) {
                    TsExtractor.this.f15967h.remove(0);
                }
            }
        }

        @Override // com.google.android.exoplayer2.extractor.p337ts.SectionPayloadReader
        /* renamed from: a */
        public void mo28751a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }
    }

    public TsExtractor() {
        this(0);
    }

    /* renamed from: d */
    public static /* synthetic */ int m28761d(TsExtractor tsExtractor) {
        int i = tsExtractor.f15973n;
        tsExtractor.f15973n = i + 1;
        return i;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    public TsExtractor(int i) {
        this(1, i, 112800);
    }

    /* renamed from: c */
    public final void m28763c() {
        this.f15968i.clear();
        this.f15967h.clear();
        SparseArray<TsPayloadReader> a = this.f15966g.mo28747a();
        int size = a.size();
        for (int i = 0; i < size; i++) {
            this.f15967h.put(a.keyAt(i), a.valueAt(i));
        }
        this.f15967h.put(0, new SectionReader(new PatReader()));
        this.f15977r = null;
    }

    public TsExtractor(int i, int i2, int i3) {
        this(i, new TimestampAdjuster(0L), new DefaultTsPayloadReaderFactory(i2), i3);
    }

    /* renamed from: b */
    public static /* synthetic */ Extractor[] m28767b() {
        return new Extractor[]{new TsExtractor()};
    }

    public TsExtractor(int i, TimestampAdjuster timestampAdjuster, TsPayloadReader.Factory factory) {
        this(i, timestampAdjuster, factory, 112800);
    }

    /* renamed from: b */
    public final boolean m28766b(ExtractorInput extractorInput) throws IOException {
        byte[] c = this.f15964e.m25506c();
        if (9400 - this.f15964e.m25504d() < 188) {
            int a = this.f15964e.m25516a();
            if (a > 0) {
                System.arraycopy(c, this.f15964e.m25504d(), c, 0, a);
            }
            this.f15964e.m25510a(c, a);
        }
        while (this.f15964e.m25516a() < 188) {
            int e = this.f15964e.m25502e();
            int read = extractorInput.read(c, e, 9400 - e);
            if (read == -1) {
                return false;
            }
            this.f15964e.m25501e(e + read);
        }
        return true;
    }

    public TsExtractor(int i, TimestampAdjuster timestampAdjuster, TsPayloadReader.Factory factory, int i2) {
        Assertions.m25717a(factory);
        this.f15966g = factory;
        this.f15962c = i2;
        this.f15961b = i;
        if (i == 1 || i == 2) {
            this.f15963d = Collections.singletonList(timestampAdjuster);
        } else {
            this.f15963d = new ArrayList();
            this.f15963d.add(timestampAdjuster);
        }
        this.f15964e = new ParsableByteArray(new byte[9400], 0);
        this.f15968i = new SparseBooleanArray();
        this.f15969j = new SparseBooleanArray();
        this.f15967h = new SparseArray<>();
        this.f15965f = new SparseIntArray();
        this.f15970k = new TsDurationReader(i2);
        this.f15979t = -1;
        m28763c();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public boolean mo27316a(ExtractorInput extractorInput) throws IOException {
        boolean z;
        byte[] c = this.f15964e.m25506c();
        extractorInput.mo29322b(c, 0, 940);
        for (int i = 0; i < 188; i++) {
            int i2 = 0;
            while (true) {
                if (i2 >= 5) {
                    z = true;
                    break;
                } else if (c[(i2 * 188) + i] != 71) {
                    z = false;
                    break;
                } else {
                    i2++;
                }
            }
            if (z) {
                extractorInput.mo29320c(i);
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27314a(ExtractorOutput extractorOutput) {
        this.f15972m = extractorOutput;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public void mo27317a(long j, long j2) {
        TsBinarySearchSeeker tsBinarySearchSeeker;
        Assertions.m25710b(this.f15961b != 2);
        int size = this.f15963d.size();
        for (int i = 0; i < size; i++) {
            TimestampAdjuster timestampAdjuster = this.f15963d.get(i);
            if ((timestampAdjuster.m25378c() == -9223372036854775807L) || !(timestampAdjuster.m25378c() == 0 || timestampAdjuster.m25383a() == j2)) {
                timestampAdjuster.m25376d(j2);
            }
        }
        if (!(j2 == 0 || (tsBinarySearchSeeker = this.f15971l) == null)) {
            tsBinarySearchSeeker.m29412b(j2);
        }
        this.f15964e.m25503d(0);
        this.f15965f.clear();
        for (int i2 = 0; i2 < this.f15967h.size(); i2++) {
            this.f15967h.valueAt(i2).mo28750a();
        }
        this.f15978s = 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    /* renamed from: a */
    public int mo27315a(ExtractorInput extractorInput, PositionHolder positionHolder) throws IOException {
        long length = extractorInput.getLength();
        if (this.f15974o) {
            if (((length == -1 || this.f15961b == 2) ? false : true) && !this.f15970k.m28776c()) {
                return this.f15970k.m28781a(extractorInput, positionHolder, this.f15979t);
            }
            m28772a(length);
            if (this.f15976q) {
                this.f15976q = false;
                mo27317a(0L, 0L);
                if (extractorInput.getPosition() != 0) {
                    positionHolder.f15088a = 0L;
                    return 1;
                }
            }
            TsBinarySearchSeeker tsBinarySearchSeeker = this.f15971l;
            if (tsBinarySearchSeeker != null && tsBinarySearchSeeker.m29413b()) {
                return this.f15971l.m29415a(extractorInput, positionHolder);
            }
        }
        if (!m28766b(extractorInput)) {
            return -1;
        }
        int a = m28774a();
        int e = this.f15964e.m25502e();
        if (a > e) {
            return 0;
        }
        int j = this.f15964e.m25494j();
        if ((8388608 & j) != 0) {
            this.f15964e.m25499f(a);
            return 0;
        }
        int i = ((4194304 & j) != 0 ? 1 : 0) | 0;
        int i2 = (2096896 & j) >> 8;
        boolean z = (j & 32) != 0;
        TsPayloadReader tsPayloadReader = (j & 16) != 0 ? this.f15967h.get(i2) : null;
        if (tsPayloadReader == null) {
            this.f15964e.m25499f(a);
            return 0;
        }
        if (this.f15961b != 2) {
            int i3 = j & 15;
            int i4 = this.f15965f.get(i2, i3 - 1);
            this.f15965f.put(i2, i3);
            if (i4 == i3) {
                this.f15964e.m25499f(a);
                return 0;
            } else if (i3 != ((i4 + 1) & 15)) {
                tsPayloadReader.mo28750a();
            }
        }
        if (z) {
            int w = this.f15964e.m25481w();
            i |= (this.f15964e.m25481w() & 64) != 0 ? 2 : 0;
            this.f15964e.m25497g(w - 1);
        }
        boolean z2 = this.f15974o;
        if (m28773a(i2)) {
            this.f15964e.m25501e(a);
            tsPayloadReader.mo28749a(this.f15964e, i);
            this.f15964e.m25501e(e);
        }
        if (this.f15961b != 2 && !z2 && this.f15974o && length != -1) {
            this.f15976q = true;
        }
        this.f15964e.m25499f(a);
        return 0;
    }

    /* renamed from: com.google.android.exoplayer2.extractor.ts.TsExtractor$PmtReader */
    /* loaded from: classes.dex */
    private class PmtReader implements SectionPayloadReader {

        /* renamed from: a */
        public final ParsableBitArray f15981a = new ParsableBitArray(new byte[5]);

        /* renamed from: b */
        public final SparseArray<TsPayloadReader> f15982b = new SparseArray<>();

        /* renamed from: c */
        public final SparseIntArray f15983c = new SparseIntArray();

        /* renamed from: d */
        public final int f15984d;

        public PmtReader(int i) {
            this.f15984d = i;
        }

        @Override // com.google.android.exoplayer2.extractor.p337ts.SectionPayloadReader
        /* renamed from: a */
        public void mo28753a(ParsableByteArray parsableByteArray) {
            TimestampAdjuster timestampAdjuster;
            if (parsableByteArray.m25481w() == 2) {
                if (TsExtractor.this.f15961b == 1 || TsExtractor.this.f15961b == 2 || TsExtractor.this.f15973n == 1) {
                    timestampAdjuster = (TimestampAdjuster) TsExtractor.this.f15963d.get(0);
                } else {
                    timestampAdjuster = new TimestampAdjuster(((TimestampAdjuster) TsExtractor.this.f15963d.get(0)).m25383a());
                    TsExtractor.this.f15963d.add(timestampAdjuster);
                }
                if ((parsableByteArray.m25481w() & 128) != 0) {
                    parsableByteArray.m25497g(1);
                    int C = parsableByteArray.m25518C();
                    int i = 3;
                    parsableByteArray.m25497g(3);
                    parsableByteArray.m25512a(this.f15981a, 2);
                    this.f15981a.m25525d(3);
                    int i2 = 13;
                    TsExtractor.this.f15979t = this.f15981a.m25538a(13);
                    parsableByteArray.m25512a(this.f15981a, 2);
                    int i3 = 4;
                    this.f15981a.m25525d(4);
                    parsableByteArray.m25497g(this.f15981a.m25538a(12));
                    if (TsExtractor.this.f15961b == 2 && TsExtractor.this.f15977r == null) {
                        TsPayloadReader.EsInfo esInfo = new TsPayloadReader.EsInfo(21, null, null, Util.f19582f);
                        TsExtractor tsExtractor = TsExtractor.this;
                        tsExtractor.f15977r = tsExtractor.f15966g.mo28746a(21, esInfo);
                        TsExtractor.this.f15977r.mo28748a(timestampAdjuster, TsExtractor.this.f15972m, new TsPayloadReader.TrackIdGenerator(C, 21, 8192));
                    }
                    this.f15982b.clear();
                    this.f15983c.clear();
                    int a = parsableByteArray.m25516a();
                    while (a > 0) {
                        parsableByteArray.m25512a(this.f15981a, 5);
                        int a2 = this.f15981a.m25538a(8);
                        this.f15981a.m25525d(i);
                        int a3 = this.f15981a.m25538a(i2);
                        this.f15981a.m25525d(i3);
                        int a4 = this.f15981a.m25538a(12);
                        TsPayloadReader.EsInfo a5 = m28752a(parsableByteArray, a4);
                        if (a2 == 6 || a2 == 5) {
                            a2 = a5.f15988a;
                        }
                        a -= a4 + 5;
                        int i4 = TsExtractor.this.f15961b == 2 ? a2 : a3;
                        if (!TsExtractor.this.f15968i.get(i4)) {
                            TsPayloadReader a6 = (TsExtractor.this.f15961b == 2 && a2 == 21) ? TsExtractor.this.f15977r : TsExtractor.this.f15966g.mo28746a(a2, a5);
                            if (TsExtractor.this.f15961b != 2 || a3 < this.f15983c.get(i4, 8192)) {
                                this.f15983c.put(i4, a3);
                                this.f15982b.put(i4, a6);
                            }
                        }
                        i = 3;
                        i3 = 4;
                        i2 = 13;
                    }
                    int size = this.f15983c.size();
                    for (int i5 = 0; i5 < size; i5++) {
                        int keyAt = this.f15983c.keyAt(i5);
                        int valueAt = this.f15983c.valueAt(i5);
                        TsExtractor.this.f15968i.put(keyAt, true);
                        TsExtractor.this.f15969j.put(valueAt, true);
                        TsPayloadReader valueAt2 = this.f15982b.valueAt(i5);
                        if (valueAt2 != null) {
                            if (valueAt2 != TsExtractor.this.f15977r) {
                                valueAt2.mo28748a(timestampAdjuster, TsExtractor.this.f15972m, new TsPayloadReader.TrackIdGenerator(C, keyAt, 8192));
                            }
                            TsExtractor.this.f15967h.put(valueAt, valueAt2);
                        }
                    }
                    if (TsExtractor.this.f15961b != 2) {
                        int i6 = 0;
                        TsExtractor.this.f15967h.remove(this.f15984d);
                        TsExtractor tsExtractor2 = TsExtractor.this;
                        if (tsExtractor2.f15961b != 1) {
                            i6 = TsExtractor.this.f15973n - 1;
                        }
                        tsExtractor2.f15973n = i6;
                        if (TsExtractor.this.f15973n == 0) {
                            TsExtractor.this.f15972m.mo27186a();
                            TsExtractor.this.f15974o = true;
                        }
                    } else if (!TsExtractor.this.f15974o) {
                        TsExtractor.this.f15972m.mo27186a();
                        TsExtractor.this.f15973n = 0;
                        TsExtractor.this.f15974o = true;
                    }
                }
            }
        }

        @Override // com.google.android.exoplayer2.extractor.p337ts.SectionPayloadReader
        /* renamed from: a */
        public void mo28751a(TimestampAdjuster timestampAdjuster, ExtractorOutput extractorOutput, TsPayloadReader.TrackIdGenerator trackIdGenerator) {
        }

        /* renamed from: a */
        public final TsPayloadReader.EsInfo m28752a(ParsableByteArray parsableByteArray, int i) {
            int d = parsableByteArray.m25504d();
            int i2 = i + d;
            String str = null;
            int i3 = -1;
            ArrayList arrayList = null;
            while (parsableByteArray.m25504d() < i2) {
                int w = parsableByteArray.m25481w();
                int d2 = parsableByteArray.m25504d() + parsableByteArray.m25481w();
                if (d2 > i2) {
                    break;
                } else if (w == 5) {
                    long y = parsableByteArray.m25479y();
                    if (y != 1094921523) {
                        if (y != 1161904947) {
                            if (y != 1094921524) {
                                if (y == 1212503619) {
                                    i3 = 36;
                                }
                                parsableByteArray.m25497g(d2 - parsableByteArray.m25504d());
                            }
                            i3 = TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2;
                            parsableByteArray.m25497g(d2 - parsableByteArray.m25504d());
                        }
                        i3 = 135;
                        parsableByteArray.m25497g(d2 - parsableByteArray.m25504d());
                    }
                    i3 = 129;
                    parsableByteArray.m25497g(d2 - parsableByteArray.m25504d());
                } else {
                    if (w != 106) {
                        if (w != 122) {
                            if (w == 127) {
                                if (parsableByteArray.m25481w() != 21) {
                                }
                                i3 = TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2;
                            } else if (w == 123) {
                                i3 = 138;
                            } else if (w == 10) {
                                str = parsableByteArray.m25505c(3).trim();
                            } else if (w == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (parsableByteArray.m25504d() < d2) {
                                    String trim = parsableByteArray.m25505c(3).trim();
                                    int w2 = parsableByteArray.m25481w();
                                    byte[] bArr = new byte[4];
                                    parsableByteArray.m25509a(bArr, 0, 4);
                                    arrayList2.add(new TsPayloadReader.DvbSubtitleInfo(trim, w2, bArr));
                                }
                                arrayList = arrayList2;
                                i3 = 89;
                            } else if (w == 111) {
                                i3 = 257;
                            }
                            parsableByteArray.m25497g(d2 - parsableByteArray.m25504d());
                        }
                        i3 = 135;
                        parsableByteArray.m25497g(d2 - parsableByteArray.m25504d());
                    }
                    i3 = 129;
                    parsableByteArray.m25497g(d2 - parsableByteArray.m25504d());
                }
            }
            parsableByteArray.m25499f(i2);
            return new TsPayloadReader.EsInfo(i3, str, arrayList, Arrays.copyOfRange(parsableByteArray.m25506c(), d, i2));
        }
    }

    /* renamed from: a */
    public final void m28772a(long j) {
        if (!this.f15975p) {
            this.f15975p = true;
            if (this.f15970k.m28783a() != -9223372036854775807L) {
                this.f15971l = new TsBinarySearchSeeker(this.f15970k.m28779b(), this.f15970k.m28783a(), j, this.f15979t, this.f15962c);
                this.f15972m.mo27182a(this.f15971l.m29419a());
                return;
            }
            this.f15972m.mo27182a(new SeekMap.Unseekable(this.f15970k.m28783a()));
        }
    }

    /* renamed from: a */
    public final int m28774a() throws ParserException {
        int d = this.f15964e.m25504d();
        int e = this.f15964e.m25502e();
        int a = TsUtil.m28739a(this.f15964e.m25506c(), d, e);
        this.f15964e.m25499f(a);
        int i = a + 188;
        if (i > e) {
            this.f15978s += a - d;
            if (this.f15961b == 2 && this.f15978s > 376) {
                throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.f15978s = 0;
        }
        return i;
    }

    /* renamed from: a */
    public final boolean m28773a(int i) {
        return this.f15961b == 2 || this.f15974o || !this.f15969j.get(i, false);
    }
}
