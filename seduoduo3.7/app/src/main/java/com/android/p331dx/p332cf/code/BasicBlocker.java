package com.android.p331dx.p332cf.code;

import com.android.p331dx.p332cf.code.ByteCatchList;
import com.android.p331dx.p332cf.code.BytecodeArray;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstInvokeDynamic;
import com.android.p331dx.rop.cst.CstMemberRef;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Bits;
import com.android.p331dx.util.IntList;
import java.util.ArrayList;

/* renamed from: com.android.dx.cf.code.BasicBlocker */
/* loaded from: classes.dex */
public final class BasicBlocker implements BytecodeArray.Visitor {

    /* renamed from: a */
    public final ConcreteMethod f9315a;

    /* renamed from: b */
    public final int[] f9316b;

    /* renamed from: c */
    public final int[] f9317c;

    /* renamed from: d */
    public final int[] f9318d;

    /* renamed from: e */
    public final IntList[] f9319e;

    /* renamed from: f */
    public final ByteCatchList[] f9320f;

    /* renamed from: g */
    public int f9321g;

    public BasicBlocker(ConcreteMethod concreteMethod) {
        if (concreteMethod != null) {
            this.f9315a = concreteMethod;
            int c = concreteMethod.m34958g().m34965c() + 1;
            this.f9316b = Bits.m33373a(c);
            this.f9317c = Bits.m33373a(c);
            this.f9318d = Bits.m33373a(c);
            this.f9319e = new IntList[c];
            this.f9320f = new ByteCatchList[c];
            this.f9321g = -1;
            return;
        }
        throw new NullPointerException("method == null");
    }

    /* renamed from: a */
    public static ByteBlockList m35000a(ConcreteMethod concreteMethod) {
        BasicBlocker basicBlocker = new BasicBlocker(concreteMethod);
        basicBlocker.m34999b();
        return basicBlocker.m34997c();
    }

    /* renamed from: b */
    public final void m34999b() {
        BytecodeArray g = this.f9315a.m34958g();
        ByteCatchList f = this.f9315a.m34959f();
        int size = f.size();
        Bits.m33362d(this.f9316b, 0);
        Bits.m33362d(this.f9318d, 0);
        while (!Bits.m33364c(this.f9316b)) {
            try {
                g.m34968a(this.f9316b, this);
                for (int i = 0; i < size; i++) {
                    ByteCatchList.Item item = f.get(i);
                    int d = item.m34974d();
                    int a = item.m34978a();
                    if (Bits.m33369a(this.f9317c, d, a)) {
                        Bits.m33362d(this.f9318d, d);
                        Bits.m33362d(this.f9318d, a);
                        m35001a(item.m34975c(), true);
                    }
                }
            } catch (IllegalArgumentException e) {
                throw new SimException("flow of control falls off end of method", e);
            }
        }
    }

