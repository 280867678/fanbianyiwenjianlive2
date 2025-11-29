package p067e.p170j.p222b.p229p.p231d;

import com.alibaba.fastjson.asm.Opcodes;
import com.google.zxing.datamatrix.encoder.SymbolShapeHint;
import com.slzhibo.library.utils.ConstantUtils;
import com.slzhibo.library.utils.live.vod.widget.PlayStateParams;
import com.tencent.smtt.sdk.TbsListener;
import p067e.p170j.p222b.Dimension;

/* renamed from: e.j.b.p.d.k */
/* loaded from: classes.dex */
public class SymbolInfo {

    /* renamed from: i */
    public static SymbolInfo[] f16770i = {new SymbolInfo(false, 3, 5, 8, 8, 1), new SymbolInfo(false, 5, 7, 10, 10, 1), new SymbolInfo(true, 5, 7, 16, 6, 1), new SymbolInfo(false, 8, 10, 12, 12, 1), new SymbolInfo(true, 10, 11, 14, 6, 2), new SymbolInfo(false, 12, 12, 14, 14, 1), new SymbolInfo(true, 16, 14, 24, 10, 1), new SymbolInfo(false, 18, 14, 16, 16, 1), new SymbolInfo(false, 22, 18, 18, 18, 1), new SymbolInfo(true, 22, 18, 16, 10, 2), new SymbolInfo(false, 30, 20, 20, 20, 1), new SymbolInfo(true, 32, 24, 16, 14, 2), new SymbolInfo(false, 36, 24, 22, 22, 1), new SymbolInfo(false, 44, 28, 24, 24, 1), new SymbolInfo(true, 49, 28, 22, 14, 2), new SymbolInfo(false, 62, 36, 14, 14, 4), new SymbolInfo(false, 86, 42, 16, 16, 4), new SymbolInfo(false, 114, 48, 18, 18, 4), new SymbolInfo(false, 144, 56, 20, 20, 4), new SymbolInfo(false, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 68, 22, 22, 4), new SymbolInfo(false, TbsListener.ErrorCode.APK_INVALID, 84, 24, 24, 4, 102, 42), new SymbolInfo(false, ConstantUtils.PK_TYPE_PK_PROCESSING, 112, 14, 14, 16, TbsListener.ErrorCode.NEEDDOWNLOAD_1, 56), new SymbolInfo(false, 368, 144, 16, 16, 16, 92, 36), new SymbolInfo(false, 456, Opcodes.CHECKCAST, 18, 18, 16, 114, 48), new SymbolInfo(false, 576, TbsListener.ErrorCode.EXCEED_INCR_UPDATE, 20, 20, 16, 144, 56), new SymbolInfo(false, 696, 272, 22, 22, 16, TbsListener.ErrorCode.NEEDDOWNLOAD_FALSE_4, 68), new SymbolInfo(false, 816, PlayStateParams.STATE_COMPLETED, 24, 24, 16, 136, 56), new SymbolInfo(false, 1050, TbsListener.ErrorCode.INFO_CAN_NOT_DISABLED_BY_CRASH, 18, 18, 36, 175, 68), new SymbolInfo(false, 1304, 496, 20, 20, 36, 163, 62), new DataMatrixSymbolInfo144()};

    /* renamed from: a */
    public final boolean f16771a;

    /* renamed from: b */
    public final int f16772b;

    /* renamed from: c */
    public final int f16773c;

    /* renamed from: d */
    public final int f16774d;

    /* renamed from: e */
    public final int f16775e;

    /* renamed from: f */
    public final int f16776f;

    /* renamed from: g */
    public final int f16777g;

    /* renamed from: h */
    public final int f16778h;

    public SymbolInfo(boolean z, int i, int i2, int i3, int i4, int i5) {
        this(z, i, i2, i3, i4, i5, i, i2);
    }

    /* renamed from: a */
    public static SymbolInfo m5644a(int i, SymbolShapeHint symbolShapeHint, Dimension cVar, Dimension cVar2, boolean z) {
        SymbolInfo[] kVarArr;
        for (SymbolInfo kVar : f16770i) {
            if ((symbolShapeHint != SymbolShapeHint.FORCE_SQUARE || !kVar.f16771a) && ((symbolShapeHint != SymbolShapeHint.FORCE_RECTANGLE || kVar.f16771a) && ((cVar == null || (kVar.m5636h() >= cVar.m5927b() && kVar.m5637g() >= cVar.m5928a())) && ((cVar2 == null || (kVar.m5636h() <= cVar2.m5927b() && kVar.m5637g() <= cVar2.m5928a())) && i <= kVar.f16772b)))) {
                return kVar;
            }
        }
        if (!z) {
            return null;
        }
        throw new IllegalArgumentException("Can't find a symbol arrangement that matches the message. Data codewords: ".concat(String.valueOf(i)));
    }

    /* renamed from: b */
    public final int m5643b() {
        return this.f16773c;
    }

    /* renamed from: c */
    public final int m5641c() {
        int i = this.f16776f;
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

    /* renamed from: d */
    public int mo5640d() {
        return this.f16772b / this.f16777g;
    }

    /* renamed from: e */
    public final int m5639e() {
        return m5635i() * this.f16775e;
    }

    /* renamed from: f */
    public final int m5638f() {
        return m5641c() * this.f16774d;
    }

    /* renamed from: g */
    public final int m5637g() {
        return m5639e() + (m5635i() << 1);
    }

    /* renamed from: h */
    public final int m5636h() {
        return m5638f() + (m5641c() << 1);
    }

    /* renamed from: i */
    public final int m5635i() {
        int i = this.f16776f;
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
        sb.append(this.f16771a ? "Rectangular Symbol:" : "Square Symbol:");
        sb.append(" data region ");
        sb.append(this.f16774d);
        sb.append('x');
        sb.append(this.f16775e);
        sb.append(", symbol size ");
        sb.append(m5636h());
        sb.append('x');
        sb.append(m5637g());
        sb.append(", symbol data size ");
        sb.append(m5638f());
        sb.append('x');
        sb.append(m5639e());
        sb.append(", codewords ");
        sb.append(this.f16772b);
        sb.append('+');
        sb.append(this.f16773c);
        return sb.toString();
    }

    public SymbolInfo(boolean z, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.f16771a = z;
        this.f16772b = i;
        this.f16773c = i2;
        this.f16774d = i3;
        this.f16775e = i4;
        this.f16776f = i5;
        this.f16777g = i6;
        this.f16778h = i7;
    }

    /* renamed from: b */
    public final int m5642b(int i) {
        return this.f16778h;
    }

    /* renamed from: a */
    public final int m5646a() {
        return this.f16772b;
    }

    /* renamed from: a */
    public int mo5645a(int i) {
        return this.f16777g;
    }
}
