package com.android.p331dx.rop.code;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeBearer;
import com.android.p331dx.rop.type.TypeList;

/* renamed from: com.android.dx.rop.code.Rops */
/* loaded from: classes.dex */
public final class Rops {

    /* renamed from: Cb */
    public static final Rop f10565Cb;

    /* renamed from: a */
    public static final Rop f10658a = new Rop(1, Type.f10906j, StdTypeList.f10859c, "nop");

    /* renamed from: b */
    public static final Rop f10662b = new Rop(2, Type.f10903g, StdTypeList.f10860d, "move-int");

    /* renamed from: c */
    public static final Rop f10666c = new Rop(2, Type.f10904h, StdTypeList.f10861e, "move-long");

    /* renamed from: d */
    public static final Rop f10670d = new Rop(2, Type.f10902f, StdTypeList.f10862f, "move-float");

    /* renamed from: e */
    public static final Rop f10674e = new Rop(2, Type.f10901e, StdTypeList.f10863g, "move-double");

    /* renamed from: f */
    public static final Rop f10678f = new Rop(2, Type.f10915s, StdTypeList.f10864h, "move-object");

    /* renamed from: g */
    public static final Rop f10682g = new Rop(2, Type.f10908l, StdTypeList.f10865i, "move-return-address");

    /* renamed from: h */
    public static final Rop f10686h = new Rop(3, Type.f10903g, StdTypeList.f10859c, "move-param-int");

    /* renamed from: i */
    public static final Rop f10690i = new Rop(3, Type.f10904h, StdTypeList.f10859c, "move-param-long");

    /* renamed from: j */
    public static final Rop f10694j = new Rop(3, Type.f10902f, StdTypeList.f10859c, "move-param-float");

    /* renamed from: k */
    public static final Rop f10698k = new Rop(3, Type.f10901e, StdTypeList.f10859c, "move-param-double");

    /* renamed from: l */
    public static final Rop f10702l = new Rop(3, Type.f10915s, StdTypeList.f10859c, "move-param-object");

    /* renamed from: m */
    public static final Rop f10706m = new Rop(5, Type.f10903g, StdTypeList.f10859c, "const-int");

    /* renamed from: n */
    public static final Rop f10710n = new Rop(5, Type.f10904h, StdTypeList.f10859c, "const-long");

    /* renamed from: o */
    public static final Rop f10714o = new Rop(5, Type.f10902f, StdTypeList.f10859c, "const-float");

    /* renamed from: p */
    public static final Rop f10718p = new Rop(5, Type.f10901e, StdTypeList.f10859c, "const-double");

    /* renamed from: q */
    public static final Rop f10722q = new Rop(5, Type.f10915s, StdTypeList.f10859c, Exceptions.f10496i, "const-object");

    /* renamed from: r */
    public static final Rop f10726r = new Rop(5, Type.f10915s, StdTypeList.f10859c, "const-object-nothrow");

    /* renamed from: s */
    public static final Rop f10730s = new Rop(6, Type.f10906j, StdTypeList.f10859c, 3, "goto");

    /* renamed from: t */
    public static final Rop f10734t = new Rop(7, Type.f10906j, StdTypeList.f10860d, 4, "if-eqz-int");

    /* renamed from: u */
    public static final Rop f10738u = new Rop(8, Type.f10906j, StdTypeList.f10860d, 4, "if-nez-int");

    /* renamed from: v */
    public static final Rop f10742v = new Rop(9, Type.f10906j, StdTypeList.f10860d, 4, "if-ltz-int");

    /* renamed from: w */
    public static final Rop f10746w = new Rop(10, Type.f10906j, StdTypeList.f10860d, 4, "if-gez-int");

    /* renamed from: x */
    public static final Rop f10750x = new Rop(11, Type.f10906j, StdTypeList.f10860d, 4, "if-lez-int");

    /* renamed from: y */
    public static final Rop f10754y = new Rop(12, Type.f10906j, StdTypeList.f10860d, 4, "if-gtz-int");

    /* renamed from: z */
    public static final Rop f10758z = new Rop(7, Type.f10906j, StdTypeList.f10864h, 4, "if-eqz-object");

    /* renamed from: A */
    public static final Rop f10555A = new Rop(8, Type.f10906j, StdTypeList.f10864h, 4, "if-nez-object");

    /* renamed from: B */
    public static final Rop f10559B = new Rop(7, Type.f10906j, StdTypeList.f10867k, 4, "if-eq-int");

    /* renamed from: C */
    public static final Rop f10563C = new Rop(8, Type.f10906j, StdTypeList.f10867k, 4, "if-ne-int");

    /* renamed from: D */
    public static final Rop f10567D = new Rop(9, Type.f10906j, StdTypeList.f10867k, 4, "if-lt-int");

    /* renamed from: E */
    public static final Rop f10571E = new Rop(10, Type.f10906j, StdTypeList.f10867k, 4, "if-ge-int");

    /* renamed from: F */
    public static final Rop f10575F = new Rop(11, Type.f10906j, StdTypeList.f10867k, 4, "if-le-int");

    /* renamed from: G */
    public static final Rop f10579G = new Rop(12, Type.f10906j, StdTypeList.f10867k, 4, "if-gt-int");

    /* renamed from: H */
    public static final Rop f10583H = new Rop(7, Type.f10906j, StdTypeList.f10871o, 4, "if-eq-object");

    /* renamed from: I */
    public static final Rop f10587I = new Rop(8, Type.f10906j, StdTypeList.f10871o, 4, "if-ne-object");

    /* renamed from: J */
    public static final Rop f10591J = new Rop(13, Type.f10906j, StdTypeList.f10860d, 5, "switch");

    /* renamed from: K */
    public static final Rop f10595K = new Rop(14, Type.f10903g, StdTypeList.f10867k, "add-int");

    /* renamed from: L */
    public static final Rop f10599L = new Rop(14, Type.f10904h, StdTypeList.f10868l, "add-long");

    /* renamed from: M */
    public static final Rop f10603M = new Rop(14, Type.f10902f, StdTypeList.f10869m, "add-float");

    /* renamed from: N */
    public static final Rop f10607N = new Rop(14, Type.f10901e, StdTypeList.f10870n, 1, "add-double");

    /* renamed from: O */
    public static final Rop f10611O = new Rop(15, Type.f10903g, StdTypeList.f10867k, "sub-int");

    /* renamed from: P */
    public static final Rop f10615P = new Rop(15, Type.f10904h, StdTypeList.f10868l, "sub-long");

    /* renamed from: Q */
    public static final Rop f10619Q = new Rop(15, Type.f10902f, StdTypeList.f10869m, "sub-float");

    /* renamed from: R */
    public static final Rop f10623R = new Rop(15, Type.f10901e, StdTypeList.f10870n, 1, "sub-double");

    /* renamed from: S */
    public static final Rop f10627S = new Rop(16, Type.f10903g, StdTypeList.f10867k, "mul-int");

    /* renamed from: T */
    public static final Rop f10631T = new Rop(16, Type.f10904h, StdTypeList.f10868l, "mul-long");

