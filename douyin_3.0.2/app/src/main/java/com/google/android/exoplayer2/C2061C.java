package com.google.android.exoplayer2;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import androidx.core.view.PointerIconCompat;
import com.google.android.exoplayer2.util.C2493ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.C */
/* loaded from: classes.dex */
public final class C2061C {

    /* renamed from: A */
    public static final int f13032A = 8;

    /* renamed from: B */
    public static final int f13033B = 14;

    /* renamed from: C */
    public static final int f13034C;

    /* renamed from: D */
    public static final int f13035D = 4;

    /* renamed from: E */
    public static final int f13036E = 8;

    /* renamed from: F */
    public static final int f13037F = 3;

    /* renamed from: G */
    public static final int f13038G = 5;

    /* renamed from: H */
    public static final int f13039H = 2;

    /* renamed from: I */
    public static final int f13040I = 1;

    /* renamed from: J */
    public static final int f13041J = 0;

    /* renamed from: K */
    public static final int f13042K = Integer.MIN_VALUE;

    /* renamed from: L */
    public static final int f13043L = 3;

    /* renamed from: M */
    public static final int f13044M = 3;

    /* renamed from: N */
    public static final int f13045N = 2;

    /* renamed from: O */
    public static final int f13046O = 4;

    /* renamed from: P */
    public static final int f13047P = 1;

    /* renamed from: Q */
    public static final int f13048Q = 0;

    /* renamed from: R */
    public static final int f13049R = 1;

    /* renamed from: S */
    public static final int f13050S = 4;

    /* renamed from: T */
    public static final int f13051T = 11;

    /* renamed from: U */
    public static final int f13052U = 12;

    /* renamed from: V */
    public static final int f13053V = 13;

    /* renamed from: W */
    public static final int f13054W = 14;

    /* renamed from: X */
    public static final int f13055X = 1;

    /* renamed from: Y */
    public static final int f13056Y = 5;

    /* renamed from: Z */
    public static final int f13057Z = 9;

    /* renamed from: a */
    public static final long f13058a = Long.MIN_VALUE;

    /* renamed from: aA */
    public static final int f13059aA = -5;

    /* renamed from: aB */
    public static final int f13060aB = 0;

    /* renamed from: aC */
    public static final int f13061aC = 1;

    /* renamed from: aD */
    public static final int f13062aD = 2;

    /* renamed from: aE */
    public static final int f13063aE = 3;

    /* renamed from: aF */
    public static final int f13064aF = 4;

    /* renamed from: aG */
    public static final int f13065aG = 5;

    /* renamed from: aH */
    public static final int f13066aH = 6;

    /* renamed from: aI */
    public static final int f13067aI = 10000;

    /* renamed from: aJ */
    public static final int f13068aJ = -1;

    /* renamed from: aK */
    public static final int f13069aK = 0;

    /* renamed from: aL */
    public static final int f13070aL = 1;

    /* renamed from: aM */
    public static final int f13071aM = 2;

    /* renamed from: aN */
    public static final int f13072aN = 3;

    /* renamed from: aO */
    public static final int f13073aO = 4;

    /* renamed from: aP */
    public static final int f13074aP = 5;

    /* renamed from: aQ */
    public static final int f13075aQ = 10000;

    /* renamed from: aR */
    public static final int f13076aR = 0;

    /* renamed from: aS */
    public static final int f13077aS = 1;

    /* renamed from: aT */
    public static final int f13078aT = 2;

    /* renamed from: aU */
    public static final int f13079aU = 3;

    /* renamed from: aV */
    public static final int f13080aV = 4;

    /* renamed from: aW */
    public static final int f13081aW = 10000;

    /* renamed from: aX */
    public static final int f13082aX = 65536;

    /* renamed from: aY */
    public static final int f13083aY = 13107200;

    /* renamed from: aZ */
    public static final int f13084aZ = 3538944;

    /* renamed from: aa */
    public static final int f13085aa = 8;

