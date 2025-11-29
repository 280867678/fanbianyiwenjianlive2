package com.google.android.exoplayer2;

import android.annotation.TargetApi;
import android.content.Context;
import android.media.AudioManager;
import androidx.core.view.PointerIconCompat;
import com.google.android.exoplayer2.util.C2855ab;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.UUID;

/* renamed from: com.google.android.exoplayer2.C */
/* loaded from: classes.dex */
public final class C2423C {

    /* renamed from: A */
    public static final int f15058A = 8;

    /* renamed from: B */
    public static final int f15059B = 14;

    /* renamed from: C */
    public static final int f15060C;

    /* renamed from: D */
    public static final int f15061D = 4;

    /* renamed from: E */
    public static final int f15062E = 8;

    /* renamed from: F */
    public static final int f15063F = 3;

    /* renamed from: G */
    public static final int f15064G = 5;

    /* renamed from: H */
    public static final int f15065H = 2;

    /* renamed from: I */
    public static final int f15066I = 1;

    /* renamed from: J */
    public static final int f15067J = 0;

    /* renamed from: K */
    public static final int f15068K = Integer.MIN_VALUE;

    /* renamed from: L */
    public static final int f15069L = 3;

    /* renamed from: M */
    public static final int f15070M = 3;

    /* renamed from: N */
    public static final int f15071N = 2;

    /* renamed from: O */
    public static final int f15072O = 4;

    /* renamed from: P */
    public static final int f15073P = 1;

    /* renamed from: Q */
    public static final int f15074Q = 0;

    /* renamed from: R */
    public static final int f15075R = 1;

    /* renamed from: S */
    public static final int f15076S = 4;

    /* renamed from: T */
    public static final int f15077T = 11;

    /* renamed from: U */
    public static final int f15078U = 12;

    /* renamed from: V */
    public static final int f15079V = 13;

    /* renamed from: W */
    public static final int f15080W = 14;

    /* renamed from: X */
    public static final int f15081X = 1;

    /* renamed from: Y */
    public static final int f15082Y = 5;

    /* renamed from: Z */
    public static final int f15083Z = 9;

    /* renamed from: a */
    public static final long f15084a = Long.MIN_VALUE;

    /* renamed from: aA */
    public static final int f15085aA = -5;

    /* renamed from: aB */
    public static final int f15086aB = 0;

    /* renamed from: aC */
    public static final int f15087aC = 1;

    /* renamed from: aD */
    public static final int f15088aD = 2;

    /* renamed from: aE */
    public static final int f15089aE = 3;

    /* renamed from: aF */
    public static final int f15090aF = 4;

    /* renamed from: aG */
    public static final int f15091aG = 5;

    /* renamed from: aH */
    public static final int f15092aH = 6;

    /* renamed from: aI */
    public static final int f15093aI = 10000;

    /* renamed from: aJ */
    public static final int f15094aJ = -1;

    /* renamed from: aK */
    public static final int f15095aK = 0;

    /* renamed from: aL */
    public static final int f15096aL = 1;

    /* renamed from: aM */
    public static final int f15097aM = 2;

    /* renamed from: aN */
    public static final int f15098aN = 3;

    /* renamed from: aO */
    public static final int f15099aO = 4;

    /* renamed from: aP */
    public static final int f15100aP = 5;

    /* renamed from: aQ */
    public static final int f15101aQ = 10000;

    /* renamed from: aR */
    public static final int f15102aR = 0;

    /* renamed from: aS */
    public static final int f15103aS = 1;

    /* renamed from: aT */
    public static final int f15104aT = 2;

    /* renamed from: aU */
    public static final int f15105aU = 3;

    /* renamed from: aV */
    public static final int f15106aV = 4;

    /* renamed from: aW */
    public static final int f15107aW = 10000;

    /* renamed from: aX */
    public static final int f15108aX = 65536;

    /* renamed from: aY */
    public static final int f15109aY = 13107200;

    /* renamed from: aZ */
    public static final int f15110aZ = 3538944;

    /* renamed from: aa */
    public static final int f15111aa = 8;

    /* renamed from: ab */
    public static final int f15112ab = 7;

    /* renamed from: ac */
    public static final int f15113ac = 10;

    /* renamed from: ad */
    public static final int f15114ad = 6;

    /* renamed from: ae */
    public static final int f15115ae = 0;

    /* renamed from: af */
    public static final int f15116af = 2;

    /* renamed from: ag */
    public static final int f15117ag = 3;

    /* renamed from: ah */
    public static final int f15118ah = 1;

    /* renamed from: ai */
    public static final int f15119ai = 4;

    /* renamed from: aj */
    public static final int f15120aj = 1073741824;

    /* renamed from: ak */
    public static final int f15121ak = Integer.MIN_VALUE;

    /* renamed from: al */
    public static final int f15122al = 1;

    /* renamed from: am */
    public static final int f15123am = 2;

    /* renamed from: an */
    public static final int f15124an = 1;

    /* renamed from: ao */
    public static final int f15125ao = 1;

    /* renamed from: ap */
    public static final int f15126ap = 2;

    /* renamed from: aq */
    public static final int f15127aq = 4;

    /* renamed from: ar */
    public static final String f15128ar = "und";

    /* renamed from: as */
    public static final int f15129as = 0;

