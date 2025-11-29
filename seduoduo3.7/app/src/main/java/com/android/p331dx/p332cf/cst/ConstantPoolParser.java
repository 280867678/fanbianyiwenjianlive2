package com.android.p331dx.p332cf.cst;

import com.android.p331dx.p332cf.iface.ParseException;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstDouble;
import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstFloat;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstInterfaceMethodRef;
import com.android.p331dx.rop.cst.CstInvokeDynamic;
import com.android.p331dx.rop.cst.CstLong;
import com.android.p331dx.rop.cst.CstMethodHandle;
import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstProtoRef;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.cst.StdConstantPool;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import java.util.BitSet;

/* renamed from: com.android.dx.cf.cst.ConstantPoolParser */
/* loaded from: classes.dex */
public final class ConstantPoolParser {

    /* renamed from: a */
    public final ByteArray f9430a;

    /* renamed from: b */
    public final StdConstantPool f9431b;

    /* renamed from: c */
    public final int[] f9432c;

    /* renamed from: d */
    public int f9433d = -1;

    /* renamed from: e */
    public ParseObserver f9434e;

    public ConstantPoolParser(ByteArray byteArray) {
        int h = byteArray.m33344h(8);
        this.f9430a = byteArray;
        this.f9431b = new StdConstantPool(h);
        this.f9432c = new int[h];
    }

    /* renamed from: a */
    public void m34757a(ParseObserver parseObserver) {
        this.f9434e = parseObserver;
    }

    /* renamed from: b */
    public int m34756b() {
        m34752e();
        return this.f9433d;
    }

    /* renamed from: c */
    public StdConstantPool m34754c() {
        m34752e();
        return this.f9431b;
    }

    /* renamed from: d */
    public final void m34753d() {
        Constant a;
        m34760a();
        ParseObserver parseObserver = this.f9434e;
        if (parseObserver != null) {
            parseObserver.mo34603a(this.f9430a, 8, 2, "constant_pool_count: " + Hex.m33308e(this.f9432c.length));
            this.f9434e.mo34603a(this.f9430a, 10, 0, "\nconstant_pool:");
            this.f9434e.mo34604a(1);
        }
        BitSet bitSet = new BitSet(this.f9432c.length);
        int i = 1;
        while (true) {
            int[] iArr = this.f9432c;
            if (i >= iArr.length) {
                break;
            }
            if (iArr[i] != 0 && this.f9431b.mo33758a(i) == null) {
                m34758a(i, bitSet);
            }
            i++;
        }
        if (this.f9434e != null) {
            for (int i2 = 1; i2 < this.f9432c.length; i2++) {
                if (this.f9431b.mo33758a(i2) != null) {
                    int i3 = this.f9432c[i2];
                    int i4 = this.f9433d;
                    int i5 = i2 + 1;
                    while (true) {
                        int[] iArr2 = this.f9432c;
                        if (i5 >= iArr2.length) {
                            break;
                        }
                        int i6 = iArr2[i5];
                        if (i6 != 0) {
                            i4 = i6;
                            break;
                        }
                        i5++;
                    }
                    this.f9434e.mo34603a(this.f9430a, i3, i4 - i3, bitSet.get(i2) ? Hex.m33308e(i2) + ": utf8{\"" + a.mo33264c() + "\"}" : Hex.m33308e(i2) + ": " + a.toString());
                }
            }
            this.f9434e.mo34604a(-1);
            this.f9434e.mo34603a(this.f9430a, this.f9433d, 0, "end constant_pool");
        }
    }

    /* renamed from: e */
    public final void m34752e() {
        if (this.f9433d < 0) {
            m34753d();
        }
    }

    /* renamed from: a */
    public final void m34760a() {
        int i;
        int i2 = 1;
        int i3 = 10;
        while (true) {
            int[] iArr = this.f9432c;
            if (i2 < iArr.length) {
                iArr[i2] = i3;
                int f = this.f9430a.m33346f(i3);
                switch (f) {
                    case 1:
                        i3 += this.f9430a.m33344h(i3 + 1) + 3;
                        break;
                    case 2:
                    case 13:
                    case 14:
                    case 17:
                    default:
                        throw new ParseException("unknown tag byte: " + Hex.m33309d(f));
                    case 3:
                    case 4:
                    case 9:
                    case 10:
                    case 11:
                    case 12:
                    case 18:
                        i3 += 5;
                        break;
                    case 5:
                    case 6:
                        i = 2;
                        i3 += 9;
                        continue;
                        i2 += i;
                    case 7:
                    case 8:
                    case 16:
                        i3 += 3;
                        break;
                    case 15:
                        try {
                            i3 += 4;
                            break;
                        } catch (ParseException e) {
                            e.m35148a("...while preparsing cst " + Hex.m33308e(i2) + " at offset " + Hex.m33305h(i3));
                            throw e;
                        }
                }
                i = 1;
                i2 += i;
            } else {
                this.f9433d = i3;
                return;
            }
        }
    }

