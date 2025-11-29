package d.l.c;

import java.io.ByteArrayOutputStream;

/* loaded from: classes.dex */
public class d8 extends ByteArrayOutputStream {
    public d8() {
    }

    public d8(int i2) {
        super(i2);
    }

    public int z() {
        return ((ByteArrayOutputStream) this).count;
    }

    /* renamed from: z  reason: collision with other method in class */
    public byte[] m5683z() {
        return ((ByteArrayOutputStream) this).buf;
    }
}
