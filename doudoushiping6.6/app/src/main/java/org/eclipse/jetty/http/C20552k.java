package org.eclipse.jetty.http;

import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.C20594f;

/* renamed from: org.eclipse.jetty.http.k */
/* loaded from: classes.dex */
public class C20552k extends C20594f {

    /* renamed from: A */
    public static final String f63452A = "Expect";

    /* renamed from: D */
    public static final String f63455D = "Host";

    /* renamed from: E */
    public static final String f63456E = "If-Match";

    /* renamed from: F */
    public static final String f63457F = "If-Modified-Since";

    /* renamed from: G */
    public static final String f63458G = "If-None-Match";

    /* renamed from: I */
    public static final String f63460I = "If-Unmodified-Since";

    /* renamed from: L */
    public static final String f63463L = "Proxy-Authorization";

    /* renamed from: M */
    public static final String f63464M = "Range";

    /* renamed from: O */
    public static final String f63466O = "Referer";

    /* renamed from: P */
    public static final String f63467P = "TE";

    /* renamed from: Q */
    public static final String f63468Q = "User-Agent";

    /* renamed from: X */
    public static final String f63475X = "ETag";

    /* renamed from: Y */
    public static final String f63476Y = "Location";

    /* renamed from: a */
    public static final String f63478a = "Connection";

    /* renamed from: aA */
    public static final int f63479aA = 17;

    /* renamed from: aB */
    public static final int f63480aB = 18;

    /* renamed from: aC */
    public static final int f63481aC = 19;

    /* renamed from: aD */
    public static final int f63482aD = 20;

    /* renamed from: aE */
    public static final int f63483aE = 21;

    /* renamed from: aF */
    public static final int f63484aF = 22;

    /* renamed from: aG */
    public static final int f63485aG = 23;

    /* renamed from: aH */
    public static final int f63486aH = 24;

    /* renamed from: aI */
    public static final int f63487aI = 25;

    /* renamed from: aJ */
    public static final int f63488aJ = 26;

    /* renamed from: aK */
    public static final int f63489aK = 27;

    /* renamed from: aL */
    public static final int f63490aL = 28;

    /* renamed from: aM */
    public static final int f63491aM = 29;

    /* renamed from: aN */
    public static final int f63492aN = 30;

    /* renamed from: aO */
    public static final int f63493aO = 31;

    /* renamed from: aP */
    public static final int f63494aP = 32;

    /* renamed from: aQ */
    public static final int f63495aQ = 33;

    /* renamed from: aR */
    public static final int f63496aR = 34;

    /* renamed from: aS */
    public static final int f63497aS = 35;

    /* renamed from: aT */
    public static final int f63498aT = 36;

    /* renamed from: aU */
    public static final int f63499aU = 37;

    /* renamed from: aV */
    public static final int f63500aV = 38;

    /* renamed from: aW */
    public static final int f63501aW = 39;

    /* renamed from: aX */
    public static final int f63502aX = 40;

    /* renamed from: aY */
    public static final int f63503aY = 41;

    /* renamed from: aZ */
    public static final int f63504aZ = 42;

    /* renamed from: ab */
    public static final String f63506ab = "Server";

    /* renamed from: af */
    public static final String f63510af = "Cookie";

    /* renamed from: aj */
    public static final String f63514aj = "identity";

    /* renamed from: ak */
    public static final int f63515ak = 1;

    /* renamed from: al */
    public static final int f63516al = 2;

    /* renamed from: am */
    public static final int f63517am = 3;

    /* renamed from: an */
    public static final int f63518an = 4;

    /* renamed from: ao */
    public static final int f63519ao = 5;

    /* renamed from: ap */
    public static final int f63520ap = 6;

    /* renamed from: aq */
    public static final int f63521aq = 7;

    /* renamed from: ar */
    public static final int f63522ar = 8;

    /* renamed from: as */
    public static final int f63523as = 9;

    /* renamed from: at */
    public static final int f63524at = 10;

    /* renamed from: au */
    public static final int f63525au = 11;

    /* renamed from: av */
    public static final int f63526av = 12;

    /* renamed from: aw */
    public static final int f63527aw = 13;

    /* renamed from: ax */
    public static final int f63528ax = 14;

