package com.android.p331dx.p332cf.code;

import com.android.p331dx.rop.cst.Constant;
import com.android.p331dx.rop.cst.ConstantPool;
import com.android.p331dx.rop.cst.CstDouble;
import com.android.p331dx.rop.cst.CstFloat;
import com.android.p331dx.rop.cst.CstInteger;
import com.android.p331dx.rop.cst.CstInvokeDynamic;
import com.android.p331dx.rop.cst.CstKnownNull;
import com.android.p331dx.rop.cst.CstLong;
import com.android.p331dx.rop.cst.CstType;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.util.Bits;
import com.android.p331dx.util.ByteArray;
import com.android.p331dx.util.Hex;
import com.tencent.smtt.sdk.TbsListener;
import java.util.ArrayList;

/* renamed from: com.android.dx.cf.code.BytecodeArray */
/* loaded from: classes.dex */
public final class BytecodeArray {

    /* renamed from: a */
    public static final Visitor f9338a = new BaseVisitor();

    /* renamed from: b */
    public final ByteArray f9339b;

    /* renamed from: c */
    public final ConstantPool f9340c;

    /* renamed from: com.android.dx.cf.code.BytecodeArray$BaseVisitor */
    /* loaded from: classes.dex */
    public static class BaseVisitor implements Visitor {

