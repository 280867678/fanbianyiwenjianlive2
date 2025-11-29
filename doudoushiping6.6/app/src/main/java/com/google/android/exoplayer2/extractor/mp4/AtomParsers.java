package com.google.android.exoplayer2.extractor.mp4;

import android.util.Pair;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.C5970a;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.AbstractC6208a;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6818d;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import com.google.android.exoplayer2.video.C6853a;
import com.google.android.exoplayer2.video.C6854b;
import com.google.android.exoplayer2.video.ColorInfo;
import com.p117c.p118a.p119a.C3819ag;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes4.dex */
public final class AtomParsers {

    /* renamed from: a */
    private static final String f18969a = "AtomParsers";

    /* renamed from: b */
    private static final int f18970b = C6812ad.m47729h("vide");

    /* renamed from: c */
    private static final int f18971c = C6812ad.m47729h("soun");

    /* renamed from: d */
    private static final int f18972d = C6812ad.m47729h("text");

    /* renamed from: e */
    private static final int f18973e = C6812ad.m47729h("sbtl");

    /* renamed from: f */
    private static final int f18974f = C6812ad.m47729h("subt");

    /* renamed from: g */
    private static final int f18975g = C6812ad.m47729h("clcp");

    /* renamed from: h */
    private static final int f18976h = C6812ad.m47729h(C3819ag.f11223a);

    /* renamed from: i */
    private static final int f18977i = 3;

    /* loaded from: classes4.dex */
    public static final class UnhandledEditListException extends ParserException {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$b */
    /* loaded from: classes4.dex */
    private interface AbstractC6203b {
        /* renamed from: a */
        int mo50259a();

        /* renamed from: b */
        int mo50258b();

        /* renamed from: c */
        boolean mo50257c();
    }