    /* renamed from: ay */
    public static final int f63529ay = 15;

    /* renamed from: az */
    public static final int f63530az = 16;

    /* renamed from: b */
    public static final String f63531b = "Cache-Control";

    /* renamed from: ba */
    public static final int f63558ba = 43;

    /* renamed from: bb */
    public static final int f63559bb = 44;

    /* renamed from: bc */
    public static final int f63560bc = 45;

    /* renamed from: bd */
    public static final int f63561bd = 46;

    /* renamed from: be */
    public static final int f63562be = 47;

    /* renamed from: bf */
    public static final int f63563bf = 48;

    /* renamed from: bg */
    public static final int f63564bg = 49;

    /* renamed from: bh */
    public static final int f63565bh = 50;

    /* renamed from: bi */
    public static final int f63566bi = 51;

    /* renamed from: bj */
    public static final int f63567bj = 52;

    /* renamed from: bk */
    public static final int f63568bk = 53;

    /* renamed from: bl */
    public static final int f63569bl = 54;

    /* renamed from: bm */
    public static final int f63570bm = 55;

    /* renamed from: bn */
    public static final int f63571bn = 56;

    /* renamed from: bo */
    public static final int f63572bo = 57;

    /* renamed from: bp */
    public static final int f63573bp = 58;

    /* renamed from: bq */
    public static final int f63574bq = 59;

    /* renamed from: br */
    public static final int f63575br = 60;

    /* renamed from: bs */
    public static final int f63576bs = 61;

    /* renamed from: c */
    public static final String f63584c = "Date";

    /* renamed from: h */
    public static final String f63618h = "Upgrade";

    /* renamed from: k */
    public static final String f63621k = "Negotiate";

    /* renamed from: l */
    public static final String f63622l = "Allow";

    /* renamed from: m */
    public static final String f63623m = "Content-Encoding";

    /* renamed from: n */
    public static final String f63624n = "Content-Language";

    /* renamed from: o */
    public static final String f63625o = "Content-Length";

    /* renamed from: q */
    public static final String f63627q = "Content-MD5";

    /* renamed from: r */
    public static final String f63628r = "Content-Range";

    /* renamed from: s */
    public static final String f63629s = "Content-Type";

    /* renamed from: t */
    public static final String f63630t = "Expires";

    /* renamed from: u */
    public static final String f63631u = "Last-Modified";

    /* renamed from: v */
    public static final String f63632v = "Accept";

    /* renamed from: w */
    public static final String f63633w = "Accept-Charset";

    /* renamed from: x */
    public static final String f63634x = "Accept-Encoding";

    /* renamed from: z */
    public static final String f63636z = "Authorization";

    /* renamed from: bt */
    public static final C20552k f63577bt = new C20552k();

    /* renamed from: bu */
    public static final AbstractC20592e f63578bu = f63577bt.m5431a("Host", 27);

    /* renamed from: bv */
    public static final AbstractC20592e f63579bv = f63577bt.m5431a("Accept", 19);

    /* renamed from: bw */
    public static final AbstractC20592e f63580bw = f63577bt.m5431a("Accept-Charset", 20);

    /* renamed from: bx */
    public static final AbstractC20592e f63581bx = f63577bt.m5431a("Accept-Encoding", 21);

    /* renamed from: y */
    public static final String f63635y = "Accept-Language";

    /* renamed from: by */
    public static final AbstractC20592e f63582by = f63577bt.m5431a(f63635y, 22);

    /* renamed from: bz */
    public static final AbstractC20592e f63583bz = f63577bt.m5431a("Content-Length", 12);

    /* renamed from: bA */
    public static final AbstractC20592e f63532bA = f63577bt.m5431a("Connection", 1);

    /* renamed from: bB */
    public static final AbstractC20592e f63533bB = f63577bt.m5431a("Cache-Control", 57);

    /* renamed from: bC */
    public static final AbstractC20592e f63534bC = f63577bt.m5431a("Date", 2);

    /* renamed from: d */
    public static final String f63614d = "Pragma";

    /* renamed from: bD */
    public static final AbstractC20592e f63535bD = f63577bt.m5431a(f63614d, 3);

    /* renamed from: f */
    public static final String f63616f = "Trailer";