    /* renamed from: U */
    public static final Rop f10635U = new Rop(16, Type.f10902f, StdTypeList.f10869m, "mul-float");

    /* renamed from: V */
    public static final Rop f10639V = new Rop(16, Type.f10901e, StdTypeList.f10870n, 1, "mul-double");

    /* renamed from: W */
    public static final Rop f10643W = new Rop(17, Type.f10903g, StdTypeList.f10867k, Exceptions.f10497j, "div-int");

    /* renamed from: X */
    public static final Rop f10647X = new Rop(17, Type.f10904h, StdTypeList.f10868l, Exceptions.f10497j, "div-long");

    /* renamed from: Y */
    public static final Rop f10650Y = new Rop(17, Type.f10902f, StdTypeList.f10869m, "div-float");

    /* renamed from: Z */
    public static final Rop f10653Z = new Rop(17, Type.f10901e, StdTypeList.f10870n, "div-double");

    /* renamed from: aa */
    public static final Rop f10659aa = new Rop(18, Type.f10903g, StdTypeList.f10867k, Exceptions.f10497j, "rem-int");

    /* renamed from: ba */
    public static final Rop f10663ba = new Rop(18, Type.f10904h, StdTypeList.f10868l, Exceptions.f10497j, "rem-long");

    /* renamed from: ca */
    public static final Rop f10667ca = new Rop(18, Type.f10902f, StdTypeList.f10869m, "rem-float");

    /* renamed from: da */
    public static final Rop f10671da = new Rop(18, Type.f10901e, StdTypeList.f10870n, "rem-double");

    /* renamed from: ea */
    public static final Rop f10675ea = new Rop(19, Type.f10903g, StdTypeList.f10860d, "neg-int");

    /* renamed from: fa */
    public static final Rop f10679fa = new Rop(19, Type.f10904h, StdTypeList.f10861e, "neg-long");

    /* renamed from: ga */
    public static final Rop f10683ga = new Rop(19, Type.f10902f, StdTypeList.f10862f, "neg-float");

    /* renamed from: ha */
    public static final Rop f10687ha = new Rop(19, Type.f10901e, StdTypeList.f10863g, "neg-double");

    /* renamed from: ia */
    public static final Rop f10691ia = new Rop(20, Type.f10903g, StdTypeList.f10867k, "and-int");

    /* renamed from: ja */
    public static final Rop f10695ja = new Rop(20, Type.f10904h, StdTypeList.f10868l, "and-long");

    /* renamed from: ka */
    public static final Rop f10699ka = new Rop(21, Type.f10903g, StdTypeList.f10867k, "or-int");

    /* renamed from: la */
    public static final Rop f10703la = new Rop(21, Type.f10904h, StdTypeList.f10868l, "or-long");

    /* renamed from: ma */
    public static final Rop f10707ma = new Rop(22, Type.f10903g, StdTypeList.f10867k, "xor-int");

    /* renamed from: na */
    public static final Rop f10711na = new Rop(22, Type.f10904h, StdTypeList.f10868l, "xor-long");

    /* renamed from: oa */
    public static final Rop f10715oa = new Rop(23, Type.f10903g, StdTypeList.f10867k, "shl-int");

    /* renamed from: pa */
    public static final Rop f10719pa = new Rop(23, Type.f10904h, StdTypeList.f10876t, "shl-long");

    /* renamed from: qa */
    public static final Rop f10723qa = new Rop(24, Type.f10903g, StdTypeList.f10867k, "shr-int");

    /* renamed from: ra */
    public static final Rop f10727ra = new Rop(24, Type.f10904h, StdTypeList.f10876t, "shr-long");

    /* renamed from: sa */
    public static final Rop f10731sa = new Rop(25, Type.f10903g, StdTypeList.f10867k, "ushr-int");

    /* renamed from: ta */
    public static final Rop f10735ta = new Rop(25, Type.f10904h, StdTypeList.f10876t, "ushr-long");

    /* renamed from: ua */
    public static final Rop f10739ua = new Rop(26, Type.f10903g, StdTypeList.f10860d, "not-int");

    /* renamed from: va */
    public static final Rop f10743va = new Rop(26, Type.f10904h, StdTypeList.f10861e, "not-long");

    /* renamed from: wa */
    public static final Rop f10747wa = new Rop(14, Type.f10903g, StdTypeList.f10860d, "add-const-int");

    /* renamed from: xa */
    public static final Rop f10751xa = new Rop(14, Type.f10904h, StdTypeList.f10861e, "add-const-long");

    /* renamed from: ya */
    public static final Rop f10755ya = new Rop(14, Type.f10902f, StdTypeList.f10862f, "add-const-float");

    /* renamed from: za */
    public static final Rop f10759za = new Rop(14, Type.f10901e, StdTypeList.f10863g, "add-const-double");

    /* renamed from: Aa */
    public static final Rop f10556Aa = new Rop(15, Type.f10903g, StdTypeList.f10860d, "sub-const-int");

    /* renamed from: Ba */
    public static final Rop f10560Ba = new Rop(15, Type.f10904h, StdTypeList.f10861e, "sub-const-long");

    /* renamed from: Ca */
    public static final Rop f10564Ca = new Rop(15, Type.f10902f, StdTypeList.f10862f, "sub-const-float");

    /* renamed from: Da */
    public static final Rop f10568Da = new Rop(15, Type.f10901e, StdTypeList.f10863g, "sub-const-double");

    /* renamed from: Ea */
    public static final Rop f10572Ea = new Rop(16, Type.f10903g, StdTypeList.f10860d, "mul-const-int");

    /* renamed from: Fa */
    public static final Rop f10576Fa = new Rop(16, Type.f10904h, StdTypeList.f10861e, "mul-const-long");

    /* renamed from: Ga */
    public static final Rop f10580Ga = new Rop(16, Type.f10902f, StdTypeList.f10862f, "mul-const-float");

    /* renamed from: Ha */
    public static final Rop f10584Ha = new Rop(16, Type.f10901e, StdTypeList.f10863g, "mul-const-double");

    /* renamed from: Ia */
    public static final Rop f10588Ia = new Rop(17, Type.f10903g, StdTypeList.f10860d, Exceptions.f10497j, "div-const-int");

    /* renamed from: Ja */
    public static final Rop f10592Ja = new Rop(17, Type.f10904h, StdTypeList.f10861e, Exceptions.f10497j, "div-const-long");

    /* renamed from: Ka */
    public static final Rop f10596Ka = new Rop(17, Type.f10902f, StdTypeList.f10862f, "div-const-float");

    /* renamed from: La */
    public static final Rop f10600La = new Rop(17, Type.f10901e, StdTypeList.f10863g, "div-const-double");

    /* renamed from: Ma */
    public static final Rop f10604Ma = new Rop(18, Type.f10903g, StdTypeList.f10860d, Exceptions.f10497j, "rem-const-int");

    /* renamed from: Na */
    public static final Rop f10608Na = new Rop(18, Type.f10904h, StdTypeList.f10861e, Exceptions.f10497j, "rem-const-long");

