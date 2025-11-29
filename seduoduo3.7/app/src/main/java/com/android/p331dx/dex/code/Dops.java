package com.android.p331dx.dex.code;

import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.dex.code.form.Form10t;
import com.android.p331dx.dex.code.form.Form10x;
import com.android.p331dx.dex.code.form.Form11n;
import com.android.p331dx.dex.code.form.Form11x;
import com.android.p331dx.dex.code.form.Form12x;
import com.android.p331dx.dex.code.form.Form20t;
import com.android.p331dx.dex.code.form.Form21c;
import com.android.p331dx.dex.code.form.Form21h;
import com.android.p331dx.dex.code.form.Form21s;
import com.android.p331dx.dex.code.form.Form21t;
import com.android.p331dx.dex.code.form.Form22b;
import com.android.p331dx.dex.code.form.Form22c;
import com.android.p331dx.dex.code.form.Form22s;
import com.android.p331dx.dex.code.form.Form22t;
import com.android.p331dx.dex.code.form.Form22x;
import com.android.p331dx.dex.code.form.Form23x;
import com.android.p331dx.dex.code.form.Form30t;
import com.android.p331dx.dex.code.form.Form31c;
import com.android.p331dx.dex.code.form.Form31i;
import com.android.p331dx.dex.code.form.Form31t;
import com.android.p331dx.dex.code.form.Form32x;
import com.android.p331dx.dex.code.form.Form35c;
import com.android.p331dx.dex.code.form.Form3rc;
import com.android.p331dx.dex.code.form.Form45cc;
import com.android.p331dx.dex.code.form.Form4rcc;
import com.android.p331dx.dex.code.form.Form51l;
import com.android.p331dx.dex.code.form.SpecialFormat;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.android.dx.dex.code.Dops */
/* loaded from: classes.dex */
public final class Dops {

    /* renamed from: b */
    public static final Dop f9759b = new Dop(-1, -1, -1, SpecialFormat.f9962a, false);

    /* renamed from: c */
    public static final Dop f9764c = new Dop(0, 0, -1, Form10x.f9937a, false);

    /* renamed from: d */
    public static final Dop f9769d = new Dop(1, 1, 2, Form12x.f9940a, true);

    /* renamed from: e */
    public static final Dop f9774e = new Dop(2, 1, 3, Form22x.f9950a, true);

    /* renamed from: f */
    public static final Dop f9779f = new Dop(3, 1, -1, Form32x.f9956a, true);

    /* renamed from: g */
    public static final Dop f9784g = new Dop(4, 4, 5, Form12x.f9940a, true);

    /* renamed from: h */
    public static final Dop f9789h = new Dop(5, 4, 6, Form22x.f9950a, true);

    /* renamed from: i */
    public static final Dop f9794i = new Dop(6, 4, -1, Form32x.f9956a, true);

    /* renamed from: j */
    public static final Dop f9799j = new Dop(7, 7, 8, Form12x.f9940a, true);

    /* renamed from: k */
    public static final Dop f9804k = new Dop(8, 7, 9, Form22x.f9950a, true);

    /* renamed from: l */
    public static final Dop f9809l = new Dop(9, 7, -1, Form32x.f9956a, true);

    /* renamed from: m */
    public static final Dop f9814m = new Dop(10, 10, -1, Form11x.f9939a, true);

    /* renamed from: n */
    public static final Dop f9819n = new Dop(11, 11, -1, Form11x.f9939a, true);

    /* renamed from: o */
    public static final Dop f9824o = new Dop(12, 12, -1, Form11x.f9939a, true);

    /* renamed from: p */
    public static final Dop f9829p = new Dop(13, 13, -1, Form11x.f9939a, true);

    /* renamed from: q */
    public static final Dop f9833q = new Dop(14, 14, -1, Form10x.f9937a, false);

    /* renamed from: r */
    public static final Dop f9837r = new Dop(15, 15, -1, Form11x.f9939a, false);

    /* renamed from: s */
    public static final Dop f9841s = new Dop(16, 16, -1, Form11x.f9939a, false);

    /* renamed from: t */
    public static final Dop f9845t = new Dop(17, 17, -1, Form11x.f9939a, false);

    /* renamed from: u */
    public static final Dop f9849u = new Dop(18, 20, 19, Form11n.f9938a, true);

    /* renamed from: v */
    public static final Dop f9853v = new Dop(19, 20, 21, Form21s.f9944a, true);

    /* renamed from: w */
    public static final Dop f9857w = new Dop(20, 20, -1, Form31i.f9954a, true);

    /* renamed from: x */
    public static final Dop f9861x = new Dop(21, 20, 20, Form21h.f9943a, true);

    /* renamed from: y */
    public static final Dop f9865y = new Dop(22, 24, 25, Form21s.f9944a, true);

    /* renamed from: z */
    public static final Dop f9869z = new Dop(23, 24, 24, Form31i.f9954a, true);

    /* renamed from: A */
    public static final Dop f9647A = new Dop(24, 24, -1, Form51l.f9961a, true);

    /* renamed from: B */
    public static final Dop f9651B = new Dop(25, 24, 23, Form21h.f9943a, true);

    /* renamed from: C */
    public static final Dop f9655C = new Dop(26, 26, 27, Form21c.f9942a, true);

    /* renamed from: D */
    public static final Dop f9659D = new Dop(27, 26, -1, Form31c.f9953a, true);

