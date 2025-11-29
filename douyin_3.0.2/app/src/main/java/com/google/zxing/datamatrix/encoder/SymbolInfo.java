package com.google.zxing.datamatrix.encoder;

import com.google.android.exoplayer2.extractor.p168ts.PsExtractor;
import com.google.zxing.Dimension;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* renamed from: com.google.zxing.datamatrix.encoder.k */
/* loaded from: classes.dex */
public class SymbolInfo {

    /* renamed from: a */
    static final SymbolInfo[] f24218a;

    /* renamed from: d */
    private static SymbolInfo[] f24219d;

    /* renamed from: b */
    public final int f24220b;

    /* renamed from: c */
    public final int f24221c;

    /* renamed from: e */
    private final boolean f24222e;

    /* renamed from: f */
    private final int f24223f;

    /* renamed from: g */
    private final int f24224g;

    /* renamed from: h */
    private final int f24225h;

    /* renamed from: i */
    private final int f24226i;

    /* renamed from: j */
    private final int f24227j;

    static {
        SymbolInfo[] kVarArr = {new SymbolInfo(false, 3, 5, 8, 8, 1), new SymbolInfo(false, 5, 7, 10, 10, 1), new SymbolInfo(true, 5, 7, 16, 6, 1), new SymbolInfo(false, 8, 10, 12, 12, 1), new SymbolInfo(true, 10, 11, 14, 6, 2), new SymbolInfo(false, 12, 12, 14, 14, 1), new SymbolInfo(true, 16, 14, 24, 10, 1), new SymbolInfo(false, 18, 14, 16, 16, 1), new SymbolInfo(false, 22, 18, 18, 18, 1), new SymbolInfo(true, 22, 18, 16, 10, 2), new SymbolInfo(false, 30, 20, 20, 20, 1), new SymbolInfo(true, 32, 24, 16, 14, 2), new SymbolInfo(false, 36, 24, 22, 22, 1), new SymbolInfo(false, 44, 28, 24, 24, 1), new SymbolInfo(true, 49, 28, 22, 14, 2), new SymbolInfo(false, 62, 36, 14, 14, 4), new SymbolInfo(false, 86, 42, 16, 16, 4), new SymbolInfo(false, 114, 48, 18, 18, 4), new SymbolInfo(false, IjkMediaMeta.f34438aP, 56, 20, 20, 4), new SymbolInfo(false, 174, 68, 22, 22, 4), new SymbolInfo(false, 204, 84, 24, 24, 4, 102, 42), new SymbolInfo(false, 280, 112, 14, 14, 16, 140, 56), new SymbolInfo(false, 368, IjkMediaMeta.f34438aP, 16, 16, 16, 92, 36), new SymbolInfo(false, 456, PsExtractor.f15100f, 18, 18, 16, 114, 48), new SymbolInfo(false, 576, 224, 20, 20, 16, IjkMediaMeta.f34438aP, 56), new SymbolInfo(false, 696, 272, 22, 22, 16, 174, 68), new SymbolInfo(false, 816, 336, 24, 24, 16, 136, 56), new SymbolInfo(false, 1050, 408, 18, 18, 36, 175, 68), new SymbolInfo(false, 1304, 496, 20, 20, 36, 163, 62), new DataMatrixSymbolInfo144()};
        f24218a = kVarArr;
        f24219d = kVarArr;
    }

    /* renamed from: a */
    public static void m12711a(SymbolInfo[] kVarArr) {
        f24219d = kVarArr;
    }

    public SymbolInfo(boolean z, int i, int i2, int i3, int i4, int i5) {
        this(z, i, i2, i3, i4, i5, i, i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public SymbolInfo(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f24222e = z;
        this.f24223f = i;
        this.f24224g = i2;
        this.f24220b = i3;
        this.f24221c = i4;
        this.f24225h = i5;
        this.f24226i = i6;
        this.f24227j = i7;
    }

    /* renamed from: b */
    public static SymbolInfo m12709b(int i) {
        return m12713a(i, SymbolShapeHint.FORCE_NONE, true);
    }

    /* renamed from: a */
    public static SymbolInfo m12715a(int i, SymbolShapeHint symbolShapeHint) {
        return m12713a(i, symbolShapeHint, true);
    }

    /* renamed from: a */
    public static SymbolInfo m12712a(int i, boolean z, boolean z2) {
        return m12713a(i, z ? SymbolShapeHint.FORCE_NONE : SymbolShapeHint.FORCE_SQUARE, z2);
    }

    /* renamed from: a */
    private static SymbolInfo m12713a(int i, SymbolShapeHint symbolShapeHint, boolean z) {
        return m12714a(i, symbolShapeHint, null, null, z);
    }

    /* renamed from: a */
    public static SymbolInfo m12714a(int i, SymbolShapeHint symbolShapeHint, Dimension cVar, Dimension cVar2, boolean z) {
        SymbolInfo[] kVarArr;
        for (SymbolInfo kVar : f24219d) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !kVar.f24222e) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || kVar.f24222e) && ((cVar == null || (kVar.m12706d() >= cVar.m13315a() && kVar.m12705e() >= cVar.m13314b())) && ((cVar2 == null || (kVar.m12706d() <= cVar2.m13315a() && kVar.m12705e() <= cVar2.m13314b())) && i <= kVar.f24223f)))) {
                return kVar;
            }
        }
        if (!z) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i)));
    }

    /* renamed from: i */
    private int m12701i() {
        int i = this.f24225h;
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
    private int m12700j() {
        int i = this.f24225h;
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
    public final int m12710b() {
        return m12701i() * this.f24220b;
    }

    /* renamed from: c */
    public final int m12708c() {
        return m12700j() * this.f24221c;
    }

    /* renamed from: d */
    public final int m12706d() {
        return m12710b() + (m12701i() << 1);
    }

    /* renamed from: e */
    public final int m12705e() {
        return m12708c() + (m12700j() << 1);
    }

    /* renamed from: f */
    public int m12704f() {
        return this.f24223f + this.f24224g;
    }

    /* renamed from: a */
    public int mo12717a() {
        return this.f24223f / this.f24226i;
    }

    /* renamed from: g */
    public final int m12703g() {
        return this.f24223f;
    }

    /* renamed from: h */
    public final int m12702h() {
        return this.f24224g;
    }

    /* renamed from: a */
    public int mo12716a(int i) {
        return this.f24226i;
    }

    /* renamed from: c */
    public final int m12707c(int i) {
        return this.f24227j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f24222e ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f24220b);
        sb.append('x');
        sb.append(this.f24221c);
        sb.append(", symbol size ");
        sb.append(m12706d());
        sb.append('x');
        sb.append(m12705e());
        sb.append(", symbol data size ");
        sb.append(m12710b());
        sb.append('x');
        sb.append(m12708c());
        sb.append(", codewords ");
        sb.append(this.f24223f);
        sb.append('+');
        sb.append(this.f24224g);
        return sb.toString();
    }
}
