package javax.servlet.http;

import java.io.IOException;
import java.util.ResourceBundle;
import javax.servlet.ServletOutputStream;

/* renamed from: javax.servlet.http.a */
/* loaded from: classes.dex */
class C18636a extends ServletOutputStream {

    /* renamed from: a */
    private static final String f59403a = "javax.servlet.http.LocalStrings";

    /* renamed from: b */
    private static ResourceBundle f59404b = ResourceBundle.getBundle(f59403a);

    /* renamed from: c */
    private int f59405c = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public int m14897b() {
        return this.f59405c;
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        this.f59405c++;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws IOException {
        if (i2 >= 0) {
            this.f59405c += i2;
            return;
        }
        throw new IOException(f59404b.getString("err.io.negativelength"));
    }
}