    /* renamed from: E */
    public static final Dop f9663E = new Dop(28, 28, -1, Form21c.f9942a, true);

    /* renamed from: F */
    public static final Dop f9667F = new Dop(29, 29, -1, Form11x.f9939a, false);

    /* renamed from: G */
    public static final Dop f9671G = new Dop(30, 30, -1, Form11x.f9939a, false);

    /* renamed from: H */
    public static final Dop f9675H = new Dop(31, 31, -1, Form21c.f9942a, true);

    /* renamed from: I */
    public static final Dop f9679I = new Dop(32, 32, -1, Form22c.f9947a, true);

    /* renamed from: J */
    public static final Dop f9683J = new Dop(33, 33, -1, Form12x.f9940a, true);

    /* renamed from: K */
    public static final Dop f9687K = new Dop(34, 34, -1, Form21c.f9942a, true);

    /* renamed from: L */
    public static final Dop f9691L = new Dop(35, 35, -1, Form22c.f9947a, true);

    /* renamed from: M */
    public static final Dop f9695M = new Dop(36, 36, 37, Form35c.f9957a, false);

    /* renamed from: N */
    public static final Dop f9699N = new Dop(37, 36, -1, Form3rc.f9958a, false);

    /* renamed from: O */
    public static final Dop f9703O = new Dop(38, 38, -1, Form31t.f9955a, false);

    /* renamed from: P */
    public static final Dop f9707P = new Dop(39, 39, -1, Form11x.f9939a, false);

    /* renamed from: Q */
    public static final Dop f9711Q = new Dop(40, 40, 41, Form10t.f9936a, false);

    /* renamed from: R */
    public static final Dop f9715R = new Dop(41, 40, 42, Form20t.f9941a, false);

    /* renamed from: S */
    public static final Dop f9719S = new Dop(42, 40, -1, Form30t.f9952a, false);

    /* renamed from: T */
    public static final Dop f9723T = new Dop(43, 43, -1, Form31t.f9955a, false);

    /* renamed from: U */
    public static final Dop f9727U = new Dop(44, 44, -1, Form31t.f9955a, false);

    /* renamed from: V */
    public static final Dop f9731V = new Dop(45, 45, -1, Form23x.f9951a, true);

    /* renamed from: W */
    public static final Dop f9735W = new Dop(46, 46, -1, Form23x.f9951a, true);

    /* renamed from: X */
    public static final Dop f9739X = new Dop(47, 47, -1, Form23x.f9951a, true);

    /* renamed from: Y */
    public static final Dop f9743Y = new Dop(48, 48, -1, Form23x.f9951a, true);

    /* renamed from: Z */
    public static final Dop f9747Z = new Dop(49, 49, -1, Form23x.f9951a, true);

    /* renamed from: aa */
    public static final Dop f9755aa = new Dop(50, 50, -1, Form22t.f9949a, false);

    /* renamed from: ba */
    public static final Dop f9760ba = new Dop(51, 51, -1, Form22t.f9949a, false);

    /* renamed from: ca */
    public static final Dop f9765ca = new Dop(52, 52, -1, Form22t.f9949a, false);

    /* renamed from: da */
    public static final Dop f9770da = new Dop(53, 53, -1, Form22t.f9949a, false);

    /* renamed from: ea */
    public static final Dop f9775ea = new Dop(54, 54, -1, Form22t.f9949a, false);

    /* renamed from: fa */
    public static final Dop f9780fa = new Dop(55, 55, -1, Form22t.f9949a, false);

    /* renamed from: ga */
    public static final Dop f9785ga = new Dop(56, 56, -1, Form21t.f9945a, false);

    /* renamed from: ha */
    public static final Dop f9790ha = new Dop(57, 57, -1, Form21t.f9945a, false);

    /* renamed from: ia */
    public static final Dop f9795ia = new Dop(58, 58, -1, Form21t.f9945a, false);

    /* renamed from: ja */
    public static final Dop f9800ja = new Dop(59, 59, -1, Form21t.f9945a, false);

    /* renamed from: ka */
    public static final Dop f9805ka = new Dop(60, 60, -1, Form21t.f9945a, false);

    /* renamed from: la */
    public static final Dop f9810la = new Dop(61, 61, -1, Form21t.f9945a, false);

    /* renamed from: ma */
    public static final Dop f9815ma = new Dop(68, 68, -1, Form23x.f9951a, true);

    /* renamed from: na */
    public static final Dop f9820na = new Dop(69, 69, -1, Form23x.f9951a, true);

    /* renamed from: oa */
    public static final Dop f9825oa = new Dop(70, 70, -1, Form23x.f9951a, true);

    /* renamed from: pa */
    public static final Dop f9830pa = new Dop(71, 71, -1, Form23x.f9951a, true);

    /* renamed from: qa */
    public static final Dop f9834qa = new Dop(72, 72, -1, Form23x.f9951a, true);

    /* renamed from: ra */
    public static final Dop f9838ra = new Dop(73, 73, -1, Form23x.f9951a, true);

    /* renamed from: sa */
    public static final Dop f9842sa = new Dop(74, 74, -1, Form23x.f9951a, true);

    /* renamed from: ta */
    public static final Dop f9846ta = new Dop(75, 75, -1, Form23x.f9951a, false);

    /* renamed from: ua */
    public static final Dop f9850ua = new Dop(76, 76, -1, Form23x.f9951a, false);