    /* renamed from: Oa */
    public static final Rop f10612Oa = new Rop(18, Type.f10902f, StdTypeList.f10862f, "rem-const-float");

    /* renamed from: Pa */
    public static final Rop f10616Pa = new Rop(18, Type.f10901e, StdTypeList.f10863g, "rem-const-double");

    /* renamed from: Qa */
    public static final Rop f10620Qa = new Rop(20, Type.f10903g, StdTypeList.f10860d, "and-const-int");

    /* renamed from: Ra */
    public static final Rop f10624Ra = new Rop(20, Type.f10904h, StdTypeList.f10861e, "and-const-long");

    /* renamed from: Sa */
    public static final Rop f10628Sa = new Rop(21, Type.f10903g, StdTypeList.f10860d, "or-const-int");

    /* renamed from: Ta */
    public static final Rop f10632Ta = new Rop(21, Type.f10904h, StdTypeList.f10861e, "or-const-long");

    /* renamed from: Ua */
    public static final Rop f10636Ua = new Rop(22, Type.f10903g, StdTypeList.f10860d, "xor-const-int");

    /* renamed from: Va */
    public static final Rop f10640Va = new Rop(22, Type.f10904h, StdTypeList.f10861e, "xor-const-long");

    /* renamed from: Wa */
    public static final Rop f10644Wa = new Rop(23, Type.f10903g, StdTypeList.f10860d, "shl-const-int");

    /* renamed from: Xa */
    public static final Rop f10648Xa = new Rop(23, Type.f10904h, StdTypeList.f10860d, "shl-const-long");

    /* renamed from: Ya */
    public static final Rop f10651Ya = new Rop(24, Type.f10903g, StdTypeList.f10860d, "shr-const-int");

    /* renamed from: Za */
    public static final Rop f10654Za = new Rop(24, Type.f10904h, StdTypeList.f10860d, "shr-const-long");

    /* renamed from: _a */
    public static final Rop f10656_a = new Rop(25, Type.f10903g, StdTypeList.f10860d, "ushr-const-int");

    /* renamed from: ab */
    public static final Rop f10660ab = new Rop(25, Type.f10904h, StdTypeList.f10860d, "ushr-const-long");

    /* renamed from: bb */
    public static final Rop f10664bb = new Rop(27, Type.f10903g, StdTypeList.f10868l, "cmpl-long");

    /* renamed from: cb */
    public static final Rop f10668cb = new Rop(27, Type.f10903g, StdTypeList.f10869m, "cmpl-float");

    /* renamed from: db */
    public static final Rop f10672db = new Rop(27, Type.f10903g, StdTypeList.f10870n, "cmpl-double");

    /* renamed from: eb */
    public static final Rop f10676eb = new Rop(28, Type.f10903g, StdTypeList.f10869m, "cmpg-float");

    /* renamed from: fb */
    public static final Rop f10680fb = new Rop(28, Type.f10903g, StdTypeList.f10870n, "cmpg-double");

    /* renamed from: gb */
    public static final Rop f10684gb = new Rop(29, Type.f10903g, StdTypeList.f10861e, "conv-l2i");

    /* renamed from: hb */
    public static final Rop f10688hb = new Rop(29, Type.f10903g, StdTypeList.f10862f, "conv-f2i");

    /* renamed from: ib */
    public static final Rop f10692ib = new Rop(29, Type.f10903g, StdTypeList.f10863g, "conv-d2i");

    /* renamed from: jb */
    public static final Rop f10696jb = new Rop(29, Type.f10904h, StdTypeList.f10860d, "conv-i2l");

    /* renamed from: kb */
    public static final Rop f10700kb = new Rop(29, Type.f10904h, StdTypeList.f10862f, "conv-f2l");

    /* renamed from: lb */
    public static final Rop f10704lb = new Rop(29, Type.f10904h, StdTypeList.f10863g, "conv-d2l");

    /* renamed from: mb */
    public static final Rop f10708mb = new Rop(29, Type.f10902f, StdTypeList.f10860d, "conv-i2f");

    /* renamed from: nb */
    public static final Rop f10712nb = new Rop(29, Type.f10902f, StdTypeList.f10861e, "conv-l2f");

    /* renamed from: ob */
    public static final Rop f10716ob = new Rop(29, Type.f10902f, StdTypeList.f10863g, "conv-d2f");

    /* renamed from: pb */
    public static final Rop f10720pb = new Rop(29, Type.f10901e, StdTypeList.f10860d, "conv-i2d");

    /* renamed from: qb */
    public static final Rop f10724qb = new Rop(29, Type.f10901e, StdTypeList.f10861e, "conv-l2d");

    /* renamed from: rb */
    public static final Rop f10728rb = new Rop(29, Type.f10901e, StdTypeList.f10862f, "conv-f2d");

    /* renamed from: sb */
    public static final Rop f10732sb = new Rop(30, Type.f10903g, StdTypeList.f10860d, "to-byte");

    /* renamed from: tb */
    public static final Rop f10736tb = new Rop(31, Type.f10903g, StdTypeList.f10860d, "to-char");

    /* renamed from: ub */
    public static final Rop f10740ub = new Rop(32, Type.f10903g, StdTypeList.f10860d, "to-short");

    /* renamed from: vb */
    public static final Rop f10744vb = new Rop(33, Type.f10906j, StdTypeList.f10859c, 2, "return-void");

    /* renamed from: wb */
    public static final Rop f10748wb = new Rop(33, Type.f10906j, StdTypeList.f10860d, 2, "return-int");

    /* renamed from: xb */
    public static final Rop f10752xb = new Rop(33, Type.f10906j, StdTypeList.f10861e, 2, "return-long");

    /* renamed from: yb */
    public static final Rop f10756yb = new Rop(33, Type.f10906j, StdTypeList.f10862f, 2, "return-float");

    /* renamed from: zb */
    public static final Rop f10760zb = new Rop(33, Type.f10906j, StdTypeList.f10863g, 2, "return-double");

    /* renamed from: Ab */
    public static final Rop f10557Ab = new Rop(33, Type.f10906j, StdTypeList.f10864h, 2, "return-object");

    /* renamed from: Bb */
    public static final Rop f10561Bb = new Rop(34, Type.f10903g, StdTypeList.f10864h, Exceptions.f10500m, "array-length");

    /* renamed from: Db */
    public static final Rop f10569Db = new Rop(36, Type.f10906j, StdTypeList.f10864h, Exceptions.f10500m, "monitor-enter");

    /* renamed from: Eb */
    public static final Rop f10573Eb = new Rop(37, Type.f10906j, StdTypeList.f10864h, Exceptions.f10503p, "monitor-exit");

    /* renamed from: Fb */
    public static final Rop f10577Fb = new Rop(38, Type.f10903g, StdTypeList.f10877u, Exceptions.f10501n, "aget-int");

    /* renamed from: Gb */
    public static final Rop f10581Gb = new Rop(38, Type.f10904h, StdTypeList.f10878v, Exceptions.f10501n, "aget-long");

