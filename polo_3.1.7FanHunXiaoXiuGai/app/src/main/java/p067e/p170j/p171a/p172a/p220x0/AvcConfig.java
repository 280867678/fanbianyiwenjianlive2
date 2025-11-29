package p067e.p170j.p171a.p172a.p220x0;

import com.google.android.exoplayer2.ParserException;
import java.util.ArrayList;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.CodecSpecificDataUtil;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.x0.h */
/* loaded from: classes.dex */
public final class AvcConfig {

    /* renamed from: a */
    public final List<byte[]> f16502a;

    /* renamed from: b */
    public final int f16503b;

    /* renamed from: c */
    public final int f16504c;

    /* renamed from: d */
    public final int f16505d;

    /* renamed from: e */
    public final float f16506e;

    public AvcConfig(List<byte[]> list, int i, int i2, int i3, float f) {
        this.f16502a = list;
        this.f16503b = i;
        this.f16504c = i2;
        this.f16505d = i3;
        this.f16506e = f;
    }

    /* renamed from: a */
    public static byte[] m6068a(ParsableByteArray vVar) {
        int A = vVar.m6132A();
        int c = vVar.m6120c();
        vVar.m6113f(A);
        return CodecSpecificDataUtil.m6301a(vVar.f16474a, c, A);
    }

    /* renamed from: b */
    public static AvcConfig m6067b(ParsableByteArray vVar) throws ParserException {
        float f;
        int i;
        int i2;
        try {
            vVar.m6113f(4);
            int u = (vVar.m6098u() & 3) + 1;
            if (u != 3) {
                ArrayList arrayList = new ArrayList();
                int u2 = vVar.m6098u() & 31;
                for (int i3 = 0; i3 < u2; i3++) {
                    arrayList.add(m6068a(vVar));
                }
                int u3 = vVar.m6098u();
                for (int i4 = 0; i4 < u3; i4++) {
                    arrayList.add(m6068a(vVar));
                }
                if (u2 > 0) {
                    NalUnitUtil.C4649b c = NalUnitUtil.m6151c((byte[]) arrayList.get(0), u, ((byte[]) arrayList.get(0)).length);
                    int i5 = c.f16461e;
                    int i6 = c.f16462f;
                    f = c.f16463g;
                    i2 = i5;
                    i = i6;
                } else {
                    i2 = -1;
                    i = -1;
                    f = 1.0f;
                }
                return new AvcConfig(arrayList, u, i2, i, f);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing AVC config", e);
        }
    }
}
