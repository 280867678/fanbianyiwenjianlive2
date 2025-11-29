package p063c.p118i.p195d.p215z.p218e;

import java.lang.reflect.Array;
import java.util.Arrays;

/* renamed from: c.i.d.z.e.b */
/* loaded from: classes.dex */
public final class C3077b {

    /* renamed from: a */
    private final byte[][] f12830a;

    /* renamed from: b */
    private final int f12831b;

    /* renamed from: c */
    private final int f12832c;

    public C3077b(int i, int i2) {
        this.f12830a = (byte[][]) Array.newInstance(byte.class, i2, i);
        this.f12831b = i;
        this.f12832c = i2;
    }

    /* renamed from: a */
    public void mo10495a(byte b) {
        for (byte[] bArr : this.f12830a) {
            Arrays.fill(bArr, b);
        }
    }

    /* renamed from: b */
    public byte mo10496b(int i, int i2) {
        return this.f12830a[i2][i];
    }

    /* renamed from: c */
    public byte[][] mo10497c() {
        return this.f12830a;
    }

    /* renamed from: d */
    public int mo10498d() {
        return this.f12832c;
    }

    /* renamed from: e */
    public int mo10499e() {
        return this.f12831b;
    }

    /* renamed from: f */
    public void mo10500f(int i, int i2, int i3) {
        this.f12830a[i2][i] = (byte) i3;
    }

    /* renamed from: g */
    public void mo10501g(int i, int i2, boolean z) {
        this.f12830a[i2][i] = z ? (byte) 1 : (byte) 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder((this.f12831b * 2 * this.f12832c) + 2);
        for (int i = 0; i < this.f12832c; i++) {
            byte[] bArr = this.f12830a[i];
            for (int i2 = 0; i2 < this.f12831b; i2++) {
                byte b = bArr[i2];
                sb.append(b != 0 ? b != 1 ? "  " : " 1" : " 0");
            }
            sb.append('\n');
        }
        return sb.toString();
    }
}
