package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Prototype;
import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.CstBaseMethodRef */
/* loaded from: classes.dex */
public abstract class CstBaseMethodRef extends CstMemberRef {

    /* renamed from: c */
    public final Prototype f10771c;

    /* renamed from: d */
    public Prototype f10772d;

    public CstBaseMethodRef(CstType cstType, CstNat cstNat) {
        super(cstType, cstNat);
        String j = m33795j().m33786i().m33772j();
        if (m33833r()) {
            this.f10771c = Prototype.m33749a(j);
        } else {
            this.f10771c = Prototype.m33746b(j);
        }
        this.f10772d = null;
    }

    /* renamed from: a */
    public final int m33838a(boolean z) {
        return m33837b(z).m33743d().m33731r();
    }

    /* renamed from: b */
    public final Prototype m33837b(boolean z) {
        if (z) {
            return this.f10771c;
        }
        if (this.f10772d == null) {
            this.f10772d = this.f10771c.m33751a(m33796i().m33762i());
        }
        return this.f10772d;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public final Type getType() {
        return this.f10771c.m33742e();
    }

    /* renamed from: k */
    public final Prototype m33836k() {
        return this.f10771c;
    }

    /* renamed from: p */
    public final boolean m33835p() {
        return m33795j().m33783p();
    }

    /* renamed from: q */
    public final boolean m33834q() {
        return m33795j().m33782q();
    }

    /* renamed from: r */
    public final boolean m33833r() {
        CstType i = m33796i();
        char c = 65535;
        if (i.equals(CstType.f10837t)) {
            String j = m33795j().m33784k().m33772j();
            int hashCode = j.hashCode();
            if (hashCode != -1183693704) {
                if (hashCode == 941760871 && j.equals("invokeExact")) {
                    c = 1;
                }
            } else if (j.equals("invoke")) {
                c = 0;
            }
            if (c == 0 || c == 1) {
                return true;
            }
        } else if (i.equals(CstType.f10838u)) {
            String j2 = m33795j().m33784k().m33772j();
            switch (j2.hashCode()) {
                case -1946504908:
                    if (j2.equals("getAndBitwiseOrRelease")) {
                        c = 14;
                        break;
                    }
                    break;
                case -1686727776:
                    if (j2.equals("getAndBitwiseAndRelease")) {
                        c = 11;
                        break;
                    }
                    break;
                case -1671098288:
                    if (j2.equals("compareAndSet")) {
                        c = 3;
                        break;
                    }
                    break;
                case -1292078254:
                    if (j2.equals("compareAndExchangeRelease")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1117944904:
                    if (j2.equals("weakCompareAndSet")) {
                        c = 27;
                        break;
                    }
                    break;
                case -1103072857:
                    if (j2.equals("getAndAddRelease")) {
                        c = '\b';
                        break;
                    }
                    break;
                case -1032914329:
                    if (j2.equals("getAndBitwiseAnd")) {
                        c = '\t';
                        break;
                    }
                    break;
                case -1032892181:
                    if (j2.equals("getAndBitwiseXor")) {
                        c = 15;
                        break;
                    }
                    break;
                case -794517348:
                    if (j2.equals("getAndBitwiseXorRelease")) {
                        c = 17;
                        break;
                    }
                    break;
                case -567150350:
                    if (j2.equals("weakCompareAndSetPlain")) {
                        c = 29;
                        break;
                    }
                    break;
                case -240822786:
                    if (j2.equals("weakCompareAndSetAcquire")) {
                        c = 28;
                        break;
                    }
                    break;
                case -230706875:
                    if (j2.equals("setRelease")) {
                        c = 25;
                        break;
                    }
                    break;
                case -127361888:
                    if (j2.equals("getAcquire")) {
                        c = 5;
                        break;
                    }
                    break;
                case -37641530:
                    if (j2.equals("getAndSetRelease")) {
                        c = 20;
                        break;
                    }
                    break;
                case 102230:
                    if (j2.equals("get")) {
                        c = 4;
                        break;
                    }
                    break;
                case 113762:
                    if (j2.equals("set")) {
                        c = 23;
                        break;
                    }
                    break;
                case 93645315:
                    if (j2.equals("getAndBitwiseOrAcquire")) {
                        c = '\r';
                        break;
                    }
                    break;
                case 101293086:
                    if (j2.equals("setVolatile")) {
                        c = 26;
                        break;
                    }
                    break;
                case 189872914:
                    if (j2.equals("getVolatile")) {
                        c = 22;
                        break;
                    }
                    break;
                case 282707520:
                    if (j2.equals("getAndAdd")) {
                        c = 6;
                        break;
                    }
                    break;
                case 282724865:
                    if (j2.equals("getAndSet")) {
                        c = 18;
                        break;
                    }
                    break;
                case 353422447:
                    if (j2.equals("getAndBitwiseAndAcquire")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 470702883:
                    if (j2.equals("setOpaque")) {
                        c = 24;
                        break;
                    }
                    break;
                case 685319959:
                    if (j2.equals("getOpaque")) {
                        c = 21;
                        break;
                    }
                    break;
                case 748071969:
                    if (j2.equals("compareAndExchangeAcquire")) {
                        c = 1;
                        break;
                    }
                    break;
                case 937077366:
                    if (j2.equals("getAndAddAcquire")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1245632875:
                    if (j2.equals("getAndBitwiseXorAcquire")) {
                        c = 16;
                        break;
                    }
                    break;
                case 1352153939:
                    if (j2.equals("getAndBitwiseOr")) {
                        c = '\f';
                        break;
                    }
                    break;
                case 1483964149:
                    if (j2.equals("compareAndExchange")) {
                        c = 0;
                        break;
                    }
                    break;
                case 2002508693:
                    if (j2.equals("getAndSetAcquire")) {
                        c = 19;
                        break;
                    }
                    break;
                case 2013994287:
                    if (j2.equals("weakCompareAndSetRelease")) {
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
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                    return true;
            }
        }
        return false;
    }

    @Override // com.android.p331dx.rop.cst.CstMemberRef, com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public final int mo33765b(Constant constant) {
        int b = super.mo33765b(constant);
        return b != 0 ? b : this.f10771c.compareTo(((CstBaseMethodRef) constant).f10771c);
    }
}