    /* renamed from: va */
    public static final Dop f9854va = new Dop(77, 77, -1, Form23x.f9951a, false);

    /* renamed from: wa */
    public static final Dop f9858wa = new Dop(78, 78, -1, Form23x.f9951a, false);

    /* renamed from: xa */
    public static final Dop f9862xa = new Dop(79, 79, -1, Form23x.f9951a, false);

    /* renamed from: ya */
    public static final Dop f9866ya = new Dop(80, 80, -1, Form23x.f9951a, false);

    /* renamed from: za */
    public static final Dop f9870za = new Dop(81, 81, -1, Form23x.f9951a, false);

    /* renamed from: Aa */
    public static final Dop f9648Aa = new Dop(82, 82, -1, Form22c.f9947a, true);

    /* renamed from: Ba */
    public static final Dop f9652Ba = new Dop(83, 83, -1, Form22c.f9947a, true);

    /* renamed from: Ca */
    public static final Dop f9656Ca = new Dop(84, 84, -1, Form22c.f9947a, true);

    /* renamed from: Da */
    public static final Dop f9660Da = new Dop(85, 85, -1, Form22c.f9947a, true);

    /* renamed from: Ea */
    public static final Dop f9664Ea = new Dop(86, 86, -1, Form22c.f9947a, true);

    /* renamed from: Fa */
    public static final Dop f9668Fa = new Dop(87, 87, -1, Form22c.f9947a, true);

    /* renamed from: Ga */
    public static final Dop f9672Ga = new Dop(88, 88, -1, Form22c.f9947a, true);

    /* renamed from: Ha */
    public static final Dop f9676Ha = new Dop(89, 89, -1, Form22c.f9947a, false);

    /* renamed from: Ia */
    public static final Dop f9680Ia = new Dop(90, 90, -1, Form22c.f9947a, false);

    /* renamed from: Ja */
    public static final Dop f9684Ja = new Dop(91, 91, -1, Form22c.f9947a, false);

    /* renamed from: Ka */
    public static final Dop f9688Ka = new Dop(92, 92, -1, Form22c.f9947a, false);

    /* renamed from: La */
    public static final Dop f9692La = new Dop(93, 93, -1, Form22c.f9947a, false);

    /* renamed from: Ma */
    public static final Dop f9696Ma = new Dop(94, 94, -1, Form22c.f9947a, false);

    /* renamed from: Na */
    public static final Dop f9700Na = new Dop(95, 95, -1, Form22c.f9947a, false);

    /* renamed from: Oa */
    public static final Dop f9704Oa = new Dop(96, 96, -1, Form21c.f9942a, true);

    /* renamed from: Pa */
    public static final Dop f9708Pa = new Dop(97, 97, -1, Form21c.f9942a, true);

    /* renamed from: Qa */
    public static final Dop f9712Qa = new Dop(98, 98, -1, Form21c.f9942a, true);

    /* renamed from: Ra */
    public static final Dop f9716Ra = new Dop(99, 99, -1, Form21c.f9942a, true);

    /* renamed from: Sa */
    public static final Dop f9720Sa = new Dop(100, 100, -1, Form21c.f9942a, true);

    /* renamed from: Ta */
    public static final Dop f9724Ta = new Dop(101, 101, -1, Form21c.f9942a, true);

    /* renamed from: Ua */
    public static final Dop f9728Ua = new Dop(102, 102, -1, Form21c.f9942a, true);

    /* renamed from: Va */
    public static final Dop f9732Va = new Dop(103, 103, -1, Form21c.f9942a, false);

    /* renamed from: Wa */
    public static final Dop f9736Wa = new Dop(104, 104, -1, Form21c.f9942a, false);

    /* renamed from: Xa */
    public static final Dop f9740Xa = new Dop(105, 105, -1, Form21c.f9942a, false);

    /* renamed from: Ya */
    public static final Dop f9744Ya = new Dop(106, 106, -1, Form21c.f9942a, false);

    /* renamed from: Za */
    public static final Dop f9748Za = new Dop(107, 107, -1, Form21c.f9942a, false);

    /* renamed from: _a */
    public static final Dop f9751_a = new Dop(108, 108, -1, Form21c.f9942a, false);

    /* renamed from: ab */
    public static final Dop f9756ab = new Dop(109, 109, -1, Form21c.f9942a, false);

    /* renamed from: bb */
    public static final Dop f9761bb = new Dop(110, 110, 116, Form35c.f9957a, false);

    /* renamed from: cb */
    public static final Dop f9766cb = new Dop(111, 111, 117, Form35c.f9957a, false);

    /* renamed from: db */
    public static final Dop f9771db = new Dop(112, 112, 118, Form35c.f9957a, false);

    /* renamed from: eb */
    public static final Dop f9776eb = new Dop(113, 113, 119, Form35c.f9957a, false);

    /* renamed from: fb */
    public static final Dop f9781fb = new Dop(114, 114, 120, Form35c.f9957a, false);

    /* renamed from: gb */
    public static final Dop f9786gb = new Dop(116, 110, -1, Form3rc.f9958a, false);

    /* renamed from: hb */
    public static final Dop f9791hb = new Dop(117, 111, -1, Form3rc.f9958a, false);

    /* renamed from: ib */
    public static final Dop f9796ib = new Dop(118, 112, -1, Form3rc.f9958a, false);

    /* renamed from: jb */
    public static final Dop f9801jb = new Dop(119, 113, -1, Form3rc.f9958a, false);

