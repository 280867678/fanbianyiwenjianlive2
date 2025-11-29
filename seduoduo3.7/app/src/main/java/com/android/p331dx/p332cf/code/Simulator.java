package com.android.p331dx.p332cf.code;

import com.android.p331dx.dex.DexOptions;
import com.android.p331dx.p332cf.code.BytecodeArray;
import com.android.p331dx.p332cf.code.LocalVariableList;
import com.android.p331dx.rop.code.LocalItem;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstCallSiteRef;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstInterfaceMethodRef;
import com.android.p331dx.rop.cst.CstInvokeDynamic;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Hex;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;

/* renamed from: com.android.dx.cf.code.Simulator */
/* loaded from: classes.dex */
public class Simulator {

    /* renamed from: a */
    public final Machine f9418a;

    /* renamed from: b */
    public final BytecodeArray f9419b;

    /* renamed from: c */
    public ConcreteMethod f9420c;

    /* renamed from: d */
    public final LocalVariableList f9421d;

    /* renamed from: e */
    public final SimVisitor f9422e;

    /* renamed from: f */
    public final DexOptions f9423f;

    public Simulator(Machine machine, ConcreteMethod concreteMethod, DexOptions dexOptions) {
        if (machine == null) {
            throw new NullPointerException("machine == null");
        } else if (concreteMethod == null) {
            throw new NullPointerException("method == null");
        } else if (dexOptions != null) {
            this.f9418a = machine;
            this.f9419b = concreteMethod.m34958g();
            this.f9420c = concreteMethod;
            this.f9421d = concreteMethod.m34957h();
            this.f9422e = new SimVisitor();
            this.f9423f = dexOptions;
            if (concreteMethod.m34953l()) {
                m34786a(concreteMethod);
            }
        } else {
            throw new NullPointerException("dexOptions == null");
        }
    }

    /* renamed from: com.android.dx.cf.code.Simulator$SimVisitor */
    /* loaded from: classes.dex */
    private class SimVisitor implements BytecodeArray.Visitor {

        /* renamed from: a */
        public final Machine f9424a;

        /* renamed from: b */
        public Frame f9425b = null;

        /* renamed from: c */
        public int f9426c;

        public SimVisitor() {
            this.f9424a = Simulator.this.f9418a;
        }

