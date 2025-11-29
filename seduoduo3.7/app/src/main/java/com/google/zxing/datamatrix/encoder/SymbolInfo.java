package com.google.zxing.datamatrix.encoder;

import com.tencent.smtt.sdk.TbsListener;

/* loaded from: classes2.dex */
public class SymbolInfo {

    /* renamed from: a */
    public static final SymbolInfo[] f28270a = {new SymbolInfo(false, 3, 5, 8, 8, 1), new SymbolInfo(false, 5, 7, 10, 10, 1), new SymbolInfo(true, 5, 7, 16, 6, 1), new SymbolInfo(false, 8, 10, 12, 12, 1), new SymbolInfo(true, 10, 11, 14, 6, 2), new SymbolInfo(false, 12, 12, 14, 14, 1), new SymbolInfo(true, 16, 14, 24, 10, 1), new SymbolInfo(false, 18, 14, 16, 16, 1), new SymbolInfo(false, 22, 18, 18, 18, 1), new SymbolInfo(true, 22, 18, 16, 10, 2), new SymbolInfo(false, 30, 20, 20, 20, 1), new SymbolInfo(true, 32, 24, 16, 14, 2), new SymbolInfo(false, 36, 24, 22, 22, 1), new SymbolInfo(false, 44, 28, 24, 24, 1), new SymbolInfo(true, 49, 28, 22, 14, 2), new SymbolInfo(false, 62, 36, 14, 14, 4), new SymbolInfo(false, 86, 42, 16, 16, 4), new SymbolInfo(false, 114, 48, 18, 18, 4), new SymbolInfo(false, 144, 56, 20, 20, 4), new SymbolInfo(false, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 68, 22, 22, 4), new SymbolInfo(false, TbsListener.ErrorCode.APK_INVALID, 84, 24, 24, 4, 102, 42), new SymbolInfo(false, 280, 112, 14, 14, 16, TbsListener.ErrorCode.NEEDDOWNLOAD_1, 56), new SymbolInfo(false, 368, 144, 16, 16, 16, 92, 36), new SymbolInfo(false, 456, 192, 18, 18, 16, 114, 48), new SymbolInfo(false, 576, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 20, 20, 16, 144, 56), new SymbolInfo(false, 696, 272, 22, 22, 16, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 68), new SymbolInfo(false, 816, 336, 24, 24, 16, 136, 56), new SymbolInfo(false, 1050, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 18, 18, 36, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_5, 68), new SymbolInfo(false, 1304, 496, 20, 20, 36, TbsListener.ErrorCode.STARTDOWNLOAD_4, 62), new DataMatrixSymbolInfo144()};

    /* renamed from: b */
    public static SymbolInfo[] f28271b = f28270a;

    /* renamed from: c */
    public final boolean f28272c;

    /* renamed from: d */
    public final int f28273d;

    /* renamed from: e */
    public final int f28274e;

    /* renamed from: f */
    public final int f28275f;

    /* renamed from: g */
    public final int f28276g;

    /* renamed from: h */
    public final int f28277h;

    /* renamed from: i */
    public final int f28278i;

    /* renamed from: j */
    public final int f28279j;

    public SymbolInfo(boolean z, int i, int i2, int i3, int i4, int i5) {
        this(z, i, i2, i3, i4, i5, i, i2);
    }

    /* renamed from: a */
    public final int m15089a() {
        int i = this.f28277h;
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

    /* renamed from: b */
    public final int m15088b() {
        return m15084f() * this.f28276g;
    }

    /* renamed from: c */
    public final int m15087c() {
        return m15089a() * this.f28275f;
    }

    /* renamed from: d */
    public final int m15086d() {
        return m15088b() + (m15084f() * 2);
    }

    /* renamed from: e */
    public final int m15085e() {
        return m15087c() + (m15089a() * 2);
    }

    /* renamed from: f */
    public final int m15084f() {
        int i = this.f28277h;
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

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f28272c ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f28275f);
        sb.append('x');
        sb.append(this.f28276g);
        sb.append(", symbol size ");
        sb.append(m15085e());
        sb.append('x');
        sb.append(m15086d());
        sb.append(", symbol data size ");
        sb.append(m15087c());
        sb.append('x');
        sb.append(m15088b());
        sb.append(", codewords ");
        sb.append(this.f28273d);
        sb.append('+');
        sb.append(this.f28274e);
        return sb.toString();
    }

    public SymbolInfo(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f28272c = z;
        this.f28273d = i;
        this.f28274e = i2;
        this.f28275f = i3;
        this.f28276g = i4;
        this.f28277h = i5;
        this.f28278i = i6;
        this.f28279j = i7;
    }
}
