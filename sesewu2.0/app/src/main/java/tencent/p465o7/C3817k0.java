package tencent.p465o7;

import java.util.Iterator;
import java.util.List;
import tencent.p583s1.outline;
import tencent.p681v6.C5817h0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.k0 */
/* loaded from: classes.dex */
public final class C3817k0 extends AbstractC3996w {
    public C3817k0() {
        this.f16117a.add(EnumC3832l0.ASSIGN);
        this.f16117a.add(EnumC3832l0.CONST);
        this.f16117a.add(EnumC3832l0.CREATE_ARRAY);
        this.f16117a.add(EnumC3832l0.CREATE_OBJECT);
        this.f16117a.add(EnumC3832l0.EXPRESSION_LIST);
        this.f16117a.add(EnumC3832l0.GET);
        this.f16117a.add(EnumC3832l0.GET_INDEX);
        this.f16117a.add(EnumC3832l0.GET_PROPERTY);
        this.f16117a.add(EnumC3832l0.NULL);
        this.f16117a.add(EnumC3832l0.SET_PROPERTY);
        this.f16117a.add(EnumC3832l0.TYPEOF);
        this.f16117a.add(EnumC3832l0.UNDEFINED);
        this.f16117a.add(EnumC3832l0.VAR);
    }

    @Override // tencent.p465o7.AbstractC3996w
    /* renamed from: a */
    public final AbstractC3891p mo5510a(String str, C3806j4 j4Var, List list) {
        String str2;
        EnumC3832l0 l0Var = EnumC3832l0.ADD;
        int ordinal = C5817h0.m2480X0(str).ordinal();
        int i = 0;
        if (ordinal == 3) {
            AbstractC3891p b = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.ASSIGN, 2, list, 0));
            if (!(b instanceof C3951t)) {
                throw new IllegalArgumentException(String.format("Expected string for assign var. got %s", b.getClass().getCanonicalName()));
            } else if (j4Var.m6102g(b.mo5676h())) {
                AbstractC3891p b2 = j4Var.m6107b((AbstractC3891p) list.get(1));
                j4Var.m6103f(b.mo5676h(), b2);
                return b2;
            } else {
                throw new IllegalArgumentException(String.format("Attempting to assign undefined value %s", b.mo5676h()));
            }
        } else if (ordinal == 14) {
            C5817h0.m2455g1(EnumC3832l0.CONST.name(), 2, list);
            if (list.size() % 2 == 0) {
                for (int i2 = 0; i2 < list.size() - 1; i2 += 2) {
                    AbstractC3891p b3 = j4Var.m6107b((AbstractC3891p) list.get(i2));
                    if (b3 instanceof C3951t) {
                        String h = b3.mo5676h();
                        j4Var.m6104e(h, j4Var.m6107b((AbstractC3891p) list.get(i2 + 1)));
                        j4Var.f15735d.put(h, Boolean.TRUE);
                    } else {
                        throw new IllegalArgumentException(String.format("Expected string for const name. got %s", b3.getClass().getCanonicalName()));
                    }
                }
                return AbstractC3891p.f15993G;
            }
            throw new IllegalArgumentException(String.format("CONST requires an even number of arguments, found %s", Integer.valueOf(list.size())));
        } else if (ordinal == 24) {
            C5817h0.m2455g1(EnumC3832l0.EXPRESSION_LIST.name(), 1, list);
            AbstractC3891p pVar = AbstractC3891p.f15993G;
            while (i < list.size()) {
                pVar = j4Var.m6107b((AbstractC3891p) list.get(i));
                if (!(pVar instanceof C3771h)) {
                    i++;
                } else {
                    throw new IllegalStateException("ControlValue cannot be in an expression list");
                }
            }
            return pVar;
        } else if (ordinal == 33) {
            AbstractC3891p b4 = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.GET, 1, list, 0));
            if (b4 instanceof C3951t) {
                return j4Var.m6105d(b4.mo5676h());
            }
            throw new IllegalArgumentException(String.format("Expected string for get var. got %s", b4.getClass().getCanonicalName()));
        } else if (ordinal == 49) {
            C5817h0.m2461e1(EnumC3832l0.NULL.name(), 0, list);
            return AbstractC3891p.f15994H;
        } else if (ordinal == 58) {
            AbstractC3891p b5 = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.SET_PROPERTY, 3, list, 0));
            AbstractC3891p b6 = j4Var.m6107b((AbstractC3891p) list.get(1));
            AbstractC3891p b7 = j4Var.m6107b((AbstractC3891p) list.get(2));
            if (b5 == AbstractC3891p.f15993G || b5 == AbstractC3891p.f15994H) {
                throw new IllegalStateException(String.format("Can't set property %s of %s", b6.mo5676h(), b5.mo5676h()));
            }
            if ((b5 instanceof C3741f) && (b6 instanceof C3786i)) {
                ((C3741f) b5).m6241w(b6.mo5679b().intValue(), b7);
            } else if (b5 instanceof AbstractC3831l) {
                ((AbstractC3831l) b5).mo5983o(b6.mo5676h(), b7);
            }
            return b7;
        } else if (ordinal != 17) {
            if (ordinal != 18) {
                if (ordinal == 35 || ordinal == 36) {
                    AbstractC3891p b8 = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.GET_PROPERTY, 2, list, 0));
                    AbstractC3891p b9 = j4Var.m6107b((AbstractC3891p) list.get(1));
                    if ((b8 instanceof C3741f) && C5817h0.m2443k1(b9)) {
                        return ((C3741f) b8).m6246q(b9.mo5679b().intValue());
                    }
                    if (b8 instanceof AbstractC3831l) {
                        return ((AbstractC3831l) b8).mo5984m(b9.mo5676h());
                    }
                    if (b8 instanceof C3951t) {
                        if ("length".equals(b9.mo5676h())) {
                            return new C3786i(Double.valueOf(b8.mo5676h().length()));
                        }
                        if (C5817h0.m2443k1(b9) && b9.mo5679b().doubleValue() < b8.mo5676h().length()) {
                            return new C3951t(String.valueOf(b8.mo5676h().charAt(b9.mo5679b().intValue())));
                        }
                    }
                    return AbstractC3891p.f15993G;
                }
                switch (ordinal) {
                    case 62:
                        AbstractC3891p b10 = j4Var.m6107b((AbstractC3891p) outline.m3611o(EnumC3832l0.TYPEOF, 1, list, 0));
                        if (b10 instanceof C3966u) {
                            str2 = "undefined";
                        } else if (b10 instanceof C3756g) {
                            str2 = "boolean";
                        } else if (b10 instanceof C3786i) {
                            str2 = "number";
                        } else if (b10 instanceof C3951t) {
                            str2 = "string";
                        } else if (b10 instanceof C3876o) {
                            str2 = "function";
                        } else if ((b10 instanceof C3906q) || (b10 instanceof C3771h)) {
                            throw new IllegalArgumentException(String.format("Unsupported value type %s in typeof", b10));
                        } else {
                            str2 = "object";
                        }
                        return new C3951t(str2);
                    case 63:
                        C5817h0.m2461e1(EnumC3832l0.UNDEFINED.name(), 0, list);
                        return AbstractC3891p.f15993G;
                    case 64:
                        C5817h0.m2455g1(EnumC3832l0.VAR.name(), 1, list);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            AbstractC3891p b11 = j4Var.m6107b((AbstractC3891p) it.next());
                            if (b11 instanceof C3951t) {
                                j4Var.m6104e(b11.mo5676h(), AbstractC3891p.f15993G);
                            } else {
                                throw new IllegalArgumentException(String.format("Expected string for var name. got %s", b11.getClass().getCanonicalName()));
                            }
                        }
                        return AbstractC3891p.f15993G;
                    default:
                        m5608b(str);
                        throw null;
                }
            } else if (list.isEmpty()) {
                return new C3846m();
            } else {
                if (list.size() % 2 == 0) {
                    C3846m mVar = new C3846m();
                    while (i < list.size() - 1) {
                        AbstractC3891p b12 = j4Var.m6107b((AbstractC3891p) list.get(i));
                        AbstractC3891p b13 = j4Var.m6107b((AbstractC3891p) list.get(i + 1));
                        if ((b12 instanceof C3771h) || (b13 instanceof C3771h)) {
                            throw new IllegalStateException("Failed to evaluate map entry");
                        }
                        mVar.mo5983o(b12.mo5676h(), b13);
                        i += 2;
                    }
                    return mVar;
                }
                throw new IllegalArgumentException(String.format("CREATE_OBJECT requires an even number of arguments, found %s", Integer.valueOf(list.size())));
            }
        } else if (list.isEmpty()) {
            return new C3741f();
        } else {
            C3741f fVar = new C3741f();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                AbstractC3891p b14 = j4Var.m6107b((AbstractC3891p) it2.next());
                if (!(b14 instanceof C3771h)) {
                    i++;
                    fVar.m6241w(i, b14);
                } else {
                    throw new IllegalStateException("Failed to evaluate array element");
                }
            }
            return fVar;
        }
    }
}