    /* renamed from: Hb */
    public static final Rop f10585Hb = new Rop(38, Type.f10902f, StdTypeList.f10879w, Exceptions.f10501n, "aget-float");

    /* renamed from: Ib */
    public static final Rop f10589Ib = new Rop(38, Type.f10901e, StdTypeList.f10880x, Exceptions.f10501n, "aget-double");

    /* renamed from: Jb */
    public static final Rop f10593Jb = new Rop(38, Type.f10915s, StdTypeList.f10881y, Exceptions.f10501n, "aget-object");

    /* renamed from: Kb */
    public static final Rop f10597Kb = new Rop(38, Type.f10903g, StdTypeList.f10882z, Exceptions.f10501n, "aget-boolean");

    /* renamed from: Lb */
    public static final Rop f10601Lb = new Rop(38, Type.f10903g, StdTypeList.f10847A, Exceptions.f10501n, "aget-byte");

    /* renamed from: Mb */
    public static final Rop f10605Mb = new Rop(38, Type.f10903g, StdTypeList.f10848B, Exceptions.f10501n, "aget-char");

    /* renamed from: Nb */
    public static final Rop f10609Nb = new Rop(38, Type.f10903g, StdTypeList.f10849C, Exceptions.f10501n, "aget-short");

    /* renamed from: Ob */
    public static final Rop f10613Ob = new Rop(39, Type.f10906j, StdTypeList.f10850D, Exceptions.f10501n, "aput-int");

    /* renamed from: Pb */
    public static final Rop f10617Pb = new Rop(39, Type.f10906j, StdTypeList.f10851E, Exceptions.f10501n, "aput-long");

    /* renamed from: Qb */
    public static final Rop f10621Qb = new Rop(39, Type.f10906j, StdTypeList.f10852F, Exceptions.f10501n, "aput-float");

    /* renamed from: Rb */
    public static final Rop f10625Rb = new Rop(39, Type.f10906j, StdTypeList.f10853G, Exceptions.f10501n, "aput-double");

    /* renamed from: Sb */
    public static final Rop f10629Sb = new Rop(39, Type.f10906j, StdTypeList.f10854H, Exceptions.f10502o, "aput-object");

    /* renamed from: Tb */
    public static final Rop f10633Tb = new Rop(39, Type.f10906j, StdTypeList.f10855I, Exceptions.f10502o, "aput-boolean");

    /* renamed from: Ub */
    public static final Rop f10637Ub = new Rop(39, Type.f10906j, StdTypeList.f10856J, Exceptions.f10502o, "aput-byte");

    /* renamed from: Vb */
    public static final Rop f10641Vb = new Rop(39, Type.f10906j, StdTypeList.f10857K, Exceptions.f10502o, "aput-char");

    /* renamed from: Wb */
    public static final Rop f10645Wb = new Rop(39, Type.f10906j, StdTypeList.f10858L, Exceptions.f10502o, "aput-short");

    /* renamed from: Xb */
    public static final Rop f10649Xb = new Rop(40, Type.f10915s, StdTypeList.f10859c, Exceptions.f10496i, "new-instance");

    /* renamed from: Yb */
    public static final Rop f10652Yb = new Rop(41, Type.f10893K, StdTypeList.f10860d, Exceptions.f10499l, "new-array-int");

    /* renamed from: Zb */
    public static final Rop f10655Zb = new Rop(41, Type.f10894L, StdTypeList.f10860d, Exceptions.f10499l, "new-array-long");

    /* renamed from: _b */
    public static final Rop f10657_b = new Rop(41, Type.f10892J, StdTypeList.f10860d, Exceptions.f10499l, "new-array-float");

    /* renamed from: ac */
    public static final Rop f10661ac = new Rop(41, Type.f10891I, StdTypeList.f10860d, Exceptions.f10499l, "new-array-double");

    /* renamed from: bc */
    public static final Rop f10665bc = new Rop(41, Type.f10888F, StdTypeList.f10860d, Exceptions.f10499l, "new-array-boolean");

    /* renamed from: cc */
    public static final Rop f10669cc = new Rop(41, Type.f10889G, StdTypeList.f10860d, Exceptions.f10499l, "new-array-byte");

    /* renamed from: dc */
    public static final Rop f10673dc = new Rop(41, Type.f10890H, StdTypeList.f10860d, Exceptions.f10499l, "new-array-char");

    /* renamed from: ec */
    public static final Rop f10677ec = new Rop(41, Type.f10896N, StdTypeList.f10860d, Exceptions.f10499l, "new-array-short");

    /* renamed from: fc */
    public static final Rop f10681fc = new Rop(43, Type.f10906j, StdTypeList.f10864h, Exceptions.f10498k, "check-cast");

    /* renamed from: gc */
    public static final Rop f10685gc = new Rop(44, Type.f10903g, StdTypeList.f10864h, Exceptions.f10496i, "instance-of");

    /* renamed from: hc */
    public static final Rop f10689hc = new Rop(45, Type.f10903g, StdTypeList.f10864h, Exceptions.f10500m, "get-field-int");

    /* renamed from: ic */
    public static final Rop f10693ic = new Rop(45, Type.f10904h, StdTypeList.f10864h, Exceptions.f10500m, "get-field-long");

    /* renamed from: jc */
    public static final Rop f10697jc = new Rop(45, Type.f10902f, StdTypeList.f10864h, Exceptions.f10500m, "get-field-float");

    /* renamed from: kc */
    public static final Rop f10701kc = new Rop(45, Type.f10901e, StdTypeList.f10864h, Exceptions.f10500m, "get-field-double");

    /* renamed from: lc */
    public static final Rop f10705lc = new Rop(45, Type.f10915s, StdTypeList.f10864h, Exceptions.f10500m, "get-field-object");

    /* renamed from: mc */
    public static final Rop f10709mc = new Rop(45, Type.f10903g, StdTypeList.f10864h, Exceptions.f10500m, "get-field-boolean");

    /* renamed from: nc */
    public static final Rop f10713nc = new Rop(45, Type.f10903g, StdTypeList.f10864h, Exceptions.f10500m, "get-field-byte");

    /* renamed from: oc */
    public static final Rop f10717oc = new Rop(45, Type.f10903g, StdTypeList.f10864h, Exceptions.f10500m, "get-field-char");

    /* renamed from: pc */
    public static final Rop f10721pc = new Rop(45, Type.f10903g, StdTypeList.f10864h, Exceptions.f10500m, "get-field-short");

    /* renamed from: qc */
    public static final Rop f10725qc = new Rop(46, Type.f10903g, StdTypeList.f10859c, Exceptions.f10496i, "get-static-int");

    /* renamed from: rc */
    public static final Rop f10729rc = new Rop(46, Type.f10904h, StdTypeList.f10859c, Exceptions.f10496i, "get-static-long");

    /* renamed from: sc */
    public static final Rop f10733sc = new Rop(46, Type.f10902f, StdTypeList.f10859c, Exceptions.f10496i, "get-static-float");

    /* renamed from: tc */
    public static final Rop f10737tc = new Rop(46, Type.f10901e, StdTypeList.f10859c, Exceptions.f10496i, "get-static-double");

