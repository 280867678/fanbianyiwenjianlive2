package d.l.c;

import java.io.IOException;

/* loaded from: classes.dex */
public abstract class e3 {
    /* renamed from: a */
    public abstract int mo5798a();

    public abstract e3 a(b0 b0Var);

    public e3 a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    public e3 a(byte[] bArr, int i2, int i3) {
        try {
            b0 a2 = b0.a(bArr, i2, i3);
            a(a2);
            a2.m5624a(0);
            return this;
        } catch (d2 e2) {
            throw e2;
        } catch (IOException unused) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).");
        }
    }

    public abstract void a(c1 c1Var);

    /* renamed from: a  reason: collision with other method in class */
    public void m5685a(byte[] bArr, int i2, int i3) {
        try {
            c1 a2 = c1.a(bArr, i2, i3);
            a(a2);
            a2.b();
        } catch (IOException unused) {
            throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean a(b0 b0Var, int i2) {
        return b0Var.m5626a(i2);
    }

    /* renamed from: a  reason: collision with other method in class */
    public byte[] m5686a() {
        byte[] bArr = new byte[mo5800b()];
        m5685a(bArr, 0, bArr.length);
        return bArr;
    }

    /* renamed from: b */
    public abstract int mo5800b();
}
