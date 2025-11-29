package com.android.p331dx.p332cf.direct;

import com.android.p331dx.p332cf.code.ByteOps;
import com.android.p331dx.p332cf.code.BytecodeArray;
import com.android.p331dx.p332cf.code.SwitchList;
import com.android.p331dx.p332cf.iface.ParseObserver;
import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.CstDouble;
import com.android.p331dx.rop.cst.CstFloat;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstKnownNull;
import com.android.p331dx.rop.cst.CstLong;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import java.util.ArrayList;

/* renamed from: com.android.dx.cf.direct.CodeObserver */
/* loaded from: classes.dex */
public class CodeObserver implements BytecodeArray.Visitor {

    /* renamed from: a */
    public final ByteArray f9449a;

    /* renamed from: b */
    public final ParseObserver f9450b;

    public CodeObserver(ByteArray byteArray, ParseObserver parseObserver) {
        if (byteArray == null) {
            throw new NullPointerException("bytes == null");
        } else if (parseObserver != null) {
            this.f9449a = byteArray;
            this.f9450b = parseObserver;
        } else {
            throw new NullPointerException("observer == null");
        }
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public int mo34729a() {
        return -1;
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34728a(int i) {
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34727a(int i, int i2, int i3) {
        this.f9450b.mo34603a(this.f9449a, i2, i3, m34719b(i2));
    }

    /* renamed from: b */
    public final String m34719b(int i) {
        int f = this.f9449a.m33346f(i);
        String b = ByteOps.m34972b(f);
        if (f == 196) {
            int f2 = this.f9449a.m33346f(i + 1);
            b = b + " " + ByteOps.m34972b(f2);
        }
        return Hex.m33308e(i) + ": " + b;
    }

    /* renamed from: c */
    public final void m34716c(int i, int i2, int i3, int i4) {
        String str;
        String str2 = i3 == 1 ? " // " : " ";
        int f = this.f9449a.m33346f(i2);
        if (i3 == 1 || f == 16) {
            str = "#" + Hex.m33315a(i4);
        } else if (f == 17) {
            str = "#" + Hex.m33312b(i4);
        } else {
            str = "#" + Hex.m33310c(i4);
        }
        this.f9450b.mo34603a(this.f9449a, i2, i3, m34719b(i2) + str2 + str);
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34721a(int i, int i2, int i3, Type type) {
        this.f9450b.mo34603a(this.f9449a, i2, i3, m34719b(i2));
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34725a(int i, int i2, int i3, int i4, Type type, int i5) {
        String str;
        String d = i3 <= 3 ? Hex.m33309d(i4) : Hex.m33308e(i4);
        boolean z = true;
        if (i3 != 1) {
            z = false;
        }
        String str2 = "";
        if (i == 132) {
            StringBuilder sb = new StringBuilder();
            sb.append(", #");
            sb.append(i3 <= 3 ? Hex.m33315a(i5) : Hex.m33312b(i5));
            str = sb.toString();
        } else {
            str = str2;
        }
        if (type.m33714u()) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(z ? "," : " //");
            sb2.append(" category-2");
            str2 = sb2.toString();
        }
        ParseObserver parseObserver = this.f9450b;
        ByteArray byteArray = this.f9449a;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(m34719b(i2));
        sb3.append(z ? " // " : " ");
        sb3.append(d);
        sb3.append(str);
        sb3.append(str2);
        parseObserver.mo34603a(byteArray, i2, i3, sb3.toString());
    }

    /* renamed from: b */
    public final void m34717b(int i, int i2, int i3, long j) {
        String str;
        String str2 = i3 == 1 ? " // " : " #";
        if (i3 == 1) {
            str = Hex.m33315a((int) j);
        } else {
            str = Hex.m33314a(j);
        }
        ParseObserver parseObserver = this.f9450b;
        ByteArray byteArray = this.f9449a;
        parseObserver.mo34603a(byteArray, i2, i3, m34719b(i2) + str2 + str);
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34722a(int i, int i2, int i3, Constant constant, int i4) {
        String str;
        if (constant instanceof CstKnownNull) {
            mo34721a(i, i2, i3, (Type) null);
        } else if (constant instanceof CstInteger) {
            m34716c(i, i2, i3, i4);
        } else if (constant instanceof CstLong) {
            m34717b(i, i2, i3, ((CstLong) constant).m33797r());
        } else if (constant instanceof CstFloat) {
            m34718b(i, i2, i3, ((CstFloat) constant).mo33800p());
        } else if (constant instanceof CstDouble) {
            m34724a(i, i2, i3, ((CstDouble) constant).mo33799q());
        } else {
            if (i4 == 0) {
                str = "";
            } else if (i == 197) {
                str = ", " + Hex.m33309d(i4);
            } else {
                str = ", " + Hex.m33308e(i4);
            }
            this.f9450b.mo34603a(this.f9449a, i2, i3, m34719b(i2) + " " + constant + str);
        }
    }

    /* renamed from: b */
    public final void m34718b(int i, int i2, int i3, int i4) {
        String str;
        if (i3 != 1) {
            str = " #" + Hex.m33305h(i4);
        } else {
            str = "";
        }
        this.f9450b.mo34603a(this.f9449a, i2, i3, m34719b(i2) + str + " // " + Float.intBitsToFloat(i4));
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34726a(int i, int i2, int i3, int i4) {
        String e = i3 <= 3 ? Hex.m33308e(i4) : Hex.m33305h(i4);
        ParseObserver parseObserver = this.f9450b;
        ByteArray byteArray = this.f9449a;
        parseObserver.mo34603a(byteArray, i2, i3, m34719b(i2) + " " + e);
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34723a(int i, int i2, int i3, SwitchList switchList, int i4) {
        int size = switchList.size();
        StringBuilder sb = new StringBuilder((size * 20) + 100);
        sb.append(m34719b(i2));
        if (i4 != 0) {
            sb.append(" // padding: " + Hex.m33305h(i4));
        }
        sb.append('\n');
        for (int i5 = 0; i5 < size; i5++) {
            sb.append("  ");
            sb.append(Hex.m33310c(switchList.m34767d(i5)));
            sb.append(": ");
            sb.append(Hex.m33308e(switchList.m34768c(i5)));
            sb.append('\n');
        }
        sb.append("  default: ");
        sb.append(Hex.m33308e(switchList.m34765q()));
        this.f9450b.mo34603a(this.f9449a, i2, i3, sb.toString());
    }

    @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
    /* renamed from: a */
    public void mo34720a(int i, int i2, CstType cstType, ArrayList<Constant> arrayList) {
        String str = i2 == 1 ? " // " : " ";
        String c = cstType.m33762i().m33721j().mo33264c();
        ParseObserver parseObserver = this.f9450b;
        ByteArray byteArray = this.f9449a;
        parseObserver.mo34603a(byteArray, i, i2, m34719b(i) + str + c);
    }

    /* renamed from: a */
    public final void m34724a(int i, int i2, int i3, long j) {
        String str;
        if (i3 != 1) {
            str = " #" + Hex.m33311b(j);
        } else {
            str = "";
        }
        this.f9450b.mo34603a(this.f9449a, i2, i3, m34719b(i2) + str + " // " + Double.longBitsToDouble(j));
    }
}
