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

/* loaded from: classes.dex */
public class InputStreamBody implements ProgressBody {

    /* renamed from: a */
    private InputStream f66946a;

    /* renamed from: b */
    private String f66947b;

    /* renamed from: c */
    private final long f66948c;

    /* renamed from: d */
    private long f66949d;

    /* renamed from: e */
    private ProgressHandler f66950e;

    public InputStreamBody(InputStream inputStream) {
        this(inputStream, null);
    }

    public InputStreamBody(InputStream inputStream, String str) {
        this.f66949d = 0L;
        this.f66946a = inputStream;
        this.f66947b = str;
        this.f66948c = getInputStreamLength(inputStream);
    }

    @Override // org.xutils.http.body.ProgressBody
    public void setProgressHandler(ProgressHandler progressHandler) {
        this.f66950e = progressHandler;
    }

    @Override // org.xutils.http.body.RequestBody
    public long getContentLength() {
        return this.f66948c;
    }

    @Override // org.xutils.http.body.RequestBody
    public void setContentType(String str) {
        this.f66947b = str;
    }

    @Override // org.xutils.http.body.RequestBody
    public String getContentType() {
        return TextUtils.isEmpty(this.f66947b) ? "application/octet-stream" : this.f66947b;
    }

    @Override // org.xutils.http.body.RequestBody
    public void writeTo(OutputStream outputStream) throws IOException {
        ProgressHandler progressHandler = this.f66950e;
        if (progressHandler == null || progressHandler.updateProgress(this.f66948c, this.f66949d, true)) {
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = this.f66946a.read(bArr);
                    if (read != -1) {
                        outputStream.write(bArr, 0, read);
                        this.f66949d += read;
                        if (this.f66950e != null && !this.f66950e.updateProgress(this.f66948c, this.f66949d, false)) {
                            throw new Callback.CancelledException("upload stopped!");
                        }
                    } else {
                        outputStream.flush();
                        if (this.f66950e != null) {
                            this.f66950e.updateProgress(this.f66948c, this.f66948c, true);
                        }
                        return;
                    }
                } finally {
                    IOUtil.closeQuietly(this.f66946a);
                }
            }
        } else {
            throw new Callback.CancelledException("upload stopped!");
        }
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
}
