package com.gg.ssp.net.x.d.c;

import android.text.TextUtils;
import com.amazonaws.services.s3.util.Mimetypes;
import com.gg.ssp.net.x.a.b.f;
import com.gg.ssp.net.x.a.d;
import com.gg.ssp.net.x.d.l;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: InputStreamBody */
public class b implements e {
    private InputStream a;
    private String b;
    private final long c;
    private long d;
    private l e;

    public b(InputStream inputStream) {
        this(inputStream, null);
    }

    public b(InputStream inputStream, String str) {
        this.d = 0;
        this.a = inputStream;
        this.b = str;
        this.c = a(inputStream);
    }

    @Override // com.gg.ssp.net.x.d.c.e
    public void a(l lVar) {
        this.e = lVar;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public long b() {
        return this.c;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public void a(String str) {
        this.b = str;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public String a() {
        return TextUtils.isEmpty(this.b) ? Mimetypes.MIMETYPE_OCTET_STREAM : this.b;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public void a(OutputStream outputStream) {
        l lVar = this.e;
        if (lVar == null || lVar.a(this.c, this.d, true)) {
            byte[] bArr = new byte[4096];
            while (true) {
                try {
                    int read = this.a.read(bArr);
                    if (read != -1) {
                        outputStream.write(bArr, 0, read);
                        this.d += (long) read;
                        if (this.e != null) {
                            if (!this.e.a(this.c, this.d, false)) {
                                throw new d("upload stopped!");
                            }
                        }
                    } else {
                        outputStream.flush();
                        if (this.e != null) {
                            this.e.a(this.c, this.d, true);
                        }
                        return;
                    }
                } finally {
                    com.gg.ssp.net.x.a.b.d.a((Closeable) this.a);
                }
            }
        } else {
            throw new d("upload stopped!");
        }
    }

    public static long a(InputStream inputStream) {
        try {
            if ((inputStream instanceof FileInputStream) || (inputStream instanceof ByteArrayInputStream)) {
                return (long) inputStream.available();
            }
            return -1;
        } catch (Throwable th) {
            f.c(th.getMessage(), th);
            return -1;
        }
    }
}