    /* renamed from: kb */
    public static final Dop f9806kb = new Dop(120, 114, -1, Form3rc.f9958a, false);

    /* renamed from: lb */
    public static final Dop f9811lb = new Dop(123, 123, -1, Form12x.f9940a, true);

    /* renamed from: mb */
    public static final Dop f9816mb = new Dop(124, 124, -1, Form12x.f9940a, true);

    /* renamed from: nb */
    public static final Dop f9821nb = new Dop(125, 125, -1, Form12x.f9940a, true);

    /* renamed from: ob */
    public static final Dop f9826ob = new Dop(126, 126, -1, Form12x.f9940a, true);

    /* renamed from: pb */
    public static final Dop f9831pb = new Dop(127, 127, -1, Form12x.f9940a, true);

    /* renamed from: qb */
    public static final Dop f9835qb = new Dop(128, 128, -1, Form12x.f9940a, true);

    /* renamed from: rb */
    public static final Dop f9839rb = new Dop(129, 129, -1, Form12x.f9940a, true);

    /* renamed from: sb */
    public static final Dop f9843sb = new Dop(130, 130, -1, Form12x.f9940a, true);

    /* renamed from: tb */
    public static final Dop f9847tb = new Dop(131, 131, -1, Form12x.f9940a, true);

    /* renamed from: ub */
    public static final Dop f9851ub = new Dop(132, 132, -1, Form12x.f9940a, true);

    /* renamed from: vb */
    public static final Dop f9855vb = new Dop(133, 133, -1, Form12x.f9940a, true);

    /* renamed from: wb */
    public static final Dop f9859wb = new Dop(134, 134, -1, Form12x.f9940a, true);

    /* renamed from: xb */
    public static final Dop f9863xb = new Dop(135, 135, -1, Form12x.f9940a, true);

    /* renamed from: yb */
    public static final Dop f9867yb = new Dop(136, 136, -1, Form12x.f9940a, true);

    /* renamed from: zb */
    public static final Dop f9871zb = new Dop(137, 137, -1, Form12x.f9940a, true);

    /* renamed from: Ab */
    public static final Dop f9649Ab = new Dop(138, 138, -1, Form12x.f9940a, true);

    /* renamed from: Bb */
    public static final Dop f9653Bb = new Dop(139, 139, -1, Form12x.f9940a, true);