    /* renamed from: bE */
    public static final AbstractC20592e f63536bE = f63577bt.m5431a(f63616f, 4);

    /* renamed from: g */
    public static final String f63617g = "Transfer-Encoding";

    /* renamed from: bF */
    public static final AbstractC20592e f63537bF = f63577bt.m5431a(f63617g, 5);

    /* renamed from: bG */
    public static final AbstractC20592e f63538bG = f63577bt.m5431a("Upgrade", 6);

    /* renamed from: i */
    public static final String f63619i = "Via";

    /* renamed from: bH */
    public static final AbstractC20592e f63539bH = f63577bt.m5431a(f63619i, 7);

    /* renamed from: j */
    public static final String f63620j = "Warning";

    /* renamed from: bI */
    public static final AbstractC20592e f63540bI = f63577bt.m5431a(f63620j, 8);

    /* renamed from: bJ */
    public static final AbstractC20592e f63541bJ = f63577bt.m5431a("Allow", 9);

    /* renamed from: bK */
    public static final AbstractC20592e f63542bK = f63577bt.m5431a("Content-Encoding", 10);

    /* renamed from: bL */
    public static final AbstractC20592e f63543bL = f63577bt.m5431a("Content-Language", 11);

    /* renamed from: p */
    public static final String f63626p = "Content-Location";

    /* renamed from: bM */
    public static final AbstractC20592e f63544bM = f63577bt.m5431a(f63626p, 13);

    /* renamed from: bN */
    public static final AbstractC20592e f63545bN = f63577bt.m5431a("Content-MD5", 14);

    /* renamed from: bO */
    public static final AbstractC20592e f63546bO = f63577bt.m5431a("Content-Range", 15);

    /* renamed from: bP */
    public static final AbstractC20592e f63547bP = f63577bt.m5431a("Content-Type", 16);

    /* renamed from: bQ */
    public static final AbstractC20592e f63548bQ = f63577bt.m5431a("Expires", 17);

    /* renamed from: bR */
    public static final AbstractC20592e f63549bR = f63577bt.m5431a("Last-Modified", 18);

    /* renamed from: bS */
    public static final AbstractC20592e f63550bS = f63577bt.m5431a("Authorization", 23);

    /* renamed from: bT */
    public static final AbstractC20592e f63551bT = f63577bt.m5431a("Expect", 24);

    /* renamed from: B */
    public static final String f63453B = "Forwarded";

    /* renamed from: bU */
    public static final AbstractC20592e f63552bU = f63577bt.m5431a(f63453B, 25);

    /* renamed from: C */
    public static final String f63454C = "From";

    /* renamed from: bV */
    public static final AbstractC20592e f63553bV = f63577bt.m5431a(f63454C, 26);

    /* renamed from: bW */
    public static final AbstractC20592e f63554bW = f63577bt.m5431a("If-Match", 28);

    /* renamed from: bX */
    public static final AbstractC20592e f63555bX = f63577bt.m5431a("If-Modified-Since", 29);

    /* renamed from: bY */
    public static final AbstractC20592e f63556bY = f63577bt.m5431a("If-None-Match", 30);

    /* renamed from: H */
    public static final String f63459H = "If-Range";

    /* renamed from: bZ */
    public static final AbstractC20592e f63557bZ = f63577bt.m5431a(f63459H, 31);

    /* renamed from: ca */
    public static final AbstractC20592e f63588ca = f63577bt.m5431a("If-Unmodified-Since", 32);

    /* renamed from: J */
    public static final String f63461J = "Keep-Alive";

    /* renamed from: cb */
    public static final AbstractC20592e f63589cb = f63577bt.m5431a(f63461J, 33);

    /* renamed from: K */
    public static final String f63462K = "Max-Forwards";

    /* renamed from: cc */
    public static final AbstractC20592e f63590cc = f63577bt.m5431a(f63462K, 34);

    /* renamed from: cd */
    public static final AbstractC20592e f63591cd = f63577bt.m5431a("Proxy-Authorization", 35);

    /* renamed from: ce */
    public static final AbstractC20592e f63592ce = f63577bt.m5431a("Range", 36);

    /* renamed from: N */
    public static final String f63465N = "Request-Range";

