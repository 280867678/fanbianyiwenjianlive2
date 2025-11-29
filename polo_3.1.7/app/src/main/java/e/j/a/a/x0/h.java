package e.j.a.a.x0;

import com.google.android.exoplayer2.ParserException;
import e.j.a.a.w0.s;
import e.j.a.a.w0.v;
import java.util.ArrayList;
import java.util.List;

/* compiled from: AvcConfig.java */
/* loaded from: classes.dex */
public final class h {

    /* renamed from: a  reason: collision with root package name */
    public final List<byte[]> f10934a;

    /* renamed from: b  reason: collision with root package name */
    public final int f10935b;

    /* renamed from: c  reason: collision with root package name */
    public final int f10936c;

    /* renamed from: d  reason: collision with root package name */
    public final int f10937d;

    /* renamed from: e  reason: collision with root package name */
    public final float f10938e;

    public h(List<byte[]> list, int i2, int i3, int i4, float f2) {
        this.f10934a = list;
        this.f10935b = i2;
        this.f10936c = i3;
        this.f10937d = i4;
        this.f10938e = f2;
    }

    public static byte[] a(v vVar) {
        int A = vVar.A();
        int c2 = vVar.c();
        vVar.f(A);
        return e.j.a.a.w0.h.a(vVar.f10906a, c2, A);
    }

    public static h b(v vVar) throws ParserException {
        float f2;
        int i2;
        int i3;
        try {
            vVar.f(4);
            int u = (vVar.u() & 3) + 1;
            if (u != 3) {
                ArrayList arrayList = new ArrayList();
                int u2 = vVar.u() & 31;
                for (int i4 = 0; i4 < u2; i4++) {
                    arrayList.add(a(vVar));
                }
                int u3 = vVar.u();
                for (int i5 = 0; i5 < u3; i5++) {
                    arrayList.add(a(vVar));
                }
                if (u2 > 0) {
                    s.b c2 = s.c((byte[]) arrayList.get(0), u, ((byte[]) arrayList.get(0)).length);
                    int i6 = c2.f10897e;
                    int i7 = c2.f10898f;
                    f2 = c2.f10899g;
                    i3 = i6;
                    i2 = i7;
                } else {
                    i3 = -1;
                    i2 = -1;
                    f2 = 1.0f;
                }
                return new h(arrayList, u, i3, i2, f2);
            }
            throw new IllegalStateException();
        } catch (ArrayIndexOutOfBoundsException e2) {
            throw new ParserException("Error parsing AVC config", e2);
        }
    }
}