    /* renamed from: Cb */
    public static final Dop f9657Cb = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_1, TbsListener.ErrorCode.NEEDDOWNLOAD_1, -1, Form12x.f9940a, true);

    /* renamed from: Db */
    public static final Dop f9661Db = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_2, TbsListener.ErrorCode.NEEDDOWNLOAD_2, -1, Form12x.f9940a, true);

    /* renamed from: Eb */
    public static final Dop f9665Eb = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_3, TbsListener.ErrorCode.NEEDDOWNLOAD_3, -1, Form12x.f9940a, true);

    /* renamed from: Fb */
    public static final Dop f9669Fb = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_4, TbsListener.ErrorCode.NEEDDOWNLOAD_4, -1, Form12x.f9940a, true);

    /* renamed from: Gb */
    public static final Dop f9673Gb = new Dop(144, 144, -1, Form23x.f9951a, true);

    /* renamed from: Hb */
    public static final Dop f9677Hb = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_6, TbsListener.ErrorCode.NEEDDOWNLOAD_6, -1, Form23x.f9951a, true);

    /* renamed from: Ib */
    public static final Dop f9681Ib = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_7, TbsListener.ErrorCode.NEEDDOWNLOAD_7, -1, Form23x.f9951a, true);

    /* renamed from: Jb */
    public static final Dop f9685Jb = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_8, TbsListener.ErrorCode.NEEDDOWNLOAD_8, -1, Form23x.f9951a, true);

    /* renamed from: Kb */
    public static final Dop f9689Kb = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_9, TbsListener.ErrorCode.NEEDDOWNLOAD_9, -1, Form23x.f9951a, true);

    /* renamed from: Lb */
    public static final Dop f9693Lb = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_10, TbsListener.ErrorCode.NEEDDOWNLOAD_10, -1, Form23x.f9951a, true);

    /* renamed from: Mb */
    public static final Dop f9697Mb = new Dop(150, 150, -1, Form23x.f9951a, true);

    /* renamed from: Nb */
    public static final Dop f9701Nb = new Dop(151, 151, -1, Form23x.f9951a, true);

    /* renamed from: Ob */
    public static final Dop f9705Ob = new Dop(152, 152, -1, Form23x.f9951a, true);

    /* renamed from: Pb */
    public static final Dop f9709Pb = new Dop(153, 153, -1, Form23x.f9951a, true);

    /* renamed from: Qb */
    public static final Dop f9713Qb = new Dop(154, 154, -1, Form23x.f9951a, true);

    /* renamed from: Rb */
    public static final Dop f9717Rb = new Dop(155, 155, -1, Form23x.f9951a, true);

    /* renamed from: Sb */
    public static final Dop f9721Sb = new Dop(156, 156, -1, Form23x.f9951a, true);

    /* renamed from: Tb */
    public static final Dop f9725Tb = new Dop(157, 157, -1, Form23x.f9951a, true);

    /* renamed from: Ub */
    public static final Dop f9729Ub = new Dop(158, 158, -1, Form23x.f9951a, true);

    /* renamed from: Vb */
    public static final Dop f9733Vb = new Dop(159, 159, -1, Form23x.f9951a, true);

    /* renamed from: Wb */
    public static final Dop f9737Wb = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_1, TbsListener.ErrorCode.STARTDOWNLOAD_1, -1, Form23x.f9951a, true);

    /* renamed from: Xb */
    public static final Dop f9741Xb = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_2, TbsListener.ErrorCode.STARTDOWNLOAD_2, -1, Form23x.f9951a, true);

    /* renamed from: Yb */
    public static final Dop f9745Yb = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_3, TbsListener.ErrorCode.STARTDOWNLOAD_3, -1, Form23x.f9951a, true);

    /* renamed from: Zb */
    public static final Dop f9749Zb = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_4, TbsListener.ErrorCode.STARTDOWNLOAD_4, -1, Form23x.f9951a, true);

    /* renamed from: _b */
    public static final Dop f9752_b = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_5, TbsListener.ErrorCode.STARTDOWNLOAD_5, -1, Form23x.f9951a, true);

    /* renamed from: ac */
    public static final Dop f9757ac = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_6, TbsListener.ErrorCode.STARTDOWNLOAD_6, -1, Form23x.f9951a, true);

    /* renamed from: bc */
    public static final Dop f9762bc = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_7, TbsListener.ErrorCode.STARTDOWNLOAD_7, -1, Form23x.f9951a, true);

    /* renamed from: cc */
    public static final Dop f9767cc = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_8, TbsListener.ErrorCode.STARTDOWNLOAD_8, -1, Form23x.f9951a, true);

    /* renamed from: dc */
    public static final Dop f9772dc = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_9, TbsListener.ErrorCode.STARTDOWNLOAD_9, -1, Form23x.f9951a, true);

    /* renamed from: ec */
    public static final Dop f9777ec = new Dop(TbsListener.ErrorCode.STARTDOWNLOAD_10, TbsListener.ErrorCode.STARTDOWNLOAD_10, -1, Form23x.f9951a, true);

    /* renamed from: fc */
    public static final Dop f9782fc = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, -1, Form23x.f9951a, true);

    /* renamed from: gc */
    public static final Dop f9787gc = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, -1, Form23x.f9951a, true);

    /* renamed from: hc */
    public static final Dop f9792hc = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, -1, Form23x.f9951a, true);

    /* renamed from: ic */
    public static final Dop f9797ic = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, -1, Form23x.f9951a, true);

    /* renamed from: jc */
    public static final Dop f9802jc = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, -1, Form23x.f9951a, true);

    /* renamed from: kc */
    public static final Dop f9807kc = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, -1, Form23x.f9951a, true);

    /* renamed from: lc */
    public static final Dop f9812lc = new Dop(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, 144, 144, Form12x.f9940a, true);

    /* renamed from: mc */
    public static final Dop f9817mc = new Dop(TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING, TbsListener.ErrorCode.NEEDDOWNLOAD_6, TbsListener.ErrorCode.NEEDDOWNLOAD_6, Form12x.f9940a, true);

    /* renamed from: nc */
    public static final Dop f9822nc = new Dop(178, TbsListener.ErrorCode.NEEDDOWNLOAD_7, TbsListener.ErrorCode.NEEDDOWNLOAD_7, Form12x.f9940a, true);

    /* renamed from: oc */
    public static final Dop f9827oc = new Dop(179, TbsListener.ErrorCode.NEEDDOWNLOAD_8, TbsListener.ErrorCode.NEEDDOWNLOAD_8, Form12x.f9940a, true);

    /* renamed from: pc */
    public static final Dop f9832pc = new Dop(180, TbsListener.ErrorCode.NEEDDOWNLOAD_9, TbsListener.ErrorCode.NEEDDOWNLOAD_9, Form12x.f9940a, true);

    /* renamed from: qc */
    public static final Dop f9836qc = new Dop(181, TbsListener.ErrorCode.NEEDDOWNLOAD_10, TbsListener.ErrorCode.NEEDDOWNLOAD_10, Form12x.f9940a, true);

    /* renamed from: rc */
    public static final Dop f9840rc = new Dop(182, 150, 150, Form12x.f9940a, true);

    /* renamed from: sc */
    public static final Dop f9844sc = new Dop(183, 151, 151, Form12x.f9940a, true);

    /* renamed from: tc */
    public static final Dop f9848tc = new Dop(184, 152, 152, Form12x.f9940a, true);

    /* renamed from: uc */
    public static final Dop f9852uc = new Dop(185, 153, 153, Form12x.f9940a, true);

    /* renamed from: vc */
    public static final Dop f9856vc = new Dop(186, 154, 154, Form12x.f9940a, true);

    /* renamed from: wc */
    public static final Dop f9860wc = new Dop(187, 155, 155, Form12x.f9940a, true);

    /* renamed from: xc */
    public static final Dop f9864xc = new Dop(188, 156, 156, Form12x.f9940a, true);

    /* renamed from: yc */
    public static final Dop f9868yc = new Dop(189, 157, 157, Form12x.f9940a, true);

    /* renamed from: zc */
    public static final Dop f9872zc = new Dop(190, 158, 158, Form12x.f9940a, true);

    /* renamed from: Ac */
    public static final Dop f9650Ac = new Dop(191, 159, 159, Form12x.f9940a, true);

    /* renamed from: Bc */
    public static final Dop f9654Bc = new Dop(192, TbsListener.ErrorCode.STARTDOWNLOAD_1, TbsListener.ErrorCode.STARTDOWNLOAD_1, Form12x.f9940a, true);

    /* renamed from: Cc */
    public static final Dop f9658Cc = new Dop(193, TbsListener.ErrorCode.STARTDOWNLOAD_2, TbsListener.ErrorCode.STARTDOWNLOAD_2, Form12x.f9940a, true);

    /* renamed from: Dc */
    public static final Dop f9662Dc = new Dop(194, TbsListener.ErrorCode.STARTDOWNLOAD_3, TbsListener.ErrorCode.STARTDOWNLOAD_3, Form12x.f9940a, true);

    /* renamed from: Ec */
    public static final Dop f9666Ec = new Dop(195, TbsListener.ErrorCode.STARTDOWNLOAD_4, TbsListener.ErrorCode.STARTDOWNLOAD_4, Form12x.f9940a, true);

    /* renamed from: Fc */
    public static final Dop f9670Fc = new Dop(196, TbsListener.ErrorCode.STARTDOWNLOAD_5, TbsListener.ErrorCode.STARTDOWNLOAD_5, Form12x.f9940a, true);

    /* renamed from: Gc */
    public static final Dop f9674Gc = new Dop(197, TbsListener.ErrorCode.STARTDOWNLOAD_6, TbsListener.ErrorCode.STARTDOWNLOAD_6, Form12x.f9940a, true);

    /* renamed from: Hc */
    public static final Dop f9678Hc = new Dop(198, TbsListener.ErrorCode.STARTDOWNLOAD_7, TbsListener.ErrorCode.STARTDOWNLOAD_7, Form12x.f9940a, true);

    /* renamed from: Ic */
    public static final Dop f9682Ic = new Dop(199, TbsListener.ErrorCode.STARTDOWNLOAD_8, TbsListener.ErrorCode.STARTDOWNLOAD_8, Form12x.f9940a, true);

    /* renamed from: Jc */
    public static final Dop f9686Jc = new Dop(200, TbsListener.ErrorCode.STARTDOWNLOAD_9, TbsListener.ErrorCode.STARTDOWNLOAD_9, Form12x.f9940a, true);

    /* renamed from: Kc */
    public static final Dop f9690Kc = new Dop(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, TbsListener.ErrorCode.STARTDOWNLOAD_10, TbsListener.ErrorCode.STARTDOWNLOAD_10, Form12x.f9940a, true);

    /* renamed from: Lc */
    public static final Dop f9694Lc = new Dop(TbsListener.ErrorCode.APK_PATH_ERROR, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, Form12x.f9940a, true);

    /* renamed from: Mc */
    public static final Dop f9698Mc = new Dop(TbsListener.ErrorCode.APK_VERSION_ERROR, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, Form12x.f9940a, true);

    /* renamed from: Nc */
    public static final Dop f9702Nc = new Dop(TbsListener.ErrorCode.APK_INVALID, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, Form12x.f9940a, true);

    /* renamed from: Oc */
    public static final Dop f9706Oc = new Dop(TbsListener.ErrorCode.UNZIP_DIR_ERROR, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, Form12x.f9940a, true);

    /* renamed from: Pc */
    public static final Dop f9710Pc = new Dop(TbsListener.ErrorCode.UNZIP_IO_ERROR, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, Form12x.f9940a, true);

    /* renamed from: Qc */
    public static final Dop f9714Qc = new Dop(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, Form12x.f9940a, true);

    /* renamed from: Rc */
    public static final Dop f9718Rc = new Dop(TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 144, -1, Form22s.f9948a, true);

    /* renamed from: Sc */
    public static final Dop f9722Sc = new Dop(TbsListener.ErrorCode.DEXOPT_EXCEPTION, TbsListener.ErrorCode.DEXOPT_EXCEPTION, -1, Form22s.f9948a, true);

    /* renamed from: Tc */
    public static final Dop f9726Tc = new Dop(TbsListener.ErrorCode.ROM_NOT_ENOUGH, TbsListener.ErrorCode.NEEDDOWNLOAD_7, -1, Form22s.f9948a, true);

    /* renamed from: Uc */
    public static final Dop f9730Uc = new Dop(TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, TbsListener.ErrorCode.NEEDDOWNLOAD_8, -1, Form22s.f9948a, true);

    /* renamed from: Vc */
    public static final Dop f9734Vc = new Dop(TbsListener.ErrorCode.COPY_FAIL, TbsListener.ErrorCode.NEEDDOWNLOAD_9, -1, Form22s.f9948a, true);

    /* renamed from: Wc */
    public static final Dop f9738Wc = new Dop(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, TbsListener.ErrorCode.NEEDDOWNLOAD_10, -1, Form22s.f9948a, true);

    /* renamed from: Xc */
    public static final Dop f9742Xc = new Dop(TbsListener.ErrorCode.COPY_TMPDIR_ERROR, 150, -1, Form22s.f9948a, true);

    /* renamed from: Yc */
    public static final Dop f9746Yc = new Dop(TbsListener.ErrorCode.COPY_EXCEPTION, 151, -1, Form22s.f9948a, true);

    /* renamed from: Zc */
    public static final Dop f9750Zc = new Dop(TbsListener.ErrorCode.INCR_UPDATE_ERROR, 144, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, Form22b.f9946a, true);

    /* renamed from: _c */
    public static final Dop f9753_c = new Dop(TbsListener.ErrorCode.INCR_UPDATE_FAIL, TbsListener.ErrorCode.DEXOPT_EXCEPTION, TbsListener.ErrorCode.DEXOPT_EXCEPTION, Form22b.f9946a, true);

    /* renamed from: ad */
    public static final Dop f9758ad = new Dop(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, TbsListener.ErrorCode.NEEDDOWNLOAD_7, TbsListener.ErrorCode.ROM_NOT_ENOUGH, Form22b.f9946a, true);

    /* renamed from: bd */
    public static final Dop f9763bd = new Dop(TbsListener.ErrorCode.RENAME_EXCEPTION, TbsListener.ErrorCode.NEEDDOWNLOAD_8, TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, Form22b.f9946a, true);

    /* renamed from: cd */
    public static final Dop f9768cd = new Dop(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, TbsListener.ErrorCode.NEEDDOWNLOAD_9, TbsListener.ErrorCode.COPY_FAIL, Form22b.f9946a, true);

    /* renamed from: dd */
    public static final Dop f9773dd = new Dop(TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, TbsListener.ErrorCode.NEEDDOWNLOAD_10, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, Form22b.f9946a, true);

    /* renamed from: ed */
    public static final Dop f9778ed = new Dop(TbsListener.ErrorCode.UNLZMA_FAIURE, 150, TbsListener.ErrorCode.COPY_TMPDIR_ERROR, Form22b.f9946a, true);

    /* renamed from: fd */
    public static final Dop f9783fd = new Dop(TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, 151, TbsListener.ErrorCode.COPY_EXCEPTION, Form22b.f9946a, true);

    /* renamed from: gd */
    public static final Dop f9788gd = new Dop(TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 152, -1, Form22b.f9946a, true);

    /* renamed from: hd */
    public static final Dop f9793hd = new Dop(TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, 153, -1, Form22b.f9946a, true);

    /* renamed from: id */
    public static final Dop f9798id = new Dop(TbsListener.ErrorCode.DEXOAT_EXCEPTION, 154, -1, Form22b.f9946a, true);

    /* renamed from: jd */
    public static final Dop f9803jd = new Dop(250, 250, 251, Form45cc.f9959a, false);

    /* renamed from: kd */
    public static final Dop f9808kd = new Dop(251, 250, -1, Form4rcc.f9960a, false);

    /* renamed from: ld */
    public static final Dop f9813ld = new Dop(252, 252, 253, Form35c.f9957a, false);

    /* renamed from: md */
    public static final Dop f9818md = new Dop(253, 252, -1, Form3rc.f9958a, false);

    /* renamed from: nd */
    public static final Dop f9823nd = new Dop(254, 254, -1, Form21c.f9942a, true);

    /* renamed from: od */
    public static final Dop f9828od = new Dop(255, 255, -1, Form21c.f9942a, true);

    /* renamed from: a */
    public static final Dop[] f9754a = new Dop[65537];

    static {
        m34508a(f9759b);
        m34508a(f9764c);
        m34508a(f9769d);
        m34508a(f9774e);
        m34508a(f9779f);
        m34508a(f9784g);
        m34508a(f9789h);
        m34508a(f9794i);
        m34508a(f9799j);
        m34508a(f9804k);
        m34508a(f9809l);
        m34508a(f9814m);
        m34508a(f9819n);
        m34508a(f9824o);
        m34508a(f9829p);
        m34508a(f9833q);
        m34508a(f9837r);
        m34508a(f9841s);
        m34508a(f9845t);
        m34508a(f9849u);
        m34508a(f9853v);
        m34508a(f9857w);
        m34508a(f9861x);
        m34508a(f9865y);
        m34508a(f9869z);
        m34508a(f9647A);
        m34508a(f9651B);
        m34508a(f9655C);
        m34508a(f9659D);
        m34508a(f9663E);
        m34508a(f9667F);
        m34508a(f9671G);
        m34508a(f9675H);
        m34508a(f9679I);
        m34508a(f9683J);
        m34508a(f9687K);
        m34508a(f9691L);
        m34508a(f9695M);
        m34508a(f9699N);
        m34508a(f9703O);
        m34508a(f9707P);
        m34508a(f9711Q);
        m34508a(f9715R);
        m34508a(f9719S);
        m34508a(f9723T);
        m34508a(f9727U);
        m34508a(f9731V);
        m34508a(f9735W);
        m34508a(f9739X);
        m34508a(f9743Y);
        m34508a(f9747Z);
        m34508a(f9755aa);
        m34508a(f9760ba);
        m34508a(f9765ca);
        m34508a(f9770da);
        m34508a(f9775ea);
        m34508a(f9780fa);
        m34508a(f9785ga);
        m34508a(f9790ha);
        m34508a(f9795ia);
        m34508a(f9800ja);
        m34508a(f9805ka);
        m34508a(f9810la);
        m34508a(f9815ma);
        m34508a(f9820na);
        m34508a(f9825oa);
        m34508a(f9830pa);
        m34508a(f9834qa);
        m34508a(f9838ra);
        m34508a(f9842sa);
        m34508a(f9846ta);
        m34508a(f9850ua);
        m34508a(f9854va);
        m34508a(f9858wa);
        m34508a(f9862xa);
        m34508a(f9866ya);
        m34508a(f9870za);
        m34508a(f9648Aa);
        m34508a(f9652Ba);
        m34508a(f9656Ca);
        m34508a(f9660Da);
        m34508a(f9664Ea);
        m34508a(f9668Fa);
        m34508a(f9672Ga);
        m34508a(f9676Ha);
        m34508a(f9680Ia);
        m34508a(f9684Ja);
        m34508a(f9688Ka);
        m34508a(f9692La);
        m34508a(f9696Ma);
        m34508a(f9700Na);
        m34508a(f9704Oa);
        m34508a(f9708Pa);
        m34508a(f9712Qa);
        m34508a(f9716Ra);
        m34508a(f9720Sa);
        m34508a(f9724Ta);
        m34508a(f9728Ua);
        m34508a(f9732Va);
        m34508a(f9736Wa);
        m34508a(f9740Xa);
        m34508a(f9744Ya);
        m34508a(f9748Za);
        m34508a(f9751_a);
        m34508a(f9756ab);
        m34508a(f9761bb);
        m34508a(f9766cb);
        m34508a(f9771db);
        m34508a(f9776eb);
        m34508a(f9781fb);
        m34508a(f9786gb);
        m34508a(f9791hb);
        m34508a(f9796ib);
        m34508a(f9801jb);
        m34508a(f9806kb);
        m34508a(f9811lb);
        m34508a(f9816mb);
        m34508a(f9821nb);
        m34508a(f9826ob);
        m34508a(f9831pb);
        m34508a(f9835qb);
        m34508a(f9839rb);
        m34508a(f9843sb);
        m34508a(f9847tb);
        m34508a(f9851ub);
        m34508a(f9855vb);
        m34508a(f9859wb);
        m34508a(f9863xb);
        m34508a(f9867yb);
        m34508a(f9871zb);
        m34508a(f9649Ab);
        m34508a(f9653Bb);
        m34508a(f9657Cb);
        m34508a(f9661Db);
        m34508a(f9665Eb);
        m34508a(f9669Fb);
        m34508a(f9673Gb);
        m34508a(f9677Hb);
        m34508a(f9681Ib);
        m34508a(f9685Jb);
        m34508a(f9689Kb);
        m34508a(f9693Lb);
        m34508a(f9697Mb);
        m34508a(f9701Nb);
        m34508a(f9705Ob);
        m34508a(f9709Pb);
        m34508a(f9713Qb);
        m34508a(f9717Rb);
        m34508a(f9721Sb);
        m34508a(f9725Tb);
        m34508a(f9729Ub);
        m34508a(f9733Vb);
        m34508a(f9737Wb);
        m34508a(f9741Xb);
        m34508a(f9745Yb);
        m34508a(f9749Zb);
        m34508a(f9752_b);
        m34508a(f9757ac);
        m34508a(f9762bc);
        m34508a(f9767cc);
        m34508a(f9772dc);
        m34508a(f9777ec);
        m34508a(f9782fc);
        m34508a(f9787gc);
        m34508a(f9792hc);
        m34508a(f9797ic);
        m34508a(f9802jc);
        m34508a(f9807kc);
        m34508a(f9812lc);
        m34508a(f9817mc);
        m34508a(f9822nc);
        m34508a(f9827oc);
        m34508a(f9832pc);
        m34508a(f9836qc);
        m34508a(f9840rc);
        m34508a(f9844sc);
        m34508a(f9848tc);
        m34508a(f9852uc);
        m34508a(f9856vc);
        m34508a(f9860wc);
        m34508a(f9864xc);
        m34508a(f9868yc);
        m34508a(f9872zc);
        m34508a(f9650Ac);
        m34508a(f9654Bc);
        m34508a(f9658Cc);
        m34508a(f9662Dc);
        m34508a(f9666Ec);
        m34508a(f9670Fc);
        m34508a(f9674Gc);
        m34508a(f9678Hc);
        m34508a(f9682Ic);
        m34508a(f9686Jc);
        m34508a(f9690Kc);
        m34508a(f9694Lc);
        m34508a(f9698Mc);
        m34508a(f9702Nc);
        m34508a(f9706Oc);
        m34508a(f9710Pc);
        m34508a(f9714Qc);
        m34508a(f9718Rc);
        m34508a(f9722Sc);
        m34508a(f9726Tc);
        m34508a(f9730Uc);
        m34508a(f9734Vc);
        m34508a(f9738Wc);
        m34508a(f9742Xc);
        m34508a(f9746Yc);
        m34508a(f9750Zc);
        m34508a(f9753_c);
        m34508a(f9758ad);
        m34508a(f9763bd);
        m34508a(f9768cd);
        m34508a(f9773dd);
        m34508a(f9778ed);
        m34508a(f9783fd);
        m34508a(f9788gd);
        m34508a(f9793hd);
        m34508a(f9798id);
        m34508a(f9803jd);
        m34508a(f9808kd);
        m34508a(f9813ld);
        m34508a(f9818md);
        m34508a(f9823nd);
        m34508a(f9828od);
    }

    /* renamed from: a */
    public static Dop m34509a(int i) {
        try {
            Dop dop = f9754a[i + 1];
            if (dop != null) {
                return dop;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        throw new IllegalArgumentException("bogus opcode");
    }

    /* renamed from: a */
    public static Dop m34507a(Dop dop, DexOptions dexOptions) {
        int d = dop.m34513d();
        if (d == -1) {
            return null;
        }
        return m34509a(d);
    }

    /* renamed from: a */
    public static void m34508a(Dop dop) {
        f9754a[dop.m34512e() + 1] = dop;
    }
}