    /* renamed from: c */
    public final ByteBlockList m34997c() {
        ByteCatchList byteCatchList;
        ByteBlock[] byteBlockArr = new ByteBlock[this.f9315a.m34958g().m34965c()];
        int i = 0;
        int i2 = 0;
        while (true) {
            int b = Bits.m33365b(this.f9318d, i + 1);
            if (b < 0) {
                break;
            }
            if (Bits.m33363c(this.f9317c, i)) {
                IntList intList = null;
                int i3 = b - 1;
                while (true) {
                    if (i3 < i) {
                        i3 = -1;
                        break;
                    }
                    intList = this.f9319e[i3];
                    if (intList != null) {
                        break;
                    }
                    i3--;
                }
                if (intList == null) {
                    intList = IntList.m33295g(b);
                    byteCatchList = ByteCatchList.f9331c;
                } else {
                    byteCatchList = this.f9320f[i3];
                    if (byteCatchList == null) {
                        byteCatchList = ByteCatchList.f9331c;
                    }
                }
                byteBlockArr[i2] = new ByteBlock(i, i, b, intList, byteCatchList);
                i2++;
            }
            i = b;
        }
        ByteBlockList byteBlockList = new ByteBlockList(i2);
        for (int i4 = 0; i4 < i2; i4++) {
            byteBlockList.m34987a(i4, byteBlockArr[i4]);
        }
        return byteBlockList;
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34727a(int i, int i2, int i3) {
        m35002a(i2, i3, true);
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34721a(int i, int i2, int i3, Type type) {
        if (i == 108 || i == 112) {
            m35002a(i2, i3, true);
            if (type == Type.f10903g || type == Type.f10904h) {
                m34998b(i2, i3, true);
            }
        } else if (i == 172 || i == 177) {
            m35002a(i2, i3, false);
            this.f9319e[i2] = IntList.f11136b;
        } else {
            if (i != 190) {
                if (i == 191) {
                    m35002a(i2, i3, false);
                    m34998b(i2, i3, false);
                    return;
                } else if (!(i == 194 || i == 195)) {
                    switch (i) {
                        case 46:
                        case 47:
                        case 48:
                        case 49:
                        case 50:
                        case 51:
                        case 52:
                        case 53:
                            break;
                        default:
                            switch (i) {
                                case 79:
                                case 80:
                                case 81:
                                case 82:
                                case 83:
                                case 84:
                                case 85:
                                case 86:
                                    break;
                                default:
                                    m35002a(i2, i3, true);
                                    return;
                            }
                    }
                }
            }
            m35002a(i2, i3, true);
            m34998b(i2, i3, true);
        }
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34725a(int i, int i2, int i3, int i4, Type type, int i5) {
        if (i == 169) {
            m35002a(i2, i3, false);
            this.f9319e[i2] = IntList.f11136b;
            return;
        }
        m35002a(i2, i3, true);
    }

    /* renamed from: b */
    public final void m34998b(int i, int i2, boolean z) {
        int i3 = i2 + i;
        if (z) {
            m35001a(i3, true);
        }
        ByteCatchList f = this.f9315a.m34959f().m34981f(i);
        this.f9320f[i] = f;
        IntList[] intListArr = this.f9319e;
        if (!z) {
            i3 = -1;
        }
        intListArr[i] = f.m34980g(i3);
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34722a(int i, int i2, int i3, Constant constant, int i4) {
        m35002a(i2, i3, true);
        if ((constant instanceof CstMemberRef) || (constant instanceof CstType) || (constant instanceof CstString) || (constant instanceof CstInvokeDynamic) || (constant instanceof CstMethodHandle) || (constant instanceof CstProtoRef)) {
            m34998b(i2, i3, true);
        }
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34726a(int i, int i2, int i3, int i4) {
        if (i != 167) {
            if (i == 168) {
                m35001a(i2, true);
            }
            int i5 = i2 + i3;
            m35002a(i2, i3, true);
            m35001a(i5, true);
            this.f9319e[i2] = IntList.m33301b(i5, i4);
        } else {
            m35002a(i2, i3, false);
            this.f9319e[i2] = IntList.m33295g(i4);
        }
        m35001a(i4, true);
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34723a(int i, int i2, int i3, SwitchList switchList, int i4) {
        m35002a(i2, i3, false);
        m35001a(switchList.m34765q(), true);
        int size = switchList.size();
        for (int i5 = 0; i5 < size; i5++) {
            m35001a(switchList.m34768c(i5), true);
        }
        this.f9319e[i2] = switchList.m34764r();
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34720a(int i, int i2, CstType cstType, ArrayList<Constant> arrayList) {
        m35002a(i, i2, true);
        m34998b(i, i2, true);
    }

    /* renamed from: a */
    public final void m35001a(int i, boolean z) {
        if (!Bits.m33363c(this.f9317c, i)) {
            Bits.m33362d(this.f9316b, i);
        }
        if (z) {
            Bits.m33362d(this.f9318d, i);
        }
    }

    /* renamed from: a */
    public final void m35002a(int i, int i2, boolean z) {
        Bits.m33362d(this.f9317c, i);
        if (z) {
            m35001a(i + i2, false);
        } else {
            Bits.m33362d(this.f9318d, i + i2);
        }
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34728a(int i) {
        this.f9321g = i;
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public int mo34729a() {
        return this.f9321g;
    }
}
