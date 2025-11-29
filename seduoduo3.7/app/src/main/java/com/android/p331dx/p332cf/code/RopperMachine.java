package com.android.p331dx.p332cf.code;

import com.android.p331dx.p332cf.iface.Method;
import com.android.p331dx.p332cf.iface.MethodList;
import com.android.p331dx.rop.code.AccessFlags;
import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.code.InvokePolymorphicInsn;
import com.android.p331dx.rop.code.RegisterSpec;
import com.android.p331dx.rop.code.RegisterSpecList;
import com.android.p331dx.rop.code.Rop;
import com.android.p331dx.rop.code.SourcePosition;
import com.android.p331dx.rop.code.TranslationAdvice;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;

/* renamed from: com.android.dx.cf.code.RopperMachine */
/* loaded from: classes.dex */
public final class RopperMachine extends ValueAwareMachine {

    /* renamed from: o */
    public static final CstType f9400o = new CstType(Type.m33725b("java/lang/reflect/Array"));

    /* renamed from: p */
    public static final CstMethodRef f9401p = new CstMethodRef(f9400o, new CstNat(new CstString("newInstance"), new CstString("(Ljava/lang/Class;[I)Ljava/lang/Object;")));

    /* renamed from: A */
    public int f9402A;

    /* renamed from: B */
    public boolean f9403B;

    /* renamed from: C */
    public boolean f9404C;

    /* renamed from: D */
    public ReturnAddress f9405D;

    /* renamed from: E */
    public Rop f9406E;

    /* renamed from: F */
    public SourcePosition f9407F;

    /* renamed from: q */
    public final Ropper f9408q;

    /* renamed from: r */
    public final ConcreteMethod f9409r;

    /* renamed from: s */
    public final MethodList f9410s;

    /* renamed from: t */
    public final TranslationAdvice f9411t;

    /* renamed from: u */
    public final int f9412u;

    /* renamed from: v */
    public final ArrayList<Insn> f9413v;

    /* renamed from: w */
    public TypeList f9414w;

    /* renamed from: x */
    public boolean f9415x;

    /* renamed from: y */
    public boolean f9416y;

    /* renamed from: z */
    public int f9417z;

    public RopperMachine(Ropper ropper, ConcreteMethod concreteMethod, TranslationAdvice translationAdvice, MethodList methodList) {
        super(concreteMethod.mo34641e());
        if (methodList == null) {
            throw new NullPointerException("methods == null");
        } else if (ropper == null) {
            throw new NullPointerException("ropper == null");
        } else if (translationAdvice != null) {
            this.f9408q = ropper;
            this.f9409r = concreteMethod;
            this.f9410s = methodList;
            this.f9411t = translationAdvice;
            this.f9412u = concreteMethod.m34956i();
            this.f9413v = new ArrayList<>(25);
            this.f9414w = null;
            this.f9415x = false;
            this.f9416y = false;
            this.f9417z = -1;
            this.f9402A = 0;
            this.f9404C = false;
            this.f9406E = null;
            this.f9407F = null;
        } else {
            throw new NullPointerException("advice == null");
        }
    }

    /* renamed from: a */
    public void m34802a(TypeList typeList) {
        this.f9414w = typeList;
        this.f9413v.clear();
        this.f9415x = false;
        this.f9416y = false;
        this.f9417z = 0;
        this.f9402A = 0;
        this.f9404C = false;
        this.f9403B = false;
        this.f9405D = null;
    }

    /* renamed from: m */
    public boolean m34801m() {
        return this.f9404C;
    }

    /* renamed from: n */
    public int m34800n() {
        return this.f9402A;
    }

    /* renamed from: o */
    public ArrayList<Insn> m34799o() {
        return this.f9413v;
    }

    /* renamed from: p */
    public int m34798p() {
        return this.f9417z;
    }

    /* renamed from: q */
    public ReturnAddress m34797q() {
        return this.f9405D;
    }

    /* renamed from: r */
    public Rop m34796r() {
        return this.f9406E;
    }

    /* renamed from: s */
    public SourcePosition m34795s() {
        return this.f9407F;
    }

