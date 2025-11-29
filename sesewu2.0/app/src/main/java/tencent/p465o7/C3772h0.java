package tencent.p465o7;

import java.util.Iterator;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.h0 */
/* loaded from: classes.dex */
public final class C3772h0 extends AbstractC3996w {
    public C3772h0() {
        this.f16117a.add(EnumC3832l0.FOR_IN);
        this.f16117a.add(EnumC3832l0.FOR_IN_CONST);
        this.f16117a.add(EnumC3832l0.FOR_IN_LET);
        this.f16117a.add(EnumC3832l0.FOR_LET);
        this.f16117a.add(EnumC3832l0.FOR_OF);
        this.f16117a.add(EnumC3832l0.FOR_OF_CONST);
        this.f16117a.add(EnumC3832l0.FOR_OF_LET);
        this.f16117a.add(EnumC3832l0.WHILE);
    }

    /* renamed from: c */
    public static AbstractC3891p m6181c(AbstractC3742f0 f0Var, Iterator it, AbstractC3891p pVar) {
        if (it != null) {
            while (it.hasNext()) {
                AbstractC3891p c = f0Var.mo6184a((AbstractC3891p) it.next()).m6106c((C3741f) pVar);
                if (c instanceof C3771h) {
                    C3771h hVar = (C3771h) c;
                    if ("break".equals(hVar.f15673b)) {
                        return AbstractC3891p.f15993G;
                    }
                    if ("return".equals(hVar.f15673b)) {
                        return hVar;
                    }
                }
            }
        }
        return AbstractC3891p.f15993G;
    }

    /* renamed from: d */
    public static AbstractC3891p m6180d(AbstractC3742f0 f0Var, AbstractC3891p pVar, AbstractC3891p pVar2) {
        return m6181c(f0Var, pVar.mo5675i(), pVar2);
    }

    /* renamed from: e */
    public static AbstractC3891p m6179e(AbstractC3742f0 f0Var, AbstractC3891p pVar, AbstractC3891p pVar2) {
        if (pVar instanceof Iterable) {
            return m6181c(f0Var, ((Iterable) pVar).iterator(), pVar2);
        }
        throw new IllegalArgumentException("Non-iterable type in for...of loop.");
    }

