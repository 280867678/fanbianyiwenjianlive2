package d.l.c;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes.dex */
public class t8 extends w8 {

    /* renamed from: a  reason: collision with root package name */
    protected InputStream f10901a;

    /* renamed from: b  reason: collision with root package name */
    protected OutputStream f10902b;

    protected t8() {
        this.f10901a = null;
        this.f10902b = null;
    }

    public t8(OutputStream outputStream) {
        this.f10901a = null;
        this.f10902b = null;
        this.f10902b = outputStream;
    }

    @Override // d.l.c.w8
    /* renamed from: a */
    public int mo5959a(byte[] bArr, int i2, int i3) {
        InputStream inputStream = this.f10901a;
        if (inputStream != null) {
            try {
                int read = inputStream.read(bArr, i2, i3);
                if (read >= 0) {
                    return read;
                }
                throw new x8(4);
            } catch (IOException e2) {
                throw new x8(0, e2);
            }
        } else {
            throw new x8(1, "Cannot read from null inputStream");
        }
    }

    @Override // d.l.c.w8
    /* renamed from: a  reason: collision with other method in class */
    public void mo5959a(byte[] bArr, int i2, int i3) {
        OutputStream outputStream = this.f10902b;
        if (outputStream != null) {
            try {
                outputStream.write(bArr, i2, i3);
            } catch (IOException e2) {
                throw new x8(0, e2);
            }
        } else {
            throw new x8(1, "Cannot write to null outputStream");
        }
    }
}
