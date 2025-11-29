package p067e.p170j.p171a.p172a.p220x0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import java.util.Collections;
import java.util.List;
import p067e.p170j.p171a.p172a.p219w0.NalUnitUtil;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.x0.i */
/* loaded from: classes.dex */
public final class HevcConfig {
    @Nullable

    /* renamed from: a */
    public final List<byte[]> f16507a;

    /* renamed from: b */
    public final int f16508b;

    public HevcConfig(@Nullable List<byte[]> list, int i) {
        this.f16507a = list;
        this.f16508b = i;
    }

    /* renamed from: a */
    public static HevcConfig m6066a(ParsableByteArray vVar) throws ParserException {
        try {
            vVar.m6113f(21);
            int u = vVar.m6098u() & 3;
            int u2 = vVar.m6098u();
            int c = vVar.m6120c();
            int i = 0;
            int i2 = 0;
            while (i < u2) {
                vVar.m6113f(1);
                int A = vVar.m6132A();
                int i3 = i2;
                for (int i4 = 0; i4 < A; i4++) {
                    int A2 = vVar.m6132A();
                    i3 += A2 + 4;
                    vVar.m6113f(A2);
                }
                i++;
                i2 = i3;
            }
            vVar.m6115e(c);
            byte[] bArr = new byte[i2];
            int i5 = 0;
            int i6 = 0;
            while (i5 < u2) {
                vVar.m6113f(1);
                int A3 = vVar.m6132A();
                for (int i7 = 0; i7 < A3; i7++) {
                    int A4 = vVar.m6132A();
                    System.arraycopy(NalUnitUtil.f16450a, 0, bArr, i6, NalUnitUtil.f16450a.length);
                    int length = i6 + NalUnitUtil.f16450a.length;
                    System.arraycopy(vVar.f16474a, vVar.m6120c(), bArr, length, A4);
                    i6 = length + A4;
                    vVar.m6113f(A4);
                }
                i5++;
                i6 = i6;
            }
            return new HevcConfig(i2 == 0 ? null : Collections.singletonList(bArr), u + 1);
        } catch (ArrayIndexOutOfBoundsException e) {
            throw new ParserException("Error parsing HEVC config", e);
        }
    }
}