    /* renamed from: uc */
    public static final Rop f10741uc = new Rop(46, Type.f10915s, StdTypeList.f10859c, Exceptions.f10496i, "get-static-object");

    /* renamed from: vc */
    public static final Rop f10745vc = new Rop(46, Type.f10903g, StdTypeList.f10859c, Exceptions.f10496i, "get-field-boolean");

    /* renamed from: wc */
    public static final Rop f10749wc = new Rop(46, Type.f10903g, StdTypeList.f10859c, Exceptions.f10496i, "get-field-byte");

    /* renamed from: xc */
    public static final Rop f10753xc = new Rop(46, Type.f10903g, StdTypeList.f10859c, Exceptions.f10496i, "get-field-char");

    /* renamed from: yc */
    public static final Rop f10757yc = new Rop(46, Type.f10903g, StdTypeList.f10859c, Exceptions.f10496i, "get-field-short");

    /* renamed from: zc */
    public static final Rop f10761zc = new Rop(47, Type.f10906j, StdTypeList.f10872p, Exceptions.f10500m, "put-field-int");

    /* renamed from: Ac */
    public static final Rop f10558Ac = new Rop(47, Type.f10906j, StdTypeList.f10873q, Exceptions.f10500m, "put-field-long");

    /* renamed from: Bc */
    public static final Rop f10562Bc = new Rop(47, Type.f10906j, StdTypeList.f10874r, Exceptions.f10500m, "put-field-float");

    /* renamed from: Cc */
    public static final Rop f10566Cc = new Rop(47, Type.f10906j, StdTypeList.f10875s, Exceptions.f10500m, "put-field-double");

    /* renamed from: Dc */
    public static final Rop f10570Dc = new Rop(47, Type.f10906j, StdTypeList.f10871o, Exceptions.f10500m, "put-field-object");

    /* renamed from: Ec */
    public static final Rop f10574Ec = new Rop(47, Type.f10906j, StdTypeList.f10872p, Exceptions.f10500m, "put-field-boolean");

    /* renamed from: Fc */
    public static final Rop f10578Fc = new Rop(47, Type.f10906j, StdTypeList.f10872p, Exceptions.f10500m, "put-field-byte");

    /* renamed from: Gc */
    public static final Rop f10582Gc = new Rop(47, Type.f10906j, StdTypeList.f10872p, Exceptions.f10500m, "put-field-char");

    /* renamed from: Hc */
    public static final Rop f10586Hc = new Rop(47, Type.f10906j, StdTypeList.f10872p, Exceptions.f10500m, "put-field-short");

    /* renamed from: Ic */
    public static final Rop f10590Ic = new Rop(48, Type.f10906j, StdTypeList.f10860d, Exceptions.f10496i, "put-static-int");

    /* renamed from: Jc */
    public static final Rop f10594Jc = new Rop(48, Type.f10906j, StdTypeList.f10861e, Exceptions.f10496i, "put-static-long");

    /* renamed from: Kc */
    public static final Rop f10598Kc = new Rop(48, Type.f10906j, StdTypeList.f10862f, Exceptions.f10496i, "put-static-float");

    /* renamed from: Lc */
    public static final Rop f10602Lc = new Rop(48, Type.f10906j, StdTypeList.f10863g, Exceptions.f10496i, "put-static-double");

    /* renamed from: Mc */
    public static final Rop f10606Mc = new Rop(48, Type.f10906j, StdTypeList.f10864h, Exceptions.f10496i, "put-static-object");

    /* renamed from: Nc */
    public static final Rop f10610Nc = new Rop(48, Type.f10906j, StdTypeList.f10860d, Exceptions.f10496i, "put-static-boolean");

    /* renamed from: Oc */
    public static final Rop f10614Oc = new Rop(48, Type.f10906j, StdTypeList.f10860d, Exceptions.f10496i, "put-static-byte");

    /* renamed from: Pc */
    public static final Rop f10618Pc = new Rop(48, Type.f10906j, StdTypeList.f10860d, Exceptions.f10496i, "put-static-char");

    /* renamed from: Qc */
    public static final Rop f10622Qc = new Rop(48, Type.f10906j, StdTypeList.f10860d, Exceptions.f10496i, "put-static-short");

    /* renamed from: Rc */
    public static final Rop f10626Rc = new Rop(54, Type.f10906j, StdTypeList.f10860d, "mark-local-int");

    /* renamed from: Sc */
    public static final Rop f10630Sc = new Rop(54, Type.f10906j, StdTypeList.f10861e, "mark-local-long");

    /* renamed from: Tc */
    public static final Rop f10634Tc = new Rop(54, Type.f10906j, StdTypeList.f10862f, "mark-local-float");

    /* renamed from: Uc */
    public static final Rop f10638Uc = new Rop(54, Type.f10906j, StdTypeList.f10863g, "mark-local-double");

    /* renamed from: Vc */
    public static final Rop f10642Vc = new Rop(54, Type.f10906j, StdTypeList.f10864h, "mark-local-object");

    /* renamed from: Wc */
    public static final Rop f10646Wc = new Rop(57, Type.f10906j, StdTypeList.f10859c, "fill-array-data");

    static {
        Type type = Type.f10906j;
        StdTypeList stdTypeList = StdTypeList.f10866j;
        f10565Cb = new Rop(35, type, stdTypeList, stdTypeList, "throw");
    }