    @Override // tencent.p465o7.AbstractC3996w
    /* renamed from: a */
    public final AbstractC3891p mo5510a(String str, C3806j4 j4Var, List list) {
        EnumC3832l0 l0Var = EnumC3832l0.ADD;
        int ordinal = C5817h0.m2480X0(str).ordinal();
        if (ordinal != 65) {
            switch (ordinal) {
                case 26:
                    if (outline.m3611o(EnumC3832l0.FOR_IN, 3, list, 0) instanceof C3951t) {
                        return m6180d(new C3757g0(j4Var, ((AbstractC3891p) list.get(0)).mo5676h()), j4Var.m6107b((AbstractC3891p) list.get(1)), j4Var.m6107b((AbstractC3891p) list.get(2)));
                    }
                    throw new IllegalArgumentException("Variable name in FOR_IN must be a string");
                case 27:
                    if (outline.m3611o(EnumC3832l0.FOR_IN_CONST, 3, list, 0) instanceof C3951t) {
                        return m6180d(new C3712d0(j4Var, ((AbstractC3891p) list.get(0)).mo5676h()), j4Var.m6107b((AbstractC3891p) list.get(1)), j4Var.m6107b((AbstractC3891p) list.get(2)));
                    }
                    throw new IllegalArgumentException("Variable name in FOR_IN_CONST must be a string");
                case 28:
                    if (outline.m3611o(EnumC3832l0.FOR_IN_LET, 3, list, 0) instanceof C3951t) {
                        return m6180d(new C3727e0(j4Var, ((AbstractC3891p) list.get(0)).mo5676h()), j4Var.m6107b((AbstractC3891p) list.get(1)), j4Var.m6107b((AbstractC3891p) list.get(2)));
                    }
                    throw new IllegalArgumentException("Variable name in FOR_IN_LET must be a string");
                case 29:
                    AbstractC3891p b = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.FOR_LET, 4, list, 0));
                    if (b instanceof C3741f) {
                        C3741f fVar = (C3741f) b;
                        AbstractC3891p pVar = (AbstractC3891p) list.get(1);
                        AbstractC3891p pVar2 = (AbstractC3891p) list.get(2);
                        AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) list.get(3));
                        C3806j4 a = j4Var.m6108a();
                        for (int i = 0; i < fVar.m6247p(); i++) {
                            String h = fVar.m6246q(i).mo5676h();
                            a.m6103f(h, j4Var.m6105d(h));
                        }
                        while (j4Var.m6107b(pVar).mo5677g().booleanValue()) {
                            AbstractC3891p c = j4Var.m6106c((C3741f) b2);
                            if (c instanceof C3771h) {
                                C3771h hVar = (C3771h) c;
                                if ("break".equals(hVar.f15673b)) {
                                    return AbstractC3891p.f15993G;
                                }
                                if ("return".equals(hVar.f15673b)) {
                                    return hVar;
                                }
                            }
                            C3806j4 a2 = j4Var.m6108a();
                            for (int i2 = 0; i2 < fVar.m6247p(); i2++) {
                                String h2 = fVar.m6246q(i2).mo5676h();
                                a2.m6103f(h2, a.m6105d(h2));
                            }
                            a2.m6107b(pVar2);
                            a = a2;
                        }
                        return AbstractC3891p.f15993G;
                    }
                    throw new IllegalArgumentException("Initializer variables in FOR_LET must be an ArrayList");
                case 30:
                    if (outline.m3611o(EnumC3832l0.FOR_OF, 3, list, 0) instanceof C3951t) {
                        return m6179e(new C3757g0(j4Var, ((AbstractC3891p) list.get(0)).mo5676h()), j4Var.m6107b((AbstractC3891p) list.get(1)), j4Var.m6107b((AbstractC3891p) list.get(2)));
                    }
                    throw new IllegalArgumentException("Variable name in FOR_OF must be a string");
                case 31:
                    if (outline.m3611o(EnumC3832l0.FOR_OF_CONST, 3, list, 0) instanceof C3951t) {
                        return m6179e(new C3712d0(j4Var, ((AbstractC3891p) list.get(0)).mo5676h()), j4Var.m6107b((AbstractC3891p) list.get(1)), j4Var.m6107b((AbstractC3891p) list.get(2)));
                    }
                    throw new IllegalArgumentException("Variable name in FOR_OF_CONST must be a string");
                case 32:
                    if (outline.m3611o(EnumC3832l0.FOR_OF_LET, 3, list, 0) instanceof C3951t) {
                        return m6179e(new C3727e0(j4Var, ((AbstractC3891p) list.get(0)).mo5676h()), j4Var.m6107b((AbstractC3891p) list.get(1)), j4Var.m6107b((AbstractC3891p) list.get(2)));
                    }
                    throw new IllegalArgumentException("Variable name in FOR_OF_LET must be a string");
                default:
                    m5608b(str);
                    throw null;
            }
        } else {
            AbstractC3891p pVar3 = (AbstractC3891p) outline.m3611o(EnumC3832l0.WHILE, 4, list, 0);
            AbstractC3891p pVar4 = (AbstractC3891p) list.get(1);
            AbstractC3891p b3 = j4Var.m6107b((AbstractC3891p) list.get(3));
            if (j4Var.m6107b((AbstractC3891p) list.get(2)).mo5677g().booleanValue()) {
                AbstractC3891p c2 = j4Var.m6106c((C3741f) b3);
                if (c2 instanceof C3771h) {
                    C3771h hVar2 = (C3771h) c2;
                    if ("break".equals(hVar2.f15673b)) {
                        return AbstractC3891p.f15993G;
                    }
                    if ("return".equals(hVar2.f15673b)) {
                        return hVar2;
                    }
                }
            }
            while (j4Var.m6107b(pVar3).mo5677g().booleanValue()) {
                AbstractC3891p c3 = j4Var.m6106c((C3741f) b3);
                if (c3 instanceof C3771h) {
                    C3771h hVar3 = (C3771h) c3;
                    if ("break".equals(hVar3.f15673b)) {
                        return AbstractC3891p.f15993G;
                    }
                    if ("return".equals(hVar3.f15673b)) {
                        return hVar3;
                    }
                }
                j4Var.m6107b(pVar4);
            }
            return AbstractC3891p.f15993G;
        }
    }
}