        /* renamed from: a */
        public void m34771a(Frame frame) {
            if (frame != null) {
                this.f9425b = frame;
                return;
            }
            throw new NullPointerException("frame == null");
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34727a(int i, int i2, int i3) {
            throw new SimException("invalid opcode " + Hex.m33309d(i));
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:116:0x02b8  */
        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void mo34721a(int r9, int r10, int r11, com.android.p331dx.rop.type.Type r12) {
            /*
                Method dump skipped, instructions count: 1002
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.p332cf.code.Simulator.SimVisitor.mo34721a(int, int, int, com.android.dx.rop.type.Type):void");
        }

        /* renamed from: a */
        public final void m34770a(Type type) {
            Type e = this.f9424a.mo34885b().m33742e();
            if (!Merger.m34880a(e, type)) {
                Simulator simulator = Simulator.this;
                Simulator.m34781a(simulator, "return type mismatch: prototype indicates " + e.mo33264c() + ", but encountered type " + type.mo33264c());
                throw null;
            }
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34725a(int i, int i2, int i3, int i4, Type type, int i5) {
            Type type2;
            LocalVariableList.Item a = Simulator.this.f9421d.m34916a(i == 54 ? i2 + i3 : i2, i4);
            LocalItem localItem = null;
            if (a != null) {
                type2 = a.m34904c();
                if (type2.mo33708e() != type.mo33708e()) {
                    type2 = type;
                    a = null;
                }
            } else {
                type2 = type;
            }
            if (i != 21) {
                if (i == 54) {
                    if (a != null) {
                        localItem = a.m34910a();
                    }
                    this.f9424a.mo34893a(this.f9425b, type);
                    this.f9424a.mo34888a(type);
                    this.f9424a.mo34896a(i4, type2, localItem);
                } else if (i == 132) {
                    if (a != null) {
                        localItem = a.m34910a();
                    }
                    this.f9424a.mo34883b(this.f9425b, i4);
                    this.f9424a.mo34896a(i4, type2, localItem);
                    this.f9424a.mo34888a(type);
                    this.f9424a.mo34884b(i5);
                    this.f9424a.mo34889a(CstInteger.m33817a(i5));
                } else if (i != 169) {
                    mo34727a(i, i2, i3);
                    return;
                }
                this.f9424a.mo34761a(this.f9425b, i2, i);
            }
            this.f9424a.mo34883b(this.f9425b, i4);
            this.f9424a.mo34886a(a != null);
            this.f9424a.mo34888a(type);
            this.f9424a.mo34761a(this.f9425b, i2, i);
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34722a(int i, int i2, int i3, Constant constant, int i4) {
            CstCallSiteRef cstCallSiteRef;
            if (i == 18 || i == 19) {
                if ((constant instanceof CstMethodHandle) || (constant instanceof CstProtoRef)) {
                    Simulator.this.m34780a(constant);
                }
                this.f9424a.mo34898a();
                cstCallSiteRef = constant;
            } else if (i == 189) {
                this.f9424a.mo34893a(this.f9425b, Type.f10903g);
                cstCallSiteRef = constant;
            } else if (i != 197) {
                if (!(i == 192 || i == 193)) {
                    switch (i) {
                        case 179:
                            this.f9424a.mo34893a(this.f9425b, ((CstFieldRef) constant).getType());
                            cstCallSiteRef = constant;
                            break;
                        case 180:
                            break;
                        case 181:
                            this.f9424a.mo34892a(this.f9425b, Type.f10915s, ((CstFieldRef) constant).getType());
                            cstCallSiteRef = constant;
                            break;
                        case 182:
                        case 183:
                        case 184:
                        case 185:
                            boolean z = constant instanceof CstInterfaceMethodRef;
                            CstMethodRef cstMethodRef = constant;
                            if (z) {
                                CstMethodRef s = ((CstInterfaceMethodRef) constant).m33815s();
                                Simulator.this.m34788a(i, s);
                                cstMethodRef = s;
                            }
                            if ((cstMethodRef instanceof CstMethodRef) && ((CstMethodRef) cstMethodRef).m33833r()) {
                                Simulator.this.m34776b(i);
                            }
                            this.f9424a.mo34894a(this.f9425b, ((CstMethodRef) cstMethodRef).m33837b(i == 184));
                            cstCallSiteRef = cstMethodRef;
                            break;
                        case 186:
                            Simulator.this.m34789a(i);
                            CstInvokeDynamic cstInvokeDynamic = (CstInvokeDynamic) constant;
                            this.f9424a.mo34894a(this.f9425b, cstInvokeDynamic.m33806r());
                            cstCallSiteRef = cstInvokeDynamic.m33811i();
                            break;
                        default:
                            this.f9424a.mo34898a();
                            cstCallSiteRef = constant;
                            break;
                    }
                }
                this.f9424a.mo34893a(this.f9425b, Type.f10915s);
                cstCallSiteRef = constant;
            } else {
                this.f9424a.mo34894a(this.f9425b, Prototype.m33750a(Type.f10906j, i4));
                cstCallSiteRef = constant;
            }
            this.f9424a.mo34884b(i4);
            this.f9424a.mo34889a(cstCallSiteRef);
            this.f9424a.mo34761a(this.f9425b, i2, i);
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34726a(int i, int i2, int i3, int i4) {
            switch (i) {
                case 153:
                case 154:
                case 155:
                case 156:
                case 157:
                case 158:
                    this.f9424a.mo34893a(this.f9425b, Type.f10903g);
                    break;
                case 159:
                case TbsListener.ErrorCode.STARTDOWNLOAD_1 /* 160 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_2 /* 161 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_3 /* 162 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_4 /* 163 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_5 /* 164 */:
                    Machine machine = this.f9424a;
                    Frame frame = this.f9425b;
                    Type type = Type.f10903g;
                    machine.mo34892a(frame, type, type);
                    break;
                case TbsListener.ErrorCode.STARTDOWNLOAD_6 /* 165 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_7 /* 166 */:
                    Machine machine2 = this.f9424a;
                    Frame frame2 = this.f9425b;
                    Type type2 = Type.f10915s;
                    machine2.mo34892a(frame2, type2, type2);
                    break;
                default:
                    switch (i) {
                        case 198:
                        case 199:
                            this.f9424a.mo34893a(this.f9425b, Type.f10915s);
                            break;
                        case 200:
                        case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                            break;
                        default:
                            mo34727a(i, i2, i3);
                            return;
                    }
                case TbsListener.ErrorCode.STARTDOWNLOAD_8 /* 167 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_9 /* 168 */:
                    this.f9424a.mo34898a();
                    break;
            }
            this.f9424a.mo34897a(i4);
            this.f9424a.mo34761a(this.f9425b, i2, i);
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34723a(int i, int i2, int i3, SwitchList switchList, int i4) {
            this.f9424a.mo34893a(this.f9425b, Type.f10903g);
            this.f9424a.mo34884b(i4);
            this.f9424a.mo34890a(switchList);
            this.f9424a.mo34761a(this.f9425b, i2, i);
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34720a(int i, int i2, CstType cstType, ArrayList<Constant> arrayList) {
            this.f9424a.mo34893a(this.f9425b, Type.f10903g);
            this.f9424a.mo34887a(arrayList);
            this.f9424a.mo34889a(cstType);
            this.f9424a.mo34761a(this.f9425b, i, 188);
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34728a(int i) {
            this.f9426c = i;
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public int mo34729a() {
            return this.f9426c;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m34781a(Simulator simulator, String str) {
        simulator.m34778a(str);
        throw null;
    }

    /* renamed from: b */
    public static SimException m34777b() {
        return new SimException("stack mismatch: illegal top-of-stack for opcode");
    }

    /* renamed from: b */
    public static Type m34773b(Type type, Type type2) {
        Type type3;
        return type2 == Type.f10907k ? type.m33711x() ? Type.f10907k : type.m33730a() : (type != Type.f10915s || !type2.m33717r() || !type2.m33721j().m33711x()) ? (type == Type.f10899c && type2 == (type3 = Type.f10888F)) ? type3 : type.m33730a() : type2;
    }

    /* renamed from: a */
    public void m34787a(ByteBlock byteBlock, Frame frame) {
        int c = byteBlock.m34990c();
        this.f9422e.m34771a(frame);
        try {
            int d = byteBlock.m34989d();
            while (d < c) {
                int a = this.f9419b.m34970a(d, this.f9422e);
                this.f9422e.mo34728a(d);
                d += a;
            }
        } catch (SimException e) {
            frame.m34935a(e);
            throw e;
        }
    }

    /* renamed from: b */
    public final void m34776b(int i) {
        if (!this.f9423f.m34598a(26)) {
            m34778a(String.format("invoking a signature-polymorphic requires --min-sdk-version >= %d (currently %d)", 26, Integer.valueOf(this.f9423f.f9589b)));
            throw null;
        } else if (i != 182) {
            m34778a("Unsupported signature polymorphic invocation (" + ByteOps.m34972b(i) + ")");
            throw null;
        }
    }

    /* renamed from: a */
    public final void m34780a(Constant constant) throws SimException {
        if (!this.f9423f.m34598a(28)) {
            m34778a(String.format("invalid constant type %s requires --min-sdk-version >= %d (currently %d)", constant.mo33763h(), 28, Integer.valueOf(this.f9423f.f9589b)));
            throw null;
        }
    }

    /* renamed from: b */
    public final void m34772b(String str) {
        this.f9423f.f9592e.println(String.format("WARNING in %s.%s: %s", this.f9420c.mo34644b().mo33264c(), this.f9420c.mo34643c().mo33264c(), str));
    }

    /* renamed from: a */
    public final void m34789a(int i) throws SimException {
        if (!this.f9423f.m34598a(26)) {
            m34778a(String.format("invalid opcode %02x - invokedynamic requires --min-sdk-version >= %d (currently %d)", Integer.valueOf(i), 26, Integer.valueOf(this.f9423f.f9589b)));
            throw null;
        }
    }

    /* renamed from: a */
    public final void m34788a(int i, CstMethodRef cstMethodRef) {
        if (i != 185 && !this.f9423f.m34598a(24)) {
            DexOptions dexOptions = this.f9423f;
            boolean z = dexOptions.f9591d;
            if (i == 184) {
                z &= dexOptions.m34598a(21);
            }
            String str = i == 184 ? "static" : "default";
            if (z) {
                m34772b(String.format("invoking a %s interface method %s.%s strictly requires --min-sdk-version >= %d (experimental at current API level %d)", str, cstMethodRef.m33796i().mo33264c(), cstMethodRef.m33795j().mo33264c(), 24, Integer.valueOf(this.f9423f.f9589b)));
            } else {
                m34778a(String.format("invoking a %s interface method %s.%s strictly requires --min-sdk-version >= %d (blocked at current API level %d)", str, cstMethodRef.m33796i().mo33264c(), cstMethodRef.m33795j().mo33264c(), 24, Integer.valueOf(this.f9423f.f9589b)));
                throw null;
            }
        }
    }

    /* renamed from: a */
    public final void m34786a(ConcreteMethod concreteMethod) {
        if (!this.f9423f.m34598a(24)) {
            Object[] objArr = new Object[5];
            objArr[0] = concreteMethod.m34952m() ? "static" : "default";
            objArr[1] = 24;
            objArr[2] = Integer.valueOf(this.f9423f.f9589b);
            objArr[3] = concreteMethod.mo34644b().mo33264c();
            objArr[4] = concreteMethod.mo34643c().mo33264c();
            m34772b(String.format("defining a %s interface method requires --min-sdk-version >= %d (currently %d) for interface methods: %s.%s", objArr));
        }
    }

    /* renamed from: a */
    public final void m34778a(String str) {
        throw new SimException(String.format("ERROR in %s.%s: %s", this.f9420c.mo34644b().mo33264c(), this.f9420c.mo34643c().mo33264c(), str));
    }
}