    /* renamed from: a */
    public static Rop m33907a(int i, TypeBearer typeBearer, TypeList typeList, Constant constant) {
        Type type;
        Type type2;
        switch (i) {
            case 1:
                return f10658a;
            case 2:
                return m33879i(typeBearer);
            case 3:
                return m33875k(typeBearer);
            case 4:
                return m33877j(typeBearer);
            case 5:
                return m33889e(typeBearer);
            case 6:
                return f10730s;
            case 7:
                return m33891d(typeList);
            case 8:
                return m33878i(typeList);
            case 9:
                return m33880h(typeList);
            case 10:
                return m33888e(typeList);
            case 11:
                return m33882g(typeList);
            case 12:
                return m33885f(typeList);
            case 13:
                return f10591J;
            case 14:
                return m33902a(typeList);
            case 15:
                return m33866o(typeList);
            case 16:
                return m33876j(typeList);
            case 17:
                return m33894c(typeList);
            case 18:
                return m33872l(typeList);
            case 19:
                return m33869n(typeBearer);
            case 20:
                return m33897b(typeList);
            case 21:
                return m33874k(typeList);
            case 22:
                return m33862q(typeList);
            case 23:
                return m33870m(typeList);
            case 24:
                return m33868n(typeList);
            case 25:
                return m33864p(typeList);
            case 26:
                return m33865p(typeBearer);
            case 27:
                return m33892d(typeList.getType(0));
            case 28:
                return m33895c(typeList.getType(0));
            case 29:
                return m33903a(typeBearer, typeList.getType(0));
            case 30:
                return f10732sb;
            case 31:
                return f10736tb;
            case 32:
                return f10740ub;
            case 33:
                if (typeList.size() == 0) {
                    return f10744vb;
                }
                return m33859s(typeList.getType(0));
            case 34:
                return f10561Bb;
            case 35:
                return f10565Cb;
            case 36:
                return f10569Db;
            case 37:
                return f10573Eb;
            case 38:
                Type type3 = typeList.getType(0);
                if (type3 == Type.f10907k) {
                    type = typeBearer.getType();
                } else {
                    type = type3.m33721j();
                }
                return m33905a(type);
            case 39:
                Type type4 = typeList.getType(1);
                if (type4 == Type.f10907k) {
                    type2 = typeList.getType(0);
                } else {
                    type2 = type4.m33721j();
                }
                return m33898b(type2);
            case 40:
                return f10649Xb;
            case 41:
                return m33867o(typeBearer.getType());
            case 42:
            case 54:
            case 55:
            case 56:
            case 57:
            default:
                throw new RuntimeException("unknown opcode " + RegOps.m33981b(i));
            case 43:
                return f10681fc;
            case 44:
                return f10685gc;
            case 45:
                return m33886f(typeBearer);
            case 46:
                return m33883g(typeBearer);
            case 47:
                return m33863q(typeList.getType(0));
            case 48:
                return m33861r(typeList.getType(0));
            case 49:
                return m33890e(((CstMethodRef) constant).m33836k());
            case 50:
                CstMethodRef cstMethodRef = (CstMethodRef) constant;
                return m33884g(cstMethodRef.m33836k().m33751a(cstMethodRef.m33796i().m33762i()));
            case 51:
                CstMethodRef cstMethodRef2 = (CstMethodRef) constant;
                return m33887f(cstMethodRef2.m33836k().m33751a(cstMethodRef2.m33796i().m33762i()));
            case 52:
                CstMethodRef cstMethodRef3 = (CstMethodRef) constant;
                return m33899b(cstMethodRef3.m33836k().m33751a(cstMethodRef3.m33796i().m33762i()));
            case 53:
                CstMethodRef cstMethodRef4 = (CstMethodRef) constant;
                return m33896c(cstMethodRef4.m33836k().m33751a(cstMethodRef4.m33796i().m33762i()));
            case 58:
                CstMethodRef cstMethodRef5 = (CstMethodRef) constant;
                return m33893d(cstMethodRef5.m33836k().m33751a(cstMethodRef5.m33796i().m33762i()));
            case 59:
                return m33906a(((CstCallSiteRef) constant).m33825j());
        }
    }

    /* renamed from: b */
    public static Rop m33897b(TypeList typeList) {
        return m33900a(typeList, f10620Qa, f10624Ra, null, null, f10691ia, f10695ja, null, null);
    }

    /* renamed from: c */
    public static Rop m33894c(TypeList typeList) {
        return m33900a(typeList, f10588Ia, f10592Ja, f10596Ka, f10600La, f10643W, f10647X, f10650Y, f10653Z);
    }

    /* renamed from: d */
    public static Rop m33891d(TypeList typeList) {
        return m33901a(typeList, f10734t, f10758z, f10559B, f10583H);
    }

    /* renamed from: e */
    public static Rop m33889e(TypeBearer typeBearer) {
        if (typeBearer.getType() == Type.f10907k) {
            return f10726r;
        }
        int e = typeBearer.mo33708e();
        if (e == 4) {
            return f10718p;
        }
        if (e == 5) {
            return f10714o;
        }
        if (e == 6) {
            return f10706m;
        }
        if (e == 7) {
            return f10710n;
        }
        if (e == 9) {
            return f10722q;
        }
        m33858t(typeBearer);
        throw null;
    }

    /* renamed from: f */
    public static Rop m33885f(TypeList typeList) {
        return m33901a(typeList, f10754y, null, f10579G, null);
    }

    /* renamed from: g */
    public static Rop m33882g(TypeList typeList) {
        return m33901a(typeList, f10750x, null, f10575F, null);
    }

    /* renamed from: h */
    public static Rop m33880h(TypeList typeList) {
        return m33901a(typeList, f10742v, null, f10567D, null);
    }

    /* renamed from: i */
    public static Rop m33879i(TypeBearer typeBearer) {
        switch (typeBearer.mo33708e()) {
            case 4:
                return f10674e;
            case 5:
                return f10670d;
            case 6:
                return f10662b;
            case 7:
                return f10666c;
            case 8:
            default:
                m33858t(typeBearer);
                throw null;
            case 9:
                return f10678f;
            case 10:
                return f10682g;
        }
    }

    /* renamed from: j */
    public static Rop m33877j(TypeBearer typeBearer) {
        return new Rop(4, typeBearer.getType(), StdTypeList.f10859c, null);
    }

    /* renamed from: k */
    public static Rop m33875k(TypeBearer typeBearer) {
        int e = typeBearer.mo33708e();
        if (e == 4) {
            return f10698k;
        }
        if (e == 5) {
            return f10694j;
        }
        if (e == 6) {
            return f10686h;
        }
        if (e == 7) {
            return f10690i;
        }
        if (e == 9) {
            return f10702l;
        }
        m33858t(typeBearer);
        throw null;
    }

    /* renamed from: l */
    public static Rop m33873l(TypeBearer typeBearer) {
        return new Rop(55, typeBearer.getType(), StdTypeList.f10859c, null);
    }

    /* renamed from: m */
    public static Rop m33871m(TypeBearer typeBearer) {
        return new Rop(56, typeBearer.getType(), StdTypeList.f10859c, null);
    }

    /* renamed from: n */
    public static Rop m33868n(TypeList typeList) {
        return m33900a(typeList, f10651Ya, f10654Za, null, null, f10723qa, f10727ra, null, null);
    }

    /* renamed from: o */
    public static Rop m33866o(TypeList typeList) {
        return m33900a(typeList, f10556Aa, f10560Ba, f10564Ca, f10568Da, f10611O, f10615P, f10619Q, f10623R);
    }

    /* renamed from: p */
    public static Rop m33864p(TypeList typeList) {
        return m33900a(typeList, f10656_a, f10660ab, null, null, f10731sa, f10735ta, null, null);
    }

    /* renamed from: q */
    public static Rop m33862q(TypeList typeList) {
        return m33900a(typeList, f10636Ua, f10640Va, null, null, f10707ma, f10711na, null, null);
    }

    /* renamed from: r */
    public static Rop m33861r(TypeBearer typeBearer) {
        switch (typeBearer.mo33709d()) {
            case 1:
                return f10610Nc;
            case 2:
                return f10614Oc;
            case 3:
                return f10618Pc;
            case 4:
                return f10602Lc;
            case 5:
                return f10598Kc;
            case 6:
                return f10590Ic;
            case 7:
                return f10594Jc;
            case 8:
                return f10622Qc;
            case 9:
                return f10606Mc;
            default:
                m33858t(typeBearer);
                throw null;
        }
    }