    /* renamed from: at */
    public static final int f15130at = 1;

    /* renamed from: au */
    public static final int f15131au = 2;

    /* renamed from: av */
    public static final int f15132av = 3;

    /* renamed from: aw */
    public static final int f15133aw = -1;

    /* renamed from: ax */
    public static final int f15134ax = -2;

    /* renamed from: ay */
    public static final int f15135ay = -3;

    /* renamed from: az */
    public static final int f15136az = -4;

    /* renamed from: b */
    public static final long f15137b = -9223372036854775807L;

    /* renamed from: bA */
    public static final int f15138bA = 7;

    /* renamed from: bB */
    public static final int f15139bB = 2;

    /* renamed from: bC */
    public static final int f15140bC = 1;

    /* renamed from: bD */
    public static final int f15141bD = 0;

    /* renamed from: bE */
    public static final int f15142bE = -1000;

    /* renamed from: ba */
    public static final int f15143ba = 131072;

    /* renamed from: bb */
    public static final int f15144bb = 131072;

    /* renamed from: bc */
    public static final int f15145bc = 16777216;

    /* renamed from: bd */
    public static final String f15146bd = "cenc";

    /* renamed from: be */
    public static final String f15147be = "cbc1";

    /* renamed from: bf */
    public static final String f15148bf = "cens";

    /* renamed from: bg */
    public static final String f15149bg = "cbcs";

    /* renamed from: bh */
    public static final UUID f15150bh;

    /* renamed from: bi */
    public static final UUID f15151bi;

    /* renamed from: bj */
    public static final UUID f15152bj;

    /* renamed from: bk */
    public static final UUID f15153bk;

    /* renamed from: bl */
    public static final UUID f15154bl;

    /* renamed from: bm */
    public static final int f15155bm = 1;

    /* renamed from: bn */
    public static final int f15156bn = 2;

    /* renamed from: bo */
    public static final int f15157bo = 3;

    /* renamed from: bp */
    public static final int f15158bp = 4;

    /* renamed from: bq */
    public static final int f15159bq = 10000;

    /* renamed from: br */
    public static final int f15160br = 0;

    /* renamed from: bs */
    public static final int f15161bs = 1;

    /* renamed from: bt */
    public static final int f15162bt = 2;

    /* renamed from: bu */
    public static final int f15163bu = 3;

    /* renamed from: bv */
    public static final int f15164bv = 1;

    /* renamed from: bw */
    public static final int f15165bw = 2;

    /* renamed from: bx */
    public static final int f15166bx = 6;

    /* renamed from: by */
    public static final int f15167by = 3;

    /* renamed from: bz */
    public static final int f15168bz = 6;

    /* renamed from: c */
    public static final int f15169c = -1;

    /* renamed from: d */
    public static final int f15170d = -1;

    /* renamed from: e */
    public static final int f15171e = -1;

    /* renamed from: f */
    public static final int f15172f = -1;

    /* renamed from: g */
    public static final long f15173g = 1000000;

    /* renamed from: h */
    public static final long f15174h = 1000000000;

    /* renamed from: i */
    public static final String f15175i = "US-ASCII";

    /* renamed from: j */
    public static final String f15176j = "UTF-8";

    /* renamed from: k */
    public static final String f15177k = "UTF-16";

    /* renamed from: l */
    public static final String f15178l = "serif";

    /* renamed from: m */
    public static final String f15179m = "sans-serif";

    /* renamed from: n */
    public static final int f15180n = 0;

    /* renamed from: o */
    public static final int f15181o = 1;

    /* renamed from: p */
    public static final int f15182p = 2;

    /* renamed from: q */
    public static final int f15183q = 0;

    /* renamed from: r */
    public static final int f15184r = 0;

    /* renamed from: s */
    public static final int f15185s = 3;

    /* renamed from: t */
    public static final int f15186t = 2;

    /* renamed from: u */
    public static final int f15187u = Integer.MIN_VALUE;

    /* renamed from: v */
    public static final int f15188v = 1073741824;

    /* renamed from: w */
    public static final int f15189w = 4;

    /* renamed from: x */
    public static final int f15190x = 5;

    /* renamed from: y */
    public static final int f15191y = 6;

    /* renamed from: z */
    public static final int f15192z = 7;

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
    public static long m26389b(long j) {
        return (j == f15137b || j == Long.MIN_VALUE) ? j : j * 1000;
    }

    private C2423C() {
    }

    static {
        f15060C = C2855ab.f20360a < 23 ? PointerIconCompat.f5372u : 6396;
        f15150bh = new UUID(0L, 0L);
        f15151bi = new UUID(1186680826959645954L, -5988876978535335093L);
        f15152bj = new UUID(-2129748144642739255L, 8654423357094679310L);
        f15153bk = new UUID(-1301668207276963122L, -6645017420763422227L);
        f15154bl = new UUID(-7348484286925749626L, -6083546864340672619L);
    }

    /* renamed from: a */
    public static long m26391a(long j) {
        return (j == f15137b || j == Long.MIN_VALUE) ? j : j / 1000;
    }

    @TargetApi(21)
    /* renamed from: a */
    public static int m26390a(Context context) {
        return ((AudioManager) context.getSystemService("audio")).generateAudioSessionId();
    }
}
