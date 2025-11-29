package e.j.b.s.b0.g.e;

import com.google.zxing.NotFoundException;
import e.j.b.o.a;

/* compiled from: AI013x0x1xDecoder.java */
/* loaded from: classes.dex */
public final class e extends i {

    /* renamed from: c  reason: collision with root package name */
    public final String f11192c;

    /* renamed from: d  reason: collision with root package name */
    public final String f11193d;

    public e(a aVar, String str, String str2) {
        super(aVar);
        this.f11192c = str2;
        this.f11193d = str;
    }

    @Override // e.j.b.s.b0.g.e.i
    public int a(int i2) {
        return i2 % 100000;
    }

    @Override // e.j.b.s.b0.g.e.j
    public String c() throws NotFoundException {
        if (b().c() == 84) {
            StringBuilder sb = new StringBuilder();
            a(sb, 8);
            b(sb, 48, 20);
            d(sb, 68);
            return sb.toString();
        }
        throw NotFoundException.getNotFoundInstance();
    }

    public final void d(StringBuilder sb, int i2) {
        int a2 = a().a(i2, 16);
        if (a2 != 38400) {
            sb.append('(');
            sb.append(this.f11192c);
            sb.append(')');
            int i3 = a2 % 32;
            int i4 = a2 / 32;
            int i5 = (i4 % 12) + 1;
            int i6 = i4 / 12;
            if (i6 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i6);
            if (i5 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i5);
            if (i3 / 10 == 0) {
                sb.append('0');
            }
            sb.append(i3);
        }
    }

    @Override // e.j.b.s.b0.g.e.i
    public void c(StringBuilder sb, int i2) {
        sb.append('(');
        sb.append(this.f11193d);
        sb.append(i2 / 100000);
        sb.append(')');
    }
}