    /* renamed from: s */
    public static Rop m33859s(TypeBearer typeBearer) {
        int e = typeBearer.mo33708e();
        if (e == 0) {
            return f10744vb;
        }
        if (e == 9) {
            return f10557Ab;
        }
        if (e == 4) {
            return f10760zb;
        }
        if (e == 5) {
            return f10756yb;
        }
        if (e == 6) {
            return f10748wb;
        }
        if (e == 7) {
            return f10752xb;
        }
        m33858t(typeBearer);
        throw null;
    }

    /* renamed from: t */
    public static Rop m33858t(TypeBearer typeBearer) {
        throw new IllegalArgumentException("bad type: " + typeBearer);
    }

    /* renamed from: b */
    public static Rop m33898b(TypeBearer typeBearer) {
        switch (typeBearer.mo33709d()) {
            case 1:
                return f10633Tb;
            case 2:
                return f10637Ub;
            case 3:
                return f10641Vb;
            case 4:
                return f10625Rb;
            case 5:
                return f10621Qb;
            case 6:
                return f10613Ob;
            case 7:
                return f10617Pb;
            case 8:
                return f10645Wb;
            case 9:
                return f10629Sb;
            default:
                m33858t(typeBearer);
                throw null;
        }
    }

    /* renamed from: c */
    public static Rop m33895c(TypeBearer typeBearer) {
        int d = typeBearer.mo33709d();
        if (d == 4) {
            return f10680fb;
        }
        if (d == 5) {
            return f10676eb;
        }
        m33858t(typeBearer);
        throw null;
    }

    /* renamed from: d */
    public static Rop m33892d(TypeBearer typeBearer) {
        int d = typeBearer.mo33709d();
        if (d == 4) {
            return f10672db;
        }
        if (d == 5) {
            return f10668cb;
        }
        if (d == 7) {
            return f10664bb;
        }
        m33858t(typeBearer);
        throw null;
    }

    /* renamed from: f */
    public static Rop m33886f(TypeBearer typeBearer) {
        switch (typeBearer.mo33709d()) {
            case 1:
                return f10709mc;
            case 2:
                return f10713nc;
            case 3:
                return f10717oc;
            case 4:
                return f10701kc;
            case 5:
                return f10697jc;
            case 6:
                return f10689hc;
            case 7:
                return f10693ic;
            case 8:
                return f10721pc;
            case 9:
                return f10705lc;
            default:
                m33858t(typeBearer);
                throw null;
        }
    }

    /* renamed from: g */
    public static Rop m33883g(TypeBearer typeBearer) {
        switch (typeBearer.mo33709d()) {
            case 1:
                return f10745vc;
            case 2:
                return f10749wc;
            case 3:
                return f10753xc;
            case 4:
                return f10737tc;
            case 5:
                return f10733sc;
            case 6:
                return f10725qc;
            case 7:
                return f10729rc;
            case 8:
                return f10757yc;
            case 9:
                return f10741uc;
            default:
                m33858t(typeBearer);
                throw null;
        }
    }

    /* renamed from: h */
    public static Rop m33881h(TypeBearer typeBearer) {
        int e = typeBearer.mo33708e();
        if (e == 4) {
            return f10638Uc;
        }
        if (e == 5) {
            return f10634Tc;
        }
        if (e == 6) {
            return f10626Rc;
        }
        if (e == 7) {
            return f10630Sc;
        }
        if (e == 9) {
            return f10642Vc;
        }
        m33858t(typeBearer);
        throw null;
    }

    /* renamed from: j */
    public static Rop m33876j(TypeList typeList) {
        return m33900a(typeList, f10572Ea, f10576Fa, f10580Ga, f10584Ha, f10627S, f10631T, f10635U, f10639V);
    }

    /* renamed from: l */
    public static Rop m33872l(TypeList typeList) {
        return m33900a(typeList, f10604Ma, f10608Na, f10612Oa, f10616Pa, f10659aa, f10663ba, f10667ca, f10671da);
    }

    /* renamed from: m */
    public static Rop m33870m(TypeList typeList) {
        return m33900a(typeList, f10644Wa, f10648Xa, null, null, f10715oa, f10719pa, null, null);
    }

    /* renamed from: n */
    public static Rop m33869n(TypeBearer typeBearer) {
        int e = typeBearer.mo33708e();
        if (e == 4) {
            return f10687ha;
        }
        if (e == 5) {
            return f10683ga;
        }
        if (e == 6) {
            return f10675ea;
        }
        if (e == 7) {
            return f10679fa;
        }
        m33858t(typeBearer);
        throw null;
    }

    /* renamed from: o */
    public static Rop m33867o(TypeBearer typeBearer) {
        Type type = typeBearer.getType();
        switch (type.m33721j().mo33709d()) {
            case 1:
                return f10665bc;
            case 2:
                return f10669cc;
            case 3:
                return f10673dc;
            case 4:
                return f10661ac;
            case 5:
                return f10657_b;
            case 6:
                return f10652Yb;
            case 7:
                return f10655Zb;
            case 8:
                return f10677ec;
            case 9:
                return new Rop(41, type, StdTypeList.f10860d, Exceptions.f10499l, "new-array-object");
            default:
                m33858t(type);
                throw null;
        }
    }

    /* renamed from: p */
    public static Rop m33865p(TypeBearer typeBearer) {
        int e = typeBearer.mo33708e();
        if (e == 6) {
            return f10739ua;
        }
        if (e == 7) {
            return f10743va;
        }
        m33858t(typeBearer);
        throw null;
    }

    /* renamed from: q */
    public static Rop m33863q(TypeBearer typeBearer) {
        switch (typeBearer.mo33709d()) {
            case 1:
                return f10574Ec;
            case 2:
                return f10578Fc;
            case 3:
                return f10582Gc;
            case 4:
                return f10566Cc;
            case 5:
                return f10562Bc;
            case 6:
                return f10761zc;
            case 7:
                return f10558Ac;
            case 8:
                return f10586Hc;
            case 9:
                return f10570Dc;
            default:
                m33858t(typeBearer);
                throw null;
        }
    }

    /* renamed from: c */
    public static Rop m33896c(Prototype prototype) {
        return new Rop(53, prototype.m33745c(), StdTypeList.f10866j);
    }

    /* renamed from: d */
    public static Rop m33893d(Prototype prototype) {
        return new Rop(58, prototype.m33745c(), StdTypeList.f10866j);
    }

    /* renamed from: k */
    public static Rop m33874k(TypeList typeList) {
        return m33900a(typeList, f10628Sa, f10632Ta, null, null, f10699ka, f10703la, null, null);
    }

    /* renamed from: e */
    public static Rop m33888e(TypeList typeList) {
        return m33901a(typeList, f10746w, null, f10571E, null);
    }

    /* renamed from: i */
    public static Rop m33878i(TypeList typeList) {
        return m33901a(typeList, f10738u, f10555A, f10563C, f10587I);
    }

    /* renamed from: e */
    public static Rop m33890e(Prototype prototype) {
        return new Rop(49, prototype.m33745c(), StdTypeList.f10866j);
    }

    /* renamed from: r */
    public static Rop m33860r(TypeList typeList) {
        throw new IllegalArgumentException("bad types: " + typeList);
    }

