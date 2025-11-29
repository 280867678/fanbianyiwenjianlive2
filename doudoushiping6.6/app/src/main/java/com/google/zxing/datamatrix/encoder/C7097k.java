package com.google.zxing.datamatrix.encoder;

import com.google.zxing.C7020c;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import com.tomatolive.library.utils.ConstantUtils;

/* renamed from: com.google.zxing.datamatrix.encoder.k */
/* loaded from: classes4.dex */
public class C7097k {

    /* renamed from: a */
    static final C7097k[] f23358a;

    /* renamed from: d */
    private static C7097k[] f23359d;

    /* renamed from: b */
    public final int f23360b;

    /* renamed from: c */
    public final int f23361c;

    /* renamed from: e */
    private final boolean f23362e;

    /* renamed from: f */
    private final int f23363f;

    /* renamed from: g */
    private final int f23364g;

    /* renamed from: h */
    private final int f23365h;

    /* renamed from: i */
    private final int f23366i;

    /* renamed from: j */
    private final int f23367j;

    static {
        C7097k[] kVarArr = {new C7097k(false, 3, 5, 8, 8, 1), new C7097k(false, 5, 7, 10, 10, 1), new C7097k(true, 5, 7, 16, 6, 1), new C7097k(false, 8, 10, 12, 12, 1), new C7097k(true, 10, 11, 14, 6, 2), new C7097k(false, 12, 12, 14, 14, 1), new C7097k(true, 16, 14, 24, 10, 1), new C7097k(false, 18, 14, 16, 16, 1), new C7097k(false, 22, 18, 18, 18, 1), new C7097k(true, 22, 18, 16, 10, 2), new C7097k(false, 30, 20, 20, 20, 1), new C7097k(true, 32, 24, 16, 14, 2), new C7097k(false, 36, 24, 22, 22, 1), new C7097k(false, 44, 28, 24, 24, 1), new C7097k(true, 49, 28, 22, 14, 2), new C7097k(false, 62, 36, 14, 14, 4), new C7097k(false, 86, 42, 16, 16, 4), new C7097k(false, 114, 48, 18, 18, 4), new C7097k(false, 144, 56, 20, 20, 4), new C7097k(false, 174, 68, 22, 22, 4), new C7097k(false, 204, 84, 24, 24, 4, 102, 42), new C7097k(false, ConstantUtils.PK_TYPE_PK_PROCESSING, 112, 14, 14, 16, 140, 56), new C7097k(false, 368, 144, 16, 16, 16, 92, 36), new C7097k(false, 456, 192, 18, 18, 16, 114, 48), new C7097k(false, 576, 224, 20, 20, 16, 144, 56), new C7097k(false, 696, 272, 22, 22, 16, 174, 68), new C7097k(false, 816, 336, 24, 24, 16, Opcodes.FLOAT_TO_LONG, 56), new C7097k(false, 1050, 408, 18, 18, 36, 175, 68), new C7097k(false, 1304, 496, 20, 20, 36, 163, 62), new C7090d()};
        f23358a = kVarArr;
        f23359d = kVarArr;
    }

    /* renamed from: a */
    public static void m46585a(C7097k[] kVarArr) {
        f23359d = kVarArr;
    }

    public C7097k(boolean z, int i, int i2, int i3, int i4, int i5) {
        this(z, i, i2, i3, i4, i5, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7097k(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f23362e = z;
        this.f23363f = i;
        this.f23364g = i2;
        this.f23360b = i3;
        this.f23361c = i4;
        this.f23365h = i5;
        this.f23366i = i6;
        this.f23367j = i7;
    }

    /* renamed from: b */
    public static C7097k m46583b(int i) {
        return m46587a(i, SymbolShapeHint.FORCE_NONE, true);
    }

    /* renamed from: a */
    public static C7097k m46589a(int i, SymbolShapeHint symbolShapeHint) {
        return m46587a(i, symbolShapeHint, true);
    }

    /* renamed from: a */
    public static C7097k m46586a(int i, boolean z, boolean z2) {
        return m46587a(i, z ? SymbolShapeHint.FORCE_NONE : SymbolShapeHint.FORCE_SQUARE, z2);
    }

    /* renamed from: a */
    private static C7097k m46587a(int i, SymbolShapeHint symbolShapeHint, boolean z) {
        return m46588a(i, symbolShapeHint, null, null, z);
    }

    /* renamed from: a */
    public static C7097k m46588a(int i, SymbolShapeHint symbolShapeHint, C7020c cVar, C7020c cVar2, boolean z) {
        C7097k[] kVarArr;
        for (C7097k kVar : f23359d) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !kVar.f23362e) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || kVar.f23362e) && ((cVar == null || (kVar.m46580d() >= cVar.m46994a() && kVar.m46579e() >= cVar.m46993b())) && ((cVar2 == null || (kVar.m46580d() <= cVar2.m46994a() && kVar.m46579e() <= cVar2.m46993b())) && i <= kVar.f23363f)))) {
                return kVar;
            }
        }
        if (!z) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i)));
    }

    /* renamed from: i */
    private int m46575i() {
        int i = this.f23365h;
        int i2 = 1;
        if (i != 1) {
            i2 = 2;
            if (!(i == 2 || i == 4)) {
                if (i == 16) {
                    return 4;
                }
                if (i == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i2;
    }

    /* renamed from: j */
    private int m46574j() {
        int i = this.f23365h;
        if (i == 1 || i == 2) {
            return 1;
        }
        if (i == 4) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    /* renamed from: b */
    public final int m46584b() {
        return m46575i() * this.f23360b;
    }

    /* renamed from: c */
    public final int m46582c() {
        return m46574j() * this.f23361c;
    }

    /* renamed from: d */
    public final int m46580d() {
        return m46584b() + (m46575i() << 1);
    }

    /* renamed from: e */
    public final int m46579e() {
        return m46582c() + (m46574j() << 1);
    }

    /* renamed from: f */
    public int m46578f() {
        return this.f23363f + this.f23364g;
    }

    /* renamed from: a */
    public int mo46591a() {
        return this.f23363f / this.f23366i;
    }

    /* renamed from: g */
    public final int m46577g() {
        return this.f23363f;
    }

    /* renamed from: h */
    public final int m46576h() {
        return this.f23364g;
    }

    /* renamed from: a */
    public int mo46590a(int i) {
        return this.f23366i;
    }

    /* renamed from: c */
    public final int m46581c(int i) {
        return this.f23367j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f23362e ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f23360b);
        sb.append('x');
        sb.append(this.f23361c);
        sb.append(", symbol size ");
        sb.append(m46580d());
        sb.append('x');
        sb.append(m46579e());
        sb.append(", symbol data size ");
        sb.append(m46584b());
        sb.append('x');
        sb.append(m46582c());
        sb.append(", codewords ");
        sb.append(this.f23363f);
        sb.append('+');
        sb.append(this.f23364g);
        return sb.toString();
    }
}
