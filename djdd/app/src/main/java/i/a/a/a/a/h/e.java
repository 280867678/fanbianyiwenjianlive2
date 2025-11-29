package i.a.a.a.a.h;

import com.heytap.mcssdk.n.d;
import d.g.a.a.t;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: FileBody.java */
/* loaded from: classes.dex */
public class e extends a {

    /* renamed from: d  reason: collision with root package name */
    private final File f12583d;

    /* renamed from: e  reason: collision with root package name */
    private final String f12584e;

    /* renamed from: f  reason: collision with root package name */
    private final String f12585f;

    public e(File file, String str, String str2, String str3) {
        super(str2);
        if (file != null) {
            this.f12583d = file;
            if (str != null) {
                this.f12584e = str;
            } else {
                this.f12584e = file.getName();
            }
            this.f12585f = str3;
            return;
        }
        throw new IllegalArgumentException("File may not be null");
    }

    @Override // i.a.a.a.a.h.d
    public String a() {
        return i.a.a.a.a.e.ENC_BINARY;
    }

    @Deprecated
    public void a(OutputStream outputStream, int i2) throws IOException {
        writeTo(outputStream);
    }

    @Override // i.a.a.a.a.h.d
    public String b() {
        return this.f12585f;
    }

    @Override // i.a.a.a.a.h.c
    public String e() {
        return this.f12584e;
    }

    public File f() {
        return this.f12583d;
    }

    public InputStream g() throws IOException {
        return new FileInputStream(this.f12583d);
    }

    @Override // i.a.a.a.a.h.d
    public long getContentLength() {
        return this.f12583d.length();
    }

    @Override // i.a.a.a.a.h.c
    public void writeTo(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            FileInputStream fileInputStream = new FileInputStream(this.f12583d);
            try {
                byte[] bArr = new byte[d.MESSAGE_BASE];
                while (true) {
                    int read = fileInputStream.read(bArr);
                    if (read != -1) {
                        outputStream.write(bArr, 0, read);
                    } else {
                        outputStream.flush();
                        return;
                    }
                }
            } finally {
                fileInputStream.close();
            }
        } else {
            throw new IllegalArgumentException("Output stream may not be null");
        }
    }

    public e(File file, String str, String str2) {
        this(file, null, str, str2);
    }

    public e(File file, String str) {
        this(file, str, null);
    }

    public e(File file) {
        this(file, t.APPLICATION_OCTET_STREAM);
    }
}