    /* renamed from: b */
    public static Rop m33899b(Prototype prototype) {
        return new Rop(52, prototype.m33745c(), StdTypeList.f10866j);
    }

    /* renamed from: f */
    public static Rop m33887f(Prototype prototype) {
        return new Rop(51, prototype.m33745c(), StdTypeList.f10866j);
    }

    /* renamed from: g */
    public static Rop m33884g(Prototype prototype) {
        return new Rop(50, prototype.m33745c(), StdTypeList.f10866j);
    }

    /* renamed from: a */
    public static Rop m33901a(TypeList typeList, Rop rop, Rop rop2, Rop rop3, Rop rop4) {
        int e;
        int size = typeList.size();
        if (size == 1) {
            int e2 = typeList.getType(0).mo33708e();
            if (e2 == 6) {
                return rop;
            }
            if (e2 == 9 && rop2 != null) {
                return rop2;
            }
        } else if (size == 2 && (e = typeList.getType(0).mo33708e()) == typeList.getType(1).mo33708e()) {
            if (e == 6) {
                return rop3;
            }
            if (e == 9 && rop4 != null) {
                return rop4;
            }
        }
        m33860r(typeList);
        throw null;
    }

    /* renamed from: a */
    public static Rop m33902a(TypeList typeList) {
        return m33900a(typeList, f10747wa, f10751xa, f10755ya, f10759za, f10595K, f10599L, f10603M, f10607N);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003c A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.android.p331dx.rop.code.Rop m33900a(com.android.p331dx.rop.type.TypeList r9, com.android.p331dx.rop.code.Rop r10, com.android.p331dx.rop.code.Rop r11, com.android.p331dx.rop.code.Rop r12, com.android.p331dx.rop.code.Rop r13, com.android.p331dx.rop.code.Rop r14, com.android.p331dx.rop.code.Rop r15, com.android.p331dx.rop.code.Rop r16, com.android.p331dx.rop.code.Rop r17) {
        /*
            r0 = 0
            r1 = r9
            com.android.dx.rop.type.Type r0 = r9.getType(r0)
            int r0 = r0.mo33708e()
            int r2 = r9.size()
            r3 = 1
            r4 = 7
            r5 = 6
            r6 = 5
            r7 = 4
            r8 = 0
            if (r2 == r3) goto L2c
            r3 = 2
            if (r2 == r3) goto L1a
            goto L22
        L1a:
            if (r0 == r7) goto L29
            if (r0 == r6) goto L26
            if (r0 == r5) goto L25
            if (r0 == r4) goto L24
        L22:
            r0 = r8
            goto L3a
        L24:
            return r15
        L25:
            return r14
        L26:
            r0 = r16
            goto L3a
        L29:
            r0 = r17
            goto L3a
        L2c:
            if (r0 == r7) goto L39
            if (r0 == r6) goto L37
            if (r0 == r5) goto L36
            if (r0 == r4) goto L35
            goto L22
        L35:
            return r11
        L36:
            return r10
        L37:
            r0 = r12
            goto L3a
        L39:
            r0 = r13
        L3a:
            if (r0 == 0) goto L3d
            return r0
        L3d:
            m33860r(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.rop.code.Rops.m33900a(com.android.dx.rop.type.TypeList, com.android.dx.rop.code.Rop, com.android.dx.rop.code.Rop, com.android.dx.rop.code.Rop, com.android.dx.rop.code.Rop, com.android.dx.rop.code.Rop, com.android.dx.rop.code.Rop, com.android.dx.rop.code.Rop, com.android.dx.rop.code.Rop):com.android.dx.rop.code.Rop");
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0012, code lost:
        if (r1 == 7) goto L10;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.android.p331dx.rop.code.Rop m33903a(com.android.p331dx.rop.type.TypeBearer r6, com.android.p331dx.rop.type.TypeBearer r7) {
        /*
            int r0 = r6.mo33708e()
            int r1 = r7.mo33708e()
            r2 = 7
            r3 = 6
            r4 = 5
            r5 = 4
            if (r1 == r5) goto L44
            if (r1 == r4) goto L34
            if (r1 == r3) goto L15
            if (r1 != r2) goto L4d
            goto L1b
        L15:
            if (r0 == r5) goto L31
            if (r0 == r4) goto L2e
            if (r0 == r2) goto L2b
        L1b:
            if (r0 == r5) goto L28
            if (r0 == r4) goto L25
            if (r0 == r3) goto L22
            goto L34
        L22:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10684gb
            return r6
        L25:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10712nb
            return r6
        L28:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10724qb
            return r6
        L2b:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10696jb
            return r6
        L2e:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10708mb
            return r6
        L31:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10720pb
            return r6
        L34:
            if (r0 == r5) goto L41
            if (r0 == r3) goto L3e
            if (r0 == r2) goto L3b
            goto L44
        L3b:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10700kb
            return r6
        L3e:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10688hb
            return r6
        L41:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10728rb
            return r6
        L44:
            if (r0 == r4) goto L61
            if (r0 == r3) goto L5e
            if (r0 != r2) goto L4d
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10704lb
            return r6
        L4d:
            com.android.dx.rop.type.Type r6 = r6.getType()
            com.android.dx.rop.type.Type r7 = r7.getType()
            com.android.dx.rop.type.StdTypeList r6 = com.android.p331dx.rop.type.StdTypeList.m33740a(r6, r7)
            m33860r(r6)
            r6 = 0
            throw r6
        L5e:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10692ib
            return r6
        L61:
            com.android.dx.rop.code.Rop r6 = com.android.p331dx.rop.code.Rops.f10716ob
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.rop.code.Rops.m33903a(com.android.dx.rop.type.TypeBearer, com.android.dx.rop.type.TypeBearer):com.android.dx.rop.code.Rop");
    }

    /* renamed from: a */
    public static Rop m33905a(TypeBearer typeBearer) {
        switch (typeBearer.mo33709d()) {
            case 1:
                return f10597Kb;
            case 2:
                return f10601Lb;
            case 3:
                return f10605Mb;
            case 4:
                return f10589Ib;
            case 5:
                return f10585Hb;
            case 6:
                return f10577Fb;
            case 7:
                return f10581Gb;
            case 8:
                return f10609Nb;
            case 9:
                return f10593Jb;
            default:
                m33858t(typeBearer);
                throw null;
        }
    }

    /* renamed from: a */
    public static Rop m33904a(TypeBearer typeBearer, int i) {
        Type j = typeBearer.getType().m33721j();
        if (j.m33714u()) {
            m33858t(typeBearer);
            throw null;
        } else if (i >= 0) {
            StdTypeList stdTypeList = new StdTypeList(i);
            for (int i2 = 0; i2 < i; i2++) {
                stdTypeList.m33741a(i2, j);
            }
            return new Rop(42, stdTypeList, Exceptions.f10496i);
        } else {
            throw new IllegalArgumentException("count < 0");
        }
    }

    /* renamed from: a */
    public static Rop m33906a(Prototype prototype) {
        return new Rop(59, prototype.m33745c(), StdTypeList.f10866j);
    }
}
