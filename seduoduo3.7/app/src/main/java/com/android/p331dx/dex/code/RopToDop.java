package com.android.p331dx.dex.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.Rops;
import com.android.p331dx.rop.code.ThrowingCstInsn;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.tencent.smtt.sdk.TbsListener;
import java.util.HashMap;

/* renamed from: com.android.dx.dex.code.RopToDop */
/* loaded from: classes.dex */
public final class RopToDop {

    /* renamed from: a */
    public static final HashMap<Rop, Dop> f9909a = new HashMap<>((int) TbsListener.ErrorCode.INFO_CODE_BASE);

    static {
        f9909a.put(Rops.f10658a, Dops.f9764c);
        f9909a.put(Rops.f10662b, Dops.f9769d);
        f9909a.put(Rops.f10666c, Dops.f9784g);
        f9909a.put(Rops.f10670d, Dops.f9769d);
        f9909a.put(Rops.f10674e, Dops.f9784g);
        f9909a.put(Rops.f10678f, Dops.f9799j);
        f9909a.put(Rops.f10686h, Dops.f9769d);
        f9909a.put(Rops.f10690i, Dops.f9784g);
        f9909a.put(Rops.f10694j, Dops.f9769d);
        f9909a.put(Rops.f10698k, Dops.f9784g);
        f9909a.put(Rops.f10702l, Dops.f9799j);
        f9909a.put(Rops.f10706m, Dops.f9849u);
        f9909a.put(Rops.f10710n, Dops.f9865y);
        f9909a.put(Rops.f10714o, Dops.f9849u);
        f9909a.put(Rops.f10718p, Dops.f9865y);
        f9909a.put(Rops.f10726r, Dops.f9849u);
        f9909a.put(Rops.f10730s, Dops.f9711Q);
        f9909a.put(Rops.f10734t, Dops.f9785ga);
        f9909a.put(Rops.f10738u, Dops.f9790ha);
        f9909a.put(Rops.f10742v, Dops.f9795ia);
        f9909a.put(Rops.f10746w, Dops.f9800ja);
        f9909a.put(Rops.f10750x, Dops.f9810la);
        f9909a.put(Rops.f10754y, Dops.f9805ka);
        f9909a.put(Rops.f10758z, Dops.f9785ga);
        f9909a.put(Rops.f10555A, Dops.f9790ha);
        f9909a.put(Rops.f10559B, Dops.f9755aa);
        f9909a.put(Rops.f10563C, Dops.f9760ba);
        f9909a.put(Rops.f10567D, Dops.f9765ca);
        f9909a.put(Rops.f10571E, Dops.f9770da);
        f9909a.put(Rops.f10575F, Dops.f9780fa);
        f9909a.put(Rops.f10579G, Dops.f9775ea);
        f9909a.put(Rops.f10583H, Dops.f9755aa);
        f9909a.put(Rops.f10587I, Dops.f9760ba);
        f9909a.put(Rops.f10591J, Dops.f9727U);
        f9909a.put(Rops.f10595K, Dops.f9812lc);
        f9909a.put(Rops.f10599L, Dops.f9860wc);
        f9909a.put(Rops.f10603M, Dops.f9678Hc);
        f9909a.put(Rops.f10607N, Dops.f9698Mc);
        f9909a.put(Rops.f10611O, Dops.f9817mc);
        f9909a.put(Rops.f10615P, Dops.f9864xc);
        f9909a.put(Rops.f10619Q, Dops.f9682Ic);
        f9909a.put(Rops.f10623R, Dops.f9702Nc);
        f9909a.put(Rops.f10627S, Dops.f9822nc);
        f9909a.put(Rops.f10631T, Dops.f9868yc);
        f9909a.put(Rops.f10635U, Dops.f9686Jc);
        f9909a.put(Rops.f10639V, Dops.f9706Oc);
        f9909a.put(Rops.f10643W, Dops.f9827oc);
        f9909a.put(Rops.f10647X, Dops.f9872zc);
        f9909a.put(Rops.f10650Y, Dops.f9690Kc);
        f9909a.put(Rops.f10653Z, Dops.f9710Pc);
        f9909a.put(Rops.f10659aa, Dops.f9832pc);
        f9909a.put(Rops.f10663ba, Dops.f9650Ac);
        f9909a.put(Rops.f10667ca, Dops.f9694Lc);
        f9909a.put(Rops.f10671da, Dops.f9714Qc);
        f9909a.put(Rops.f10675ea, Dops.f9811lb);
        f9909a.put(Rops.f10679fa, Dops.f9821nb);
        f9909a.put(Rops.f10683ga, Dops.f9831pb);
        f9909a.put(Rops.f10687ha, Dops.f9835qb);
        f9909a.put(Rops.f10691ia, Dops.f9836qc);
        f9909a.put(Rops.f10695ja, Dops.f9654Bc);
        f9909a.put(Rops.f10699ka, Dops.f9840rc);
        f9909a.put(Rops.f10703la, Dops.f9658Cc);
        f9909a.put(Rops.f10707ma, Dops.f9844sc);
        f9909a.put(Rops.f10711na, Dops.f9662Dc);
        f9909a.put(Rops.f10715oa, Dops.f9848tc);
        f9909a.put(Rops.f10719pa, Dops.f9666Ec);
        f9909a.put(Rops.f10723qa, Dops.f9852uc);
        f9909a.put(Rops.f10727ra, Dops.f9670Fc);
        f9909a.put(Rops.f10731sa, Dops.f9856vc);
        f9909a.put(Rops.f10735ta, Dops.f9674Gc);
        f9909a.put(Rops.f10739ua, Dops.f9816mb);
        f9909a.put(Rops.f10743va, Dops.f9826ob);
        f9909a.put(Rops.f10747wa, Dops.f9750Zc);
        f9909a.put(Rops.f10556Aa, Dops.f9753_c);
        f9909a.put(Rops.f10572Ea, Dops.f9758ad);
        f9909a.put(Rops.f10588Ia, Dops.f9763bd);
        f9909a.put(Rops.f10604Ma, Dops.f9768cd);
        f9909a.put(Rops.f10620Qa, Dops.f9773dd);
        f9909a.put(Rops.f10628Sa, Dops.f9778ed);
        f9909a.put(Rops.f10636Ua, Dops.f9783fd);
        f9909a.put(Rops.f10644Wa, Dops.f9788gd);
        f9909a.put(Rops.f10651Ya, Dops.f9793hd);
        f9909a.put(Rops.f10656_a, Dops.f9798id);
        f9909a.put(Rops.f10664bb, Dops.f9747Z);
        f9909a.put(Rops.f10668cb, Dops.f9731V);
        f9909a.put(Rops.f10672db, Dops.f9739X);
        f9909a.put(Rops.f10676eb, Dops.f9735W);
        f9909a.put(Rops.f10680fb, Dops.f9743Y);
        f9909a.put(Rops.f10684gb, Dops.f9851ub);
        f9909a.put(Rops.f10688hb, Dops.f9863xb);
        f9909a.put(Rops.f10692ib, Dops.f9649Ab);
        f9909a.put(Rops.f10696jb, Dops.f9839rb);
        f9909a.put(Rops.f10700kb, Dops.f9867yb);
        f9909a.put(Rops.f10704lb, Dops.f9653Bb);
        f9909a.put(Rops.f10708mb, Dops.f9843sb);
        f9909a.put(Rops.f10712nb, Dops.f9855vb);
        f9909a.put(Rops.f10716ob, Dops.f9657Cb);
        f9909a.put(Rops.f10720pb, Dops.f9847tb);
        f9909a.put(Rops.f10724qb, Dops.f9859wb);
        f9909a.put(Rops.f10728rb, Dops.f9871zb);
        f9909a.put(Rops.f10732sb, Dops.f9661Db);
        f9909a.put(Rops.f10736tb, Dops.f9665Eb);
        f9909a.put(Rops.f10740ub, Dops.f9669Fb);
        f9909a.put(Rops.f10744vb, Dops.f9833q);
        f9909a.put(Rops.f10748wb, Dops.f9837r);
        f9909a.put(Rops.f10752xb, Dops.f9841s);
        f9909a.put(Rops.f10756yb, Dops.f9837r);
        f9909a.put(Rops.f10760zb, Dops.f9841s);
        f9909a.put(Rops.f10557Ab, Dops.f9845t);
        f9909a.put(Rops.f10561Bb, Dops.f9683J);
        f9909a.put(Rops.f10565Cb, Dops.f9707P);
        f9909a.put(Rops.f10569Db, Dops.f9667F);
        f9909a.put(Rops.f10573Eb, Dops.f9671G);
        f9909a.put(Rops.f10577Fb, Dops.f9815ma);
        f9909a.put(Rops.f10581Gb, Dops.f9820na);
        f9909a.put(Rops.f10585Hb, Dops.f9815ma);
        f9909a.put(Rops.f10589Ib, Dops.f9820na);
        f9909a.put(Rops.f10593Jb, Dops.f9825oa);
        f9909a.put(Rops.f10597Kb, Dops.f9830pa);
        f9909a.put(Rops.f10601Lb, Dops.f9834qa);
        f9909a.put(Rops.f10605Mb, Dops.f9838ra);
        f9909a.put(Rops.f10609Nb, Dops.f9842sa);
        f9909a.put(Rops.f10613Ob, Dops.f9846ta);
        f9909a.put(Rops.f10617Pb, Dops.f9850ua);
        f9909a.put(Rops.f10621Qb, Dops.f9846ta);
        f9909a.put(Rops.f10625Rb, Dops.f9850ua);
        f9909a.put(Rops.f10629Sb, Dops.f9854va);
        f9909a.put(Rops.f10633Tb, Dops.f9858wa);
        f9909a.put(Rops.f10637Ub, Dops.f9862xa);
        f9909a.put(Rops.f10641Vb, Dops.f9866ya);
        f9909a.put(Rops.f10645Wb, Dops.f9870za);
        f9909a.put(Rops.f10649Xb, Dops.f9687K);
        f9909a.put(Rops.f10681fc, Dops.f9675H);
        f9909a.put(Rops.f10685gc, Dops.f9679I);
        f9909a.put(Rops.f10693ic, Dops.f9652Ba);
        f9909a.put(Rops.f10697jc, Dops.f9648Aa);
        f9909a.put(Rops.f10701kc, Dops.f9652Ba);
        f9909a.put(Rops.f10705lc, Dops.f9656Ca);
        f9909a.put(Rops.f10729rc, Dops.f9708Pa);
        f9909a.put(Rops.f10733sc, Dops.f9704Oa);
        f9909a.put(Rops.f10737tc, Dops.f9708Pa);
        f9909a.put(Rops.f10741uc, Dops.f9712Qa);
        f9909a.put(Rops.f10558Ac, Dops.f9680Ia);
        f9909a.put(Rops.f10562Bc, Dops.f9676Ha);
        f9909a.put(Rops.f10566Cc, Dops.f9680Ia);
        f9909a.put(Rops.f10570Dc, Dops.f9684Ja);
        f9909a.put(Rops.f10594Jc, Dops.f9736Wa);
        f9909a.put(Rops.f10598Kc, Dops.f9732Va);
        f9909a.put(Rops.f10602Lc, Dops.f9736Wa);
        f9909a.put(Rops.f10606Mc, Dops.f9740Xa);
    }

