package com.android.p331dx.p334io;

import com.android.p331dx.p334io.instructions.InstructionCodec;
import com.android.p331dx.util.Hex;
import com.tencent.smtt.sdk.TbsListener;

/* renamed from: com.android.dx.io.OpcodeInfo */
/* loaded from: classes.dex */
public final class OpcodeInfo {

    /* renamed from: b */
    public static final Info f10294b = new Info(-1, "<special>", InstructionCodec.FORMAT_00X, IndexType.NONE);

    /* renamed from: c */
    public static final Info f10299c = new Info(256, "packed-switch-payload", InstructionCodec.FORMAT_PACKED_SWITCH_PAYLOAD, IndexType.NONE);

    /* renamed from: d */
    public static final Info f10304d = new Info(512, "sparse-switch-payload", InstructionCodec.FORMAT_SPARSE_SWITCH_PAYLOAD, IndexType.NONE);

    /* renamed from: e */
    public static final Info f10309e = new Info(768, "fill-array-data-payload", InstructionCodec.FORMAT_FILL_ARRAY_DATA_PAYLOAD, IndexType.NONE);

    /* renamed from: f */
    public static final Info f10314f = new Info(0, "nop", InstructionCodec.FORMAT_10X, IndexType.NONE);

    /* renamed from: g */
    public static final Info f10319g = new Info(1, "move", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: h */
    public static final Info f10324h = new Info(2, "move/from16", InstructionCodec.FORMAT_22X, IndexType.NONE);

    /* renamed from: i */
    public static final Info f10329i = new Info(3, "move/16", InstructionCodec.FORMAT_32X, IndexType.NONE);

    /* renamed from: j */
    public static final Info f10334j = new Info(4, "move-wide", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: k */
    public static final Info f10339k = new Info(5, "move-wide/from16", InstructionCodec.FORMAT_22X, IndexType.NONE);

    /* renamed from: l */
    public static final Info f10344l = new Info(6, "move-wide/16", InstructionCodec.FORMAT_32X, IndexType.NONE);

    /* renamed from: m */
    public static final Info f10349m = new Info(7, "move-object", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: n */
    public static final Info f10354n = new Info(8, "move-object/from16", InstructionCodec.FORMAT_22X, IndexType.NONE);

    /* renamed from: o */
    public static final Info f10359o = new Info(9, "move-object/16", InstructionCodec.FORMAT_32X, IndexType.NONE);

    /* renamed from: p */
    public static final Info f10364p = new Info(10, "move-result", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: q */
    public static final Info f10369q = new Info(11, "move-result-wide", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: r */
    public static final Info f10374r = new Info(12, "move-result-object", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: s */
    public static final Info f10379s = new Info(13, "move-exception", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: t */
    public static final Info f10383t = new Info(14, "return-void", InstructionCodec.FORMAT_10X, IndexType.NONE);

    /* renamed from: u */
    public static final Info f10387u = new Info(15, "return", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: v */
    public static final Info f10391v = new Info(16, "return-wide", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: w */
    public static final Info f10395w = new Info(17, "return-object", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: x */
    public static final Info f10399x = new Info(18, "const/4", InstructionCodec.FORMAT_11N, IndexType.NONE);

    /* renamed from: y */
    public static final Info f10403y = new Info(19, "const/16", InstructionCodec.FORMAT_21S, IndexType.NONE);

    /* renamed from: z */
    public static final Info f10407z = new Info(20, "const", InstructionCodec.FORMAT_31I, IndexType.NONE);

    /* renamed from: A */
    public static final Info f10182A = new Info(21, "const/high16", InstructionCodec.FORMAT_21H, IndexType.NONE);

    /* renamed from: B */
    public static final Info f10186B = new Info(22, "const-wide/16", InstructionCodec.FORMAT_21S, IndexType.NONE);

    /* renamed from: C */
    public static final Info f10190C = new Info(23, "const-wide/32", InstructionCodec.FORMAT_31I, IndexType.NONE);

    /* renamed from: D */
    public static final Info f10194D = new Info(24, "const-wide", InstructionCodec.FORMAT_51L, IndexType.NONE);

    /* renamed from: E */
    public static final Info f10198E = new Info(25, "const-wide/high16", InstructionCodec.FORMAT_21H, IndexType.NONE);

    /* renamed from: F */
    public static final Info f10202F = new Info(26, "const-string", InstructionCodec.FORMAT_21C, IndexType.STRING_REF);

    /* renamed from: G */
    public static final Info f10206G = new Info(27, "const-string/jumbo", InstructionCodec.FORMAT_31C, IndexType.STRING_REF);

    /* renamed from: H */
    public static final Info f10210H = new Info(28, "const-class", InstructionCodec.FORMAT_21C, IndexType.TYPE_REF);

    /* renamed from: I */
    public static final Info f10214I = new Info(29, "monitor-enter", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: J */
    public static final Info f10218J = new Info(30, "monitor-exit", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: K */
    public static final Info f10222K = new Info(31, "check-cast", InstructionCodec.FORMAT_21C, IndexType.TYPE_REF);

    /* renamed from: L */
    public static final Info f10226L = new Info(32, "instance-of", InstructionCodec.FORMAT_22C, IndexType.TYPE_REF);

    /* renamed from: M */
    public static final Info f10230M = new Info(33, "array-length", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: N */
    public static final Info f10234N = new Info(34, "new-instance", InstructionCodec.FORMAT_21C, IndexType.TYPE_REF);

    /* renamed from: O */
    public static final Info f10238O = new Info(35, "new-array", InstructionCodec.FORMAT_22C, IndexType.TYPE_REF);

    /* renamed from: P */
    public static final Info f10242P = new Info(36, "filled-new-array", InstructionCodec.FORMAT_35C, IndexType.TYPE_REF);

    /* renamed from: Q */
    public static final Info f10246Q = new Info(37, "filled-new-array/range", InstructionCodec.FORMAT_3RC, IndexType.TYPE_REF);

    /* renamed from: R */
    public static final Info f10250R = new Info(38, "fill-array-data", InstructionCodec.FORMAT_31T, IndexType.NONE);

    /* renamed from: S */
    public static final Info f10254S = new Info(39, "throw", InstructionCodec.FORMAT_11X, IndexType.NONE);

    /* renamed from: T */
    public static final Info f10258T = new Info(40, "goto", InstructionCodec.FORMAT_10T, IndexType.NONE);

    /* renamed from: U */
    public static final Info f10262U = new Info(41, "goto/16", InstructionCodec.FORMAT_20T, IndexType.NONE);

    /* renamed from: V */
    public static final Info f10266V = new Info(42, "goto/32", InstructionCodec.FORMAT_30T, IndexType.NONE);

    /* renamed from: W */
    public static final Info f10270W = new Info(43, "packed-switch", InstructionCodec.FORMAT_31T, IndexType.NONE);

    /* renamed from: X */
    public static final Info f10274X = new Info(44, "sparse-switch", InstructionCodec.FORMAT_31T, IndexType.NONE);

    /* renamed from: Y */
    public static final Info f10278Y = new Info(45, "cmpl-float", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Z */
    public static final Info f10282Z = new Info(46, "cmpg-float", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: aa */
    public static final Info f10290aa = new Info(47, "cmpl-double", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ba */
    public static final Info f10295ba = new Info(48, "cmpg-double", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ca */
    public static final Info f10300ca = new Info(49, "cmp-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: da */
    public static final Info f10305da = new Info(50, "if-eq", InstructionCodec.FORMAT_22T, IndexType.NONE);

    /* renamed from: ea */
    public static final Info f10310ea = new Info(51, "if-ne", InstructionCodec.FORMAT_22T, IndexType.NONE);

    /* renamed from: fa */
    public static final Info f10315fa = new Info(52, "if-lt", InstructionCodec.FORMAT_22T, IndexType.NONE);

    /* renamed from: ga */
    public static final Info f10320ga = new Info(53, "if-ge", InstructionCodec.FORMAT_22T, IndexType.NONE);

    /* renamed from: ha */
    public static final Info f10325ha = new Info(54, "if-gt", InstructionCodec.FORMAT_22T, IndexType.NONE);

    /* renamed from: ia */
    public static final Info f10330ia = new Info(55, "if-le", InstructionCodec.FORMAT_22T, IndexType.NONE);

    /* renamed from: ja */
    public static final Info f10335ja = new Info(56, "if-eqz", InstructionCodec.FORMAT_21T, IndexType.NONE);

    /* renamed from: ka */
    public static final Info f10340ka = new Info(57, "if-nez", InstructionCodec.FORMAT_21T, IndexType.NONE);

    /* renamed from: la */
    public static final Info f10345la = new Info(58, "if-ltz", InstructionCodec.FORMAT_21T, IndexType.NONE);

    /* renamed from: ma */
    public static final Info f10350ma = new Info(59, "if-gez", InstructionCodec.FORMAT_21T, IndexType.NONE);

    /* renamed from: na */
    public static final Info f10355na = new Info(60, "if-gtz", InstructionCodec.FORMAT_21T, IndexType.NONE);

    /* renamed from: oa */
    public static final Info f10360oa = new Info(61, "if-lez", InstructionCodec.FORMAT_21T, IndexType.NONE);

    /* renamed from: pa */
    public static final Info f10365pa = new Info(68, "aget", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: qa */
    public static final Info f10370qa = new Info(69, "aget-wide", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ra */
    public static final Info f10375ra = new Info(70, "aget-object", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: sa */
    public static final Info f10380sa = new Info(71, "aget-boolean", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ta */
    public static final Info f10384ta = new Info(72, "aget-byte", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ua */
    public static final Info f10388ua = new Info(73, "aget-char", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: va */
    public static final Info f10392va = new Info(74, "aget-short", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: wa */
    public static final Info f10396wa = new Info(75, "aput", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: xa */
    public static final Info f10400xa = new Info(76, "aput-wide", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ya */
    public static final Info f10404ya = new Info(77, "aput-object", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: za */
    public static final Info f10408za = new Info(78, "aput-boolean", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Aa */
    public static final Info f10183Aa = new Info(79, "aput-byte", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Ba */
    public static final Info f10187Ba = new Info(80, "aput-char", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Ca */
    public static final Info f10191Ca = new Info(81, "aput-short", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Da */
    public static final Info f10195Da = new Info(82, "iget", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Ea */
    public static final Info f10199Ea = new Info(83, "iget-wide", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Fa */
    public static final Info f10203Fa = new Info(84, "iget-object", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Ga */
    public static final Info f10207Ga = new Info(85, "iget-boolean", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Ha */
    public static final Info f10211Ha = new Info(86, "iget-byte", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Ia */
    public static final Info f10215Ia = new Info(87, "iget-char", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Ja */
    public static final Info f10219Ja = new Info(88, "iget-short", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Ka */
    public static final Info f10223Ka = new Info(89, "iput", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: La */
    public static final Info f10227La = new Info(90, "iput-wide", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Ma */
    public static final Info f10231Ma = new Info(91, "iput-object", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Na */
    public static final Info f10235Na = new Info(92, "iput-boolean", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Oa */
    public static final Info f10239Oa = new Info(93, "iput-byte", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Pa */
    public static final Info f10243Pa = new Info(94, "iput-char", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Qa */
    public static final Info f10247Qa = new Info(95, "iput-short", InstructionCodec.FORMAT_22C, IndexType.FIELD_REF);

    /* renamed from: Ra */
    public static final Info f10251Ra = new Info(96, "sget", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: Sa */
    public static final Info f10255Sa = new Info(97, "sget-wide", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: Ta */
    public static final Info f10259Ta = new Info(98, "sget-object", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: Ua */
    public static final Info f10263Ua = new Info(99, "sget-boolean", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: Va */
    public static final Info f10267Va = new Info(100, "sget-byte", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: Wa */
    public static final Info f10271Wa = new Info(101, "sget-char", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: Xa */
    public static final Info f10275Xa = new Info(102, "sget-short", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: Ya */
    public static final Info f10279Ya = new Info(103, "sput", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: Za */
    public static final Info f10283Za = new Info(104, "sput-wide", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: _a */
    public static final Info f10286_a = new Info(105, "sput-object", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: ab */
    public static final Info f10291ab = new Info(106, "sput-boolean", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: bb */
    public static final Info f10296bb = new Info(107, "sput-byte", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: cb */
    public static final Info f10301cb = new Info(108, "sput-char", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: db */
    public static final Info f10306db = new Info(109, "sput-short", InstructionCodec.FORMAT_21C, IndexType.FIELD_REF);

    /* renamed from: eb */
    public static final Info f10311eb = new Info(110, "invoke-virtual", InstructionCodec.FORMAT_35C, IndexType.METHOD_REF);

    /* renamed from: fb */
    public static final Info f10316fb = new Info(111, "invoke-super", InstructionCodec.FORMAT_35C, IndexType.METHOD_REF);

    /* renamed from: gb */
    public static final Info f10321gb = new Info(112, "invoke-direct", InstructionCodec.FORMAT_35C, IndexType.METHOD_REF);

    /* renamed from: hb */
    public static final Info f10326hb = new Info(113, "invoke-static", InstructionCodec.FORMAT_35C, IndexType.METHOD_REF);

    /* renamed from: ib */
    public static final Info f10331ib = new Info(114, "invoke-interface", InstructionCodec.FORMAT_35C, IndexType.METHOD_REF);

    /* renamed from: jb */
    public static final Info f10336jb = new Info(116, "invoke-virtual/range", InstructionCodec.FORMAT_3RC, IndexType.METHOD_REF);

    /* renamed from: kb */
    public static final Info f10341kb = new Info(117, "invoke-super/range", InstructionCodec.FORMAT_3RC, IndexType.METHOD_REF);

    /* renamed from: lb */
    public static final Info f10346lb = new Info(118, "invoke-direct/range", InstructionCodec.FORMAT_3RC, IndexType.METHOD_REF);

    /* renamed from: mb */
    public static final Info f10351mb = new Info(119, "invoke-static/range", InstructionCodec.FORMAT_3RC, IndexType.METHOD_REF);

    /* renamed from: nb */
    public static final Info f10356nb = new Info(120, "invoke-interface/range", InstructionCodec.FORMAT_3RC, IndexType.METHOD_REF);

    /* renamed from: ob */
    public static final Info f10361ob = new Info(123, "neg-int", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: pb */
    public static final Info f10366pb = new Info(124, "not-int", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: qb */
    public static final Info f10371qb = new Info(125, "neg-long", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: rb */
    public static final Info f10376rb = new Info(126, "not-long", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: sb */
    public static final Info f10381sb = new Info(127, "neg-float", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: tb */
    public static final Info f10385tb = new Info(128, "neg-double", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: ub */
    public static final Info f10389ub = new Info(129, "int-to-long", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: vb */
    public static final Info f10393vb = new Info(130, "int-to-float", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: wb */
    public static final Info f10397wb = new Info(131, "int-to-double", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: xb */
    public static final Info f10401xb = new Info(132, "long-to-int", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: yb */
    public static final Info f10405yb = new Info(133, "long-to-float", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: zb */
    public static final Info f10409zb = new Info(134, "long-to-double", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Ab */
    public static final Info f10184Ab = new Info(135, "float-to-int", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Bb */
    public static final Info f10188Bb = new Info(136, "float-to-long", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Cb */
    public static final Info f10192Cb = new Info(137, "float-to-double", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Db */
    public static final Info f10196Db = new Info(138, "double-to-int", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Eb */
    public static final Info f10200Eb = new Info(139, "double-to-long", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Fb */
    public static final Info f10204Fb = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_1, "double-to-float", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Gb */
    public static final Info f10208Gb = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_2, "int-to-byte", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Hb */
    public static final Info f10212Hb = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_3, "int-to-char", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Ib */
    public static final Info f10216Ib = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_4, "int-to-short", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Jb */
    public static final Info f10220Jb = new Info(144, "add-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Kb */
    public static final Info f10224Kb = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_6, "sub-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Lb */
    public static final Info f10228Lb = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_7, "mul-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Mb */
    public static final Info f10232Mb = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_8, "div-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Nb */
    public static final Info f10236Nb = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_9, "rem-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Ob */
    public static final Info f10240Ob = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_10, "and-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Pb */
    public static final Info f10244Pb = new Info(150, "or-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Qb */
    public static final Info f10248Qb = new Info(151, "xor-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Rb */
    public static final Info f10252Rb = new Info(152, "shl-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Sb */
    public static final Info f10256Sb = new Info(153, "shr-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Tb */
    public static final Info f10260Tb = new Info(154, "ushr-int", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Ub */
    public static final Info f10264Ub = new Info(155, "add-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Vb */
    public static final Info f10268Vb = new Info(156, "sub-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Wb */
    public static final Info f10272Wb = new Info(157, "mul-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Xb */
    public static final Info f10276Xb = new Info(158, "div-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Yb */
    public static final Info f10280Yb = new Info(159, "rem-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: Zb */
    public static final Info f10284Zb = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_1, "and-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: _b */
    public static final Info f10287_b = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_2, "or-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ac */
    public static final Info f10292ac = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_3, "xor-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: bc */
    public static final Info f10297bc = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_4, "shl-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: cc */
    public static final Info f10302cc = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_5, "shr-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: dc */
    public static final Info f10307dc = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_6, "ushr-long", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ec */
    public static final Info f10312ec = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_7, "add-float", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: fc */
    public static final Info f10317fc = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_8, "sub-float", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: gc */
    public static final Info f10322gc = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_9, "mul-float", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: hc */
    public static final Info f10327hc = new Info(TbsListener.ErrorCode.STARTDOWNLOAD_10, "div-float", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: ic */
    public static final Info f10332ic = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE, "rem-float", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: jc */
    public static final Info f10337jc = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, "add-double", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: kc */
    public static final Info f10342kc = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, "sub-double", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: lc */
    public static final Info f10347lc = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3, "mul-double", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: mc */
    public static final Info f10352mc = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, "div-double", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: nc */
    public static final Info f10357nc = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, "rem-double", InstructionCodec.FORMAT_23X, IndexType.NONE);

    /* renamed from: oc */
    public static final Info f10362oc = new Info(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6, "add-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: pc */
    public static final Info f10367pc = new Info(TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING, "sub-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: qc */
    public static final Info f10372qc = new Info(178, "mul-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: rc */
    public static final Info f10377rc = new Info(179, "div-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: sc */
    public static final Info f10382sc = new Info(180, "rem-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: tc */
    public static final Info f10386tc = new Info(181, "and-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: uc */
    public static final Info f10390uc = new Info(182, "or-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: vc */
    public static final Info f10394vc = new Info(183, "xor-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: wc */
    public static final Info f10398wc = new Info(184, "shl-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: xc */
    public static final Info f10402xc = new Info(185, "shr-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: yc */
    public static final Info f10406yc = new Info(186, "ushr-int/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: zc */
    public static final Info f10410zc = new Info(187, "add-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Ac */
    public static final Info f10185Ac = new Info(188, "sub-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Bc */
    public static final Info f10189Bc = new Info(189, "mul-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Cc */
    public static final Info f10193Cc = new Info(190, "div-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Dc */
    public static final Info f10197Dc = new Info(191, "rem-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Ec */
    public static final Info f10201Ec = new Info(192, "and-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Fc */
    public static final Info f10205Fc = new Info(193, "or-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Gc */
    public static final Info f10209Gc = new Info(194, "xor-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Hc */
    public static final Info f10213Hc = new Info(195, "shl-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Ic */
    public static final Info f10217Ic = new Info(196, "shr-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Jc */
    public static final Info f10221Jc = new Info(197, "ushr-long/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Kc */
    public static final Info f10225Kc = new Info(198, "add-float/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Lc */
    public static final Info f10229Lc = new Info(199, "sub-float/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Mc */
    public static final Info f10233Mc = new Info(200, "mul-float/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Nc */
    public static final Info f10237Nc = new Info(TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM, "div-float/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Oc */
    public static final Info f10241Oc = new Info(TbsListener.ErrorCode.APK_PATH_ERROR, "rem-float/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Pc */
    public static final Info f10245Pc = new Info(TbsListener.ErrorCode.APK_VERSION_ERROR, "add-double/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Qc */
    public static final Info f10249Qc = new Info(TbsListener.ErrorCode.APK_INVALID, "sub-double/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Rc */
    public static final Info f10253Rc = new Info(TbsListener.ErrorCode.UNZIP_DIR_ERROR, "mul-double/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Sc */
    public static final Info f10257Sc = new Info(TbsListener.ErrorCode.UNZIP_IO_ERROR, "div-double/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Tc */
    public static final Info f10261Tc = new Info(TbsListener.ErrorCode.UNZIP_OTHER_ERROR, "rem-double/2addr", InstructionCodec.FORMAT_12X, IndexType.NONE);

    /* renamed from: Uc */
    public static final Info f10265Uc = new Info(TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, "add-int/lit16", InstructionCodec.FORMAT_22S, IndexType.NONE);

    /* renamed from: Vc */
    public static final Info f10269Vc = new Info(TbsListener.ErrorCode.DEXOPT_EXCEPTION, "rsub-int", InstructionCodec.FORMAT_22S, IndexType.NONE);

    /* renamed from: Wc */
    public static final Info f10273Wc = new Info(TbsListener.ErrorCode.ROM_NOT_ENOUGH, "mul-int/lit16", InstructionCodec.FORMAT_22S, IndexType.NONE);

    /* renamed from: Xc */
    public static final Info f10277Xc = new Info(TbsListener.ErrorCode.EXCEED_COPY_RETRY_NUM, "div-int/lit16", InstructionCodec.FORMAT_22S, IndexType.NONE);

    /* renamed from: Yc */
    public static final Info f10281Yc = new Info(TbsListener.ErrorCode.COPY_FAIL, "rem-int/lit16", InstructionCodec.FORMAT_22S, IndexType.NONE);

    /* renamed from: Zc */
    public static final Info f10285Zc = new Info(TbsListener.ErrorCode.COPY_SRCDIR_ERROR, "and-int/lit16", InstructionCodec.FORMAT_22S, IndexType.NONE);

    /* renamed from: _c */
    public static final Info f10288_c = new Info(TbsListener.ErrorCode.COPY_TMPDIR_ERROR, "or-int/lit16", InstructionCodec.FORMAT_22S, IndexType.NONE);

    /* renamed from: ad */
    public static final Info f10293ad = new Info(TbsListener.ErrorCode.COPY_EXCEPTION, "xor-int/lit16", InstructionCodec.FORMAT_22S, IndexType.NONE);

    /* renamed from: bd */
    public static final Info f10298bd = new Info(TbsListener.ErrorCode.INCR_UPDATE_ERROR, "add-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: cd */
    public static final Info f10303cd = new Info(TbsListener.ErrorCode.INCR_UPDATE_FAIL, "rsub-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: dd */
    public static final Info f10308dd = new Info(TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, "mul-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: ed */
    public static final Info f10313ed = new Info(TbsListener.ErrorCode.RENAME_EXCEPTION, "div-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: fd */
    public static final Info f10318fd = new Info(TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, "rem-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: gd */
    public static final Info f10323gd = new Info(TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS, "and-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: hd */
    public static final Info f10328hd = new Info(TbsListener.ErrorCode.UNLZMA_FAIURE, "or-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: id */
    public static final Info f10333id = new Info(TbsListener.ErrorCode.EXCEED_LZMA_RETRY_NUM, "xor-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: jd */
    public static final Info f10338jd = new Info(TbsListener.ErrorCode.EXCEED_INCR_UPDATE, "shl-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: kd */
    public static final Info f10343kd = new Info(TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, "shr-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: ld */
    public static final Info f10348ld = new Info(TbsListener.ErrorCode.DEXOAT_EXCEPTION, "ushr-int/lit8", InstructionCodec.FORMAT_22B, IndexType.NONE);

    /* renamed from: md */
    public static final Info f10353md = new Info(250, "invoke-polymorphic", InstructionCodec.FORMAT_45CC, IndexType.METHOD_AND_PROTO_REF);

    /* renamed from: nd */
    public static final Info f10358nd = new Info(251, "invoke-polymorphic/range", InstructionCodec.FORMAT_4RCC, IndexType.METHOD_AND_PROTO_REF);

    /* renamed from: od */
    public static final Info f10363od = new Info(252, "invoke-custom", InstructionCodec.FORMAT_35C, IndexType.CALL_SITE_REF);

    /* renamed from: pd */
    public static final Info f10368pd = new Info(253, "invoke-custom/range", InstructionCodec.FORMAT_3RC, IndexType.CALL_SITE_REF);

    /* renamed from: qd */
    public static final Info f10373qd = new Info(254, "const-method-handle", InstructionCodec.FORMAT_21C, IndexType.METHOD_HANDLE_REF);

    /* renamed from: rd */
    public static final Info f10378rd = new Info(255, "const-method-type", InstructionCodec.FORMAT_21C, IndexType.PROTO_REF);

    /* renamed from: a */
    public static final Info[] f10289a = new Info[65537];

    /* renamed from: com.android.dx.io.OpcodeInfo$Info */
    /* loaded from: classes.dex */
    public static class Info {

        /* renamed from: a */
        public final int f10411a;

        /* renamed from: b */
        public final String f10412b;

        /* renamed from: c */
        public final InstructionCodec f10413c;

        /* renamed from: d */
        public final IndexType f10414d;

        public Info(int i, String str, InstructionCodec instructionCodec, IndexType indexType) {
            this.f10411a = i;
            this.f10412b = str;
            this.f10413c = instructionCodec;
            this.f10414d = indexType;
        }

        /* renamed from: a */
        public String m34083a() {
            return this.f10412b;
        }

        /* renamed from: b */
        public int m34082b() {
            return this.f10411a;
        }
    }

    static {
        m34085a(f10294b);
        m34085a(f10299c);
        m34085a(f10304d);
        m34085a(f10309e);
        m34085a(f10314f);
        m34085a(f10319g);
        m34085a(f10324h);
        m34085a(f10329i);
        m34085a(f10334j);
        m34085a(f10339k);
        m34085a(f10344l);
        m34085a(f10349m);
        m34085a(f10354n);
        m34085a(f10359o);
        m34085a(f10364p);
        m34085a(f10369q);
        m34085a(f10374r);
        m34085a(f10379s);
        m34085a(f10383t);
        m34085a(f10387u);
        m34085a(f10391v);
        m34085a(f10395w);
        m34085a(f10399x);
        m34085a(f10403y);
        m34085a(f10407z);
        m34085a(f10182A);
        m34085a(f10186B);
        m34085a(f10190C);
        m34085a(f10194D);
        m34085a(f10198E);
        m34085a(f10202F);
        m34085a(f10206G);
        m34085a(f10210H);
        m34085a(f10214I);
        m34085a(f10218J);
        m34085a(f10222K);
        m34085a(f10226L);
        m34085a(f10230M);
        m34085a(f10234N);
        m34085a(f10238O);
        m34085a(f10242P);
        m34085a(f10246Q);
        m34085a(f10250R);
        m34085a(f10254S);
        m34085a(f10258T);
        m34085a(f10262U);
        m34085a(f10266V);
        m34085a(f10270W);
        m34085a(f10274X);
        m34085a(f10278Y);
        m34085a(f10282Z);
        m34085a(f10290aa);
        m34085a(f10295ba);
        m34085a(f10300ca);
        m34085a(f10305da);
        m34085a(f10310ea);
        m34085a(f10315fa);
        m34085a(f10320ga);
        m34085a(f10325ha);
        m34085a(f10330ia);
        m34085a(f10335ja);
        m34085a(f10340ka);
        m34085a(f10345la);
        m34085a(f10350ma);
        m34085a(f10355na);
        m34085a(f10360oa);
        m34085a(f10365pa);
        m34085a(f10370qa);
        m34085a(f10375ra);
        m34085a(f10380sa);
        m34085a(f10384ta);
        m34085a(f10388ua);
        m34085a(f10392va);
        m34085a(f10396wa);
        m34085a(f10400xa);
        m34085a(f10404ya);
        m34085a(f10408za);
        m34085a(f10183Aa);
        m34085a(f10187Ba);
        m34085a(f10191Ca);
        m34085a(f10195Da);
        m34085a(f10199Ea);
        m34085a(f10203Fa);
        m34085a(f10207Ga);
        m34085a(f10211Ha);
        m34085a(f10215Ia);
        m34085a(f10219Ja);
        m34085a(f10223Ka);
        m34085a(f10227La);
        m34085a(f10231Ma);
        m34085a(f10235Na);
        m34085a(f10239Oa);
        m34085a(f10243Pa);
        m34085a(f10247Qa);
        m34085a(f10251Ra);
        m34085a(f10255Sa);
        m34085a(f10259Ta);
        m34085a(f10263Ua);
        m34085a(f10267Va);
        m34085a(f10271Wa);
        m34085a(f10275Xa);
        m34085a(f10279Ya);
        m34085a(f10283Za);
        m34085a(f10286_a);
        m34085a(f10291ab);
        m34085a(f10296bb);
        m34085a(f10301cb);
        m34085a(f10306db);
        m34085a(f10311eb);
        m34085a(f10316fb);
        m34085a(f10321gb);
        m34085a(f10326hb);
        m34085a(f10331ib);
        m34085a(f10336jb);
        m34085a(f10341kb);
        m34085a(f10346lb);
        m34085a(f10351mb);
        m34085a(f10356nb);
        m34085a(f10361ob);
        m34085a(f10366pb);
        m34085a(f10371qb);
        m34085a(f10376rb);
        m34085a(f10381sb);
        m34085a(f10385tb);
        m34085a(f10389ub);
        m34085a(f10393vb);
        m34085a(f10397wb);
        m34085a(f10401xb);
        m34085a(f10405yb);
        m34085a(f10409zb);
        m34085a(f10184Ab);
        m34085a(f10188Bb);
        m34085a(f10192Cb);
        m34085a(f10196Db);
        m34085a(f10200Eb);
        m34085a(f10204Fb);
        m34085a(f10208Gb);
        m34085a(f10212Hb);
        m34085a(f10216Ib);
        m34085a(f10220Jb);
        m34085a(f10224Kb);
        m34085a(f10228Lb);
        m34085a(f10232Mb);
        m34085a(f10236Nb);
        m34085a(f10240Ob);
        m34085a(f10244Pb);
        m34085a(f10248Qb);
        m34085a(f10252Rb);
        m34085a(f10256Sb);
        m34085a(f10260Tb);
        m34085a(f10264Ub);
        m34085a(f10268Vb);
        m34085a(f10272Wb);
        m34085a(f10276Xb);
        m34085a(f10280Yb);
        m34085a(f10284Zb);
        m34085a(f10287_b);
        m34085a(f10292ac);
        m34085a(f10297bc);
        m34085a(f10302cc);
        m34085a(f10307dc);
        m34085a(f10312ec);
        m34085a(f10317fc);
        m34085a(f10322gc);
        m34085a(f10327hc);
        m34085a(f10332ic);
        m34085a(f10337jc);
        m34085a(f10342kc);
        m34085a(f10347lc);
        m34085a(f10352mc);
        m34085a(f10357nc);
        m34085a(f10362oc);
        m34085a(f10367pc);
        m34085a(f10372qc);
        m34085a(f10377rc);
        m34085a(f10382sc);
        m34085a(f10386tc);
        m34085a(f10390uc);
        m34085a(f10394vc);
        m34085a(f10398wc);
        m34085a(f10402xc);
        m34085a(f10406yc);
        m34085a(f10410zc);
        m34085a(f10185Ac);
        m34085a(f10189Bc);
        m34085a(f10193Cc);
        m34085a(f10197Dc);
        m34085a(f10201Ec);
        m34085a(f10205Fc);
        m34085a(f10209Gc);
        m34085a(f10213Hc);
        m34085a(f10217Ic);
        m34085a(f10221Jc);
        m34085a(f10225Kc);
        m34085a(f10229Lc);
        m34085a(f10233Mc);
        m34085a(f10237Nc);
        m34085a(f10241Oc);
        m34085a(f10245Pc);
        m34085a(f10249Qc);
        m34085a(f10253Rc);
        m34085a(f10257Sc);
        m34085a(f10261Tc);
        m34085a(f10265Uc);
        m34085a(f10269Vc);
        m34085a(f10273Wc);
        m34085a(f10277Xc);
        m34085a(f10281Yc);
        m34085a(f10285Zc);
        m34085a(f10288_c);
        m34085a(f10293ad);
        m34085a(f10298bd);
        m34085a(f10303cd);
        m34085a(f10308dd);
        m34085a(f10313ed);
        m34085a(f10318fd);
        m34085a(f10323gd);
        m34085a(f10328hd);
        m34085a(f10333id);
        m34085a(f10338jd);
        m34085a(f10343kd);
        m34085a(f10348ld);
        m34085a(f10353md);
        m34085a(f10358nd);
        m34085a(f10363od);
        m34085a(f10368pd);
        m34085a(f10373qd);
        m34085a(f10378rd);
    }

    /* renamed from: a */
    public static Info m34086a(int i) {
        try {
            Info info = f10289a[i + 1];
            if (info != null) {
                return info;
            }
        } catch (ArrayIndexOutOfBoundsException unused) {
        }
        throw new IllegalArgumentException("bogus opcode: " + Hex.m33307f(i));
    }

    /* renamed from: b */
    public static String m34084b(int i) {
        return m34086a(i).m34083a();
    }

    /* renamed from: a */
    public static void m34085a(Info info) {
        f10289a[info.m34082b() + 1] = info;
    }
}