    /* renamed from: ab */
    public static final int f13086ab = 7;

    /* renamed from: ac */
    public static final int f13087ac = 10;

    /* renamed from: ad */
    public static final int f13088ad = 6;

    /* renamed from: ae */
    public static final int f13089ae = 0;

    /* renamed from: af */
    public static final int f13090af = 2;

    /* renamed from: ag */
    public static final int f13091ag = 3;

    /* renamed from: ah */
    public static final int f13092ah = 1;

    /* renamed from: ai */
    public static final int f13093ai = 4;

    /* renamed from: aj */
    public static final int f13094aj = 1073741824;

    /* renamed from: ak */
    public static final int f13095ak = Integer.MIN_VALUE;

    /* renamed from: al */
    public static final int f13096al = 1;

    /* renamed from: am */
    public static final int f13097am = 2;

    /* renamed from: an */
    public static final int f13098an = 1;

    /* renamed from: ao */
    public static final int f13099ao = 1;

    /* renamed from: ap */
    public static final int f13100ap = 2;

    /* renamed from: aq */
    public static final int f13101aq = 4;

    /* renamed from: ar */
    public static final String f13102ar = "und";

    /* renamed from: as */
    public static final int f13103as = 0;

    /* renamed from: at */
    public static final int f13104at = 1;

    /* renamed from: au */
    public static final int f13105au = 2;

    /* renamed from: av */
    public static final int f13106av = 3;

    /* renamed from: aw */
    public static final int f13107aw = -1;

    /* renamed from: ax */
    public static final int f13108ax = -2;

    /* renamed from: ay */
    public static final int f13109ay = -3;

    /* renamed from: az */
    public static final int f13110az = -4;

    /* renamed from: b */
    public static final long f13111b = -9223372036854775807L;

    /* renamed from: bA */
    public static final int f13112bA = 7;

    /* renamed from: bB */
    public static final int f13113bB = 2;

    /* renamed from: bC */
    public static final int f13114bC = 1;

    /* renamed from: bD */
    public static final int f13115bD = 0;

    /* renamed from: bE */
    public static final int f13116bE = -1000;

    /* renamed from: ba */
    public static final int f13117ba = 131072;

    /* renamed from: bb */
    public static final int f13118bb = 131072;

    /* renamed from: bc */
    public static final int f13119bc = 16777216;

    /* renamed from: bd */
    public static final String f13120bd = "cenc";

    /* renamed from: be */
    public static final String f13121be = "cbc1";

    /* renamed from: bf */
    public static final String f13122bf = "cens";

    /* renamed from: bg */
    public static final String f13123bg = "cbcs";

    /* renamed from: bh */
    public static final UUID f13124bh;

    /* renamed from: bi */
    public static final UUID f13125bi;

    /* renamed from: bj */
    public static final UUID f13126bj;

    /* renamed from: bk */
    public static final UUID f13127bk;

    /* renamed from: bl */
    public static final UUID f13128bl;

    /* renamed from: bm */
    public static final int f13129bm = 1;

    /* renamed from: bn */
    public static final int f13130bn = 2;

    /* renamed from: bo */
    public static final int f13131bo = 3;

    /* renamed from: bp */
    public static final int f13132bp = 4;

    /* renamed from: bq */
    public static final int f13133bq = 10000;

    /* renamed from: br */
    public static final int f13134br = 0;

    /* renamed from: bs */
    public static final int f13135bs = 1;

    /* renamed from: bt */
    public static final int f13136bt = 2;

    /* renamed from: bu */
    public static final int f13137bu = 3;

    /* renamed from: bv */
    public static final int f13138bv = 1;

    /* renamed from: bw */
    public static final int f13139bw = 2;

    /* renamed from: bx */
    public static final int f13140bx = 6;

    /* renamed from: by */
    public static final int f13141by = 3;

    /* renamed from: bz */
    public static final int f13142bz = 6;

