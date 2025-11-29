package org.xutils.http.body;

import android.text.TextUtils;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.xutils.common.Callback;
import org.xutils.common.util.IOUtil;
import org.xutils.http.ProgressHandler;

/* loaded from: classes2.dex */
public class InputStreamBody implements ProgressBody {
    private InputStream a;
    private String b;
    private final long c;
    private long d;
    private ProgressHandler e;

    public InputStreamBody(InputStream inputStream) {
        this(inputStream, null);
    }

    public static long getInputStreamLength(InputStream inputStream) {
        try {
            if ((inputStream instanceof FileInputStream) || (inputStream instanceof ByteArrayInputStream)) {
                return inputStream.available();
            }
            return -1L;
        } catch (Throwable unused) {
            return -1L;
        }
    }

    @Override // org.xutils.http.body.RequestBody
    public long getContentLength() {
        return this.c;
    }

    @Override // org.xutils.http.body.RequestBody
    public String getContentType() {
        return TextUtils.isEmpty(this.b) ? "application/octet-stream" : this.b;
    }

    @Override // org.xutils.http.body.RequestBody
    public void setContentType(String str) {
        this.b = str;
    }

    @Override // org.xutils.http.body.ProgressBody
    public void setProgressHandler(ProgressHandler progressHandler) {
        this.e = progressHandler;
    }

    @Override // org.xutils.http.body.RequestBody
    public void writeTo(OutputStream outputStream) throws IOException {
        ProgressHandler progressHandler = this.e;
        if (progressHandler == null || progressHandler.updateProgress(this.c, this.d, true)) {
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = this.a.read(bArr);
                    if (read != -1) {
                        outputStream.write(bArr, 0, read);
                        this.d += read;
                        if (this.e != null && !this.e.updateProgress(this.c, this.d, false)) {
                            throw new Callback.CancelledException("upload stopped!");
                        }
                    } else {
                        outputStream.flush();
                        if (this.e != null) {
                            this.e.updateProgress(this.c, this.c, true);
                        }
                        return;
                    }
                } finally {
                    IOUtil.closeQuietly(this.a);
                }
            }
        } else {
            throw new Callback.CancelledException("upload stopped!");
        }
    }

    public InputStreamBody(InputStream inputStream, String str) {
        this.d = 0L;
        this.a = inputStream;
        this.b = str;
        this.c = getInputStreamLength(inputStream);
    }
}
