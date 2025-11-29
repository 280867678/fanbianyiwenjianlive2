package org.xutils.http.body;

import android.text.TextUtils;
import com.alipay.sdk.util.C2794j;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.xutils.common.Callback;
import org.xutils.common.util.KeyValue;
import org.xutils.http.ProgressHandler;

/* loaded from: classes.dex */
public class MultipartBody implements ProgressBody {

    /* renamed from: a */
    private static byte[] f66951a = "--------7da3d81520810".getBytes();

    /* renamed from: b */
    private static byte[] f66952b = "\r\n".getBytes();

    /* renamed from: c */
    private static byte[] f66953c = "--".getBytes();

    /* renamed from: d */
    private byte[] f66954d;

    /* renamed from: e */
    private String f66955e;

    /* renamed from: f */
    private String f66956f;

    /* renamed from: g */
    private List<KeyValue> f66957g;

    /* renamed from: h */
    private long f66958h;

    /* renamed from: i */
    private long f66959i = 0;

    /* renamed from: j */
    private ProgressHandler f66960j;

    public MultipartBody(List<KeyValue> list, String str) {
        this.f66956f = "UTF-8";
        this.f66958h = 0L;
        if (!TextUtils.isEmpty(str)) {
            this.f66956f = str;
        }
        this.f66957g = list;
        m914a();
        C21596a aVar = new C21596a();
        try {
            writeTo(aVar);
            this.f66958h = aVar.f66961a.get();
        } catch (IOException unused) {
            this.f66958h = -1L;
        }
    }

    @Override // org.xutils.http.body.ProgressBody
    public void setProgressHandler(ProgressHandler progressHandler) {
        this.f66960j = progressHandler;
    }

    /* renamed from: a */
    private void m914a() {
        String hexString = Double.toHexString(Math.random() * 65535.0d);
        this.f66954d = hexString.getBytes();
        this.f66955e = "multipart/form-data; boundary=" + new String(f66951a) + hexString;
    }

    @Override // org.xutils.http.body.RequestBody
    public long getContentLength() {
        return this.f66958h;
    }

    @Override // org.xutils.http.body.RequestBody
    public void setContentType(String str) {
        int indexOf = this.f66955e.indexOf(C2794j.f5764b);
        this.f66955e = "multipart/" + str + this.f66955e.substring(indexOf);
    }

    @Override // org.xutils.http.body.RequestBody
    public String getContentType() {
        return this.f66955e;
    }

    @Override // org.xutils.http.body.RequestBody
    public void writeTo(OutputStream outputStream) throws IOException {
        ProgressHandler progressHandler = this.f66960j;
        if (progressHandler == null || progressHandler.updateProgress(this.f66958h, this.f66959i, true)) {
            for (KeyValue keyValue : this.f66957g) {
                String str = keyValue.key;
                Object obj = keyValue.value;
                if (!TextUtils.isEmpty(str) && obj != null) {
                    m911a(outputStream, str, obj);
                }
            }
            byte[] bArr = f66953c;
            m910a(outputStream, bArr, f66951a, this.f66954d, bArr);
            outputStream.flush();
            ProgressHandler progressHandler2 = this.f66960j;
            if (progressHandler2 != null) {
                long j = this.f66958h;
                progressHandler2.updateProgress(j, j, true);
                return;
            }
            return;
        }
        throw new Callback.CancelledException("upload stopped!");
    }

    /* renamed from: a */
    private void m911a(OutputStream outputStream, String str, Object obj) throws IOException {
        String str2;
        String str3;
        byte[] bArr;
        m910a(outputStream, f66953c, f66951a, this.f66954d);
        if (obj instanceof BodyItemWrapper) {
            BodyItemWrapper bodyItemWrapper = (BodyItemWrapper) obj;
            Object value = bodyItemWrapper.getValue();
            str2 = bodyItemWrapper.getFileName();
            str3 = bodyItemWrapper.getContentType();
            obj = value;
        } else {
            str2 = "";
            str3 = null;
        }
        if (obj instanceof File) {
            File file = (File) obj;
            if (TextUtils.isEmpty(str2)) {
                str2 = file.getName();
            }
            if (TextUtils.isEmpty(str3)) {
                str3 = FileBody.getFileContentType(file);
            }
            m910a(outputStream, m908a(str, str2, this.f66956f));
            m910a(outputStream, m909a(obj, str3, this.f66956f));
            m910a(outputStream, new byte[0]);
            m913a(outputStream, file);
            m910a(outputStream, new byte[0]);
            return;
        }
        m910a(outputStream, m908a(str, str2, this.f66956f));
        m910a(outputStream, m909a(obj, str3, this.f66956f));
        m910a(outputStream, new byte[0]);
        if (obj instanceof InputStream) {
            m912a(outputStream, (InputStream) obj);
            m910a(outputStream, new byte[0]);
            return;
        }
        if (obj instanceof byte[]) {
            bArr = (byte[]) obj;
        } else {
            bArr = String.valueOf(obj).getBytes(this.f66956f);
        }
        m910a(outputStream, bArr);
        this.f66959i += bArr.length;
        ProgressHandler progressHandler = this.f66960j;
        if (progressHandler != null && !progressHandler.updateProgress(this.f66958h, this.f66959i, false)) {
            throw new Callback.CancelledException("upload stopped!");
        }
    }