    /* renamed from: b */
    public final CstString m34755b(int i) {
        int h = this.f9430a.m33344h(i + 1);
        int i2 = i + 3;
        try {
            return new CstString(this.f9430a.m33353b(i2, h + i2));
        } catch (IllegalArgumentException e) {
            throw new ParseException(e);
        }
    }

    /* renamed from: a */
    public final Constant m34758a(int i, BitSet bitSet) {
        Constant constant;
        Constant constant2;
        Constant constant3;
        Constant constant4;
        Constant a = this.f9431b.mo33758a(i);
        if (a != null) {
            return a;
        }
        int i2 = this.f9432c[i];
        try {
            int f = this.f9430a.m33346f(i2);
            switch (f) {
                case 1:
                    constant2 = m34755b(i2);
                    bitSet.set(i);
                    constant = constant2;
                    break;
                case 2:
                case 13:
                case 14:
                case 17:
                default:
                    throw new ParseException("unknown tag byte: " + Hex.m33309d(f));
                case 3:
                    constant = CstInteger.m33817a(this.f9430a.m33350c(i2 + 1));
                    break;
                case 4:
                    constant = CstFloat.m33818a(this.f9430a.m33350c(i2 + 1));
                    break;
                case 5:
                    constant = CstLong.m33798a(this.f9430a.m33348d(i2 + 1));
                    break;
                case 6:
                    constant = CstDouble.m33821a(this.f9430a.m33348d(i2 + 1));
                    break;
                case 7:
                    constant2 = new CstType(Type.m33725b(((CstString) m34758a(this.f9430a.m33344h(i2 + 1), bitSet)).m33772j()));
                    constant = constant2;
                    break;
                case 8:
                    constant = m34758a(this.f9430a.m33344h(i2 + 1), bitSet);
                    break;
                case 9:
                    constant3 = new CstFieldRef((CstType) m34758a(this.f9430a.m33344h(i2 + 1), bitSet), (CstNat) m34758a(this.f9430a.m33344h(i2 + 3), bitSet));
                    constant = constant3;
                    break;
                case 10:
                    constant3 = new CstMethodRef((CstType) m34758a(this.f9430a.m33344h(i2 + 1), bitSet), (CstNat) m34758a(this.f9430a.m33344h(i2 + 3), bitSet));
                    constant = constant3;
                    break;
                case 11:
                    constant3 = new CstInterfaceMethodRef((CstType) m34758a(this.f9430a.m33344h(i2 + 1), bitSet), (CstNat) m34758a(this.f9430a.m33344h(i2 + 3), bitSet));
                    constant = constant3;
                    break;
                case 12:
                    constant3 = new CstNat((CstString) m34758a(this.f9430a.m33344h(i2 + 1), bitSet), (CstString) m34758a(this.f9430a.m33344h(i2 + 3), bitSet));
                    constant = constant3;
                    break;
                case 15:
                    int f2 = this.f9430a.m33346f(i2 + 1);
                    int h = this.f9430a.m33344h(i2 + 2);
                    switch (f2) {
                        case 1:
                        case 2:
                        case 3:
                        case 4:
                            constant4 = (CstFieldRef) m34758a(h, bitSet);
                            break;
                        case 5:
                        case 8:
                            constant4 = (CstMethodRef) m34758a(h, bitSet);
                            break;
                        case 6:
                        case 7:
                            constant4 = m34758a(h, bitSet);
                            if (!(constant4 instanceof CstMethodRef) && !(constant4 instanceof CstInterfaceMethodRef)) {
                                throw new ParseException("Unsupported ref constant type for MethodHandle " + constant4.getClass());
                            }
                            break;
                        case 9:
                            constant4 = (CstInterfaceMethodRef) m34758a(h, bitSet);
                            break;
                        default:
                            throw new ParseException("Unsupported MethodHandle kind: " + f2);
                    }
                    constant = CstMethodHandle.m33793a(m34759a(f2), constant4);
                    break;
                case 16:
                    constant = CstProtoRef.m33781a((CstString) m34758a(this.f9430a.m33344h(i2 + 1), bitSet));
                    break;
                case 18:
                    constant = CstInvokeDynamic.m33814a(this.f9430a.m33344h(i2 + 1), (CstNat) m34758a(this.f9430a.m33344h(i2 + 3), bitSet));
                    break;
            }
            this.f9431b.m33757a(i, constant);
            return constant;
        } catch (ParseException e) {
            e.m35148a("...while parsing cst " + Hex.m33308e(i) + " at offset " + Hex.m33305h(i2));
            throw e;
        } catch (RuntimeException e2) {
            ParseException parseException = new ParseException(e2);
            parseException.m35148a("...while parsing cst " + Hex.m33308e(i) + " at offset " + Hex.m33305h(i2));
            throw parseException;
        }
    }

    /* renamed from: a */
    public static int m34759a(int i) {
        switch (i) {
            case 1:
                return 3;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 0;
            case 5:
                return 5;
            case 6:
                return 4;
            case 7:
                return 7;
            case 8:
                return 6;
            case 9:
                return 8;
            default:
                throw new IllegalArgumentException("invalid kind: " + i);
        }
    }
}
