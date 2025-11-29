package com.google.android.exoplayer2;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import com.google.android.exoplayer2.util.C6812ad;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.c */
/* loaded from: classes4.dex */
public final class C6011c {

    /* renamed from: A */
    public static final int f17664A = 8;

    /* renamed from: B */
    public static final int f17665B = 14;

    /* renamed from: C */
    public static final int f17666C;

    /* renamed from: D */
    public static final int f17667D = 4;

    /* renamed from: E */
    public static final int f17668E = 8;

    /* renamed from: F */
    public static final int f17669F = 3;

    /* renamed from: G */
    public static final int f17670G = 5;

    /* renamed from: H */
    public static final int f17671H = 2;

    /* renamed from: I */
    public static final int f17672I = 1;

    /* renamed from: J */
    public static final int f17673J = 0;

    /* renamed from: K */
    public static final int f17674K = Integer.MIN_VALUE;

    /* renamed from: L */
    public static final int f17675L = 3;

    /* renamed from: M */
    public static final int f17676M = 3;

    /* renamed from: N */
    public static final int f17677N = 2;

    /* renamed from: O */
    public static final int f17678O = 4;

    /* renamed from: P */
    public static final int f17679P = 1;

    /* renamed from: Q */
    public static final int f17680Q = 0;

    /* renamed from: R */
    public static final int f17681R = 1;

    /* renamed from: S */
    public static final int f17682S = 4;

    /* renamed from: T */
    public static final int f17683T = 11;

    /* renamed from: U */
    public static final int f17684U = 12;

    /* renamed from: V */
    public static final int f17685V = 13;

    /* renamed from: W */
    public static final int f17686W = 14;

    /* renamed from: X */
    public static final int f17687X = 1;

    /* renamed from: Y */
    public static final int f17688Y = 5;

    /* renamed from: Z */
    public static final int f17689Z = 9;

    /* renamed from: a */
    public static final long f17690a = Long.MIN_VALUE;

    /* renamed from: aA */
    public static final int f17691aA = -5;

    /* renamed from: aB */
    public static final int f17692aB = 0;

    /* renamed from: aC */
    public static final int f17693aC = 1;

    /* renamed from: aD */
    public static final int f17694aD = 2;

    /* renamed from: aE */
    public static final int f17695aE = 3;

    /* renamed from: aF */
    public static final int f17696aF = 4;

    /* renamed from: aG */
    public static final int f17697aG = 5;

    /* renamed from: aH */
    public static final int f17698aH = 6;

    /* renamed from: aI */
    public static final int f17699aI = 10000;

    /* renamed from: aJ */
    public static final int f17700aJ = -1;

    /* renamed from: aK */
    public static final int f17701aK = 0;

    /* renamed from: aL */
    public static final int f17702aL = 1;

    /* renamed from: aM */
    public static final int f17703aM = 2;

    /* renamed from: aN */
    public static final int f17704aN = 3;

    /* renamed from: aO */
    public static final int f17705aO = 4;

    /* renamed from: aP */
    public static final int f17706aP = 5;

    /* renamed from: aQ */
    public static final int f17707aQ = 10000;

    /* renamed from: aR */
    public static final int f17708aR = 0;

    /* renamed from: aS */
    public static final int f17709aS = 1;

    /* renamed from: aT */
    public static final int f17710aT = 2;

    /* renamed from: aU */
    public static final int f17711aU = 3;

    /* renamed from: aV */
    public static final int f17712aV = 4;

    /* renamed from: aW */
    public static final int f17713aW = 10000;

    /* renamed from: aX */
    public static final int f17714aX = 65536;

    /* renamed from: aY */
    public static final int f17715aY = 13107200;

    /* renamed from: aZ */
    public static final int f17716aZ = 3538944;

    /* renamed from: aa */
    public static final int f17717aa = 8;

    /* renamed from: ab */
    public static final int f17718ab = 7;

    /* renamed from: ac */
    public static final int f17719ac = 10;

    /* renamed from: ad */
    public static final int f17720ad = 6;

    /* renamed from: ae */
    public static final int f17721ae = 0;

    /* renamed from: af */
    public static final int f17722af = 2;

    /* renamed from: ag */
    public static final int f17723ag = 3;

    /* renamed from: ah */
    public static final int f17724ah = 1;

    /* renamed from: ai */
    public static final int f17725ai = 4;

    /* renamed from: aj */
    public static final int f17726aj = 1073741824;

    /* renamed from: ak */
    public static final int f17727ak = Integer.MIN_VALUE;

    /* renamed from: al */
    public static final int f17728al = 1;

    /* renamed from: am */
    public static final int f17729am = 2;

    /* renamed from: an */
    public static final int f17730an = 1;

    /* renamed from: ao */
    public static final int f17731ao = 1;

    /* renamed from: ap */
    public static final int f17732ap = 2;

    /* renamed from: aq */
    public static final int f17733aq = 4;

    /* renamed from: ar */
    public static final String f17734ar = "und";

    /* renamed from: as */
    public static final int f17735as = 0;

    /* renamed from: at */
    public static final int f17736at = 1;

    /* renamed from: au */
    public static final int f17737au = 2;

    /* renamed from: av */
    public static final int f17738av = 3;

    /* renamed from: aw */
    public static final int f17739aw = -1;

    /* renamed from: ax */
    public static final int f17740ax = -2;

    /* renamed from: ay */
    public static final int f17741ay = -3;

    /* renamed from: az */
    public static final int f17742az = -4;

    /* renamed from: b */
    public static final long f17743b = -9223372036854775807L;

    /* renamed from: bA */
    public static final int f17744bA = 7;

    /* renamed from: bB */
    public static final int f17745bB = 2;

    /* renamed from: bC */
    public static final int f17746bC = 1;

