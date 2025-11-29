package d.g.a.a;

import android.util.Log;
import java.io.UnsupportedEncodingException;
import org.apache.http.Header;

/* compiled from: FileUploadResponseHandler.java */
/* loaded from: classes.dex */
public abstract class k extends c {
    private static final String o = "FileUploadResponseHandler";

    public k() {
        this("UTF-8");
    }

    public static String a(byte[] bArr, String str) {
        if (bArr == null) {
            return null;
        }
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException e2) {
            Log.e(o, "Encoding response into string failed", e2);
            return null;
        }
    }

    public abstract void a(int i2, Header[] headerArr, String str);

    public abstract void a(int i2, Header[] headerArr, String str, Throwable th);

    @Override // d.g.a.a.c
    public abstract void b(int i2, int i3);

    @Override // d.g.a.a.c
    public void b(int i2, Header[] headerArr, byte[] bArr) {
        a(i2, headerArr, a(bArr, g()));
    }

    public k(String str) {
        a(str);
    }

    @Override // d.g.a.a.c
    public void b(int i2, Header[] headerArr, byte[] bArr, Throwable th) {
        a(i2, headerArr, a(bArr, g()), th);
    }
}
