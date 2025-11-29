package com.google.android.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import com.google.android.exoplayer2.C2061C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.Ac3Util;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.GaplessInfoHolder;
import com.google.android.exoplayer2.extractor.mp4.Atom;
import com.google.android.exoplayer2.extractor.mp4.FixedSampleSizeRechunker;
import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlinx.coroutines.scheduling.C6359n;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class AtomParsers {

    /* renamed from: a */
    private static final String f14427a = "AtomParsers";

    /* renamed from: b */
    private static final int f14428b = C2493ab.m20321h("vide");

    /* renamed from: c */
    private static final int f14429c = C2493ab.m20321h("soun");

    /* renamed from: d */
    private static final int f14430d = C2493ab.m20321h(MimeTypes.f18429c);

    /* renamed from: e */
    private static final int f14431e = C2493ab.m20321h("sbtl");

    /* renamed from: f */
    private static final int f14432f = C2493ab.m20321h("subt");

    /* renamed from: g */
    private static final int f14433g = C2493ab.m20321h("clcp");

    /* renamed from: h */
    private static final int f14434h = C2493ab.m20321h("meta");

    /* renamed from: i */
    private static final int f14435i = 3;

    /* loaded from: classes.dex */
    public static final class UnhandledEditListException extends ParserException {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$b */
    /* loaded from: classes.dex */
    private interface AbstractC2169b {
        /* renamed from: a */
        int mo23004a();

        /* renamed from: b */
        int mo23003b();

        /* renamed from: c */
        boolean mo23002c();
    }

    /* renamed from: a */
    public static Track m23026a(Atom.C2179a aVar, Atom.C2180b bVar, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long j2;
        Atom.C2180b bVar2;
        long[] jArr;
        long[] jArr2;
        Atom.C2179a e = aVar.m22930e(Atom.f14574J);
        int c = m23012c(e.m22931d(Atom.f14588X).f14667aV);
        if (c == -1) {
            return null;
        }
        C2173f b = m23015b(aVar.m22931d(Atom.f14584T).f14667aV);
        if (j == C2061C.f13111b) {
            j2 = b.f14459b;
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long a = m23024a(bVar2.f14667aV);
        long d = j2 == C2061C.f13111b ? -9223372036854775807L : C2493ab.m20331d(j2, 1000000L, a);
        Atom.C2179a e2 = e.m22930e(Atom.f14575K).m22930e(Atom.f14576L);
        Pair<Long, String> d2 = m23009d(e.m22931d(Atom.f14587W).f14667aV);
        C2170c a2 = m23017a(e2.m22931d(Atom.f14589Y).f14667aV, b.f14458a, b.f14460c, (String) d2.second, drmInitData, z2);
        if (!z) {
            Pair<long[], long[]> a3 = m23027a(aVar.m22930e(Atom.f14585U));
            jArr2 = (long[]) a3.first;
            jArr = (long[]) a3.second;
        } else {
            jArr2 = null;
            jArr = null;
        }
        if (a2.f14447c == null) {
            return null;
        }
        return new Track(b.f14458a, c, ((Long) d2.first).longValue(), a, d, a2.f14447c, a2.f14449e, a2.f14446b, a2.f14448d, jArr2, jArr);
    }

    /* renamed from: a */
    public static TrackSampleTable m23028a(Track track, Atom.C2179a aVar, GaplessInfoHolder iVar) throws ParserException {
        AbstractC2169b bVar;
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
        Atom.C2180b d = aVar.m22931d(Atom.f14633av);
        if (d != null) {
            bVar = new C2171d(d);
        } else {
            Atom.C2180b d2 = aVar.m22931d(Atom.f14634aw);
            if (d2 != null) {
                bVar = new C2172e(d2);
            } else {
                throw new ParserException("Track has no sample table size information");
            }
        }
        int a = bVar.mo23004a();
        if (a == 0) {
            return new TrackSampleTable(track, new long[0], new int[0], 0, new long[0], new int[0], C2061C.f13111b);
        }
        Atom.C2180b d3 = aVar.m22931d(Atom.f14635ax);
        if (d3 == null) {
            d3 = aVar.m22931d(Atom.f14636ay);
            z = true;
        } else {
            z = false;
        }
        ParsableByteArray qVar = d3.f14667aV;
        ParsableByteArray qVar2 = aVar.m22931d(Atom.f14632au).f14667aV;
        ParsableByteArray qVar3 = aVar.m22931d(Atom.f14629ar).f14667aV;
        Atom.C2180b d4 = aVar.m22931d(Atom.f14630as);
        ParsableByteArray qVar4 = d4 != null ? d4.f14667aV : null;
        Atom.C2180b d5 = aVar.m22931d(Atom.f14631at);
        ParsableByteArray qVar5 = d5 != null ? d5.f14667aV : null;
        C2168a aVar2 = new C2168a(qVar2, qVar, z);
        qVar3.m20190c(12);
        int y = qVar3.m20165y() - 1;
        int y2 = qVar3.m20165y();
        int y3 = qVar3.m20165y();
        if (qVar5 != null) {
            qVar5.m20190c(12);
            i = qVar5.m20165y();
        } else {
            i = 0;
        }
        int i5 = -1;
        if (qVar4 != null) {
            qVar4.m20190c(12);
            i2 = qVar4.m20165y();
            if (i2 > 0) {
                i5 = qVar4.m20165y() - 1;
            } else {
                qVar4 = null;
            }
        } else {
            i2 = 0;
        }
        long j3 = 0;
        if (!(bVar.mo23002c() && MimeTypes.f18449w.equals(track2.f14559h.f13187h) && y == 0 && i == 0 && i2 == 0)) {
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
                    Assertions.m20400b(aVar2.m23005a());
                    j5 = aVar2.f14439d;
                    i16 = aVar2.f14438c;
                    i14 = i14;
                    i8 = i8;
                }
                i14 = i14;
                if (qVar5 != null) {
                    while (i12 == 0 && i9 > 0) {
                        i12 = qVar5.m20165y();
                        i13 = qVar5.m20171s();
                        i9--;
                    }
                    i12--;
                } else {
                    i13 = i13;
                }
                jArr3[i11] = j5;
                iArr4[i11] = bVar.mo23003b();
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
                        i5 = qVar4.m20165y() - 1;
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
                        i7 = qVar3.m20165y();
                        i8 = qVar3.m20171s();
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
            Assertions.m20402a(i12 == 0);
            while (i9 > 0) {
                Assertions.m20402a(qVar5.m20165y() == 0);
                qVar5.m20171s();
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
                sb.append(track2.f14554c);
                sb.append(": remainingSynchronizationSamples ");
                sb.append(i14);
                sb.append(", remainingSamplesAtTimestampDelta ");
                sb.append(i7);
                sb.append(", remainingSamplesInChunk ");
                sb.append(i15);
                sb.append(", remainingTimestampDeltaChanges ");
                sb.append(i6);
                Log.w(f14427a, sb.toString());
            }
            iArr2 = iArr4;
            jArr2 = jArr3;
            iArr = iArr5;
            jArr = jArr4;
        } else {
            long[] jArr5 = new long[aVar2.f14436a];
            int[] iArr6 = new int[aVar2.f14436a];
            while (aVar2.m23005a()) {
                jArr5[aVar2.f14437b] = aVar2.f14439d;
                iArr6[aVar2.f14437b] = aVar2.f14438c;
            }
            FixedSampleSizeRechunker.C2182a a2 = FixedSampleSizeRechunker.m22928a(C2493ab.m20349b(track2.f14559h.f13202w, track2.f14559h.f13200u), jArr5, iArr6, y3);
            jArr2 = a2.f14673a;
            int[] iArr7 = a2.f14674b;
            int i18 = a2.f14675c;
            jArr = a2.f14676d;
            iArr = a2.f14677e;
            j = a2.f14678f;
            iArr2 = iArr7;
            i3 = i18;
        }
        long d6 = C2493ab.m20331d(j, 1000000L, track2.f14556e);
        if (track2.f14561j == null || iVar.m23104a()) {
            C2493ab.m20355a(jArr, 1000000L, track2.f14556e);
            return new TrackSampleTable(track, jArr2, iArr2, i3, jArr, iArr, d6);
        }
        if (track2.f14561j.length == 1 && track2.f14555d == 1 && jArr.length >= 2) {
            long j6 = track2.f14562k[0];
            long d7 = j6 + C2493ab.m20331d(track2.f14561j[0], track2.f14556e, track2.f14557f);
            if (m23016a(jArr, j, j6, d7)) {
                long j7 = j - d7;
                long d8 = C2493ab.m20331d(j6 - jArr[0], track2.f14559h.f13201v, track2.f14556e);
                j2 = j;
                long d9 = C2493ab.m20331d(j7, track2.f14559h.f13201v, track2.f14556e);
                if (!(d8 == 0 && d9 == 0) && d8 <= 2147483647L && d9 <= 2147483647L) {
                    iVar.f14083b = (int) d8;
                    iVar.f14084c = (int) d9;
                    C2493ab.m20355a(jArr, 1000000L, track2.f14556e);
                    return new TrackSampleTable(track, jArr2, iArr2, i3, jArr, iArr, d6);
                }
            } else {
                j2 = j;
            }
        } else {
            j2 = j;
        }
        if (track2.f14561j.length == 1 && track2.f14561j[0] == 0) {
            long j8 = track2.f14562k[0];
            for (int i19 = 0; i19 < jArr.length; i19++) {
                jArr[i19] = C2493ab.m20331d(jArr[i19] - j8, 1000000L, track2.f14556e);
            }
            return new TrackSampleTable(track, jArr2, iArr2, i3, jArr, iArr, C2493ab.m20331d(j2 - j8, 1000000L, track2.f14556e));
        }
        boolean z2 = track2.f14555d == 1;
        int i20 = 0;
        boolean z3 = false;
        int i21 = 0;
        int i22 = 0;
        while (i20 < track2.f14561j.length) {
            long j9 = track2.f14562k[i20];
            if (j9 != -1) {
                iArr2 = iArr2;
                long d10 = C2493ab.m20331d(track2.f14561j[i20], track2.f14556e, track2.f14557f);
                int b = C2493ab.m20338b(jArr, j9, true, true);
                int b2 = C2493ab.m20338b(jArr, j9 + d10, z2, false);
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
        while (i24 < track2.f14561j.length) {
            long j10 = track2.f14562k[i24];
            long j11 = track2.f14561j[i24];
            if (j10 != -1) {
                jArr7 = jArr7;
                i4 = i24;
                int b3 = C2493ab.m20338b(jArr, j10, true, true);
                int b4 = C2493ab.m20338b(jArr, C2493ab.m20331d(j11, track2.f14556e, track2.f14557f) + j10, z2, false);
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
                    Log.w(f14427a, "Ignoring edit list: edit does not start with a sync sample.");
                    throw new UnhandledEditListException();
                }
                int i27 = i23;
                while (b3 < b4) {
                    jArr7[i25] = C2493ab.m20331d(j3, 1000000L, track2.f14557f) + C2493ab.m20331d(jArr[b3] - j10, 1000000L, track2.f14556e);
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
        return new TrackSampleTable(track, jArr6, iArr9, i23, jArr7, iArr10, C2493ab.m20331d(j3, 1000000L, track2.f14556e));
    }

    /* renamed from: a */
    public static Metadata m23025a(Atom.C2180b bVar, boolean z) {
        if (z) {
            return null;
        }
        ParsableByteArray qVar = bVar.f14667aV;
        qVar.m20190c(8);
        while (qVar.m20193b() >= 8) {
            int d = qVar.m20189d();
            int s = qVar.m20171s();
            if (qVar.m20171s() == Atom.f14598aG) {
                qVar.m20190c(d);
                return m23023a(qVar, d + s);
            }
            qVar.m20188d(s - 8);
        }
        return null;
    }

    /* renamed from: a */
    private static Metadata m23023a(ParsableByteArray qVar, int i) {
        qVar.m20188d(12);
        while (qVar.m20189d() < i) {
            int d = qVar.m20189d();
            int s = qVar.m20171s();
            if (qVar.m20171s() == Atom.f14599aH) {
                qVar.m20190c(d);
                return m23014b(qVar, d + s);
            }
            qVar.m20188d(s - 8);
        }
        return null;
    }

    /* renamed from: b */
    private static Metadata m23014b(ParsableByteArray qVar, int i) {
        qVar.m20188d(8);
        ArrayList arrayList = new ArrayList();
        while (qVar.m20189d() < i) {
            Metadata.Entry a = MetadataUtil.m22924a(qVar);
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
    private static long m23024a(ParsableByteArray qVar) {
        int i = 8;
        qVar.m20190c(8);
        if (Atom.m22936a(qVar.m20171s()) != 0) {
            i = 16;
        }
        qVar.m20188d(i);
        return qVar.m20173q();
    }

    /* renamed from: b */
    private static C2173f m23015b(ParsableByteArray qVar) {
        boolean z;
        int i = 8;
        qVar.m20190c(8);
        int a = Atom.m22936a(qVar.m20171s());
        qVar.m20188d(a == 0 ? 8 : 16);
        int s = qVar.m20171s();
        qVar.m20188d(4);
        int d = qVar.m20189d();
        if (a == 0) {
            i = 4;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (qVar.f18482a[d + i3] != -1) {
                z = false;
                break;
            } else {
                i3++;
            }
        }
        long j = C2061C.f13111b;
        if (z) {
            qVar.m20188d(i);
        } else {
            long q = a == 0 ? qVar.m20173q() : qVar.m20206A();
            if (q != 0) {
                j = q;
            }
        }
        qVar.m20188d(16);
        int s2 = qVar.m20171s();
        int s3 = qVar.m20171s();
        qVar.m20188d(4);
        int s4 = qVar.m20171s();
        int s5 = qVar.m20171s();
        if (s2 == 0 && s3 == 65536 && s4 == -65536 && s5 == 0) {
            i2 = 90;
        } else if (s2 == 0 && s3 == -65536 && s4 == 65536 && s5 == 0) {
            i2 = 270;
        } else if (s2 == -65536 && s3 == 0 && s4 == 0 && s5 == -65536) {
            i2 = 180;
        }
        return new C2173f(s, j, i2);
    }

    /* renamed from: c */
    private static int m23012c(ParsableByteArray qVar) {
        qVar.m20190c(16);
        int s = qVar.m20171s();
        if (s == f14429c) {
            return 1;
        }
        if (s == f14428b) {
            return 2;
        }
        if (s == f14430d || s == f14431e || s == f14432f || s == f14433g) {
            return 3;
        }
        return s == f14434h ? 4 : -1;
    }

    /* renamed from: d */
    private static Pair<Long, String> m23009d(ParsableByteArray qVar) {
        int i = 8;
        qVar.m20190c(8);
        int a = Atom.m22936a(qVar.m20171s());
        qVar.m20188d(a == 0 ? 8 : 16);
        long q = qVar.m20173q();
        if (a == 0) {
            i = 4;
        }
        qVar.m20188d(i);
        int i2 = qVar.m20181i();
        return Pair.create(Long.valueOf(q), "" + ((char) (((i2 >> 10) & 31) + 96)) + ((char) (((i2 >> 5) & 31) + 96)) + ((char) ((i2 & 31) + 96)));
    }

    /* renamed from: a */
    private static C2170c m23017a(ParsableByteArray qVar, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        qVar.m20190c(12);
        int s = qVar.m20171s();
        C2170c cVar = new C2170c(s);
        for (int i3 = 0; i3 < s; i3++) {
            int d = qVar.m20189d();
            int s2 = qVar.m20171s();
            Assertions.m20401a(s2 > 0, "childAtomSize should be positive");
            int s3 = qVar.m20171s();
            if (s3 == Atom.f14643g || s3 == Atom.f14644h || s3 == Atom.f14616ae || s3 == Atom.f14628aq || s3 == Atom.f14645i || s3 == Atom.f14646j || s3 == Atom.f14647k || s3 == Atom.f14607aP || s3 == Atom.f14608aQ) {
                m23021a(qVar, s3, d, s2, i, i2, drmInitData, cVar, i3);
            } else if (s3 == Atom.f14650n || s3 == Atom.f14617af || s3 == Atom.f14655s || s3 == Atom.f14657u || s3 == Atom.f14659w || s3 == Atom.f14662z || s3 == Atom.f14660x || s3 == Atom.f14661y || s3 == Atom.f14595aD || s3 == Atom.f14596aE || s3 == Atom.f14653q || s3 == Atom.f14654r || s3 == Atom.f14651o || s3 == Atom.f14611aT) {
                m23019a(qVar, s3, d, s2, i, str, z, drmInitData, cVar, i3);
            } else if (s3 == Atom.f14626ao || s3 == Atom.f14637az || s3 == Atom.f14592aA || s3 == Atom.f14593aB || s3 == Atom.f14594aC) {
                m23020a(qVar, s3, d, s2, i, str, cVar);
            } else if (s3 == Atom.f14610aS) {
                cVar.f14447c = Format.m23775a(Integer.toString(i), MimeTypes.f18423ah, (String) null, -1, (DrmInitData) null);
            }
            qVar.m20190c(d + s2);
        }
        return cVar;
    }

    /* renamed from: a */
    private static void m23020a(ParsableByteArray qVar, int i, int i2, int i3, int i4, String str, C2170c cVar) throws ParserException {
        List list;
        long j;
        String str2;
        qVar.m20190c(i2 + 8 + 8);
        if (i == Atom.f14626ao) {
            str2 = MimeTypes.f18414Z;
            list = null;
            j = Long.MAX_VALUE;
        } else if (i == Atom.f14637az) {
            str2 = MimeTypes.f18416aa;
            int i5 = (i3 - 8) - 8;
            byte[] bArr = new byte[i5];
            qVar.m20194a(bArr, 0, i5);
            list = Collections.singletonList(bArr);
            j = Long.MAX_VALUE;
        } else if (i == Atom.f14592aA) {
            str2 = MimeTypes.f18417ab;
            list = null;
            j = Long.MAX_VALUE;
        } else if (i == Atom.f14593aB) {
            str2 = MimeTypes.f18414Z;
            j = 0;
            list = null;
        } else if (i == Atom.f14594aC) {
            str2 = MimeTypes.f18418ac;
            cVar.f14449e = 1;
            list = null;
            j = Long.MAX_VALUE;
        } else {
            throw new IllegalStateException();
        }
        cVar.f14447c = Format.m23778a(Integer.toString(i4), str2, (String) null, -1, 0, str, -1, (DrmInitData) null, j, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x014c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x014d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m23021a(com.google.android.exoplayer2.util.ParsableByteArray r21, int r22, int r23, int r24, int r25, int r26, com.google.android.exoplayer2.drm.DrmInitData r27, com.google.android.exoplayer2.extractor.mp4.AtomParsers.C2170c r28, int r29) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.AtomParsers.m23021a(com.google.android.exoplayer2.util.q, int, int, int, int, int, com.google.android.exoplayer2.drm.DrmInitData, com.google.android.exoplayer2.extractor.mp4.AtomParsers$c, int):void");
    }

    /* renamed from: a */
    private static Pair<long[], long[]> m23027a(Atom.C2179a aVar) {
        Atom.C2180b d;
        if (aVar == null || (d = aVar.m22931d(Atom.f14586V)) == null) {
            return Pair.create(null, null);
        }
        ParsableByteArray qVar = d.f14667aV;
        qVar.m20190c(8);
        int a = Atom.m22936a(qVar.m20171s());
        int y = qVar.m20165y();
        long[] jArr = new long[y];
        long[] jArr2 = new long[y];
        for (int i = 0; i < y; i++) {
            jArr[i] = a == 1 ? qVar.m20206A() : qVar.m20173q();
            jArr2[i] = a == 1 ? qVar.m20169u() : qVar.m20171s();
            if (qVar.m20179k() == 1) {
                qVar.m20188d(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: c */
    private static float m23011c(ParsableByteArray qVar, int i) {
        qVar.m20190c(i + 8);
        return qVar.m20165y() / qVar.m20165y();
    }

    /* renamed from: a */
    private static void m23019a(ParsableByteArray qVar, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, C2170c cVar, int i5) throws ParserException {
        int i6;
        String str2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11 = i2;
        DrmInitData drmInitData2 = drmInitData;
        qVar.m20190c(i11 + 8 + 8);
        if (z) {
            i6 = qVar.m20181i();
            qVar.m20188d(6);
        } else {
            qVar.m20188d(8);
            i6 = 0;
        }
        if (i6 == 0 || i6 == 1) {
            i8 = qVar.m20181i();
            qVar.m20188d(6);
            i7 = qVar.m20167w();
            if (i6 == 1) {
                qVar.m20188d(16);
            }
        } else if (i6 == 2) {
            qVar.m20188d(16);
            i7 = (int) Math.round(qVar.m20204C());
            int y = qVar.m20165y();
            qVar.m20188d(20);
            i8 = y;
        } else {
            return;
        }
        int d = qVar.m20189d();
        List list = null;
        int i12 = i;
        if (i12 == Atom.f14617af) {
            Pair<Integer, TrackEncryptionBox> c = m23010c(qVar, i11, i3);
            if (c != null) {
                i12 = ((Integer) c.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.m23364a(((TrackEncryptionBox) c.second).f14719b);
                cVar.f14446b[i5] = (TrackEncryptionBox) c.second;
            }
            qVar.m20190c(d);
        } else {
            drmInitData2 = drmInitData2;
        }
        if (i12 == Atom.f14655s) {
            str2 = MimeTypes.f18452z;
        } else if (i12 == Atom.f14657u) {
            str2 = MimeTypes.f18389A;
        } else if (i12 == Atom.f14659w) {
            str2 = MimeTypes.f18392D;
        } else if (i12 == Atom.f14660x || i12 == Atom.f14661y) {
            str2 = MimeTypes.f18393E;
        } else if (i12 == Atom.f14662z) {
            str2 = MimeTypes.f18394F;
        } else if (i12 == Atom.f14595aD) {
            str2 = MimeTypes.f18397I;
        } else if (i12 == Atom.f14596aE) {
            str2 = MimeTypes.f18398J;
        } else if (i12 == Atom.f14653q || i12 == Atom.f14654r) {
            str2 = MimeTypes.f18449w;
        } else if (i12 == Atom.f14651o) {
            str2 = MimeTypes.f18446t;
        } else {
            str2 = i12 == Atom.f14611aT ? MimeTypes.f18400L : null;
        }
        int i13 = d;
        byte[] bArr = null;
        while (i13 - i11 < i3) {
            qVar.m20190c(i13);
            int s = qVar.m20171s();
            Assertions.m20401a(s > 0, "childAtomSize should be positive");
            int s2 = qVar.m20171s();
            if (s2 == Atom.f14579O || (z && s2 == Atom.f14652p)) {
                i10 = s;
                i9 = i13;
                drmInitData2 = drmInitData2;
                int b = s2 == Atom.f14579O ? i9 : m23013b(qVar, i9, i10);
                if (b != -1) {
                    Pair<String, byte[]> d2 = m23008d(qVar, b);
                    str2 = (String) d2.first;
                    bArr = (byte[]) d2.second;
                    if (MimeTypes.f18444r.equals(str2)) {
                        Pair<Integer, Integer> a = CodecSpecificDataUtil.m20297a(bArr);
                        i7 = ((Integer) a.first).intValue();
                        i8 = ((Integer) a.second).intValue();
                    }
                } else {
                    str2 = str2;
                }
            } else if (s2 == Atom.f14656t) {
                qVar.m20190c(i13 + 8);
                cVar.f14447c = Ac3Util.m23630a(qVar, Integer.toString(i4), str, drmInitData2);
                i10 = s;
                str2 = str2;
                i9 = i13;
                drmInitData2 = drmInitData2;
            } else if (s2 == Atom.f14658v) {
                qVar.m20190c(i13 + 8);
                cVar.f14447c = Ac3Util.m23626b(qVar, Integer.toString(i4), str, drmInitData2);
                i10 = s;
                str2 = str2;
                i9 = i13;
                drmInitData2 = drmInitData2;
            } else if (s2 == Atom.f14565A) {
                str2 = str2;
                drmInitData2 = drmInitData2;
                cVar.f14447c = Format.m23780a(Integer.toString(i4), str2, null, -1, -1, i8, i7, null, drmInitData2, 0, str);
                i10 = s;
                i9 = i13;
            } else {
                str2 = str2;
                drmInitData2 = drmInitData2;
                if (s2 == Atom.f14611aT) {
                    i10 = s;
                    byte[] bArr2 = new byte[i10];
                    i9 = i13;
                    qVar.m20190c(i9);
                    qVar.m20194a(bArr2, 0, i10);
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
        if (cVar.f14447c == null && str2 != null) {
            int i14 = MimeTypes.f18449w.equals(str2) ? 2 : -1;
            String num = Integer.toString(i4);
            if (bArr != null) {
                list = Collections.singletonList(bArr);
            }
            cVar.f14447c = Format.m23782a(num, str2, (String) null, -1, -1, i8, i7, i14, list, drmInitData2, 0, str);
        }
    }

    /* renamed from: b */
    private static int m23013b(ParsableByteArray qVar, int i, int i2) {
        int d = qVar.m20189d();
        while (d - i < i2) {
            qVar.m20190c(d);
            int s = qVar.m20171s();
            Assertions.m20401a(s > 0, "childAtomSize should be positive");
            if (qVar.m20171s() == Atom.f14579O) {
                return d;
            }
            d += s;
        }
        return -1;
    }

    /* renamed from: d */
    private static Pair<String, byte[]> m23008d(ParsableByteArray qVar, int i) {
        qVar.m20190c(i + 8 + 4);
        qVar.m20188d(1);
        m23006e(qVar);
        qVar.m20188d(2);
        int h = qVar.m20182h();
        if ((h & 128) != 0) {
            qVar.m20188d(2);
        }
        if ((h & 64) != 0) {
            qVar.m20188d(qVar.m20181i());
        }
        if ((h & 32) != 0) {
            qVar.m20188d(2);
        }
        qVar.m20188d(1);
        m23006e(qVar);
        String a = MimeTypes.m20249a(qVar.m20182h());
        if (MimeTypes.f18446t.equals(a) || MimeTypes.f18392D.equals(a) || MimeTypes.f18393E.equals(a)) {
            return Pair.create(a, null);
        }
        qVar.m20188d(12);
        qVar.m20188d(1);
        int e = m23006e(qVar);
        byte[] bArr = new byte[e];
        qVar.m20194a(bArr, 0, e);
        return Pair.create(a, bArr);
    }

    /* renamed from: c */
    private static Pair<Integer, TrackEncryptionBox> m23010c(ParsableByteArray qVar, int i, int i2) {
        Pair<Integer, TrackEncryptionBox> a;
        int d = qVar.m20189d();
        while (d - i < i2) {
            qVar.m20190c(d);
            int s = qVar.m20171s();
            Assertions.m20401a(s > 0, "childAtomSize should be positive");
            if (qVar.m20171s() == Atom.f14612aa && (a = m23022a(qVar, d, s)) != null) {
                return a;
            }
            d += s;
        }
        return null;
    }

    /* renamed from: a */
    static Pair<Integer, TrackEncryptionBox> m23022a(ParsableByteArray qVar, int i, int i2) {
        int i3 = i + 8;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            qVar.m20190c(i3);
            int s = qVar.m20171s();
            int s2 = qVar.m20171s();
            if (s2 == Atom.f14618ag) {
                num = Integer.valueOf(qVar.m20171s());
            } else if (s2 == Atom.f14613ab) {
                qVar.m20188d(4);
                str = qVar.m20186e(4);
            } else if (s2 == Atom.f14614ac) {
                i4 = i3;
                i5 = s;
            }
            i3 += s;
        }
        if (!C2061C.f13120bd.equals(str) && !C2061C.f13121be.equals(str) && !C2061C.f13122bf.equals(str) && !C2061C.f13123bg.equals(str)) {
            return null;
        }
        boolean z = true;
        Assertions.m20401a(num != null, "frma atom is mandatory");
        Assertions.m20401a(i4 != -1, "schi atom is mandatory");
        TrackEncryptionBox a = m23018a(qVar, i4, i5, str);
        if (a == null) {
            z = false;
        }
        Assertions.m20401a(z, "tenc atom is mandatory");
        return Pair.create(num, a);
    }

    /* renamed from: a */
    private static TrackEncryptionBox m23018a(ParsableByteArray qVar, int i, int i2, String str) {
        int i3;
        int i4;
        byte[] bArr;
        int i5 = i + 8;
        while (i5 - i < i2) {
            qVar.m20190c(i5);
            int s = qVar.m20171s();
            if (qVar.m20171s() == Atom.f14615ad) {
                int a = Atom.m22936a(qVar.m20171s());
                qVar.m20188d(1);
                if (a == 0) {
                    qVar.m20188d(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int h = qVar.m20182h();
                    i4 = (h & PsExtractor.f15103i) >> 4;
                    i3 = h & 15;
                }
                boolean z = qVar.m20182h() == 1;
                int h2 = qVar.m20182h();
                byte[] bArr2 = new byte[16];
                qVar.m20194a(bArr2, 0, bArr2.length);
                if (!z || h2 != 0) {
                    bArr = null;
                } else {
                    int h3 = qVar.m20182h();
                    byte[] bArr3 = new byte[h3];
                    qVar.m20194a(bArr3, 0, h3);
                    bArr = bArr3;
                }
                return new TrackEncryptionBox(z, str, h2, bArr2, i4, i3, bArr);
            }
            i5 += s;
        }
        return null;
    }

    /* renamed from: d */
    private static byte[] m23007d(ParsableByteArray qVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            qVar.m20190c(i3);
            int s = qVar.m20171s();
            if (qVar.m20171s() == Atom.f14606aO) {
                return Arrays.copyOfRange(qVar.f18482a, i3, s + i3);
            }
            i3 += s;
        }
        return null;
    }

    /* renamed from: e */
    private static int m23006e(ParsableByteArray qVar) {
        int h = qVar.m20182h();
        int i = h & C6359n.f32699c;
        while ((h & 128) == 128) {
            h = qVar.m20182h();
            i = (i << 7) | (h & C6359n.f32699c);
        }
        return i;
    }

    /* renamed from: a */
    private static boolean m23016a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[C2493ab.m20389a(3, 0, length)] && jArr[C2493ab.m20389a(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }

    private AtomParsers() {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$a */
    /* loaded from: classes.dex */
    private static final class C2168a {

        /* renamed from: a */
        public final int f14436a;

        /* renamed from: b */
        public int f14437b;

        /* renamed from: c */
        public int f14438c;

        /* renamed from: d */
        public long f14439d;

        /* renamed from: e */
        private final boolean f14440e;

        /* renamed from: f */
        private final ParsableByteArray f14441f;

        /* renamed from: g */
        private final ParsableByteArray f14442g;

        /* renamed from: h */
        private int f14443h;

        /* renamed from: i */
        private int f14444i;

        public C2168a(ParsableByteArray qVar, ParsableByteArray qVar2, boolean z) {
            this.f14442g = qVar;
            this.f14441f = qVar2;
            this.f14440e = z;
            qVar2.m20190c(12);
            this.f14436a = qVar2.m20165y();
            qVar.m20190c(12);
            this.f14444i = qVar.m20165y();
            Assertions.m20399b(qVar.m20171s() != 1 ? false : true, "first_chunk must be 1");
            this.f14437b = -1;
        }

        /* renamed from: a */
        public boolean m23005a() {
            int i = this.f14437b + 1;
            this.f14437b = i;
            if (i == this.f14436a) {
                return false;
            }
            this.f14439d = this.f14440e ? this.f14441f.m20206A() : this.f14441f.m20173q();
            if (this.f14437b == this.f14443h) {
                this.f14438c = this.f14442g.m20165y();
                this.f14442g.m20188d(4);
                int i2 = this.f14444i - 1;
                this.f14444i = i2;
                this.f14443h = i2 > 0 ? this.f14442g.m20165y() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$f */
    /* loaded from: classes.dex */
    public static final class C2173f {

        /* renamed from: a */
        private final int f14458a;

        /* renamed from: b */
        private final long f14459b;

        /* renamed from: c */
        private final int f14460c;

        public C2173f(int i, long j, int i2) {
            this.f14458a = i;
            this.f14459b = j;
            this.f14460c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$c */
    /* loaded from: classes.dex */
    public static final class C2170c {

        /* renamed from: a */
        public static final int f14445a = 8;

        /* renamed from: b */
        public final TrackEncryptionBox[] f14446b;

        /* renamed from: c */
        public Format f14447c;

        /* renamed from: d */
        public int f14448d;

        /* renamed from: e */
        public int f14449e = 0;

        public C2170c(int i) {
            this.f14446b = new TrackEncryptionBox[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$d */
    /* loaded from: classes.dex */
    static final class C2171d implements AbstractC2169b {

        /* renamed from: a */
        private final int f14450a;

        /* renamed from: b */
        private final int f14451b;

        /* renamed from: c */
        private final ParsableByteArray f14452c;

        public C2171d(Atom.C2180b bVar) {
            this.f14452c = bVar.f14667aV;
            this.f14452c.m20190c(12);
            this.f14450a = this.f14452c.m20165y();
            this.f14451b = this.f14452c.m20165y();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2169b
        /* renamed from: a */
        public int mo23004a() {
            return this.f14451b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2169b
        /* renamed from: b */
        public int mo23003b() {
            int i = this.f14450a;
            return i == 0 ? this.f14452c.m20165y() : i;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2169b
        /* renamed from: c */
        public boolean mo23002c() {
            return this.f14450a != 0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$e */
    /* loaded from: classes.dex */
    static final class C2172e implements AbstractC2169b {

        /* renamed from: a */
        private final ParsableByteArray f14453a;

        /* renamed from: b */
        private final int f14454b;

        /* renamed from: c */
        private final int f14455c;

        /* renamed from: d */
        private int f14456d;

        /* renamed from: e */
        private int f14457e;

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2169b
        /* renamed from: c */
        public boolean mo23002c() {
            return false;
        }

        public C2172e(Atom.C2180b bVar) {
            this.f14453a = bVar.f14667aV;
            this.f14453a.m20190c(12);
            this.f14455c = this.f14453a.m20165y() & 255;
            this.f14454b = this.f14453a.m20165y();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2169b
        /* renamed from: a */
        public int mo23004a() {
            return this.f14454b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC2169b
        /* renamed from: b */
        public int mo23003b() {
            int i = this.f14455c;
            if (i == 8) {
                return this.f14453a.m20182h();
            }
            if (i == 16) {
                return this.f14453a.m20181i();
            }
            int i2 = this.f14456d;
            this.f14456d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f14457e & 15;
            }
            this.f14457e = this.f14453a.m20182h();
            return (this.f14457e & PsExtractor.f15103i) >> 4;
        }
    }
}