    /* renamed from: bD */
    public static final int f17747bD = 0;

    /* renamed from: bE */
    public static final int f17748bE = -1000;

    /* renamed from: ba */
    public static final int f17749ba = 131072;

    /* renamed from: bb */
    public static final int f17750bb = 131072;

    /* renamed from: bc */
    public static final int f17751bc = 16777216;

    /* renamed from: bd */
    public static final String f17752bd = "cenc";

    /* renamed from: be */
    public static final String f17753be = "cbc1";

    /* renamed from: bf */
    public static final String f17754bf = "cens";

    /* renamed from: bg */
    public static final String f17755bg = "cbcs";

    /* renamed from: bh */
    public static final UUID f17756bh;

    /* renamed from: bi */
    public static final UUID f17757bi;

    /* renamed from: bj */
    public static final UUID f17758bj;

    /* renamed from: bk */
    public static final UUID f17759bk;

    /* renamed from: bl */
    public static final UUID f17760bl;

    /* renamed from: bm */
    public static final int f17761bm = 1;

    /* renamed from: bn */
    public static final int f17762bn = 2;

    /* renamed from: bo */
    public static final int f17763bo = 3;

    /* renamed from: bp */
    public static final int f17764bp = 4;

    /* renamed from: bq */
    public static final int f17765bq = 10000;

    /* renamed from: br */
    public static final int f17766br = 0;

    /* renamed from: bs */
    public static final int f17767bs = 1;

    /* renamed from: bt */
    public static final int f17768bt = 2;

    /* renamed from: bu */
    public static final int f17769bu = 3;

    /* renamed from: bv */
    public static final int f17770bv = 1;

    /* renamed from: bw */
    public static final int f17771bw = 2;

    /* renamed from: bx */
    public static final int f17772bx = 6;

    /* renamed from: by */
    public static final int f17773by = 3;

    /* renamed from: bz */
    public static final int f17774bz = 6;

    /* renamed from: c */
    public static final int f17775c = -1;

    /* renamed from: d */
    public static final int f17776d = -1;

    /* renamed from: e */
    public static final int f17777e = -1;

    /* renamed from: f */
    public static final int f17778f = -1;

    /* renamed from: g */
    public static final long f17779g = 1000000;

    /* renamed from: h */
    public static final long f17780h = 1000000000;

    /* renamed from: i */
    public static final String f17781i = "US-ASCII";

    /* renamed from: j */
    public static final String f17782j = "UTF-8";

    /* renamed from: k */
    public static final String f17783k = "UTF-16";

    /* renamed from: l */
    public static final String f17784l = "serif";

    /* renamed from: m */
    public static final String f17785m = "sans-serif";

    /* renamed from: n */
    public static final int f17786n = 0;

    /* renamed from: o */
    public static final int f17787o = 1;

    /* renamed from: p */
    public static final int f17788p = 2;

    /* renamed from: q */
    public static final int f17789q = 0;

    /* renamed from: r */
    public static final int f17790r = 0;

    /* renamed from: s */
    public static final int f17791s = 3;

    /* renamed from: t */
    public static final int f17792t = 2;

    /* renamed from: u */
    public static final int f17793u = Integer.MIN_VALUE;

    /* renamed from: v */
    public static final int f17794v = 1073741824;

    /* renamed from: w */
    public static final int f17795w = 4;

    /* renamed from: x */
    public static final int f17796x = 5;

    /* renamed from: y */
    public static final int f17797y = 6;

    /* renamed from: z */
    public static final int f17798z = 7;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$a */
    /* loaded from: classes3.dex */
    public @interface AbstractC6012a {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$b */
    /* loaded from: classes3.dex */
    public @interface AbstractC6013b {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$c */
    /* loaded from: classes3.dex */
    public @interface AbstractC6014c {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$d */
    /* loaded from: classes3.dex */
    public @interface AbstractC6015d {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$e */
    /* loaded from: classes3.dex */
    public @interface AbstractC6016e {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$f */
    /* loaded from: classes3.dex */
    public @interface AbstractC6017f {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$g */
    /* loaded from: classes3.dex */
    public @interface AbstractC6018g {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$h */
    /* loaded from: classes3.dex */
    public @interface AbstractC6019h {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$i */
    /* loaded from: classes3.dex */
    public @interface AbstractC6020i {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$j */
    /* loaded from: classes3.dex */
    public @interface AbstractC6021j {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$k */
    /* loaded from: classes3.dex */
    public @interface AbstractC6022k {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$l */
    /* loaded from: classes3.dex */
    public @interface AbstractC6023l {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$m */
    /* loaded from: classes3.dex */
    public @interface AbstractC6024m {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$n */
    /* loaded from: classes3.dex */
    public @interface AbstractC6025n {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.c$o */
    /* loaded from: classes3.dex */
    public @interface AbstractC6026o {
    }

    /* renamed from: b */
    public static long m50781b(long j) {
        return (j == f17743b || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    private C6011c() {
    }

    static {
        f17666C = C6812ad.f22479a < 23 ? 1020 : 6396;
        f17756bh = new UUID(0L, 0L);
        f17757bi = new UUID(1186680826959645954L, -5988876978535335093L);
        f17758bj = new UUID(-2129748144642739255L, 8654423357094679310L);
        f17759bk = new UUID(-1301668207276963122L, -6645017420763422227L);
        f17760bl = new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    /* renamed from: a */
    public static long m50783a(long j) {
        return (j == f17743b || j == Long.MIN_VALUE) ? j : j / 1000;
    }

    @TargetApi(21)
    /* renamed from: a */
    public static int m50782a(Context context) {
        return ((AudioManager) context.getSystemService("audio")).generateAudioSessionId();
    }
}