    /* renamed from: cf */
    public static final AbstractC20592e f63593cf = f63577bt.m5431a(f63465N, 37);

    /* renamed from: cg */
    public static final AbstractC20592e f63594cg = f63577bt.m5431a("Referer", 38);

    /* renamed from: ch */
    public static final AbstractC20592e f63595ch = f63577bt.m5431a("TE", 39);

    /* renamed from: ci */
    public static final AbstractC20592e f63596ci = f63577bt.m5431a("User-Agent", 40);

    /* renamed from: R */
    public static final String f63469R = "X-Forwarded-For";

    /* renamed from: cj */
    public static final AbstractC20592e f63597cj = f63577bt.m5431a(f63469R, 41);

    /* renamed from: S */
    public static final String f63470S = "X-Forwarded-Proto";

    /* renamed from: ck */
    public static final AbstractC20592e f63598ck = f63577bt.m5431a(f63470S, 59);

    /* renamed from: T */
    public static final String f63471T = "X-Forwarded-Server";

    /* renamed from: cl */
    public static final AbstractC20592e f63599cl = f63577bt.m5431a(f63471T, 60);

    /* renamed from: U */
    public static final String f63472U = "X-Forwarded-Host";

    /* renamed from: cm */
    public static final AbstractC20592e f63600cm = f63577bt.m5431a(f63472U, 61);

    /* renamed from: V */
    public static final String f63473V = "Accept-Ranges";

    /* renamed from: cn */
    public static final AbstractC20592e f63601cn = f63577bt.m5431a(f63473V, 42);

    /* renamed from: W */
    public static final String f63474W = "Age";

    /* renamed from: co */
    public static final AbstractC20592e f63602co = f63577bt.m5431a(f63474W, 43);

    /* renamed from: cp */
    public static final AbstractC20592e f63603cp = f63577bt.m5431a("ETag", 44);

    /* renamed from: cq */
    public static final AbstractC20592e f63604cq = f63577bt.m5431a("Location", 45);

    /* renamed from: Z */
    public static final String f63477Z = "Proxy-Authenticate";

    /* renamed from: cr */
    public static final AbstractC20592e f63605cr = f63577bt.m5431a(f63477Z, 46);

    /* renamed from: aa */
    public static final String f63505aa = "Retry-After";

    /* renamed from: cs */
    public static final AbstractC20592e f63606cs = f63577bt.m5431a(f63505aa, 47);

    /* renamed from: ct */
    public static final AbstractC20592e f63607ct = f63577bt.m5431a("Server", 48);

    /* renamed from: ac */
    public static final String f63507ac = "Servlet-Engine";

    /* renamed from: cu */
    public static final AbstractC20592e f63608cu = f63577bt.m5431a(f63507ac, 49);

    /* renamed from: ad */
    public static final String f63508ad = "Vary";

    /* renamed from: cv */
    public static final AbstractC20592e f63609cv = f63577bt.m5431a(f63508ad, 50);

    /* renamed from: ae */
    public static final String f63509ae = "WWW-Authenticate";

    /* renamed from: cw */
    public static final AbstractC20592e f63610cw = f63577bt.m5431a(f63509ae, 51);

    /* renamed from: cx */
    public static final AbstractC20592e f63611cx = f63577bt.m5431a("Cookie", 52);

    /* renamed from: ag */
    public static final String f63511ag = "Set-Cookie";

    /* renamed from: cy */
    public static final AbstractC20592e f63612cy = f63577bt.m5431a(f63511ag, 53);

    /* renamed from: ah */
    public static final String f63512ah = "Set-Cookie2";

    /* renamed from: cz */
    public static final AbstractC20592e f63613cz = f63577bt.m5431a(f63512ah, 54);

    /* renamed from: ai */
    public static final String f63513ai = "MIME-Version";

    /* renamed from: cA */
    public static final AbstractC20592e f63585cA = f63577bt.m5431a(f63513ai, 55);

    /* renamed from: cB */
    public static final AbstractC20592e f63586cB = f63577bt.m5431a("identity", 56);

    /* renamed from: e */
    public static final String f63615e = "Proxy-Connection";

    /* renamed from: cC */
    public static final AbstractC20592e f63587cC = f63577bt.m5431a(f63615e, 58);
}