    /* renamed from: c */
    public static final int f13143c = -1;

    /* renamed from: d */
    public static final int f13144d = -1;

    /* renamed from: e */
    public static final int f13145e = -1;

    /* renamed from: f */
    public static final int f13146f = -1;

    /* renamed from: g */
    public static final long f13147g = 1000000;

    /* renamed from: h */
    public static final long f13148h = 1000000000;

    /* renamed from: i */
    public static final String f13149i = "US-ASCII";

    /* renamed from: j */
    public static final String f13150j = "UTF-8";

    /* renamed from: k */
    public static final String f13151k = "UTF-16";

    /* renamed from: l */
    public static final String f13152l = "serif";

    /* renamed from: m */
    public static final String f13153m = "sans-serif";

    /* renamed from: n */
    public static final int f13154n = 0;

    /* renamed from: o */
    public static final int f13155o = 1;

    /* renamed from: p */
    public static final int f13156p = 2;

    /* renamed from: q */
    public static final int f13157q = 0;

    /* renamed from: r */
    public static final int f13158r = 0;

    /* renamed from: s */
    public static final int f13159s = 3;

    /* renamed from: t */
    public static final int f13160t = 2;

    /* renamed from: u */
    public static final int f13161u = Integer.MIN_VALUE;

    /* renamed from: v */
    public static final int f13162v = 1073741824;

    /* renamed from: w */
    public static final int f13163w = 4;

    /* renamed from: x */
    public static final int f13164x = 5;

    /* renamed from: y */
    public static final int f13165y = 6;

    /* renamed from: z */
    public static final int f13166z = 7;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$AudioContentType */
    /* loaded from: classes.dex */
    public @interface AudioContentType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$AudioFlags */
    /* loaded from: classes.dex */
    public @interface AudioFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$AudioUsage */
    /* loaded from: classes.dex */
    public @interface AudioUsage {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$BufferFlags */
    /* loaded from: classes.dex */
    public @interface BufferFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$ColorRange */
    /* loaded from: classes.dex */
    public @interface ColorRange {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$ColorSpace */
    /* loaded from: classes.dex */
    public @interface ColorSpace {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$ColorTransfer */
    /* loaded from: classes.dex */
    public @interface ColorTransfer {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$ContentType */
    /* loaded from: classes.dex */
    public @interface ContentType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$CryptoMode */
    /* loaded from: classes.dex */
    public @interface CryptoMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$Encoding */
    /* loaded from: classes.dex */
    public @interface Encoding {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$PcmEncoding */
    /* loaded from: classes.dex */
    public @interface PcmEncoding {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$SelectionFlags */
    /* loaded from: classes.dex */
    public @interface SelectionFlags {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$StereoMode */
    /* loaded from: classes.dex */
    public @interface StereoMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$StreamType */
    /* loaded from: classes.dex */
    public @interface StreamType {
    }

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.google.android.exoplayer2.C$VideoScalingMode */
    /* loaded from: classes.dex */
    public @interface VideoScalingMode {
    }

    /* renamed from: b */
    public static long m23804b(long j) {
        return (j == f13111b || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    private C2061C() {
    }

    static {
        f13034C = C2493ab.f18334a < 23 ? PointerIconCompat.f4193u : 6396;
        f13124bh = new UUID(0L, 0L);
        f13125bi = new UUID(1186680826959645954L, -5988876978535335093L);
        f13126bj = new UUID(-2129748144642739255L, 8654423357094679310L);
        f13127bk = new UUID(-1301668207276963122L, -6645017420763422227L);
        f13128bl = new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    /* renamed from: a */
    public static long m23806a(long j) {
        return (j == f13111b || j == Long.MIN_VALUE) ? j : j / 1000;
    }

    @TargetApi(21)
    /* renamed from: a */
    public static int m23805a(Context context) {
        return ((AudioManager) context.getSystemService("audio")).generateAudioSessionId();
    }
}