    /* renamed from: t */
    public boolean m34794t() {
        return this.f9403B;
    }

    /* renamed from: u */
    public boolean m34793u() {
        return this.f9405D != null;
    }

    /* renamed from: v */
    public boolean m34792v() {
        return this.f9416y;
    }

    /* renamed from: w */
    public boolean m34791w() {
        return this.f9415x;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x027f  */
    @Override // com.android.p331dx.p332cf.code.ValueAwareMachine, com.android.p331dx.p332cf.code.Machine
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void mo34761a(com.android.p331dx.p332cf.code.Frame r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 955
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.p332cf.code.RopperMachine.mo34761a(com.android.dx.cf.code.Frame, int, int):void");
    }

    /* renamed from: a */
    public final RegisterSpecList m34806a(int i, int i2) {
        RegisterSpecList registerSpecList;
        int c = m35014c();
        if (c == 0) {
            return RegisterSpecList.f10535c;
        }
        int k = m35004k();
        if (k >= 0) {
            registerSpecList = new RegisterSpecList(1);
            registerSpecList.m33948a(0, RegisterSpec.m33978a(k, m35013c(0)));
        } else {
            RegisterSpecList registerSpecList2 = new RegisterSpecList(c);
            int i3 = i2;
            for (int i4 = 0; i4 < c; i4++) {
                RegisterSpec a = RegisterSpec.m33978a(i3, m35013c(i4));
                registerSpecList2.m33948a(i4, a);
                i3 += a.m33980a();
            }
            if (i != 79) {
                if (i == 181) {
                    if (c == 2) {
                        RegisterSpec registerSpec = registerSpecList2.get(0);
                        registerSpecList2.m33948a(0, registerSpecList2.get(1));
                        registerSpecList2.m33948a(1, registerSpec);
                    } else {
                        throw new RuntimeException("shouldn't happen");
                    }
                }
            } else if (c == 3) {
                RegisterSpec registerSpec2 = registerSpecList2.get(0);
                RegisterSpec registerSpec3 = registerSpecList2.get(1);
                registerSpecList2.m33948a(0, registerSpecList2.get(2));
                registerSpecList2.m33948a(1, registerSpec2);
                registerSpecList2.m33948a(2, registerSpec3);
            } else {
                throw new RuntimeException("shouldn't happen");
            }
            registerSpecList = registerSpecList2;
        }
        registerSpecList.mo33273j();
        return registerSpecList;
    }

    /* renamed from: a */
    public final void m34804a(Rop rop, SourcePosition sourcePosition) {
        if (rop == null) {
            throw new NullPointerException("op == null");
        } else if (sourcePosition != null) {
            Rop rop2 = this.f9406E;
            if (rop2 == null) {
                this.f9406E = rop;
                this.f9407F = sourcePosition;
            } else if (rop2 != rop) {
                throw new SimException("return op mismatch: " + rop + ", " + this.f9406E);
            } else if (sourcePosition.m33857a() > this.f9407F.m33857a()) {
                this.f9407F = sourcePosition;
            }
        } else {
            throw new NullPointerException("pos == null");
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final int m34805a(int i, Constant constant) {
        if (i == 0) {
            return 1;
        }
        if (i == 20) {
            return 5;
        }
        if (i == 21) {
            return 2;
        }
        if (i == 171) {
            return 13;
        }
        if (i == 172) {
            return 33;
        }
        switch (i) {
            case 0:
                return 1;
            case 18:
                return 5;
            case 46:
                return 38;
            case 54:
                return 2;
            case 79:
                return 39;
            case 100:
                return 15;
            case 104:
                return 16;
            case 108:
                return 17;
            case 112:
                return 18;
            case 116:
                return 19;
            case 120:
                return 23;
            case 122:
                return 24;
            case 124:
                return 25;
            case 126:
                return 20;
            case 128:
                return 21;
            case 130:
                return 22;
            default:
                switch (i) {
                    case 87:
                    case 88:
                    case 89:
                    case 90:
                    case 91:
                    case 92:
                    case 93:
                    case 94:
                    case 95:
                        break;
                    case 96:
                        return 14;
                    default:
                        switch (i) {
                            case 132:
                                return 14;
                            case 133:
                            case 134:
                            case 135:
                            case 136:
                            case 137:
                            case 138:
                            case 139:
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_1 /* 140 */:
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_2 /* 141 */:
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_3 /* 142 */:
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_4 /* 143 */:
                            case 144:
                                return 29;
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_6 /* 145 */:
                                return 30;
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_7 /* 146 */:
                                return 31;
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_8 /* 147 */:
                                return 32;
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_9 /* 148 */:
                            case TbsListener.ErrorCode.NEEDDOWNLOAD_10 /* 149 */:
                            case 151:
                                return 27;
                            case 150:
                            case 152:
                                return 28;
                            case 153:
                            case 159:
                            case TbsListener.ErrorCode.STARTDOWNLOAD_6 /* 165 */:
                                return 7;
                            case 154:
                            case TbsListener.ErrorCode.STARTDOWNLOAD_1 /* 160 */:
                            case TbsListener.ErrorCode.STARTDOWNLOAD_7 /* 166 */:
                                return 8;
                            case 155:
                            case TbsListener.ErrorCode.STARTDOWNLOAD_2 /* 161 */:
                                return 9;
                            case 156:
                            case TbsListener.ErrorCode.STARTDOWNLOAD_3 /* 162 */:
                                return 10;
                            case 157:
                            case TbsListener.ErrorCode.STARTDOWNLOAD_4 /* 163 */:
                                return 12;
                            case 158:
                            case TbsListener.ErrorCode.STARTDOWNLOAD_5 /* 164 */:
                                return 11;
                            case TbsListener.ErrorCode.STARTDOWNLOAD_8 /* 167 */:
                                return 6;
                            case TbsListener.ErrorCode.STARTDOWNLOAD_9 /* 168 */:
                            case TbsListener.ErrorCode.STARTDOWNLOAD_10 /* 169 */:
                                break;
                            default:
                                switch (i) {
                                    case TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING /* 177 */:
                                        return 33;
                                    case 178:
                                        return 46;
                                    case 179:
                                        return 48;
                                    case 180:
                                        return 45;
                                    case 181:
                                        return 47;
                                    case 182:
                                        CstMethodRef cstMethodRef = (CstMethodRef) constant;
                                        if (cstMethodRef.m33796i().equals(this.f9409r.mo34644b())) {
                                            for (int i2 = 0; i2 < this.f9410s.size(); i2++) {
                                                Method method = this.f9410s.get(i2);
                                                if (AccessFlags.m34053g(method.mo34645a()) && cstMethodRef.m33795j().equals(method.mo34643c())) {
                                                    return 52;
                                                }
                                            }
                                        }
                                        return cstMethodRef.m33833r() ? 58 : 50;
                                    case 183:
                                        CstMethodRef cstMethodRef2 = (CstMethodRef) constant;
                                        return (cstMethodRef2.m33834q() || cstMethodRef2.m33796i().equals(this.f9409r.mo34644b())) ? 52 : 51;
                                    case 184:
                                        return 49;
                                    case 185:
                                        return 53;
                                    case 186:
                                        return 59;
                                    case 187:
                                        return 40;
                                    case 188:
                                    case 189:
                                        return 41;
                                    case 190:
                                        return 34;
                                    case 191:
                                        return 35;
                                    case 192:
                                        return 43;
                                    case 193:
                                        return 44;
                                    case 194:
                                        return 36;
                                    case 195:
                                        return 37;
                                    default:
                                        switch (i) {
                                            case 198:
                                                return 7;
                                            case 199:
                                                return 8;
                                        }
                                }
                        }
                }
                throw new RuntimeException("shouldn't happen");
        }
    }

    /* renamed from: a */
    public final Insn m34803a(Rop rop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, TypeList typeList, Constant constant) {
        return new InvokePolymorphicInsn(rop, sourcePosition, registerSpecList, typeList, (CstMethodRef) constant);
    }
}
