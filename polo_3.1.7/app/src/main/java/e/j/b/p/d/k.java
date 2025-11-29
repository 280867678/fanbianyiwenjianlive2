package e.j.b.p.d;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import com.tencent.smtt.sdk.TbsListener;
import e.j.b.c;

/* compiled from: SymbolInfo.java */
/* loaded from: classes.dex */
public class k {

    /* renamed from: i  reason: collision with root package name */
    public static k[] f11142i = {new k(false, 3, 5, 8, 8, 1), new k(false, 5, 7, 10, 10, 1), new k(true, 5, 7, 16, 6, 1), new k(false, 8, 10, 12, 12, 1), new k(true, 10, 11, 14, 6, 2), new k(false, 12, 12, 14, 14, 1), new k(true, 16, 14, 24, 10, 1), new k(false, 18, 14, 16, 16, 1), new k(false, 22, 18, 18, 18, 1), new k(true, 22, 18, 16, 10, 2), new k(false, 30, 20, 20, 20, 1), new k(true, 32, 24, 16, 14, 2), new k(false, 36, 24, 22, 22, 1), new k(false, 44, 28, 24, 24, 1), new k(true, 49, 28, 22, 14, 2), new k(false, 62, 36, 14, 14, 4), new k(false, 86, 42, 16, 16, 4), new k(false, 114, 48, 18, 18, 4), new k(false, 144, 56, 20, 20, 4), new k(false, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 68, 22, 22, 4), new k(false, TbsListener.ErrorCode.APK_INVALID, 84, 24, 24, 4, 102, 42), new k(false, ConstantUtils.PK_TYPE_PK_PROCESSING, 112, 14, 14, 16, TbsListener.ErrorCode.NEEDDOWNLOAD_1, 56), new k(false, 368, 144, 16, 16, 16, 92, 36), new k(false, 456, Opcodes.CHECKCAST, 18, 18, 16, 114, 48), new k(false, 576, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 20, 20, 16, 144, 56), new k(false, 696, 272, 22, 22, 16, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 68), new k(false, 816, PlayStateParams.STATE_COMPLETED, 24, 24, 16, 136, 56), new k(false, 1050, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 18, 18, 36, 175, 68), new k(false, 1304, 496, 20, 20, 36, 163, 62), new d()};

    /* renamed from: a  reason: collision with root package name */
    public final boolean f11143a;

    /* renamed from: b  reason: collision with root package name */
    public final int f11144b;

    /* renamed from: c  reason: collision with root package name */
    public final int f11145c;

    /* renamed from: d  reason: collision with root package name */
    public final int f11146d;

    /* renamed from: e  reason: collision with root package name */
    public final int f11147e;

    /* renamed from: f  reason: collision with root package name */
    public final int f11148f;

    /* renamed from: g  reason: collision with root package name */
    public final int f11149g;

    /* renamed from: h  reason: collision with root package name */
    public final int f11150h;

    public k(boolean z, int i2, int i3, int i4, int i5, int i6) {
        this(z, i2, i3, i4, i5, i6, i2, i3);
    }

    public static k a(int i2, SymbolShapeHint symbolShapeHint, c cVar, c cVar2, boolean z) {
        k[] kVarArr;
        for (k kVar : f11142i) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !kVar.f11143a) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || kVar.f11143a) && ((cVar == null || (kVar.h() >= cVar.b() && kVar.g() >= cVar.a())) && ((cVar2 == null || (kVar.h() <= cVar2.b() && kVar.g() <= cVar2.a())) && i2 <= kVar.f11144b)))) {
                return kVar;
            }
        }
        if (!z) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i2)));
    }

    public final int b() {
        return this.f11145c;
    }

    public final int c() {
        int i2 = this.f11148f;
        int i3 = 1;
        if (i2 != 1) {
            i3 = 2;
            if (!(i2 == 2 || i2 == 4)) {
                if (i2 == 16) {
                    return 4;
                }
                if (i2 == 36) {
                    return 6;
                }
                throw new IllegalStateException("Cannot handle this number of data regions");
            }
        }
        return i3;
    }

    public int d() {
        return this.f11144b / this.f11149g;
    }

    public final int e() {
        return i() * this.f11147e;
    }

    public final int f() {
        return c() * this.f11146d;
    }

    public final int g() {
        return e() + (i() << 1);
    }

    public final int h() {
        return f() + (c() << 1);
    }

    public final int i() {
        int i2 = this.f11148f;
        if (i2 == 1 || i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 36) {
            return 6;
        }
        throw new IllegalStateException("Cannot handle this number of data regions");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f11143a ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f11146d);
        sb.append('x');
        sb.append(this.f11147e);
        sb.append(", symbol size ");
        sb.append(h());
        sb.append('x');
        sb.append(g());
        sb.append(", symbol data size ");
        sb.append(f());
        sb.append('x');
        sb.append(e());
        sb.append(", codewords ");
        sb.append(this.f11144b);
        sb.append('+');
        sb.append(this.f11145c);
        return sb.toString();
    }

    public k(boolean z, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.f11143a = z;
        this.f11144b = i2;
        this.f11145c = i3;
        this.f11146d = i4;
        this.f11147e = i5;
        this.f11148f = i6;
        this.f11149g = i7;
        this.f11150h = i8;
    }

    public final int b(int i2) {
        return this.f11150h;
    }

    public final int a() {
        return this.f11144b;
    }

    public int a(int i2) {
        return this.f11149g;
    }
}
