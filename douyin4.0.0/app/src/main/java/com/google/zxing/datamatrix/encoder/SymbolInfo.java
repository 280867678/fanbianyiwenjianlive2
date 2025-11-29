package com.google.zxing.datamatrix.encoder;

import com.google.android.exoplayer2.extractor.p188ts.PsExtractor;
import com.google.zxing.Dimension;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.zxing.datamatrix.encoder.k */
/* loaded from: classes2.dex */
public class SymbolInfo {

    /* renamed from: a */
    static final SymbolInfo[] f26244a;

    /* renamed from: d */
    private static SymbolInfo[] f26245d;

    /* renamed from: b */
    public final int f26246b;

    /* renamed from: c */
    public final int f26247c;

    /* renamed from: e */
    private final boolean f26248e;

    /* renamed from: f */
    private final int f26249f;

    /* renamed from: g */
    private final int f26250g;

    /* renamed from: h */
    private final int f26251h;

    /* renamed from: i */
    private final int f26252i;

    /* renamed from: j */
    private final int f26253j;

    static {
        SymbolInfo[] kVarArr = {new SymbolInfo(false, 3, 5, 8, 8, 1), new SymbolInfo(false, 5, 7, 10, 10, 1), new SymbolInfo(true, 5, 7, 16, 6, 1), new SymbolInfo(false, 8, 10, 12, 12, 1), new SymbolInfo(true, 10, 11, 14, 6, 2), new SymbolInfo(false, 12, 12, 14, 14, 1), new SymbolInfo(true, 16, 14, 24, 10, 1), new SymbolInfo(false, 18, 14, 16, 16, 1), new SymbolInfo(false, 22, 18, 18, 18, 1), new SymbolInfo(true, 22, 18, 16, 10, 2), new SymbolInfo(false, 30, 20, 20, 20, 1), new SymbolInfo(true, 32, 24, 16, 14, 2), new SymbolInfo(false, 36, 24, 22, 22, 1), new SymbolInfo(false, 44, 28, 24, 24, 1), new SymbolInfo(true, 49, 28, 22, 14, 2), new SymbolInfo(false, 62, 36, 14, 14, 4), new SymbolInfo(false, 86, 42, 16, 16, 4), new SymbolInfo(false, 114, 48, 18, 18, 4), new SymbolInfo(false, IjkMediaMeta.f37956aP, 56, 20, 20, 4), new SymbolInfo(false, 174, 68, 22, 22, 4), new SymbolInfo(false, 204, 84, 24, 24, 4, 102, 42), new SymbolInfo(false, 280, 112, 14, 14, 16, 140, 56), new SymbolInfo(false, 368, IjkMediaMeta.f37956aP, 16, 16, 16, 92, 36), new SymbolInfo(false, 456, PsExtractor.f17126f, 18, 18, 16, 114, 48), new SymbolInfo(false, 576, 224, 20, 20, 16, IjkMediaMeta.f37956aP, 56), new SymbolInfo(false, 696, 272, 22, 22, 16, 174, 68), new SymbolInfo(false, 816, 336, 24, 24, 16, 136, 56), new SymbolInfo(false, 1050, 408, 18, 18, 36, 175, 68), new SymbolInfo(false, 1304, 496, 20, 20, 36, 163, 62), new DataMatrixSymbolInfo144()};
        f26244a = kVarArr;
        f26245d = kVarArr;
    }

    /* renamed from: a */
    public static void m15296a(SymbolInfo[] kVarArr) {
        f26245d = kVarArr;
    }

    public SymbolInfo(boolean z, int i, int i2, int i3, int i4, int i5) {
        this(z, i, i2, i3, i4, i5, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SymbolInfo(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f26248e = z;
        this.f26249f = i;
        this.f26250g = i2;
        this.f26246b = i3;
        this.f26247c = i4;
        this.f26251h = i5;
        this.f26252i = i6;
        this.f26253j = i7;
    }

    /* renamed from: b */
    public static SymbolInfo m15294b(int i) {
        return m15298a(i, SymbolShapeHint.FORCE_NONE, true);
    }

    /* renamed from: a */
    public static SymbolInfo m15300a(int i, SymbolShapeHint symbolShapeHint) {
        return m15298a(i, symbolShapeHint, true);
    }

    /* renamed from: a */
    public static SymbolInfo m15297a(int i, boolean z, boolean z2) {
        return m15298a(i, z ? SymbolShapeHint.FORCE_NONE : SymbolShapeHint.FORCE_SQUARE, z2);
    }

    /* renamed from: a */
    private static SymbolInfo m15298a(int i, SymbolShapeHint symbolShapeHint, boolean z) {
        return m15299a(i, symbolShapeHint, null, null, z);
    }

    /* renamed from: a */
    public static SymbolInfo m15299a(int i, SymbolShapeHint symbolShapeHint, Dimension cVar, Dimension cVar2, boolean z) {
        SymbolInfo[] kVarArr;
        for (SymbolInfo kVar : f26245d) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !kVar.f26248e) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || kVar.f26248e) && ((cVar == null || (kVar.m15291d() >= cVar.m15900a() && kVar.m15290e() >= cVar.m15899b())) && ((cVar2 == null || (kVar.m15291d() <= cVar2.m15900a() && kVar.m15290e() <= cVar2.m15899b())) && i <= kVar.f26249f)))) {
                return kVar;
            }
        }
        if (!z) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i)));
    }

    /* renamed from: i */
    private int m15286i() {
        int i = this.f26251h;
        if (i == 4) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 36) {
            return 6;
        }
        switch (i) {
            case 1:
                return 1;
            case 2:
                return 2;
            default:
                throw new IllegalStateException("Cannot handle this number of data regions");
        }
    }

    /* renamed from: j */
    private int m15285j() {
        int i = this.f26251h;
        if (i == 4) {
            return 2;
        }
        if (i == 16) {
            return 4;
        }
        if (i == 36) {
            return 6;
        }
        switch (i) {
            case 1:
            case 2:
                return 1;
            default:
                throw new IllegalStateException("Cannot handle this number of data regions");
        }
    }

    /* renamed from: b */
    public final int m15295b() {
        return m15286i() * this.f26246b;
    }

    /* renamed from: c */
    public final int m15293c() {
        return m15285j() * this.f26247c;
    }

    /* renamed from: d */
    public final int m15291d() {
        return m15295b() + (m15286i() << 1);
    }

    /* renamed from: e */
    public final int m15290e() {
        return m15293c() + (m15285j() << 1);
    }

    /* renamed from: f */
    public int m15289f() {
        return this.f26249f + this.f26250g;
    }

    /* renamed from: a */
    public int mo15302a() {
        return this.f26249f / this.f26252i;
    }

    /* renamed from: g */
    public final int m15288g() {
        return this.f26249f;
    }

    /* renamed from: h */
    public final int m15287h() {
        return this.f26250g;
    }

    /* renamed from: a */
    public int mo15301a(int i) {
        return this.f26252i;
    }

    /* renamed from: c */
    public final int m15292c(int i) {
        return this.f26253j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f26248e ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f26246b);
        sb.append('x');
        sb.append(this.f26247c);
        sb.append(", symbol size ");
        sb.append(m15291d());
        sb.append('x');
        sb.append(m15290e());
        sb.append(", symbol data size ");
        sb.append(m15295b());
        sb.append('x');
        sb.append(m15293c());
        sb.append(", codewords ");
        sb.append(this.f26249f);
        sb.append('+');
        sb.append(this.f26250g);
        return sb.toString();
    }
}