    /* renamed from: a */
    private void m910a(OutputStream outputStream, byte[]... bArr) throws IOException {
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                outputStream.write(bArr2);
            }
        }
        outputStream.write(f66952b);
    }

    /* renamed from: a */
    private void m913a(OutputStream outputStream, File file) throws IOException {
        if (outputStream instanceof C21596a) {
            ((C21596a) outputStream).m907a(file);
        } else {
            m912a(outputStream, new FileInputStream(file));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0037, code lost:
        throw new org.xutils.common.Callback.CancelledException("upload stopped!");
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m912a(java.io.OutputStream r9, java.io.InputStream r10) throws java.io.IOException {
        /*
            r8 = this;
            boolean r0 = r9 instanceof org.xutils.http.body.MultipartBody.C21596a
            if (r0 == 0) goto La
            org.xutils.http.body.MultipartBody$a r9 = (org.xutils.http.body.MultipartBody.C21596a) r9
            r9.m906a(r10)
            goto L3b
        La:
            r0 = 1024(0x400, float:1.435E-42)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L3c
        Le:
            int r1 = r10.read(r0)     // Catch: java.lang.Throwable -> L3c
            if (r1 < 0) goto L38
            r2 = 0
            r9.write(r0, r2, r1)     // Catch: java.lang.Throwable -> L3c
            long r2 = r8.f66959i     // Catch: java.lang.Throwable -> L3c
            long r4 = (long) r1     // Catch: java.lang.Throwable -> L3c
            long r2 = r2 + r4
            r8.f66959i = r2     // Catch: java.lang.Throwable -> L3c
            org.xutils.http.ProgressHandler r1 = r8.f66960j     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto Le
            org.xutils.http.ProgressHandler r2 = r8.f66960j     // Catch: java.lang.Throwable -> L3c
            long r3 = r8.f66958h     // Catch: java.lang.Throwable -> L3c
            long r5 = r8.f66959i     // Catch: java.lang.Throwable -> L3c
            r7 = 0
            boolean r1 = r2.updateProgress(r3, r5, r7)     // Catch: java.lang.Throwable -> L3c
            if (r1 == 0) goto L30
            goto Le
        L30:
            org.xutils.common.Callback$CancelledException r9 = new org.xutils.common.Callback$CancelledException     // Catch: java.lang.Throwable -> L3c
            java.lang.String r0 = "upload stopped!"
            r9.<init>(r0)     // Catch: java.lang.Throwable -> L3c
            throw r9     // Catch: java.lang.Throwable -> L3c
        L38:
            org.xutils.common.util.IOUtil.closeQuietly(r10)
        L3b:
            return
        L3c:
            r9 = move-exception
            org.xutils.common.util.IOUtil.closeQuietly(r10)
            goto L42
        L41:
            throw r9
        L42:
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: org.xutils.http.body.MultipartBody.m912a(java.io.OutputStream, java.io.InputStream):void");
    }

    /* renamed from: a */
    private static byte[] m908a(String str, String str2, String str3) throws UnsupportedEncodingException {
        StringBuilder sb = new StringBuilder("Content-Disposition: form-data");
        sb.append("; name=\"");
        sb.append(str.replace("\"", "\\\""));
        sb.append("\"");
        if (!TextUtils.isEmpty(str2)) {
            sb.append("; filename=\"");
            sb.append(str2.replace("\"", "\\\""));
            sb.append("\"");
        }
        return sb.toString().getBytes(str3);
    }

    /* renamed from: a */
    private static byte[] m909a(Object obj, String str, String str2) throws UnsupportedEncodingException {
        String str3;
        StringBuilder sb = new StringBuilder("Content-Type: ");
        if (!TextUtils.isEmpty(str)) {
            str3 = str.replaceFirst("\\/jpg$", "/jpeg");
        } else if (obj instanceof String) {
            str3 = "text/plain; charset=" + str2;
        } else {
            str3 = "application/octet-stream";
        }
        sb.append(str3);
        return sb.toString().getBytes(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.xutils.http.body.MultipartBody$a */
    /* loaded from: classes.dex */
    public class C21596a extends OutputStream {

        /* renamed from: a */
        final AtomicLong f66961a = new AtomicLong(0);

        public C21596a() {
        }

        /* renamed from: a */
        public void m907a(File file) {
            if (this.f66961a.get() != -1) {
                this.f66961a.addAndGet(file.length());
            }
        }

        /* renamed from: a */
        public void m906a(InputStream inputStream) {
            if (this.f66961a.get() != -1) {
                long inputStreamLength = InputStreamBody.getInputStreamLength(inputStream);
                if (inputStreamLength > 0) {
                    this.f66961a.addAndGet(inputStreamLength);
                } else {
                    this.f66961a.set(-1L);
                }
            }
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            if (this.f66961a.get() != -1) {
                this.f66961a.incrementAndGet();
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            if (this.f66961a.get() != -1) {
                this.f66961a.addAndGet(bArr.length);
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            if (this.f66961a.get() != -1) {
                this.f66961a.addAndGet(i2);
            }
        }
    }
}
