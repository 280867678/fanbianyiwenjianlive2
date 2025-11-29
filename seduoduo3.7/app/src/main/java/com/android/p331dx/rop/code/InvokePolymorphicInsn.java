package com.android.p331dx.rop.code;

import com.android.p331dx.rop.code.Insn;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;

/* renamed from: com.android.dx.rop.code.InvokePolymorphicInsn */
/* loaded from: classes.dex */
public class InvokePolymorphicInsn extends Insn {

    /* renamed from: e */
    public static final CstString f10510e = new CstString("([Ljava/lang/Object;)Ljava/lang/Object;");

    /* renamed from: f */
    public static final CstString f10511f = new CstString("([Ljava/lang/Object;)V");

    /* renamed from: g */
    public static final CstString f10512g = new CstString("([Ljava/lang/Object;)Z");

    /* renamed from: h */
    public final TypeList f10513h;

    /* renamed from: i */
    public final CstMethodRef f10514i;

    /* renamed from: j */
    public final CstMethodRef f10515j;

    /* renamed from: k */
    public final CstProtoRef f10516k;

    public InvokePolymorphicInsn(Rop rop, SourcePosition sourcePosition, RegisterSpecList registerSpecList, TypeList typeList, CstMethodRef cstMethodRef) {
        super(rop, sourcePosition, null, registerSpecList);
        if (rop.m33918b() != 6) {
            throw new IllegalArgumentException("opcode with invalid branchingness: " + rop.m33918b());
        } else if (typeList != null) {
            this.f10513h = typeList;
            if (cstMethodRef == null) {
                throw new NullPointerException("callSiteMethod == null");
            } else if (cstMethodRef.m33833r()) {
                this.f10514i = cstMethodRef;
                this.f10515j = m34004b(cstMethodRef);
                this.f10516k = m34005a(cstMethodRef);
            } else {
                throw new IllegalArgumentException("callSiteMethod is not signature polymorphic");
            }
        } else {
            throw new NullPointerException("catches == null");
        }
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public void mo33852a(Insn.Visitor visitor) {
        visitor.mo34015a(this);
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: b */
    public TypeList mo33848b() {
        return this.f10513h;
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: h */
    public String mo33847h() {
        return m34001q().toString() + " " + m34002p().toString() + " " + ThrowingInsn.m33849a(this.f10513h);
    }

    /* renamed from: o */
    public CstMethodRef m34003o() {
        return this.f10514i;
    }

    /* renamed from: p */
    public CstProtoRef m34002p() {
        return this.f10516k;
    }

    /* renamed from: q */
    public CstMethodRef m34001q() {
        return this.f10515j;
    }

    /* renamed from: b */
    public static CstMethodRef m34004b(CstMethodRef cstMethodRef) {
        CstType i = cstMethodRef.m33796i();
        CstString k = cstMethodRef.m33795j().m33784k();
        String j = cstMethodRef.m33795j().m33784k().m33772j();
        if (i.equals(CstType.f10837t) && (j.equals("invoke") || j.equals("invokeExact"))) {
            return new CstMethodRef(i, new CstNat(k, f10510e));
        }
        if (i.equals(CstType.f10838u)) {
            char c = 65535;
            switch (j.hashCode()) {
                case -1946504908:
                    if (j.equals("getAndBitwiseOrRelease")) {
                        c = '\r';
                        break;
                    }
                    break;
                case -1686727776:
                    if (j.equals("getAndBitwiseAndRelease")) {
                        c = '\n';
                        break;
                    }
                    break;
                case -1671098288:
                    if (j.equals("compareAndSet")) {
                        c = 26;
                        break;
                    }
                    break;
                case -1292078254:
                    if (j.equals("compareAndExchangeRelease")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1117944904:
                    if (j.equals("weakCompareAndSet")) {
                        c = 27;
                        break;
                    }
                    break;
                case -1103072857:
                    if (j.equals("getAndAddRelease")) {
                        c = 7;
                        break;
                    }
                    break;
                case -1032914329:
                    if (j.equals("getAndBitwiseAnd")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1032892181:
                    if (j.equals("getAndBitwiseXor")) {
                        c = 14;
                        break;
                    }
                    break;
                case -794517348:
                    if (j.equals("getAndBitwiseXorRelease")) {
                        c = 16;
                        break;
                    }
                    break;
                case -567150350:
                    if (j.equals("weakCompareAndSetPlain")) {
                        c = 29;
                        break;
                    }
                    break;
                case -240822786:
                    if (j.equals("weakCompareAndSetAcquire")) {
                        c = 28;
                        break;
                    }
                    break;
                case -230706875:
                    if (j.equals("setRelease")) {
                        c = 24;
                        break;
                    }
                    break;
                case -127361888:
                    if (j.equals("getAcquire")) {
                        c = 4;
                        break;
                    }
                    break;
                case -37641530:
                    if (j.equals("getAndSetRelease")) {
                        c = 19;
                        break;
                    }
                    break;
                case 102230:
                    if (j.equals("get")) {
                        c = 3;
                        break;
                    }
                    break;
                case 113762:
                    if (j.equals("set")) {
                        c = 22;
                        break;
                    }
                    break;
                case 93645315:
                    if (j.equals("getAndBitwiseOrAcquire")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 101293086:
                    if (j.equals("setVolatile")) {
                        c = 25;
                        break;
                    }
                    break;
                case 189872914:
                    if (j.equals("getVolatile")) {
                        c = 21;
                        break;
                    }
                    break;
                case 282707520:
                    if (j.equals("getAndAdd")) {
                        c = 5;
                        break;
                    }
                    break;
                case 282724865:
                    if (j.equals("getAndSet")) {
                        c = 17;
                        break;
                    }
                    break;
                case 353422447:
                    if (j.equals("getAndBitwiseAndAcquire")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 470702883:
                    if (j.equals("setOpaque")) {
                        c = 23;
                        break;
                    }
                    break;
                case 685319959:
                    if (j.equals("getOpaque")) {
                        c = 20;
                        break;
                    }
                    break;
                case 748071969:
                    if (j.equals("compareAndExchangeAcquire")) {
                        c = 1;
                        break;
                    }
                    break;
                case 937077366:
                    if (j.equals("getAndAddAcquire")) {
                        c = 6;
                        break;
                    }
                    break;
                case 1245632875:
                    if (j.equals("getAndBitwiseXorAcquire")) {
                        c = 15;
                        break;
                    }
                    break;
                case 1352153939:
                    if (j.equals("getAndBitwiseOr")) {
                        c = 11;
                        break;
                    }
                    break;
                case 1483964149:
                    if (j.equals("compareAndExchange")) {
                        c = 0;
                        break;
                    }
                    break;
                case 2002508693:
                    if (j.equals("getAndSetAcquire")) {
                        c = 18;
                        break;
                    }
                    break;
                case 2013994287:
                    if (j.equals("weakCompareAndSetRelease")) {
                        c = 30;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case '\b':
                case '\t':
                case '\n':
                case 11:
                case '\f':
                case '\r':
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                    return new CstMethodRef(i, new CstNat(k, f10510e));
                case 22:
                case 23:
                case 24:
                case 25:
                    return new CstMethodRef(i, new CstNat(k, f10511f));
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                    return new CstMethodRef(i, new CstNat(k, f10512g));
            }
        }
        throw new IllegalArgumentException("Unknown signature polymorphic method: " + cstMethodRef.mo33264c());
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33850a(Type type) {
        return new InvokePolymorphicInsn(m34020j(), m34019k(), m34017m(), this.f10513h.mo33705a(type), m34003o());
    }

    @Override // com.android.p331dx.rop.code.Insn
    /* renamed from: a */
    public Insn mo33851a(RegisterSpec registerSpec, RegisterSpecList registerSpecList) {
        return new InvokePolymorphicInsn(m34020j(), m34019k(), registerSpecList, this.f10513h, m34003o());
    }

    /* renamed from: a */
    public static CstProtoRef m34005a(CstMethodRef cstMethodRef) {
        return new CstProtoRef(cstMethodRef.m33837b(true));
    }
}