    /* renamed from: a */
    public static C6228i m50282a(AbstractC6208a.C6209a aVar, AbstractC6208a.C6210b bVar, long j, DrmInitData drmInitData, boolean z, boolean z2) throws ParserException {
        long j2;
        AbstractC6208a.C6210b bVar2;
        long[] jArr;
        long[] jArr2;
        AbstractC6208a.C6209a e = aVar.m50247e(AbstractC6208a.f19012J);
        int c = m50267c(e.m50248d(AbstractC6208a.f19026X).f19105aV);
        if (c == -1) {
            return null;
        }
        C6207f b = m50270b(aVar.m50248d(AbstractC6208a.f19022T).f19105aV);
        long j3 = C6011c.f17743b;
        if (j == C6011c.f17743b) {
            j2 = b.f19001b;
            bVar2 = bVar;
        } else {
            bVar2 = bVar;
            j2 = j;
        }
        long a = m50279a(bVar2.f19105aV);
        if (j2 != C6011c.f17743b) {
            j3 = C6812ad.m47739d(j2, 1000000L, a);
        }
        long j4 = j3;
        AbstractC6208a.C6209a e2 = e.m50247e(AbstractC6208a.f19013K).m50247e(AbstractC6208a.f19014L);
        Pair<Long, String> d = m50264d(e.m50248d(AbstractC6208a.f19025W).f19105aV);
        C6204c a2 = m50272a(e2.m50248d(AbstractC6208a.f19027Y).f19105aV, b.f19000a, b.f19002c, (String) d.second, drmInitData, z2);
        if (!z) {
            Pair<long[], long[]> a3 = m50283a(aVar.m50247e(AbstractC6208a.f19023U));
            jArr2 = (long[]) a3.first;
            jArr = (long[]) a3.second;
        } else {
            jArr2 = null;
            jArr = null;
        }
        if (a2.f18989c == null) {
            return null;
        }
        return new C6228i(b.f19000a, c, ((Long) d.first).longValue(), a, j4, a2.f18989c, a2.f18991e, a2.f18988b, a2.f18990d, jArr2, jArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x03a2  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x03a5  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x03ab  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x03c0  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.android.exoplayer2.extractor.mp4.C6232l m50280a(com.google.android.exoplayer2.extractor.mp4.C6228i r41, com.google.android.exoplayer2.extractor.mp4.AbstractC6208a.C6209a r42, com.google.android.exoplayer2.extractor.C6194i r43) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instructions count: 1229
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.mp4.AtomParsers.m50280a(com.google.android.exoplayer2.extractor.mp4.i, com.google.android.exoplayer2.extractor.mp4.a$a, com.google.android.exoplayer2.extractor.i):com.google.android.exoplayer2.extractor.mp4.l");
    }

    /* renamed from: a */
    public static Metadata m50281a(AbstractC6208a.C6210b bVar, boolean z) {
        if (z) {
            return null;
        }
        C6836r rVar = bVar.f19105aV;
        rVar.m47596c(8);
        while (rVar.m47599b() >= 8) {
            int d = rVar.m47595d();
            int s = rVar.m47577s();
            if (rVar.m47577s() == AbstractC6208a.f19036aG) {
                rVar.m47596c(d);
                return m50278a(rVar, d + s);
            }
            rVar.m47594d(s - 8);
        }
        return null;
    }

    /* renamed from: a */
    private static Metadata m50278a(C6836r rVar, int i) {
        rVar.m47594d(12);
        while (rVar.m47595d() < i) {
            int d = rVar.m47595d();
            int s = rVar.m47577s();
            if (rVar.m47577s() == AbstractC6208a.f19037aH) {
                rVar.m47596c(d);
                return m50269b(rVar, d + s);
            }
            rVar.m47594d(s - 8);
        }
        return null;
    }

    /* renamed from: b */
    private static Metadata m50269b(C6836r rVar, int i) {
        rVar.m47594d(8);
        ArrayList arrayList = new ArrayList();
        while (rVar.m47595d() < i) {
            Metadata.Entry a = C6220e.m50198a(rVar);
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
    private static long m50279a(C6836r rVar) {
        int i = 8;
        rVar.m47596c(8);
        if (AbstractC6208a.m50253a(rVar.m47577s()) != 0) {
            i = 16;
        }
        rVar.m47594d(i);
        return rVar.m47579q();
    }

    /* renamed from: b */
    private static C6207f m50270b(C6836r rVar) {
        boolean z;
        int i = 8;
        rVar.m47596c(8);
        int a = AbstractC6208a.m50253a(rVar.m47577s());
        rVar.m47594d(a == 0 ? 8 : 16);
        int s = rVar.m47577s();
        rVar.m47594d(4);
        int d = rVar.m47595d();
        if (a == 0) {
            i = 4;
        }
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= i) {
                z = true;
                break;
            } else if (rVar.f22633a[d + i3] != -1) {
                z = false;
                break;
            } else {
                i3++;
            }
        }
        long j = C6011c.f17743b;
        if (z) {
            rVar.m47594d(i);
        } else {
            long q = a == 0 ? rVar.m47579q() : rVar.m47612A();
            if (q != 0) {
                j = q;
            }
        }
        rVar.m47594d(16);
        int s2 = rVar.m47577s();
        int s3 = rVar.m47577s();
        rVar.m47594d(4);
        int s4 = rVar.m47577s();
        int s5 = rVar.m47577s();
        if (s2 == 0 && s3 == 65536 && s4 == -65536 && s5 == 0) {
            i2 = 90;
        } else if (s2 == 0 && s3 == -65536 && s4 == 65536 && s5 == 0) {
            i2 = 270;
        } else if (s2 == -65536 && s3 == 0 && s4 == 0 && s5 == -65536) {
            i2 = 180;
        }
        return new C6207f(s, j, i2);
    }

    /* renamed from: c */
    private static int m50267c(C6836r rVar) {
        rVar.m47596c(16);
        int s = rVar.m47577s();
        if (s == f18971c) {
            return 1;
        }
        if (s == f18970b) {
            return 2;
        }
        if (s == f18972d || s == f18973e || s == f18974f || s == f18975g) {
            return 3;
        }
        return s == f18976h ? 4 : -1;
    }

    /* renamed from: d */
    private static Pair<Long, String> m50264d(C6836r rVar) {
        int i = 8;
        rVar.m47596c(8);
        int a = AbstractC6208a.m50253a(rVar.m47577s());
        rVar.m47594d(a == 0 ? 8 : 16);
        long q = rVar.m47579q();
        if (a == 0) {
            i = 4;
        }
        rVar.m47594d(i);
        int i2 = rVar.m47587i();
        return Pair.create(Long.valueOf(q), "" + ((char) (((i2 >> 10) & 31) + 96)) + ((char) (((i2 >> 5) & 31) + 96)) + ((char) ((i2 & 31) + 96)));
    }

    /* renamed from: a */
    private static C6204c m50272a(C6836r rVar, int i, int i2, String str, DrmInitData drmInitData, boolean z) throws ParserException {
        rVar.m47596c(12);
        int s = rVar.m47577s();
        C6204c cVar = new C6204c(s);
        for (int i3 = 0; i3 < s; i3++) {
            int d = rVar.m47595d();
            int s2 = rVar.m47577s();
            C6808a.m47823a(s2 > 0, "childAtomSize should be positive");
            int s3 = rVar.m47577s();
            if (s3 == AbstractC6208a.f19081g || s3 == AbstractC6208a.f19082h || s3 == AbstractC6208a.f19054ae || s3 == AbstractC6208a.f19066aq || s3 == AbstractC6208a.f19083i || s3 == AbstractC6208a.f19084j || s3 == AbstractC6208a.f19085k || s3 == AbstractC6208a.f19045aP || s3 == AbstractC6208a.f19046aQ) {
                m50276a(rVar, s3, d, s2, i, i2, drmInitData, cVar, i3);
            } else if (s3 == AbstractC6208a.f19088n || s3 == AbstractC6208a.f19055af || s3 == AbstractC6208a.f19093s || s3 == AbstractC6208a.f19095u || s3 == AbstractC6208a.f19097w || s3 == AbstractC6208a.f19100z || s3 == AbstractC6208a.f19098x || s3 == AbstractC6208a.f19099y || s3 == AbstractC6208a.f19033aD || s3 == AbstractC6208a.f19034aE || s3 == AbstractC6208a.f19091q || s3 == AbstractC6208a.f19092r || s3 == AbstractC6208a.f19089o || s3 == AbstractC6208a.f19049aT) {
                m50274a(rVar, s3, d, s2, i, str, z, drmInitData, cVar, i3);
            } else if (s3 == AbstractC6208a.f19064ao || s3 == AbstractC6208a.f19075az || s3 == AbstractC6208a.f19030aA || s3 == AbstractC6208a.f19031aB || s3 == AbstractC6208a.f19032aC) {
                m50275a(rVar, s3, d, s2, i, str, cVar);
            } else if (s3 == AbstractC6208a.f19048aS) {
                cVar.f18989c = Format.m51125a(Integer.toString(i), C6828n.f22568ah, (String) null, -1, (DrmInitData) null);
            }
            rVar.m47596c(d + s2);
        }
        return cVar;
    }

    /* renamed from: a */
    private static void m50275a(C6836r rVar, int i, int i2, int i3, int i4, String str, C6204c cVar) throws ParserException {
        rVar.m47596c(i2 + 8 + 8);
        int i5 = AbstractC6208a.f19064ao;
        String str2 = C6828n.f22559Z;
        List list = null;
        long j = Long.MAX_VALUE;
        if (i != i5) {
            if (i == AbstractC6208a.f19075az) {
                int i6 = (i3 - 8) - 8;
                byte[] bArr = new byte[i6];
                rVar.m47600a(bArr, 0, i6);
                list = Collections.singletonList(bArr);
                str2 = C6828n.f22561aa;
            } else if (i == AbstractC6208a.f19030aA) {
                str2 = C6828n.f22562ab;
            } else if (i == AbstractC6208a.f19031aB) {
                j = 0;
            } else if (i == AbstractC6208a.f19032aC) {
                cVar.f18991e = 1;
                str2 = C6828n.f22563ac;
            } else {
                throw new IllegalStateException();
            }
        }
        cVar.f18989c = Format.m51128a(Integer.toString(i4), str2, (String) null, -1, 0, str, -1, (DrmInitData) null, j, list);
    }

    /* renamed from: a */
    private static void m50276a(C6836r rVar, int i, int i2, int i3, int i4, int i5, DrmInitData drmInitData, C6204c cVar, int i6) throws ParserException {
        DrmInitData drmInitData2 = drmInitData;
        rVar.m47596c(i2 + 8 + 8);
        rVar.m47594d(16);
        int i7 = rVar.m47587i();
        int i8 = rVar.m47587i();
        rVar.m47594d(50);
        int d = rVar.m47595d();
        String str = null;
        int i9 = i;
        if (i9 == AbstractC6208a.f19054ae) {
            Pair<Integer, C6230j> c = m50265c(rVar, i2, i3);
            if (c != null) {
                i9 = ((Integer) c.first).intValue();
                drmInitData2 = drmInitData2 == null ? null : drmInitData2.m50727a(((C6230j) c.second).f19261b);
                cVar.f18988b[i6] = (C6230j) c.second;
            }
            rVar.m47596c(d);
        }
        DrmInitData drmInitData3 = drmInitData2;
        List<byte[]> list = null;
        byte[] bArr = null;
        boolean z = false;
        float f = 1.0f;
        int i10 = -1;
        while (d - i2 < i3) {
            rVar.m47596c(d);
            int d2 = rVar.m47595d();
            int s = rVar.m47577s();
            if (s == 0 && rVar.m47595d() - i2 == i3) {
                break;
            }
            C6808a.m47823a(s > 0, "childAtomSize should be positive");
            int s2 = rVar.m47577s();
            if (s2 == AbstractC6208a.f19015M) {
                C6808a.m47822b(str == null);
                rVar.m47596c(d2 + 8);
                C6853a a = C6853a.m47515a(rVar);
                list = a.f22691a;
                cVar.f18990d = a.f22692b;
                if (!z) {
                    f = a.f22695e;
                }
                str = "video/avc";
            } else if (s2 == AbstractC6208a.f19016N) {
                C6808a.m47822b(str == null);
                rVar.m47596c(d2 + 8);
                C6854b a2 = C6854b.m47513a(rVar);
                list = a2.f22696a;
                cVar.f18990d = a2.f22697b;
                str = C6828n.f22580i;
            } else if (s2 == AbstractC6208a.f19047aR) {
                C6808a.m47822b(str == null);
                str = i9 == AbstractC6208a.f19045aP ? C6828n.f22581j : C6828n.f22582k;
            } else if (s2 == AbstractC6208a.f19086l) {
                C6808a.m47822b(str == null);
                str = "video/3gpp";
            } else if (s2 == AbstractC6208a.f19017O) {
                C6808a.m47822b(str == null);
                Pair<String, byte[]> d3 = m50263d(rVar, d2);
                str = (String) d3.first;
                list = Collections.singletonList(d3.second);
            } else if (s2 == AbstractC6208a.f19063an) {
                f = m50266c(rVar, d2);
                z = true;
            } else if (s2 == AbstractC6208a.f19043aN) {
                bArr = m50262d(rVar, d2, s);
            } else if (s2 == AbstractC6208a.f19042aM) {
                int h = rVar.m47588h();
                rVar.m47594d(3);
                if (h == 0) {
                    int h2 = rVar.m47588h();
                    if (h2 == 0) {
                        i10 = 0;
                    } else if (h2 == 1) {
                        i10 = 1;
                    } else if (h2 == 2) {
                        i10 = 2;
                    } else if (h2 == 3) {
                        i10 = 3;
                    }
                }
            }
            d += s;
        }
        if (str != null) {
            cVar.f18989c = Format.m51135a(Integer.toString(i4), str, (String) null, -1, -1, i7, i8, -1.0f, list, i5, f, bArr, i10, (ColorInfo) null, drmInitData3);
        }
    }

    /* renamed from: a */
    private static Pair<long[], long[]> m50283a(AbstractC6208a.C6209a aVar) {
        AbstractC6208a.C6210b d;
        if (aVar == null || (d = aVar.m50248d(AbstractC6208a.f19024V)) == null) {
            return Pair.create(null, null);
        }
        C6836r rVar = d.f19105aV;
        rVar.m47596c(8);
        int a = AbstractC6208a.m50253a(rVar.m47577s());
        int y = rVar.m47571y();
        long[] jArr = new long[y];
        long[] jArr2 = new long[y];
        for (int i = 0; i < y; i++) {
            jArr[i] = a == 1 ? rVar.m47612A() : rVar.m47579q();
            jArr2[i] = a == 1 ? rVar.m47575u() : rVar.m47577s();
            if (rVar.m47585k() == 1) {
                rVar.m47594d(2);
            } else {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
        }
        return Pair.create(jArr, jArr2);
    }

    /* renamed from: c */
    private static float m50266c(C6836r rVar, int i) {
        rVar.m47596c(i + 8);
        return rVar.m47571y() / rVar.m47571y();
    }

    /* renamed from: a */
    private static void m50274a(C6836r rVar, int i, int i2, int i3, int i4, String str, boolean z, DrmInitData drmInitData, C6204c cVar, int i5) throws ParserException {
        int i6;
        int i7;
        int i8;
        String str2;
        String str3;
        DrmInitData drmInitData2;
        int i9;
        int i10;
        String str4;
        int i11;
        int i12;
        int i13 = i2;
        DrmInitData drmInitData3 = drmInitData;
        rVar.m47596c(i13 + 8 + 8);
        if (z) {
            i6 = rVar.m47587i();
            rVar.m47594d(6);
        } else {
            rVar.m47594d(8);
            i6 = 0;
        }
        if (i6 == 0 || i6 == 1) {
            i7 = rVar.m47587i();
            rVar.m47594d(6);
            i8 = rVar.m47573w();
            if (i6 == 1) {
                rVar.m47594d(16);
            }
        } else if (i6 == 2) {
            rVar.m47594d(16);
            i8 = (int) Math.round(rVar.m47610C());
            int y = rVar.m47571y();
            rVar.m47594d(20);
            i7 = y;
        } else {
            return;
        }
        int d = rVar.m47595d();
        int i14 = i;
        if (i14 == AbstractC6208a.f19055af) {
            Pair<Integer, C6230j> c = m50265c(rVar, i13, i3);
            if (c != null) {
                i14 = ((Integer) c.first).intValue();
                drmInitData3 = drmInitData3 == null ? null : drmInitData3.m50727a(((C6230j) c.second).f19261b);
                cVar.f18988b[i5] = (C6230j) c.second;
            }
            rVar.m47596c(d);
        }
        DrmInitData drmInitData4 = drmInitData3;
        int i15 = AbstractC6208a.f19093s;
        String str5 = C6828n.f22594w;
        if (i14 == i15) {
            str2 = C6828n.f22597z;
        } else if (i14 == AbstractC6208a.f19095u) {
            str2 = C6828n.f22534A;
        } else if (i14 == AbstractC6208a.f19097w) {
            str2 = C6828n.f22537D;
        } else if (i14 == AbstractC6208a.f19098x || i14 == AbstractC6208a.f19099y) {
            str2 = C6828n.f22538E;
        } else if (i14 == AbstractC6208a.f19100z) {
            str2 = C6828n.f22539F;
        } else if (i14 == AbstractC6208a.f19033aD) {
            str2 = "audio/3gpp";
        } else if (i14 == AbstractC6208a.f19034aE) {
            str2 = C6828n.f22543J;
        } else if (i14 == AbstractC6208a.f19091q || i14 == AbstractC6208a.f19092r) {
            str2 = str5;
        } else if (i14 == AbstractC6208a.f19089o) {
            str2 = "audio/mpeg";
        } else {
            str2 = i14 == AbstractC6208a.f19049aT ? C6828n.f22545L : null;
        }
        int i16 = i8;
        int i17 = d;
        int i18 = i7;
        byte[] bArr = null;
        String str6 = str2;
        while (i17 - i13 < i3) {
            rVar.m47596c(i17);
            int s = rVar.m47577s();
            C6808a.m47823a(s > 0, "childAtomSize should be positive");
            int s2 = rVar.m47577s();
            if (s2 == AbstractC6208a.f19017O || (z && s2 == AbstractC6208a.f19090p)) {
                i10 = s;
                str4 = str6;
                i9 = i17;
                str3 = str5;
                drmInitData2 = drmInitData4;
                int b = s2 == AbstractC6208a.f19017O ? i9 : m50268b(rVar, i9, i10);
                if (b != -1) {
                    Pair<String, byte[]> d2 = m50263d(rVar, b);
                    str6 = (String) d2.first;
                    bArr = (byte[]) d2.second;
                    if (C6828n.f22589r.equals(str6)) {
                        Pair<Integer, Integer> a = C6818d.m47705a(bArr);
                        i16 = ((Integer) a.first).intValue();
                        i18 = ((Integer) a.second).intValue();
                    }
                    i17 = i9 + i10;
                    i13 = i2;
                    drmInitData4 = drmInitData2;
                    str5 = str3;
                }
            } else {
                if (s2 == AbstractC6208a.f19094t) {
                    rVar.m47596c(i17 + 8);
                    cVar.f18989c = C5970a.m50939a(rVar, Integer.toString(i4), str, drmInitData4);
                } else if (s2 == AbstractC6208a.f19096v) {
                    rVar.m47596c(i17 + 8);
                    cVar.f18989c = C5970a.m50935b(rVar, Integer.toString(i4), str, drmInitData4);
                } else {
                    if (s2 == AbstractC6208a.f19003A) {
                        i12 = s;
                        str4 = str6;
                        i11 = i17;
                        str3 = str5;
                        drmInitData2 = drmInitData4;
                        cVar.f18989c = Format.m51130a(Integer.toString(i4), str6, null, -1, -1, i18, i16, null, drmInitData2, 0, str);
                    } else {
                        i12 = s;
                        str4 = str6;
                        i11 = i17;
                        str3 = str5;
                        drmInitData2 = drmInitData4;
                        if (s2 == AbstractC6208a.f19049aT) {
                            i10 = i12;
                            byte[] bArr2 = new byte[i10];
                            i9 = i11;
                            rVar.m47596c(i9);
                            rVar.m47600a(bArr2, 0, i10);
                            bArr = bArr2;
                        }
                    }
                    i10 = i12;
                    i9 = i11;
                }
                i10 = s;
                str4 = str6;
                i9 = i17;
                str3 = str5;
                drmInitData2 = drmInitData4;
            }
            str6 = str4;
            i17 = i9 + i10;
            i13 = i2;
            drmInitData4 = drmInitData2;
            str5 = str3;
        }
        String str7 = str6;
        String str8 = str5;
        DrmInitData drmInitData5 = drmInitData4;
        int i19 = 2;
        if (cVar.f18989c == null && str7 != null) {
            if (!str8.equals(str7)) {
                i19 = -1;
            }
            cVar.f18989c = Format.m51132a(Integer.toString(i4), str7, (String) null, -1, -1, i18, i16, i19, bArr == null ? null : Collections.singletonList(bArr), drmInitData5, 0, str);
        }
    }

    /* renamed from: b */
    private static int m50268b(C6836r rVar, int i, int i2) {
        int d = rVar.m47595d();
        while (d - i < i2) {
            rVar.m47596c(d);
            int s = rVar.m47577s();
            C6808a.m47823a(s > 0, "childAtomSize should be positive");
            if (rVar.m47577s() == AbstractC6208a.f19017O) {
                return d;
            }
            d += s;
        }
        return -1;
    }

    /* renamed from: d */
    private static Pair<String, byte[]> m50263d(C6836r rVar, int i) {
        rVar.m47596c(i + 8 + 4);
        rVar.m47594d(1);
        m50261e(rVar);
        rVar.m47594d(2);
        int h = rVar.m47588h();
        if ((h & 128) != 0) {
            rVar.m47594d(2);
        }
        if ((h & 64) != 0) {
            rVar.m47594d(rVar.m47587i());
        }
        if ((h & 32) != 0) {
            rVar.m47594d(2);
        }
        rVar.m47594d(1);
        m50261e(rVar);
        String a = C6828n.m47657a(rVar.m47588h());
        if ("audio/mpeg".equals(a) || C6828n.f22537D.equals(a) || C6828n.f22538E.equals(a)) {
            return Pair.create(a, null);
        }
        rVar.m47594d(12);
        rVar.m47594d(1);
        int e = m50261e(rVar);
        byte[] bArr = new byte[e];
        rVar.m47600a(bArr, 0, e);
        return Pair.create(a, bArr);
    }

    /* renamed from: c */
    private static Pair<Integer, C6230j> m50265c(C6836r rVar, int i, int i2) {
        Pair<Integer, C6230j> a;
        int d = rVar.m47595d();
        while (d - i < i2) {
            rVar.m47596c(d);
            int s = rVar.m47577s();
            C6808a.m47823a(s > 0, "childAtomSize should be positive");
            if (rVar.m47577s() == AbstractC6208a.f19050aa && (a = m50277a(rVar, d, s)) != null) {
                return a;
            }
            d += s;
        }
        return null;
    }

    /* renamed from: a */
    static Pair<Integer, C6230j> m50277a(C6836r rVar, int i, int i2) {
        int i3 = i + 8;
        String str = null;
        Integer num = null;
        int i4 = -1;
        int i5 = 0;
        while (i3 - i < i2) {
            rVar.m47596c(i3);
            int s = rVar.m47577s();
            int s2 = rVar.m47577s();
            if (s2 == AbstractC6208a.f19056ag) {
                num = Integer.valueOf(rVar.m47577s());
            } else if (s2 == AbstractC6208a.f19051ab) {
                rVar.m47594d(4);
                str = rVar.m47592e(4);
            } else if (s2 == AbstractC6208a.f19052ac) {
                i4 = i3;
                i5 = s;
            }
            i3 += s;
        }
        if (!C6011c.f17752bd.equals(str) && !C6011c.f17753be.equals(str) && !C6011c.f17754bf.equals(str) && !C6011c.f17755bg.equals(str)) {
            return null;
        }
        boolean z = true;
        C6808a.m47823a(num != null, "frma atom is mandatory");
        C6808a.m47823a(i4 != -1, "schi atom is mandatory");
        C6230j a = m50273a(rVar, i4, i5, str);
        if (a == null) {
            z = false;
        }
        C6808a.m47823a(z, "tenc atom is mandatory");
        return Pair.create(num, a);
    }

    /* renamed from: a */
    private static C6230j m50273a(C6836r rVar, int i, int i2, String str) {
        int i3;
        int i4;
        int i5 = i + 8;
        while (true) {
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            rVar.m47596c(i5);
            int s = rVar.m47577s();
            if (rVar.m47577s() == AbstractC6208a.f19053ad) {
                int a = AbstractC6208a.m50253a(rVar.m47577s());
                rVar.m47594d(1);
                if (a == 0) {
                    rVar.m47594d(1);
                    i4 = 0;
                    i3 = 0;
                } else {
                    int h = rVar.m47588h();
                    i4 = (h & 240) >> 4;
                    i3 = h & 15;
                }
                boolean z = rVar.m47588h() == 1;
                int h2 = rVar.m47588h();
                byte[] bArr2 = new byte[16];
                rVar.m47600a(bArr2, 0, bArr2.length);
                if (z && h2 == 0) {
                    int h3 = rVar.m47588h();
                    bArr = new byte[h3];
                    rVar.m47600a(bArr, 0, h3);
                }
                return new C6230j(z, str, h2, bArr2, i4, i3, bArr);
            }
            i5 += s;
        }
    }

    /* renamed from: d */
    private static byte[] m50262d(C6836r rVar, int i, int i2) {
        int i3 = i + 8;
        while (i3 - i < i2) {
            rVar.m47596c(i3);
            int s = rVar.m47577s();
            if (rVar.m47577s() == AbstractC6208a.f19044aO) {
                return Arrays.copyOfRange(rVar.f22633a, i3, s + i3);
            }
            i3 += s;
        }
        return null;
    }

    /* renamed from: e */
    private static int m50261e(C6836r rVar) {
        int h = rVar.m47588h();
        int i = h & 127;
        while ((h & 128) == 128) {
            h = rVar.m47588h();
            i = (i << 7) | (h & 127);
        }
        return i;
    }

    /* renamed from: a */
    private static boolean m50271a(long[] jArr, long j, long j2, long j3) {
        int length = jArr.length - 1;
        return jArr[0] <= j2 && j2 < jArr[C6812ad.m47797a(3, 0, length)] && jArr[C6812ad.m47797a(jArr.length - 3, 0, length)] < j3 && j3 <= j;
    }

    private AtomParsers() {
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$a */
    /* loaded from: classes4.dex */
    private static final class C6202a {

        /* renamed from: a */
        public final int f18978a;

        /* renamed from: b */
        public int f18979b;

        /* renamed from: c */
        public int f18980c;

        /* renamed from: d */
        public long f18981d;

        /* renamed from: e */
        private final boolean f18982e;

        /* renamed from: f */
        private final C6836r f18983f;

        /* renamed from: g */
        private final C6836r f18984g;

        /* renamed from: h */
        private int f18985h;

        /* renamed from: i */
        private int f18986i;

        public C6202a(C6836r rVar, C6836r rVar2, boolean z) {
            this.f18984g = rVar;
            this.f18983f = rVar2;
            this.f18982e = z;
            rVar2.m47596c(12);
            this.f18978a = rVar2.m47571y();
            rVar.m47596c(12);
            this.f18986i = rVar.m47571y();
            C6808a.m47821b(rVar.m47577s() != 1 ? false : true, "first_chunk must be 1");
            this.f18979b = -1;
        }

        /* renamed from: a */
        public boolean m50260a() {
            int i = this.f18979b + 1;
            this.f18979b = i;
            if (i == this.f18978a) {
                return false;
            }
            this.f18981d = this.f18982e ? this.f18983f.m47612A() : this.f18983f.m47579q();
            if (this.f18979b == this.f18985h) {
                this.f18980c = this.f18984g.m47571y();
                this.f18984g.m47594d(4);
                int i2 = this.f18986i - 1;
                this.f18986i = i2;
                this.f18985h = i2 > 0 ? this.f18984g.m47571y() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$f */
    /* loaded from: classes4.dex */
    public static final class C6207f {

        /* renamed from: a */
        private final int f19000a;

        /* renamed from: b */
        private final long f19001b;

        /* renamed from: c */
        private final int f19002c;

        public C6207f(int i, long j, int i2) {
            this.f19000a = i;
            this.f19001b = j;
            this.f19002c = i2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$c */
    /* loaded from: classes4.dex */
    public static final class C6204c {

        /* renamed from: a */
        public static final int f18987a = 8;

        /* renamed from: b */
        public final C6230j[] f18988b;

        /* renamed from: c */
        public Format f18989c;

        /* renamed from: d */
        public int f18990d;

        /* renamed from: e */
        public int f18991e = 0;

        public C6204c(int i) {
            this.f18988b = new C6230j[i];
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$d */
    /* loaded from: classes4.dex */
    static final class C6205d implements AbstractC6203b {

        /* renamed from: a */
        private final int f18992a;

        /* renamed from: b */
        private final int f18993b;

        /* renamed from: c */
        private final C6836r f18994c;

        public C6205d(AbstractC6208a.C6210b bVar) {
            this.f18994c = bVar.f19105aV;
            this.f18994c.m47596c(12);
            this.f18992a = this.f18994c.m47571y();
            this.f18993b = this.f18994c.m47571y();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC6203b
        /* renamed from: a */
        public int mo50259a() {
            return this.f18993b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC6203b
        /* renamed from: b */
        public int mo50258b() {
            int i = this.f18992a;
            return i == 0 ? this.f18994c.m47571y() : i;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC6203b
        /* renamed from: c */
        public boolean mo50257c() {
            return this.f18992a != 0;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.mp4.AtomParsers$e */
    /* loaded from: classes4.dex */
    static final class C6206e implements AbstractC6203b {

        /* renamed from: a */
        private final C6836r f18995a;

        /* renamed from: b */
        private final int f18996b;

        /* renamed from: c */
        private final int f18997c;

        /* renamed from: d */
        private int f18998d;

        /* renamed from: e */
        private int f18999e;

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC6203b
        /* renamed from: c */
        public boolean mo50257c() {
            return false;
        }

        public C6206e(AbstractC6208a.C6210b bVar) {
            this.f18995a = bVar.f19105aV;
            this.f18995a.m47596c(12);
            this.f18997c = this.f18995a.m47571y() & 255;
            this.f18996b = this.f18995a.m47571y();
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC6203b
        /* renamed from: a */
        public int mo50259a() {
            return this.f18996b;
        }

        @Override // com.google.android.exoplayer2.extractor.mp4.AtomParsers.AbstractC6203b
        /* renamed from: b */
        public int mo50258b() {
            int i = this.f18997c;
            if (i == 8) {
                return this.f18995a.m47588h();
            }
            if (i == 16) {
                return this.f18995a.m47587i();
            }
            int i2 = this.f18998d;
            this.f18998d = i2 + 1;
            if (i2 % 2 != 0) {
                return this.f18999e & 15;
            }
            this.f18999e = this.f18995a.m47588h();
            return (this.f18999e & 240) >> 4;
        }
    }
}
