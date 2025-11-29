package d.g.a.a;

import android.util.Log;
import com.heytap.mcssdk.n.d;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SimpleMultipartEntity.java */
/* loaded from: classes.dex */
public class y implements HttpEntity {

    /* renamed from: j  reason: collision with root package name */
    private static final String f9516j = "SimpleMultipartEntity";

    /* renamed from: k  reason: collision with root package name */
    private static final String f9517k = "\r\n";
    private static final byte[] l = f9517k.getBytes();
    private static final byte[] m = "Content-Transfer-Encoding: binary\r\n".getBytes();
    private static final char[] n = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();

    /* renamed from: a  reason: collision with root package name */
    private final String f9518a;

    /* renamed from: b  reason: collision with root package name */
    private final byte[] f9519b;

    /* renamed from: c  reason: collision with root package name */
    private final byte[] f9520c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f9521d;

    /* renamed from: e  reason: collision with root package name */
    private final List<a> f9522e = new ArrayList();

    /* renamed from: f  reason: collision with root package name */
    private final ByteArrayOutputStream f9523f = new ByteArrayOutputStream();

    /* renamed from: g  reason: collision with root package name */
    private final u f9524g;

    /* renamed from: h  reason: collision with root package name */
    private int f9525h;

    /* renamed from: i  reason: collision with root package name */
    private int f9526i;

    public y(u uVar) {
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i2 = 0; i2 < 30; i2++) {
            char[] cArr = n;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        this.f9518a = sb.toString();
        this.f9519b = ("--" + this.f9518a + f9517k).getBytes();
        this.f9520c = ("--" + this.f9518a + "--" + f9517k).getBytes();
        this.f9524g = uVar;
    }

    private String c(String str) {
        return str == null ? t.APPLICATION_OCTET_STREAM : str;
    }

    public void consumeContent() throws IOException, UnsupportedOperationException {
        if (isStreaming()) {
            throw new UnsupportedOperationException("Streaming entity does not implement #consumeContent()");
        }
    }

    public InputStream getContent() throws IOException, UnsupportedOperationException {
        throw new UnsupportedOperationException("getContent() is not supported. Use writeTo() instead.");
    }

    public Header getContentEncoding() {
        return null;
    }

    public long getContentLength() {
        long size = this.f9523f.size();
        for (a aVar : this.f9522e) {
            long a2 = aVar.a();
            if (a2 < 0) {
                return -1L;
            }
            size += a2;
        }
        return size + this.f9520c.length;
    }

    public Header getContentType() {
        return new BasicHeader("Content-Type", "multipart/form-data; boundary=" + this.f9518a);
    }

    public boolean isChunked() {
        return false;
    }

    public boolean isRepeatable() {
        return this.f9521d;
    }

    public boolean isStreaming() {
        return false;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        this.f9525h = 0;
        this.f9526i = (int) getContentLength();
        this.f9523f.writeTo(outputStream);
        a(this.f9523f.size());
        for (a aVar : this.f9522e) {
            aVar.a(outputStream);
        }
        outputStream.write(this.f9520c);
        a(this.f9520c.length);
    }

    public void b(String str, String str2, String str3) {
        if (str3 == null) {
            str3 = "UTF-8";
        }
        a(str, str2, "text/plain; charset=" + str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] b(String str) {
        return ("Content-Type: " + c(str) + f9517k).getBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public byte[] b(String str, String str2) {
        return ("Content-Disposition: form-data; name=\"" + str + "\"; filename=\"" + str2 + "\"" + f9517k).getBytes();
    }

    public void a(String str, String str2, String str3) {
        try {
            this.f9523f.write(this.f9519b);
            this.f9523f.write(a(str));
            this.f9523f.write(b(str3));
            this.f9523f.write(l);
            this.f9523f.write(str2.getBytes());
            this.f9523f.write(l);
        } catch (IOException e2) {
            Log.e(f9516j, "addPart ByteArrayOutputStream exception", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: SimpleMultipartEntity.java */
    /* loaded from: classes.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public File f9527a;

        /* renamed from: b  reason: collision with root package name */
        public byte[] f9528b;

        public a(String str, File file, String str2) {
            this.f9528b = a(str, file.getName(), str2);
            this.f9527a = file;
        }

        private byte[] a(String str, String str2, String str3) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(y.this.f9519b);
                byteArrayOutputStream.write(y.this.b(str, str2));
                byteArrayOutputStream.write(y.this.b(str3));
                byteArrayOutputStream.write(y.m);
                byteArrayOutputStream.write(y.l);
            } catch (IOException e2) {
                Log.e(y.f9516j, "createHeader ByteArrayOutputStream exception", e2);
            }
            return byteArrayOutputStream.toByteArray();
        }

        public long a() {
            return this.f9528b.length + this.f9527a.length() + y.l.length;
        }

        public void a(OutputStream outputStream) throws IOException {
            outputStream.write(this.f9528b);
            y.this.a(this.f9528b.length);
            FileInputStream fileInputStream = new FileInputStream(this.f9527a);
            byte[] bArr = new byte[d.MESSAGE_BASE];
            while (true) {
                int read = fileInputStream.read(bArr);
                if (read != -1) {
                    outputStream.write(bArr, 0, read);
                    y.this.a(read);
                } else {
                    outputStream.write(y.l);
                    y.this.a(y.l.length);
                    outputStream.flush();
                    d.g.a.a.a.a(fileInputStream);
                    return;
                }
            }
        }
    }

    public void a(String str, String str2) {
        b(str, str2, null);
    }

    public void a(String str, File file) {
        a(str, file, (String) null);
    }

    public void a(String str, File file, String str2) {
        this.f9522e.add(new a(str, file, c(str2)));
    }

    public void a(String str, String str2, InputStream inputStream, String str3) throws IOException {
        this.f9523f.write(this.f9519b);
        this.f9523f.write(b(str, str2));
        this.f9523f.write(b(str3));
        this.f9523f.write(m);
        this.f9523f.write(l);
        byte[] bArr = new byte[d.MESSAGE_BASE];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                this.f9523f.write(bArr, 0, read);
            } else {
                this.f9523f.write(l);
                this.f9523f.flush();
                d.g.a.a.a.a(this.f9523f);
                return;
            }
        }
    }

    private byte[] a(String str) {
        return ("Content-Disposition: form-data; name=\"" + str + "\"" + f9517k).getBytes();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2) {
        this.f9525h += i2;
        this.f9524g.a(this.f9525h, this.f9526i);
    }

    public void a(boolean z) {
        this.f9521d = z;
    }
}