        /* renamed from: a */
        public int f9341a = -1;

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34728a(int i) {
            this.f9341a = i;
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34727a(int i, int i2, int i3) {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34726a(int i, int i2, int i3, int i4) {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34725a(int i, int i2, int i3, int i4, Type type, int i5) {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34723a(int i, int i2, int i3, SwitchList switchList, int i4) {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34722a(int i, int i2, int i3, Constant constant, int i4) {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34721a(int i, int i2, int i3, Type type) {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34720a(int i, int i2, CstType cstType, ArrayList<Constant> arrayList) {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public int mo34729a() {
            return this.f9341a;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.android.dx.cf.code.BytecodeArray$ConstantParserVisitor */
    /* loaded from: classes.dex */
    public class ConstantParserVisitor extends BaseVisitor {

        /* renamed from: b */
        public Constant f9342b;

        /* renamed from: c */
        public int f9343c;

        /* renamed from: d */
        public int f9344d;

        public ConstantParserVisitor() {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public int mo34729a() {
            return -1;
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34728a(int i) {
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34727a(int i, int i2, int i3) {
            m34961b();
        }

        /* renamed from: b */
        public final void m34961b() {
            this.f9343c = 0;
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34721a(int i, int i2, int i3, Type type) {
            m34961b();
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34725a(int i, int i2, int i3, int i4, Type type, int i5) {
            m34961b();
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34722a(int i, int i2, int i3, Constant constant, int i4) {
            this.f9342b = constant;
            this.f9343c = i3;
            this.f9344d = i4;
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34726a(int i, int i2, int i3, int i4) {
            m34961b();
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34723a(int i, int i2, int i3, SwitchList switchList, int i4) {
            m34961b();
        }

        @Override // com.android.p331dx.p332cf.code.BytecodeArray.BaseVisitor, com.android.p331dx.p332cf.code.BytecodeArray.Visitor
        /* renamed from: a */
        public void mo34720a(int i, int i2, CstType cstType, ArrayList<Constant> arrayList) {
            m34961b();
        }
    }

    /* renamed from: com.android.dx.cf.code.BytecodeArray$Visitor */
    /* loaded from: classes.dex */
    public interface Visitor {
        /* renamed from: a */
        int mo34729a();

        /* renamed from: a */
        void mo34728a(int i);

        /* renamed from: a */
        void mo34727a(int i, int i2, int i3);

        /* renamed from: a */
        void mo34726a(int i, int i2, int i3, int i4);

        /* renamed from: a */
        void mo34725a(int i, int i2, int i3, int i4, Type type, int i5);

        /* renamed from: a */
        void mo34723a(int i, int i2, int i3, SwitchList switchList, int i4);

        /* renamed from: a */
        void mo34722a(int i, int i2, int i3, Constant constant, int i4);

        /* renamed from: a */
        void mo34721a(int i, int i2, int i3, Type type);

        /* renamed from: a */
        void mo34720a(int i, int i2, CstType cstType, ArrayList<Constant> arrayList);
    }

    public BytecodeArray(ByteArray byteArray, ConstantPool constantPool) {
        if (byteArray == null) {
            throw new NullPointerException("bytes == null");
        } else if (constantPool != null) {
            this.f9339b = byteArray;
            this.f9340c = constantPool;
        } else {
            throw new NullPointerException("pool == null");
        }
    }

    /* renamed from: a */
    public int m34971a() {
        return this.f9339b.m33351c() + 4;
    }

    /* renamed from: b */
    public ByteArray m34967b() {
        return this.f9339b;
    }

    /* renamed from: c */
    public int m34965c() {
        return this.f9339b.m33351c();
    }

    /* renamed from: d */
    public final int m34963d(int i, Visitor visitor) {
        int i2 = (i + 4) & (-4);
        int i3 = 0;
        for (int i4 = i + 1; i4 < i2; i4++) {
            i3 = (i3 << 8) | this.f9339b.m33346f(i4);
        }
        int c = this.f9339b.m33350c(i2) + i;
        int c2 = this.f9339b.m33350c(i2 + 4);
        int c3 = this.f9339b.m33350c(i2 + 8);
        int i5 = (c3 - c2) + 1;
        int i6 = i2 + 12;
        if (c2 <= c3) {
            SwitchList switchList = new SwitchList(i5);
            for (int i7 = 0; i7 < i5; i7++) {
                i6 += 4;
                switchList.m34769a(c2 + i7, this.f9339b.m33350c(i6) + i);
            }
            switchList.m34766e(c);
            switchList.m34762t();
            switchList.mo33273j();
            int i8 = i6 - i;
            visitor.mo34723a(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, i, i8, switchList, i3);
            return i8;
        }
        throw new SimException("low / high inversion");
    }

    /* renamed from: e */
    public final int m34962e(int i, Visitor visitor) {
        int f = this.f9339b.m33346f(i + 1);
        int h = this.f9339b.m33344h(i + 2);
        if (f == 132) {
            visitor.mo34725a(f, i, 6, h, Type.f10903g, this.f9339b.m33347e(i + 4));
            return 6;
        } else if (f != 169) {
            switch (f) {
                case 21:
                    visitor.mo34725a(21, i, 4, h, Type.f10903g, 0);
                    return 4;
                case 22:
                    visitor.mo34725a(21, i, 4, h, Type.f10904h, 0);
                    return 4;
                case 23:
                    visitor.mo34725a(21, i, 4, h, Type.f10902f, 0);
                    return 4;
                case 24:
                    visitor.mo34725a(21, i, 4, h, Type.f10901e, 0);
                    return 4;
                case 25:
                    visitor.mo34725a(21, i, 4, h, Type.f10915s, 0);
                    return 4;
                default:
                    switch (f) {
                        case 54:
                            visitor.mo34725a(54, i, 4, h, Type.f10903g, 0);
                            return 4;
                        case 55:
                            visitor.mo34725a(54, i, 4, h, Type.f10904h, 0);
                            return 4;
                        case 56:
                            visitor.mo34725a(54, i, 4, h, Type.f10902f, 0);
                            return 4;
                        case 57:
                            visitor.mo34725a(54, i, 4, h, Type.f10901e, 0);
                            return 4;
                        case 58:
                            visitor.mo34725a(54, i, 4, h, Type.f10915s, 0);
                            return 4;
                        default:
                            visitor.mo34727a(196, i, 1);
                            return 1;
                    }
            }
        } else {
            visitor.mo34725a(f, i, 4, h, Type.f10908l, 0);
            return 4;
        }
    }

    /* renamed from: a */
    public void m34969a(Visitor visitor) {
        int c = this.f9339b.m33351c();
        int i = 0;
        while (i < c) {
            i += m34970a(i, visitor);
        }
    }

    /* renamed from: b */
    public final int m34966b(int i, Visitor visitor) {
        int i2 = (i + 4) & (-4);
        int i3 = 0;
        for (int i4 = i + 1; i4 < i2; i4++) {
            i3 = (i3 << 8) | this.f9339b.m33346f(i4);
        }
        int c = this.f9339b.m33350c(i2) + i;
        int c2 = this.f9339b.m33350c(i2 + 4);
        int i5 = i2 + 8;
        SwitchList switchList = new SwitchList(c2);
        for (int i6 = 0; i6 < c2; i6++) {
            i5 += 8;
            switchList.m34769a(this.f9339b.m33350c(i5), this.f9339b.m33350c(i5 + 4) + i);
        }
        switchList.m34766e(c);
        switchList.m34762t();
        switchList.mo33273j();
        int i7 = i5 - i;
        visitor.mo34723a(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1, i, i7, switchList, i3);
        return i7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a7, code lost:
        if (r8 != 80) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ac, code lost:
        if (r8 != 79) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00b1, code lost:
        if (r8 != 86) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00b6, code lost:
        if (r8 != 82) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00bb, code lost:
        if (r8 != 81) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c0, code lost:
        if (r8 != 85) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c5, code lost:
        if (r8 != 84) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00c8, code lost:
        r9 = false;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int m34964c(int r13, com.android.p331dx.p332cf.code.BytecodeArray.Visitor r14) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.p331dx.p332cf.code.BytecodeArray.m34964c(int, com.android.dx.cf.code.BytecodeArray$Visitor):int");
    }

    /* renamed from: a */
    public void m34968a(int[] iArr, Visitor visitor) {
        if (visitor != null) {
            while (true) {
                int b = Bits.m33365b(iArr, 0);
                if (b >= 0) {
                    Bits.m33370a(iArr, b);
                    m34970a(b, visitor);
                    visitor.mo34728a(b);
                } else {
                    return;
                }
            }
        } else {
            throw new NullPointerException("visitor == null");
        }
    }

    /* renamed from: a */
    public int m34970a(int i, Visitor visitor) {
        if (visitor == null) {
            visitor = f9338a;
        }
        Visitor visitor2 = visitor;
        try {
            int f = this.f9339b.m33346f(i);
            ByteOps.m34973a(f);
            switch (f) {
                case 0:
                    visitor2.mo34721a(f, i, 1, Type.f10906j);
                    break;
                case 1:
                    visitor2.mo34722a(18, i, 1, CstKnownNull.f10800a, 0);
                    return 1;
                case 2:
                    visitor2.mo34722a(18, i, 1, CstInteger.f10786c, -1);
                    return 1;
                case 3:
                    visitor2.mo34722a(18, i, 1, CstInteger.f10787d, 0);
                    return 1;
                case 4:
                    visitor2.mo34722a(18, i, 1, CstInteger.f10788e, 1);
                    return 1;
                case 5:
                    visitor2.mo34722a(18, i, 1, CstInteger.f10789f, 2);
                    return 1;
                case 6:
                    visitor2.mo34722a(18, i, 1, CstInteger.f10790g, 3);
                    return 1;
                case 7:
                    visitor2.mo34722a(18, i, 1, CstInteger.f10791h, 4);
                    return 1;
                case 8:
                    visitor2.mo34722a(18, i, 1, CstInteger.f10792i, 5);
                    return 1;
                case 9:
                    visitor2.mo34722a(18, i, 1, CstLong.f10803b, 0);
                    return 1;
                case 10:
                    visitor2.mo34722a(18, i, 1, CstLong.f10804c, 0);
                    return 1;
                case 11:
                    visitor2.mo34722a(18, i, 1, CstFloat.f10782b, 0);
                    return 1;
                case 12:
                    visitor2.mo34722a(18, i, 1, CstFloat.f10783c, 0);
                    return 1;
                case 13:
                    visitor2.mo34722a(18, i, 1, CstFloat.f10784d, 0);
                    return 1;
                case 14:
                    visitor2.mo34722a(18, i, 1, CstDouble.f10779b, 0);
                    return 1;
                case 15:
                    visitor2.mo34722a(18, i, 1, CstDouble.f10780c, 0);
                    return 1;
                case 16:
                    int a = this.f9339b.m33360a(i + 1);
                    visitor2.mo34722a(18, i, 2, CstInteger.m33817a(a), a);
                    return 2;
                case 17:
                    int e = this.f9339b.m33347e(i + 1);
                    visitor2.mo34722a(18, i, 3, CstInteger.m33817a(e), e);
                    return 3;
                case 18:
                    Constant constant = this.f9340c.get(this.f9339b.m33346f(i + 1));
                    visitor2.mo34722a(18, i, 2, constant, constant instanceof CstInteger ? ((CstInteger) constant).m33816r() : 0);
                    return 2;
                case 19:
                    Constant constant2 = this.f9340c.get(this.f9339b.m33344h(i + 1));
                    visitor2.mo34722a(18, i, 3, constant2, constant2 instanceof CstInteger ? ((CstInteger) constant2).m33816r() : 0);
                    return 3;
                case 20:
                    visitor2.mo34722a(20, i, 3, this.f9340c.get(this.f9339b.m33344h(i + 1)), 0);
                    return 3;
                case 21:
                    visitor2.mo34725a(21, i, 2, this.f9339b.m33346f(i + 1), Type.f10903g, 0);
                    return 2;
                case 22:
                    visitor2.mo34725a(21, i, 2, this.f9339b.m33346f(i + 1), Type.f10904h, 0);
                    return 2;
                case 23:
                    visitor2.mo34725a(21, i, 2, this.f9339b.m33346f(i + 1), Type.f10902f, 0);
                    return 2;
                case 24:
                    visitor2.mo34725a(21, i, 2, this.f9339b.m33346f(i + 1), Type.f10901e, 0);
                    return 2;
                case 25:
                    visitor2.mo34725a(21, i, 2, this.f9339b.m33346f(i + 1), Type.f10915s, 0);
                    return 2;
                case 26:
                case 27:
                case 28:
                case 29:
                    visitor2.mo34725a(21, i, 1, f - 26, Type.f10903g, 0);
                    return 1;
                case 30:
                case 31:
                case 32:
                case 33:
                    visitor2.mo34725a(21, i, 1, f - 30, Type.f10904h, 0);
                    return 1;
                case 34:
                case 35:
                case 36:
                case 37:
                    visitor2.mo34725a(21, i, 1, f - 34, Type.f10902f, 0);
                    return 1;
                case 38:
                case 39:
                case 40:
                case 41:
                    visitor2.mo34725a(21, i, 1, f - 38, Type.f10901e, 0);
                    return 1;
                case 42:
                case 43:
                case 44:
                case 45:
                    visitor2.mo34725a(21, i, 1, f - 42, Type.f10915s, 0);
                    return 1;
                case 46:
                    visitor2.mo34721a(46, i, 1, Type.f10903g);
                    return 1;
                case 47:
                    visitor2.mo34721a(46, i, 1, Type.f10904h);
                    return 1;
                case 48:
                    visitor2.mo34721a(46, i, 1, Type.f10902f);
                    return 1;
                case 49:
                    visitor2.mo34721a(46, i, 1, Type.f10901e);
                    return 1;
                case 50:
                    visitor2.mo34721a(46, i, 1, Type.f10915s);
                    return 1;
                case 51:
                    visitor2.mo34721a(46, i, 1, Type.f10899c);
                    return 1;
                case 52:
                    visitor2.mo34721a(46, i, 1, Type.f10900d);
                    return 1;
                case 53:
                    visitor2.mo34721a(46, i, 1, Type.f10905i);
                    return 1;
                case 54:
                    visitor2.mo34725a(54, i, 2, this.f9339b.m33346f(i + 1), Type.f10903g, 0);
                    return 2;
                case 55:
                    visitor2.mo34725a(54, i, 2, this.f9339b.m33346f(i + 1), Type.f10904h, 0);
                    return 2;
                case 56:
                    visitor2.mo34725a(54, i, 2, this.f9339b.m33346f(i + 1), Type.f10902f, 0);
                    return 2;
                case 57:
                    visitor2.mo34725a(54, i, 2, this.f9339b.m33346f(i + 1), Type.f10901e, 0);
                    return 2;
                case 58:
                    visitor2.mo34725a(54, i, 2, this.f9339b.m33346f(i + 1), Type.f10915s, 0);
                    return 2;
                case 59:
                case 60:
                case 61:
                case 62:
                    visitor2.mo34725a(54, i, 1, f - 59, Type.f10903g, 0);
                    return 1;
                case 63:
                case 64:
                case 65:
                case 66:
                    visitor2.mo34725a(54, i, 1, f - 63, Type.f10904h, 0);
                    return 1;
                case 67:
                case 68:
                case 69:
                case 70:
                    visitor2.mo34725a(54, i, 1, f - 67, Type.f10902f, 0);
                    return 1;
                case 71:
                case 72:
                case 73:
                case 74:
                    visitor2.mo34725a(54, i, 1, f - 71, Type.f10901e, 0);
                    return 1;
                case 75:
                case 76:
                case 77:
                case 78:
                    visitor2.mo34725a(54, i, 1, f - 75, Type.f10915s, 0);
                    return 1;
                case 79:
                    visitor2.mo34721a(79, i, 1, Type.f10903g);
                    return 1;
                case 80:
                    visitor2.mo34721a(79, i, 1, Type.f10904h);
                    return 1;
                case 81:
                    visitor2.mo34721a(79, i, 1, Type.f10902f);
                    return 1;
                case 82:
                    visitor2.mo34721a(79, i, 1, Type.f10901e);
                    return 1;
                case 83:
                    visitor2.mo34721a(79, i, 1, Type.f10915s);
                    return 1;
                case 84:
                    visitor2.mo34721a(79, i, 1, Type.f10899c);
                    return 1;
                case 85:
                    visitor2.mo34721a(79, i, 1, Type.f10900d);
                    return 1;
                case 86:
                    visitor2.mo34721a(79, i, 1, Type.f10905i);
                    return 1;
                case 87:
                case 88:
                case 89:
                case 90:
                case 91:
                case 92:
                case 93:
                case 94:
                case 95:
                    visitor2.mo34721a(f, i, 1, Type.f10906j);
                    return 1;
                case 96:
                case 100:
                case 104:
                case 108:
                case 112:
                case 116:
                case 120:
                case 122:
                case 124:
                case 126:
                case 128:
                case 130:
                    visitor2.mo34721a(f, i, 1, Type.f10903g);
                    return 1;
                case 97:
                case 101:
                case 105:
                case 109:
                case 113:
                case 117:
                case 121:
                case 123:
                case 125:
                case 127:
                case 129:
                case 131:
                    visitor2.mo34721a(f - 1, i, 1, Type.f10904h);
                    return 1;
                case 98:
                case 102:
                case 106:
                case 110:
                case 114:
                case 118:
                    visitor2.mo34721a(f - 2, i, 1, Type.f10902f);
                    return 1;
                case 99:
                case 103:
                case 107:
                case 111:
                case 115:
                case 119:
                    visitor2.mo34721a(f - 3, i, 1, Type.f10901e);
                    return 1;
                case 132:
                    visitor2.mo34725a(f, i, 3, this.f9339b.m33346f(i + 1), Type.f10903g, this.f9339b.m33360a(i + 2));
                    return 3;
                case 133:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_1 /* 140 */:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_4 /* 143 */:
                    visitor2.mo34721a(f, i, 1, Type.f10904h);
                    return 1;
                case 134:
                case 137:
                case 144:
                    visitor2.mo34721a(f, i, 1, Type.f10902f);
                    return 1;
                case 135:
                case 138:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_2 /* 141 */:
                    visitor2.mo34721a(f, i, 1, Type.f10901e);
                    return 1;
                case 136:
                case 139:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_3 /* 142 */:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_6 /* 145 */:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_7 /* 146 */:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_8 /* 147 */:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_9 /* 148 */:
                case TbsListener.ErrorCode.NEEDDOWNLOAD_10 /* 149 */:
                case 150:
                case 151:
                case 152:
                case 190:
                    visitor2.mo34721a(f, i, 1, Type.f10903g);
                    return 1;
                case 153:
                case 154:
                case 155:
                case 156:
                case 157:
                case 158:
                case 159:
                case TbsListener.ErrorCode.STARTDOWNLOAD_1 /* 160 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_2 /* 161 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_3 /* 162 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_4 /* 163 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_5 /* 164 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_6 /* 165 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_7 /* 166 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_8 /* 167 */:
                case TbsListener.ErrorCode.STARTDOWNLOAD_9 /* 168 */:
                case 198:
                case 199:
                    visitor2.mo34726a(f, i, 3, this.f9339b.m33347e(i + 1) + i);
                    return 3;
                case TbsListener.ErrorCode.STARTDOWNLOAD_10 /* 169 */:
                    visitor2.mo34725a(f, i, 2, this.f9339b.m33346f(i + 1), Type.f10908l, 0);
                    return 2;
                case TbsListener.ErrorCode.NEEDDOWNLOAD_TRUE /* 170 */:
                    return m34963d(i, visitor2);
                case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_1 /* 171 */:
                    return m34966b(i, visitor2);
                case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2 /* 172 */:
                    visitor2.mo34721a(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, i, 1, Type.f10903g);
                    return 1;
                case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_3 /* 173 */:
                    visitor2.mo34721a(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, i, 1, Type.f10904h);
                    return 1;
                case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4 /* 174 */:
                    visitor2.mo34721a(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, i, 1, Type.f10902f);
                    return 1;
                case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5 /* 175 */:
                    visitor2.mo34721a(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, i, 1, Type.f10901e);
                    return 1;
                case TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_6 /* 176 */:
                    visitor2.mo34721a(TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_2, i, 1, Type.f10915s);
                    return 1;
                case TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING /* 177 */:
                case 191:
                case 194:
                case 195:
                    visitor2.mo34721a(f, i, 1, Type.f10906j);
                    return 1;
                case 178:
                case 179:
                case 180:
                case 181:
                case 182:
                case 183:
                case 184:
                case 187:
                case 189:
                case 192:
                case 193:
                    visitor2.mo34722a(f, i, 3, this.f9340c.get(this.f9339b.m33344h(i + 1)), 0);
                    return 3;
                case 185:
                    visitor2.mo34722a(f, i, 5, this.f9340c.get(this.f9339b.m33344h(i + 1)), this.f9339b.m33346f(i + 3) | (this.f9339b.m33346f(i + 4) << 8));
                    return 5;
                case 186:
                    visitor2.mo34722a(f, i, 5, (CstInvokeDynamic) this.f9340c.get(this.f9339b.m33344h(i + 1)), 0);
                    return 5;
                case 188:
                    return m34964c(i, visitor2);
                case 196:
                    return m34962e(i, visitor2);
                case 197:
                    visitor2.mo34722a(f, i, 4, this.f9340c.get(this.f9339b.m33344h(i + 1)), this.f9339b.m33346f(i + 3));
                    return 4;
                case 200:
                case TbsListener.ErrorCode.EXCEED_UNZIP_RETRY_NUM /* 201 */:
                    visitor2.mo34726a(f == 200 ? TbsListener.ErrorCode.STARTDOWNLOAD_8 : TbsListener.ErrorCode.STARTDOWNLOAD_9, i, 5, this.f9339b.m33350c(i + 1) + i);
                    return 5;
                default:
                    visitor2.mo34727a(f, i, 1);
                    break;
            }
            return 1;
        } catch (SimException e2) {
            e2.m35148a("...at bytecode offset " + Hex.m33305h(i));
            throw e2;
        } catch (RuntimeException e3) {
            SimException simException = new SimException(e3);
            simException.m35148a("...at bytecode offset " + Hex.m33305h(i));
            throw simException;
        }
    }
}
