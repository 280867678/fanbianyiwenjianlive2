package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.C2423C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.FixedSampleSizeRechunker;
import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.C7427n;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AtomParsers {

    /* renamed from: a */
    private static final String f16453a = "AtomParsers";

    /* renamed from: b */
    private static final int f16454b = C2855ab.m22906h("vide");

    /* renamed from: c */
    private static final int f16455c = C2855ab.m22906h("soun");

    /* renamed from: d */
    private static final int f16456d = C2855ab.m22906h("text");

    /* renamed from: e */
    private static final int f16457e = C2855ab.m22906h("sbtl");

    /* renamed from: f */
    private static final int f16458f = C2855ab.m22906h("subt");

    /* renamed from: g */
    private static final int f16459g = C2855ab.m22906h("clcp");

    /* renamed from: h */
    private static final int f16460h = C2855ab.m22906h("meta");

    /* renamed from: i */
    private static final int f16461i = 3;

    /* loaded from: classes.dex */
    public static final class UnhandledEditListException extends ParserException {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$b */
    /* loaded from: classes.dex */
    private interface AbstractC2531b {
        /* renamed from: a */
        int mo25589a();

        /* renamed from: b */
        int mo25588b();

        /* renamed from: c */
        boolean mo25587c();
    }

    /* renamed from: a */
    public static Track m25611a(Atom.C2541a aVar, Atom.C2542b bVar, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long j2;
        Atom.C2542b bVar2;
        long[] jArr;
        long[] jArr2;
        Atom.C2541a e = aVar.m25515e(Atom.f16600J);
        int c = m25597c(e.m25516d(Atom.f16614X).f16693aV);
        if (c == -1) {
            return null;
        }
        C2535f b = m25600b(aVar.m25516d(Atom.f16610T).f16693aV);
        if (j == C2423C.f15137b) {
            j2 = b.f16485b;
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long a = m25609a(bVar2.f16693aV);
        long d = j2 == C2423C.f15137b ? -9223372036854775807L : C2855ab.m22916d(j2, 1000000L, a);
        Atom.C2541a e2 = e.m25515e(Atom.f16601K).m25515e(Atom.f16602L);
        Pair<Long, String> d2 = m25594d(e.m25516d(Atom.f16613W).f16693aV);
        C2532c a2 = m25602a(e2.m25516d(Atom.f16615Y).f16693aV, b.f16484a, b.f16486c, (String) d2.second, drmInitData, z2);
        if (!z) {
            Pair<long[], long[]> a3 = m25612a(aVar.m25515e(Atom.f16611U));
            jArr2 = (long[]) a3.first;
            jArr = (long[]) a3.second;
        } else {
            jArr2 = null;
            jArr = null;
        }
        if (a2.f16473c == null) {
            return null;
        }
        return new Track(b.f16484a, c, ((Long) d2.first).longValue(), a, d, a2.f16473c, a2.f16475e, a2.f16472b, a2.f16474d, jArr2, jArr);
    }

    /* renamed from: a */
    public static TrackSampleTable m25613a(Track track, Atom.C2541a aVar, GaplessInfoHolder iVar) throws ParserException {
        AbstractC2531b bVar;
        boolean z;
        int i;
        int i2;
        long j;
        int[] iArr;
        long[] jArr;
        int[] iArr2;
        int i3;
        long[] jArr2;
        long j2;
        int i4;
        int[] iArr3;
        Track track2 = track;
        Atom.C2542b d = aVar.m25516d(Atom.f16659av);
        if (d != null) {
            bVar = new C2533d(d);
        } else {
            Atom.C2542b d2 = aVar.m25516d(Atom.f16660aw);
            if (d2 != null) {
                bVar = new C2534e(d2);
            } else {
                throw new ParserException("Track has no sample table size information");
            }
        }
        int a = bVar.mo25589a();
        if (a == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], C2423C.f15137b);
        }
        Atom.C2542b d3 = aVar.m25516d(Atom.f16661ax);
        if (d3 == null) {
            d3 = aVar.m25516d(Atom.f16662ay);
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray qVar = d3.f16693aV;
        ParsableByteArray qVar2 = aVar.m25516d(Atom.f16658au).f16693aV;
        ParsableByteArray qVar3 = aVar.m25516d(Atom.f16655ar).f16693aV;
        Atom.C2542b d4 = aVar.m25516d(Atom.f16656as);
        ParsableByteArray qVar4 = d4 != null ? d4.f16693aV : null;
        Atom.C2542b d5 = aVar.m25516d(Atom.f16657at);
        ParsableByteArray qVar5 = d5 != null ? d5.f16693aV : null;
        C2530a aVar2 = new C2530a(qVar2, qVar, z);
        qVar3.m22775c(12);
        int y = qVar3.m22750y() - 1;
        int y2 = qVar3.m22750y();
        int y3 = qVar3.m22750y();
        if (qVar5 != null) {
            qVar5.m22775c(12);
            i = qVar5.m22750y();
        } else {
            i = 0;
        }
        int i5 = -1;
        if (qVar4 != null) {
            qVar4.m22775c(12);
            i2 = qVar4.m22750y();
            if (i2 > 0) {
                i5 = qVar4.m22750y() - 1;
            } else {
                qVar4 = null;
            }
        } else {
            i2 = 0;
        }
        long j3 = 0;
        if (!(bVar.mo25587c() && MimeTypes.f20475w.equals(track2.f16585h.f15213h) && y == 0 && i == 0 && i2 == 0)) {
            long[] jArr3 = new long[a];
            int[] iArr4 = new int[a];
            long[] jArr4 = new long[a];
            int[] iArr5 = new int[a];
            int i6 = y;
            int i7 = y2;
            int i8 = y3;
            int i9 = i;
            long j4 = 0;
            long j5 = 0;
            int i10 = 0;
            int i11 = 0;
            int i12 = 0;
            int i13 = 0;
            int i14 = i2;
            int i15 = 0;
            while (i11 < a) {
                int i16 = i15;
                while (i16 == 0) {
                    Assertions.m22985b(aVar2.m25590a());
                    j5 = aVar2.f16465d;
                    i16 = aVar2.f16464c;
                    i14 = i14;
                    i8 = i8;
                }
                i14 = i14;
                if (qVar5 != null) {
                    while (i12 == 0 && i9 > 0) {
                        i12 = qVar5.m22750y();
                        i13 = qVar5.m22756s();
                        i9--;
                    }
                    i12--;
                } else {
                    i13 = i13;
                }
                jArr3[i11] = j5;
                iArr4[i11] = bVar.mo25588b();
                if (iArr4[i11] > i10) {
                    i10 = iArr4[i11];
                    bVar = bVar;
                    jArr3 = jArr3;
                } else {
                    bVar = bVar;
                    jArr3 = jArr3;
                }
                jArr4[i11] = i13 + j4;
                iArr5[i11] = qVar4 == null ? 1 : 0;
                if (i11 == i5) {
                    iArr5[i11] = 1;
                    int i17 = i14 - 1;
                    if (i17 > 0) {
                        i5 = qVar4.m22750y() - 1;
                        i14 = i17;
                        i8 = i8;
                    } else {
                        i5 = i5;
                        i14 = i17;
                        i8 = i8;
                    }
                } else {
                    i5 = i5;
                    i8 = i8;
                }
                j4 += i8;
                i7--;
                if (i7 == 0) {
                    i6 = i6;
                    if (i6 > 0) {
                        i6--;
                        i7 = qVar3.m22750y();
                        i8 = qVar3.m22756s();
                        j5 += iArr4[i11];
                        i15 = i16 - 1;
                        i11++;
                        i13 = i13;
                    }
                } else {
                    i6 = i6;
                }
                j5 += iArr4[i11];
                i15 = i16 - 1;
                i11++;
                i13 = i13;
            }
            j = j4 + i13;
            Assertions.m22987a(i12 == 0);
            while (i9 > 0) {
                Assertions.m22987a(qVar5.m22750y() == 0);
                qVar5.m22756s();
                i9--;
            }
            if (i14 == 0 && i7 == 0 && i15 == 0 && i6 == 0) {
                i3 = i10;
                track2 = track;
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("Inconsistent stbl box for track ");
                i3 = i10;
                track2 = track;
                sb.append(track2.f16580c);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(i14);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i7);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i15);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i6);
                Log.w(f16453a, sb.toString());
            }
            iArr2 = iArr4;
            jArr2 = jArr3;
            iArr = iArr5;
            jArr = jArr4;
        } else {
            long[] jArr5 = new long[aVar2.f16462a];
            int[] iArr6 = new int[aVar2.f16462a];
            while (aVar2.m25590a()) {
                jArr5[aVar2.f16463b] = aVar2.f16465d;
                iArr6[aVar2.f16463b] = aVar2.f16464c;
            }
            FixedSampleSizeRechunker.C2544a a2 = FixedSampleSizeRechunker.m25513a(C2855ab.m22934b(track2.f16585h.f15228w, track2.f16585h.f15226u), jArr5, iArr6, y3);
            jArr2 = a2.f16699a;
            int[] iArr7 = a2.f16700b;
            int i18 = a2.f16701c;
            jArr = a2.f16702d;
            iArr = a2.f16703e;
            j = a2.f16704f;
            iArr2 = iArr7;
            i3 = i18;
        }
        long d6 = C2855ab.m22916d(j, 1000000L, track2.f16582e);
        if (track2.f16587j == null || iVar.m25689a()) {
            C2855ab.m22940a(jArr, 1000000L, track2.f16582e);
            return new TrackSampleTable(track, jArr2, iArr2, i3, jArr, iArr, d6);
        }
        if (track2.f16587j.length == 1 && track2.f16581d == 1 && jArr.length >= 2) {
            long j6 = track2.f16588k[0];
            long d7 = j6 + C2855ab.m22916d(track2.f16587j[0], track2.f16582e, track2.f16583f);
            if (m25601a(jArr, j, j6, d7)) {
                long j7 = j - d7;
                long d8 = C2855ab.m22916d(j6 - jArr[0], track2.f16585h.f15227v, track2.f16582e);
                j2 = j;
                long d9 = C2855ab.m22916d(j7, track2.f16585h.f15227v, track2.f16582e);
                if (!(d8 == 0 && d9 == 0) && d8 <= 2147483647L && d9 <= 2147483647L) {
                    iVar.f16109b = (int) d8;
                    iVar.f16110c = (int) d9;
                    C2855ab.m22940a(jArr, 1000000L, track2.f16582e);
                    return new TrackSampleTable(track, jArr2, iArr2, i3, jArr, iArr, d6);
                }
            } else {
                j2 = j;
            }
        } else {
            j2 = j;
        }
        if (track2.f16587j.length == 1 && track2.f16587j[0] == 0) {
            long j8 = track2.f16588k[0];
            for (int i19 = 0; i19 < jArr.length; i19++) {
                jArr[i19] = C2855ab.m22916d(jArr[i19] - j8, 1000000L, track2.f16582e);
            }
            return new TrackSampleTable(track, jArr2, iArr2, i3, jArr, iArr, C2855ab.m22916d(j2 - j8, 1000000L, track2.f16582e));
        }
        boolean z2 = track2.f16581d == 1;
        int i20 = 0;
        boolean z3 = false;
        int i21 = 0;
        int i22 = 0;
        while (i20 < track2.f16587j.length) {
            long j9 = track2.f16588k[i20];
            if (j9 != -1) {
                iArr2 = iArr2;
                long d10 = C2855ab.m22916d(track2.f16587j[i20], track2.f16582e, track2.f16583f);
                int b = C2855ab.m22923b(jArr, j9, true, true);
                int b2 = C2855ab.m22923b(jArr, j9 + d10, z2, false);
                i21 += b2 - b;
                z3 = (i22 != b) | z3;
                i22 = b2;
            } else {
                iArr2 = iArr2;
            }
            i20++;
            i3 = i3;
        }
        int[] iArr8 = iArr2;
        boolean z4 = (i21 != a) | z3;
        long[] jArr6 = z4 ? new long[i21] : jArr2;
        int[] iArr9 = z4 ? new int[i21] : iArr8;
        int i23 = z4 ? 0 : i3;
        int[] iArr10 = z4 ? new int[i21] : iArr;
        long[] jArr7 = new long[i21];
        int i24 = 0;
        int i25 = 0;
        while (i24 < track2.f16587j.length) {
            long j10 = track2.f16588k[i24];
            long j11 = track2.f16587j[i24];
            if (j10 != -1) {
                jArr7 = jArr7;
                i4 = i24;
                int b3 = C2855ab.m22923b(jArr, j10, true, true);
                int b4 = C2855ab.m22923b(jArr, C2855ab.m22916d(j11, track2.f16582e, track2.f16583f) + j10, z2, false);
                if (z4) {
                    int i26 = b4 - b3;
                    System.arraycopy(jArr2, b3, jArr6, i25, i26);
                    iArr8 = iArr8;
                    System.arraycopy(iArr8, b3, iArr9, i25, i26);
                    iArr3 = iArr;
                    System.arraycopy(iArr3, b3, iArr10, i25, i26);
                } else {
                    iArr8 = iArr8;
                    iArr3 = iArr;
                }
                if (b3 < b4 && (iArr10[i25] & 1) == 0) {
                    Log.w(f16453a, "Ignoring edit list: edit does not start with a sync sample.");
                    throw new UnhandledEditListException();
                }
                int i27 = i23;
                while (b3 < b4) {
                    jArr7[i25] = C2855ab.m22916d(j3, 1000000L, track2.f16583f) + C2855ab.m22916d(jArr[b3] - j10, 1000000L, track2.f16582e);
                    if (z4 && iArr9[i25] > i27) {
                        i27 = iArr8[b3];
                    }
                    i25++;
                    b3++;
                    iArr10 = iArr10;
                    j10 = j10;
                    iArr3 = iArr3;
                }
                iArr10 = iArr10;
                iArr = iArr3;
                i23 = i27;
            } else {
                iArr8 = iArr8;
                iArr = iArr;
                i4 = i24;
                iArr10 = iArr10;
                jArr7 = jArr7;
            }
            j3 += j11;
            i24 = i4 + 1;
        }
        return new TrackSampleTable(track, jArr6, iArr9, i23, jArr7, iArr10, C2855ab.m22916d(j3, 1000000L, track2.f16582e));
    }

    /* renamed from: a */
    public static Metadata m25610a(Atom.C2542b bVar, boolean z) {
        if (z) {
            return null;
        }
        ParsableByteArray qVar = bVar.f16693aV;
        qVar.m22775c(8);
        while (qVar.m22778b() >= 8) {
            int d = qVar.m22774d();
            int s = qVar.m22756s();
            if (qVar.m22756s() == Atom.f16624aG) {
                qVar.m22775c(d);
                return m25608a(qVar, d + s);
            }
            qVar.m22773d(s - 8);
        }
        return null;
    }

    /* renamed from: a */
    private static Metadata m25608a(ParsableByteArray qVar, int i) {
        qVar.m22773d(12);
        while (qVar.m22774d() < i) {
            int d = qVar.m22774d();
            int s = qVar.m22756s();
            if (qVar.m22756s() == Atom.f16625aH) {
                qVar.m22775c(d);
                return m25599b(qVar, d + s);
            }
            qVar.m22773d(s - 8);
        }
        return null;
    }

    /* renamed from: b */
    private static Metadata m25599b(ParsableByteArray qVar, int i) {
        qVar.m22773d(8);
        ArrayList arrayList = new ArrayList();
        while (qVar.m22774d() < i) {
            Metadata.Entry a = MetadataUtil.m25509a(qVar);
            if (a != null) {
                arrayList.add(a);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    /* renamed from: a */
    private static long m25609a(ParsableByteArray qVar) {
        int i = 8;
        qVar.m22775c(8);
        if (Atom.m25521a(qVar.m22756s()) != 0) {
            i = 16;
        }
        qVar.m22773d(i);
        return qVar.m22758q();
    }

    /* renamed from: b */
    private static C2535f m25600b(ParsableByteArray qVar) {
        boolean z;
        int i = 8;
        qVar.m22775c(8);
        int a = Atom.m25521a(qVar.m22756s());
        qVar.m22773d(a == 0 ? 8 : 16);
        int s = qVar.m22756s();
        qVar.m22773d(4);
        int d = qVar.m22774d();
        if (a == 0) {
            i = 4;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (qVar.f20508a[d + i3] != -1) {
                z = false;
                break;
            } else {
                i3++;
            }
        }
        long j = C2423C.f15137b;
        if (z) {
            qVar.m22773d(i);
        } else {
            long q = a == 0 ? qVar.m22758q() : qVar.m22791A();
            if (q != 0) {
                j = q;
            }
        }
        qVar.m22773d(16);
        int s2 = qVar.m22756s();
        int s3 = qVar.m22756s();
        qVar.m22773d(4);
        int s4 = qVar.m22756s();
        int s5 = qVar.m22756s();
        if (s2 == 0 && s3 == 65536 && s4 == -65536 && s5 == 0) {
            i2 = 90;
        } else if (s2 == 0 && s3 == -65536 && s4 == 65536 && s5 == 0) {
            i2 = 270;
        } else if (s2 == -65536 && s3 == 0 && s4 == 0 && s5 == -65536) {
            i2 = 180;
        }
        return new C2535f(s, j, i2);
    }

    /* renamed from: c */
    private static int m25597c(ParsableByteArray qVar) {
        qVar.m22775c(16);
        int s = qVar.m22756s();
        if (s == f16455c) {
            return 1;
        }
        if (s == f16454b) {
            return 2;
        }
        if (s == f16456d || s == f16457e || s == f16458f || s == f16459g) {
            return 3;
        }
        return s == f16460h ? 4 : -1;
    }

    /* renamed from: d */
    private static Pair<Long, String> m25594d(ParsableByteArray qVar) {
        int i = 8;
        qVar.m22775c(8);
        int a = Atom.m25521a(qVar.m22756s());
        qVar.m22773d(a == 0 ? 8 : 16);
        long q = qVar.m22758q();
        if (a == 0) {
            i = 4;
        }
        qVar.m22773d(i);
        int i2 = qVar.m22766i();
        return Pair.create(Long.valueOf(q), "" + ((char) (((i2 >> 10) & 31) + 96)) + ((char) (((i2 >> 5) & 31) + 96)) + ((char) ((i2 & 31) + 96)));
    }

    /* renamed from: a */
    private static C2532c m25602a(ParsableByteArray qVar, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        qVar.m22775c(12);
        int s = qVar.m22756s();
        C2532c cVar = new C2532c(s);
        for (int i3 = 0; i3 < s; i3++) {
            int d = qVar.m22774d();
            int s2 = qVar.m22756s();
            Assertions.m22986a(s2 > 0, "childAtomSize should be positive");
            int s3 = qVar.m22756s();
            if (s3 == Atom.f16669g || s3 == Atom.f16670h || s3 == Atom.f16642ae || s3 == Atom.f16654aq || s3 == Atom.f16671i || s3 == Atom.f16672j || s3 == Atom.f16673k || s3 == Atom.f16633aP || s3 == Atom.f16634aQ) {
                m25606a(qVar, s3, d, s2, i, i2, drmInitData, cVar, i3);
            } else if (s3 == Atom.f16676n || s3 == Atom.f16643af || s3 == Atom.f16681s || s3 == Atom.f16683u || s3 == Atom.f16685w || s3 == Atom.f16688z || s3 == Atom.f16686x || s3 == Atom.f16687y || s3 == Atom.f16621aD || s3 == Atom.f16622aE || s3 == Atom.f16679q || s3 == Atom.f16680r || s3 == Atom.f16677o || s3 == Atom.f16637aT) {
                m25604a(qVar, s3, d, s2, i, str, z, drmInitData, cVar, i3);
            } else if (s3 == Atom.f16652ao || s3 == Atom.f16663az || s3 == Atom.f16618aA || s3 == Atom.f16619aB || s3 == Atom.f16620aC) {
                m25605a(qVar, s3, d, s2, i, str, cVar);
            } else if (s3 == Atom.f16636aS) {
                cVar.f16473c = Format.m26360a(Integer.toString(i), MimeTypes.f20449ah, (String) null, -1, (DrmInitData) null);
            }
            qVar.m22775c(d + s2);
        }
        return cVar;
    }

    /* renamed from: a */
    private static void m25605a(ParsableByteArray qVar, int i, int i2, int i3, int i4, String str, C2532c cVar) throws ParserException {
        List list;
        long j;
        String str2;
        qVar.m22775c(i2 + 8 + 8);
        if (i == Atom.f16652ao) {
            str2 = MimeTypes.f20440Z;
            list = null;
            j = Long.MAX_VALUE;
        } else if (i == Atom.f16663az) {
            str2 = MimeTypes.f20442aa;
            int i5 = (i3 - 8) - 8;
            byte[] bArr = new byte[i5];
            qVar.m22779a(bArr, 0, i5);
            list = Collections.singletonList(bArr);
            j = Long.MAX_VALUE;
        } else if (i == Atom.f16618aA) {
            str2 = MimeTypes.f20443ab;
            list = null;
            j = Long.MAX_VALUE;
        } else if (i == Atom.f16619aB) {
            str2 = MimeTypes.f20440Z;
            j = 0;
            list = null;
        } else if (i == Atom.f16620aC) {
            str2 = MimeTypes.f20444ac;
            cVar.f16475e = 1;
            list = null;
            j = Long.MAX_VALUE;
        } else {
            throw new IllegalStateException();
        }
        cVar.f16473c = Format.m26363a(Integer.toString(i4), str2, (String) null, -1, 0, str, -1, (DrmInitData) null, j, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x014c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m25606a(com.google.android.exoplayer2.util.ParsableByteArray r21, int r22, int r23, int r24, int r25, int r26, com.google.android.exoplayer2.drm.DrmInitData r27, com.google.android.exoplayer2.extractor.mp4.AtomParsers.C2532c r28, int r29) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.AtomParsers.m25606a(com.google.android.exoplayer2.util.q, int, int, int, int, int, com.google.android.exoplayer2.drm.DrmInitData, com.google.android.exoplayer2.extractor.mp4.AtomParsers$c, int):void");
    }

    /* renamed from: a */
    private static Pair<long[], long[]> m25612a(Atom.C2541a aVar) {
        Atom.C2542b d;
        if (aVar == null || (d = aVar.m25516d(Atom.f16612V)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray qVar = d.f16693aV;
        qVar.m22775c(8);
        int a = Atom.m25521a(qVar.m22756s());
        int y = qVar.m22750y();
        long[] jArr = new long[y];
        long[] jArr2 = new long[y];
        for (int i = 0; i < y; i++) {
            jArr[i] = a == 1 ? qVar.m22791A() : qVar.m22758q();
            jArr2[i] = a == 1 ? qVar.m22754u() : qVar.m22756s();
            if (qVar.m22764k() == 1) {
                qVar.m22773d(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: c */
    private static float m25596c(ParsableByteArray qVar, int i) {
        qVar.m22775c(i + 8);
        return qVar.m22750y() / qVar.m22750y();
    }

    /* renamed from: a */
    private static void m25604a(ParsableByteArray qVar, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, C2532c cVar, int i5) throws ParserException {
        int i6;
        String str2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = i2;
        DrmInitData drmInitData2 = drmInitData;
        qVar.m22775c(i11 + 8 + 8);
        if (z) {
            i6 = qVar.m22766i();
            qVar.m22773d(6);
        } else {
            qVar.m22773d(8);
            i6 = 0;
        }
        if (i6 == 0 || i6 == 1) {
            i8 = qVar.m22766i();
            qVar.m22773d(6);
            i7 = qVar.m22752w();
            if (i6 == 1) {
                qVar.m22773d(16);
            }
        } else if (i6 == 2) {
            qVar.m22773d(16);
            i7 = (int) Math.round(qVar.m22789C());
            int y = qVar.m22750y();
            qVar.m22773d(20);
            i8 = y;
        } else {
            return;
        }
        int d = qVar.m22774d();
        List list = null;
        int i12 = i;
        if (i12 == Atom.f16643af) {
            Pair<Integer, TrackEncryptionBox> c = m25595c(qVar, i11, i3);
            if (c != null) {
                i12 = ((Integer) c.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.m25949a(((TrackEncryptionBox) c.second).f16745b);
                cVar.f16472b[i5] = (TrackEncryptionBox) c.second;
            }
            qVar.m22775c(d);
        } else {
            drmInitData2 = drmInitData2;
        }
        if (i12 == Atom.f16681s) {
            str2 = MimeTypes.f20478z;
        } else if (i12 == Atom.f16683u) {
            str2 = MimeTypes.f20415A;
        } else if (i12 == Atom.f16685w) {
            str2 = MimeTypes.f20418D;
        } else if (i12 == Atom.f16686x || i12 == Atom.f16687y) {
            str2 = MimeTypes.f20419E;
        } else if (i12 == Atom.f16688z) {
            str2 = MimeTypes.f20420F;
        } else if (i12 == Atom.f16621aD) {
            str2 = MimeTypes.f20423I;
        } else if (i12 == Atom.f16622aE) {
            str2 = MimeTypes.f20424J;
        } else if (i12 == Atom.f16679q || i12 == Atom.f16680r) {
            str2 = MimeTypes.f20475w;
        } else if (i12 == Atom.f16677o) {
            str2 = MimeTypes.f20472t;
        } else {
            str2 = i12 == Atom.f16637aT ? MimeTypes.f20426L : null;
        }
        int i13 = d;
        byte[] bArr = null;
        while (i13 - i11 < i3) {
            qVar.m22775c(i13);
            int s = qVar.m22756s();
            Assertions.m22986a(s > 0, "childAtomSize should be positive");
            int s2 = qVar.m22756s();
            if (s2 == Atom.f16605O || (z && s2 == Atom.f16678p)) {
                i10 = s;
                i9 = i13;
                drmInitData2 = drmInitData2;
                int b = s2 == Atom.f16605O ? i9 : m25598b(qVar, i9, i10);
                if (b != -1) {
                    Pair<String, byte[]> d2 = m25593d(qVar, b);
                    str2 = (String) d2.first;
                    bArr = (byte[]) d2.second;
                    if (MimeTypes.f20470r.equals(str2)) {
                        Pair<Integer, Integer> a = CodecSpecificDataUtil.m22882a(bArr);
                        i7 = ((Integer) a.first).intValue();
                        i8 = ((Integer) a.second).intValue();
                    }
                } else {
                    str2 = str2;
                }
            } else if (s2 == Atom.f16682t) {
                qVar.m22775c(i13 + 8);
                cVar.f16473c = Ac3Util.m26215a(qVar, Integer.toString(i4), str, drmInitData2);
                i10 = s;
                str2 = str2;
                i9 = i13;
                drmInitData2 = drmInitData2;
            } else if (s2 == Atom.f16684v) {
                qVar.m22775c(i13 + 8);
                cVar.f16473c = Ac3Util.m26211b(qVar, Integer.toString(i4), str, drmInitData2);
                i10 = s;
                str2 = str2;
                i9 = i13;
                drmInitData2 = drmInitData2;
            } else if (s2 == Atom.f16591A) {
                str2 = str2;
                drmInitData2 = drmInitData2;
                cVar.f16473c = Format.m26365a(Integer.toString(i4), str2, null, -1, -1, i8, i7, null, drmInitData2, 0, str);
                i10 = s;
                i9 = i13;
            } else {
                str2 = str2;
                drmInitData2 = drmInitData2;
                if (s2 == Atom.f16637aT) {
                    i10 = s;
                    byte[] bArr2 = new byte[i10];
                    i9 = i13;
                    qVar.m22775c(i9);
                    qVar.m22779a(bArr2, 0, i10);
                    bArr = bArr2;
                    str2 = str2;
                } else {
                    i10 = s;
                    i9 = i13;
                }
            }
            i13 = i9 + i10;
            i11 = i2;
        }
        if (cVar.f16473c == null && str2 != null) {
            int i14 = MimeTypes.f20475w.equals(str2) ? 2 : -1;
            String num = Integer.toString(i4);
            if (bArr != null) {
                list = Collections.singletonList(bArr);
            }
            cVar.f16473c = Format.m26367a(num, str2, (String) null, -1, -1, i8, i7, i14, list, drmInitData2, 0, str);
        }
    }

    /* renamed from: b */
    private static int m25598b(ParsableByteArray qVar, int i, int i2) {
        int d = qVar.m22774d();
        while (d - i < i2) {
            qVar.m22775c(d);
            int s = qVar.m22756s();
            Assertions.m22986a(s > 0, "childAtomSize should be positive");
            if (qVar.m22756s() == Atom.f16605O) {
                return d;
            }
            d += s;
        }
        return -1;
    }

    /* renamed from: d */
    private static Pair<String, byte[]> m25593d(ParsableByteArray qVar, int i) {
        qVar.m22775c(i + 8 + 4);
        qVar.m22773d(1);
        m25591e(qVar);
        qVar.m22773d(2);
        int h = qVar.m22767h();
        if ((h & 128) != 0) {
            qVar.m22773d(2);
        }
        if ((h & 64) != 0) {
            qVar.m22773d(qVar.m22766i());
        }
        if ((h & 32) != 0) {
            qVar.m22773d(2);
        }
        qVar.m22773d(1);
        m25591e(qVar);
        String a = MimeTypes.m22834a(qVar.m22767h());
        if (MimeTypes.f20472t.equals(a) || MimeTypes.f20418D.equals(a) || MimeTypes.f20419E.equals(a)) {
            return Pair.create(a, null);
        }
        qVar.m22773d(12);
        qVar.m22773d(1);
        int e = m25591e(qVar);
        byte[] bArr = new byte[e];
        qVar.m22779a(bArr, 0, e);
        return Pair.create(a, bArr);
    }

    /* renamed from: c */
    private static Pair<Integer, TrackEncryptionBox> m25595c(ParsableByteArray qVar, int i, int i2) {
        Pair<Integer, TrackEncryptionBox> a;
        int d = qVar.m22774d();
        while (d - i < i2) {
            qVar.m22775c(d);
            int s = qVar.m22756s();
            Assertions.m22986a(s > 0, "childAtomSize should be positive");
            if (qVar.m22756s() == Atom.f16638aa && (a = m25607a(qVar, d, s)) != null) {
                return a;
            }
            d += s;
        }
        return null;
    }

    /* renamed from: a */
    static Pair<Integer, TrackEncryptionBox> m25607a(ParsableByteArray qVar, int i, int i2) {
        int i3 = i + 8;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            qVar.m22775c(i3);
            int s = qVar.m22756s();
            int s2 = qVar.m22756s();
            if (s2 == Atom.f16644ag) {
                num = Integer.valueOf(qVar.m22756s());
            } else if (s2 == Atom.f16639ab) {
                qVar.m22773d(4);
                str = qVar.m22771e(4);
            } else if (s2 == Atom.f16640ac) {
                i4 = i3;
                i5 = s;
            }
            i3 += s;
        }
        if (!C2423C.f15146bd.equals(str) && !C2423C.f15147be.equals(str) && !C2423C.f15148bf.equals(str) && !C2423C.f15149bg.equals(str)) {
            return null;
        }
        boolean z = true;
        Assertions.m22986a(num != null, "frma atom is mandatory");
        Assertions.m22986a(i4 != -1, "schi atom is mandatory");
        TrackEncryptionBox a = m25603a(qVar, i4, i5, str);
        if (a == null) {
            z = false;
        }
        Assertions.m22986a(z, "tenc atom is mandatory");
        return Pair.create(num, a);
    }

    /* renamed from: a */
    private static TrackEncryptionBox m25603a(ParsableByteArray qVar, int i, int i2, String str) {
        int i3;
        int i4;
        byte[] bArr;
        int i5 = i + 8;
        while (i5 - i < i2) {
            qVar.m22775c(i5);
            int s = qVar.m22756s();
            if (qVar.m22756s() == Atom.f16641ad) {
                int a = Atom.m25521a(qVar.m22756s());
                qVar.m22773d(1);
                if (a == 0) {
                    qVar.m22773d(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int h = qVar.m22767h();
                    i4 = (h & PsExtractor.f17129i) >> 4;
                    i3 = h & 15;
                }
                boolean z = qVar.m22767h() == 1;
                int h2 = qVar.m22767h();
                byte[] bArr2 = new byte[16];
                qVar.m22779a(bArr2, 0, bArr2.length);
                if (!z || h2 != 0) {
                    bArr = null;
                } else {
                    int h3 = qVar.m22767h();
                    byte[] bArr3 = new byte[h3];
                    qVar.m22779a(bArr3, 0, h3);
                    bArr = bArr3;
                }
                return new TrackEncryptionBox(z, str, h2, bArr2, i4, i3, bArr);
            }
            i5 += s;
        }
        return null;
    }

    /* renamed from: d */
    private static byte[] m25592d(ParsableByteArray qVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            qVar.m22775c(i3);
            int s = qVar.m22756s();
            if (qVar.m22756s() == Atom.f16632aO) {
                return Arrays.copyOfRange(qVar.f20508a, i3, s + i3);
            }
            i3 += s;
        }
        return null;
    }

    /* renamed from: e */
    private static int m25591e(ParsableByteArray qVar) {
        int h = qVar.m22767h();
        int i = h & C7427n.f36217c;
        while ((h & 128) == 128) {
            h = qVar.m22767h();
            i = (i << 7) | (h & C7427n.f36217c);
        }
        return i;
    }

    /* renamed from: a */
    private static boolean m25601a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[C2855ab.m22974a(3, 0, length)] && jArr[C2855ab.m22974a(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }

    private AtomParsers() {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$a */
    /* loaded from: classes.dex */
    private static final class C2530a {

        /* renamed from: a */
        public final int f16462a;

        /* renamed from: b */
        public int f16463b;

        /* renamed from: c */
        public int f16464c;

        /* renamed from: d */
        public long f16465d;

        /* renamed from: e */
        private final boolean f16466e;

        /* renamed from: f */
        private final ParsableByteArray f16467f;

        /* renamed from: g */
        private final ParsableByteArray f16468g;

        /* renamed from: h */
        private int f16469h;

        /* renamed from: i */
        private int f16470i;

        public C2530a(ParsableByteArray qVar, ParsableByteArray qVar2, boolean z) {
            this.f16468g = qVar;
            this.f16467f = qVar2;
            this.f16466e = z;
            qVar2.m22775c(12);
            this.f16462a = qVar2.m22750y();
            qVar.m22775c(12);
            this.f16470i = qVar.m22750y();
            Assertions.m22984b(qVar.m22756s() != 1 ? false : true, "first_chunk must be 1");
            this.f16463b = -1;
        }

        /* renamed from: a */
        public boolean m25590a() {
            int i = this.f16463b + 1;
            this.f16463b = i;
            if (i == this.f16462a) {
                return false;
            }
            this.f16465d = this.f16466e ? this.f16467f.m22791A() : this.f16467f.m22758q();
            if (this.f16463b == this.f16469h) {
                this.f16464c = this.f16468g.m22750y();
                this.f16468g.m22773d(4);
                int i2 = this.f16470i - 1;
                this.f16470i = i2;
                this.f16469h = i2 > 0 ? this.f16468g.m22750y() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$f */
    /* loaded from: classes.dex */
    public static final class C2535f {

        /* renamed from: a */
        private final int f16484a;

        /* renamed from: b */
        private final long f16485b;

        /* renamed from: c */
        private final int f16486c;

        public C2535f(int i, long j, int i2) {
            this.f16484a = i;
            this.f16485b = j;
            this.f16486c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$c */
    /* loaded from: classes.dex */
    public static final class C2532c {

        /* renamed from: a */
        public static final int f16471a = 8;

        /* renamed from: b */
        public final TrackEncryptionBox[] f16472b;

        /* renamed from: c */
        public Format f16473c;

        /* renamed from: d */
        public int f16474d;

        /* renamed from: e */
        public int f16475e = 0;

        public C2532c(int i) {
            this.f16472b = new TrackEncryptionBox[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$d */
    /* loaded from: classes.dex */
    static final class C2533d implements AbstractC2531b {

        /* renamed from: a */
        private final int f16476a;

        /* renamed from: b */
        private final int f16477b;

        /* renamed from: c */
        private final ParsableByteArray f16478c;

        public C2533d(Atom.C2542b bVar) {
            this.f16478c = bVar.f16693aV;
            this.f16478c.m22775c(12);
            this.f16476a = this.f16478c.m22750y();
            this.f16477b = this.f16478c.m22750y();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2531b
        /* renamed from: a */
        public int mo25589a() {
            return this.f16477b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2531b
        /* renamed from: b */
        public int mo25588b() {
            int i = this.f16476a;
            return i == 0 ? this.f16478c.m22750y() : i;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2531b
        /* renamed from: c */
        public boolean mo25587c() {
            return this.f16476a != 0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$e */
    /* loaded from: classes.dex */
    static final class C2534e implements AbstractC2531b {

        /* renamed from: a */
        private final ParsableByteArray f16479a;

        /* renamed from: b */
        private final int f16480b;

        /* renamed from: c */
        private final int f16481c;

        /* renamed from: d */
        private int f16482d;

        /* renamed from: e */
        private int f16483e;

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2531b
        /* renamed from: c */
        public boolean mo25587c() {
            return false;
        }

        public C2534e(Atom.C2542b bVar) {
            this.f16479a = bVar.f16693aV;
            this.f16479a.m22775c(12);
            this.f16481c = this.f16479a.m22750y() & 255;
            this.f16480b = this.f16479a.m22750y();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2531b
        /* renamed from: a */
        public int mo25589a() {
            return this.f16480b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2531b
        /* renamed from: b */
        public int mo25588b() {
            int i = this.f16481c;
            if (i == 8) {
                return this.f16479a.m22767h();
            }
            if (i == 16) {
                return this.f16479a.m22766i();
            }
            int i2 = this.f16482d;
            this.f16482d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f16483e & 15;
            }
            this.f16483e = this.f16479a.m22767h();
            return (this.f16483e & PsExtractor.f17129i) >> 4;
        }
    }
}
