package e.j.a.a.x0;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ParserException;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import java.util.Collections;
import java.util.List;

/* compiled from: HevcConfig.java */
/* loaded from: classes.dex */
public final class i {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    public final List<byte[]> f10939a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10940b;

    public i(@Nullable List<byte[]> list, int i2) {
        this.f10939a = list;
        this.f10940b = i2;
    }

    public static i a(v vVar) throws ParserException {
        try {
            vVar.f(21);
            int u = vVar.u() & 3;
            int u2 = vVar.u();
            int c2 = vVar.c();
            int i2 = 0;
            int i3 = 0;
            while (i2 < u2) {
                vVar.f(1);
                int A = vVar.A();
                int i4 = i3;
                for (int i5 = 0; i5 < A; i5++) {
                    int A2 = vVar.A();
                    i4 += A2 + 4;
                    vVar.f(A2);
                }
                i2++;
                i3 = i4;
            }
            vVar.e(c2);
            byte[] bArr = new byte[i3];
            int i6 = 0;
            int i7 = 0;
            while (i6 < u2) {
                vVar.f(1);
                int A3 = vVar.A();
                for (int i8 = 0; i8 < A3; i8++) {
                    int A4 = vVar.A();
                    System.arraycopy(s.f10886a, 0, bArr, i7, s.f10886a.length);
                    int length = i7 + s.f10886a.length;
                    System.arraycopy(vVar.f10906a, vVar.c(), bArr, length, A4);
                    i7 = length + A4;
                    vVar.f(A4);
                }
                i6++;
                i7 = i7;
            }
            return new i(i3 == 0 ? null : Collections.singletonList(bArr), u + 1);
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new ParserException("Error parsing HEVC config", e2);
        }
    }
}
