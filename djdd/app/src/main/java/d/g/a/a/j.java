package d.g.a.a;

import android.content.Context;
import android.util.Log;
import com.heytap.mcssdk.n.d;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.Header;
import org.apache.http.HttpEntity;

/* compiled from: FileAsyncHttpResponseHandler.java */
/* loaded from: classes.dex */
public abstract class j extends c {
    private static final String p = "FileAsyncHttpResponseHandler";
    static final /* synthetic */ boolean q = false;
    protected final File o;

    public j(File file) {
        this.o = file;
    }

    protected File a(Context context) {
        try {
            return File.createTempFile("temp_", "_handled", context.getCacheDir());
        } catch (IOException e2) {
            Log.e(p, "Cannot create temporary file", e2);
            return null;
        }
    }

    public abstract void a(int i2, Header[] headerArr, File file);

    public abstract void a(int i2, Header[] headerArr, Throwable th, File file);

    @Override // d.g.a.a.c
    public final void b(int i2, Header[] headerArr, byte[] bArr, Throwable th) {
        a(i2, headerArr, th, l());
    }

    public boolean k() {
        return l() != null && l().delete();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public File l() {
        return this.o;
    }

    @Override // d.g.a.a.c
    public final void b(int i2, Header[] headerArr, byte[] bArr) {
        a(i2, headerArr, l());
    }

    public j(Context context) {
        this.o = a(context);
    }

    @Override // d.g.a.a.c
    protected byte[] a(HttpEntity httpEntity) throws IOException {
        if (httpEntity == null) {
            return null;
        }
        InputStream content = httpEntity.getContent();
        long contentLength = httpEntity.getContentLength();
        FileOutputStream fileOutputStream = new FileOutputStream(l());
        if (content == null) {
            return null;
        }
        try {
            byte[] bArr = new byte[d.MESSAGE_BASE];
            int i2 = 0;
            while (true) {
                int read = content.read(bArr);
                if (read == -1 || Thread.currentThread().isInterrupted()) {
                    break;
                }
                i2 += read;
                fileOutputStream.write(bArr, 0, read);
                a(i2, (int) contentLength);
            }
            return null;
        } finally {
            a.a(content);
            fileOutputStream.flush();
            a.a(fileOutputStream);
        }
    }
}