    /* renamed from: a */
    public static Dop m34404a(Insn insn) {
        Rop j = insn.m34020j();
        Dop dop = f9909a.get(j);
        if (dop != null) {
            return dop;
        }
        int d = j.m33916d();
        if (d == 4) {
            return Dops.f9829p;
        }
        if (d == 5) {
            Constant o = ((ThrowingCstInsn) insn).m34029o();
            if (o instanceof CstType) {
                return Dops.f9663E;
            }
            if (o instanceof CstString) {
                return Dops.f9655C;
            }
            if (o instanceof CstMethodHandle) {
                return Dops.f9823nd;
            }
            if (o instanceof CstProtoRef) {
                return Dops.f9828od;
            }
            throw new RuntimeException("Unexpected constant type");
        } else if (d == 41) {
            return Dops.f9691L;
        } else {
            if (d == 42) {
                return Dops.f9695M;
            }
            if (d != 55) {
                switch (d) {
                    case 45:
                        int d2 = ((CstFieldRef) ((ThrowingCstInsn) insn).m34029o()).mo33709d();
                        if (d2 == 1) {
                            return Dops.f9660Da;
                        }
                        if (d2 == 2) {
                            return Dops.f9664Ea;
                        }
                        if (d2 == 3) {
                            return Dops.f9668Fa;
                        }
                        if (d2 == 6) {
                            return Dops.f9648Aa;
                        }
                        if (d2 == 8) {
                            return Dops.f9672Ga;
                        }
                        break;
                    case 46:
                        int d3 = ((CstFieldRef) ((ThrowingCstInsn) insn).m34029o()).mo33709d();
                        if (d3 == 1) {
                            return Dops.f9716Ra;
                        }
                        if (d3 == 2) {
                            return Dops.f9720Sa;
                        }
                        if (d3 == 3) {
                            return Dops.f9724Ta;
                        }
                        if (d3 == 6) {
                            return Dops.f9704Oa;
                        }
                        if (d3 == 8) {
                            return Dops.f9728Ua;
                        }
                        break;
                    case 47:
                        int d4 = ((CstFieldRef) ((ThrowingCstInsn) insn).m34029o()).mo33709d();
                        if (d4 == 1) {
                            return Dops.f9688Ka;
                        }
                        if (d4 == 2) {
                            return Dops.f9692La;
                        }
                        if (d4 == 3) {
                            return Dops.f9696Ma;
                        }
                        if (d4 == 6) {
                            return Dops.f9676Ha;
                        }
                        if (d4 == 8) {
                            return Dops.f9700Na;
                        }
                        break;
                    case 48:
                        int d5 = ((CstFieldRef) ((ThrowingCstInsn) insn).m34029o()).mo33709d();
                        if (d5 == 1) {
                            return Dops.f9744Ya;
                        }
                        if (d5 == 2) {
                            return Dops.f9748Za;
                        }
                        if (d5 == 3) {
                            return Dops.f9751_a;
                        }
                        if (d5 == 6) {
                            return Dops.f9732Va;
                        }
                        if (d5 == 8) {
                            return Dops.f9756ab;
                        }
                        break;
                    case 49:
                        return Dops.f9776eb;
                    case 50:
                        return Dops.f9761bb;
                    case 51:
                        return Dops.f9766cb;
                    case 52:
                        return Dops.f9771db;
                    case 53:
                        return Dops.f9781fb;
                    default:
                        switch (d) {
                            case 57:
                                return Dops.f9703O;
                            case 58:
                                return Dops.f9803jd;
                            case 59:
                                return Dops.f9813ld;
                        }
                }
                throw new RuntimeException("unknown rop: " + j);
            }
            RegisterSpec l = insn.m34018l();
            if (l == null) {
                return Dops.f9764c;
            }
            switch (l.mo33709d()) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 6:
                case 8:
                    return Dops.f9814m;
                case 4:
                case 7:
                    return Dops.f9819n;
                case 9:
                    return Dops.f9824o;
                default:
                    throw new RuntimeException("Unexpected basic type");
            }
        }
    }
}
