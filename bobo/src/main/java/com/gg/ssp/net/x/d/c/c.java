package com.gg.ssp.net.x.d.c;

import android.text.TextUtils;
import com.amazonaws.services.s3.util.Mimetypes;
import com.gg.ssp.net.x.a.b.e;
import com.gg.ssp.net.x.a.d;
import com.gg.ssp.net.x.d.l;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;

/* compiled from: MultipartBody */
public class c implements e {
    private static byte[] a = "--------7da3d81520810".getBytes();
    private static byte[] b = "\r\n".getBytes();
    private static byte[] c = "--".getBytes();
    private byte[] d;
    private String e;
    private String f = "UTF-8";
    private List<e> g;
    private long h = 0;
    private long i = 0;
    private l j;

    public c(List<e> list, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f = str;
        }
        this.g = list;
        c();
        d dVar = new d(this);
        try {
            a(dVar);
            this.h = dVar.a.get();
        } catch (IOException unused) {
            this.h = -1;
        }
    }

    @Override // com.gg.ssp.net.x.d.c.e
    public void a(l lVar) {
        this.j = lVar;
    }

    private void c() {
        String hexString = Double.toHexString(Math.random() * 65535.0d);
        this.d = hexString.getBytes();
        this.e = "multipart/form-data; boundary=" + new String(a) + hexString;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public long b() {
        return this.h;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public void a(String str) {
        if (!TextUtils.isEmpty(str)) {
            int indexOf = this.e.indexOf(";");
            this.e = "multipart/" + str + this.e.substring(indexOf);
        }
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public String a() {
        return this.e;
    }

    @Override // com.gg.ssp.net.x.d.c.f
    public void a(OutputStream outputStream) {
        l lVar = this.j;
        if (lVar == null || lVar.a(this.h, this.i, true)) {
            for (e eVar : this.g) {
                a(outputStream, eVar);
            }
            byte[] bArr = c;
            a(outputStream, bArr, a, this.d, bArr);
            outputStream.flush();
            l lVar2 = this.j;
            if (lVar2 != null) {
                lVar2.a(this.h, this.i, true);
                return;
            }
            return;
        }
        throw new d("upload stopped!");
    }

    private void a(OutputStream outputStream, e eVar) {
        String str;
        byte[] bArr;
        String str2 = eVar.a;
        Object obj = eVar.b;
        if (!TextUtils.isEmpty(str2) && obj != null) {
            a(outputStream, c, a, this.d);
            String str3 = null;
            if (eVar instanceof com.gg.ssp.net.x.d.c) {
                com.gg.ssp.net.x.d.c cVar = (com.gg.ssp.net.x.d.c) eVar;
                str = cVar.c;
                str3 = cVar.d;
            } else {
                str = "";
            }
            if (obj instanceof File) {
                File file = (File) obj;
                if (TextUtils.isEmpty(str)) {
                    str = file.getName();
                }
                if (TextUtils.isEmpty(str3)) {
                    str3 = a.a(file);
                }
                a(outputStream, a(str2, str, this.f));
                a(outputStream, a(obj, str3, this.f));
                a(outputStream, new byte[0][]);
                a(outputStream, file);
                a(outputStream, new byte[0][]);
                return;
            }
            a(outputStream, a(str2, str, this.f));
            a(outputStream, a(obj, str3, this.f));
            a(outputStream, new byte[0][]);
            if (obj instanceof InputStream) {
                a(outputStream, (InputStream) obj);
                a(outputStream, new byte[0][]);
                return;
            }
            if (obj instanceof byte[]) {
                bArr = (byte[]) obj;
            } else {
                bArr = eVar.a().getBytes(this.f);
            }
            a(outputStream, bArr);
            this.i += (long) bArr.length;
            l lVar = this.j;
            if (lVar != null && !lVar.a(this.h, this.i, false)) {
                throw new d("upload stopped!");
            }
        }
    }

    private void a(OutputStream outputStream, byte[]... bArr) {
        if (bArr != null) {
            for (byte[] bArr2 : bArr) {
                outputStream.write(bArr2);
            }
        }
        outputStream.write(b);
    }

    private void a(OutputStream outputStream, File file) {
        if (outputStream instanceof d) {
            ((d) outputStream).a(file);
        } else {
            a(outputStream, new FileInputStream(file));
        }
    }

    private void a(OutputStream outputStream, InputStream inputStream) {
        if (outputStream instanceof d) {
            ((d) outputStream).a(inputStream);
            return;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = inputStream.read(bArr);
                if (read >= 0) {
                    outputStream.write(bArr, 0, read);
                    this.i += (long) read;
                    if (this.j != null) {
                        if (!this.j.a(this.h, this.i, false)) {
                            throw new d("upload stopped!");
                        }
                    }
                } else {
                    return;
                }
            }
        } finally {
            com.gg.ssp.net.x.a.b.d.a((Closeable) inputStream);
        }
    }

    private static byte[] a(String str, String str2, String str3) {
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

    private static byte[] a(Object obj, String str, String str2) {
        String str3;
        StringBuilder sb = new StringBuilder("Content-Type: ");
        if (!TextUtils.isEmpty(str)) {
            str3 = str.replaceFirst("\\/jpg$", "/jpeg");
        } else if (obj instanceof String) {
            str3 = "text/plain; charset=" + str2;
        } else {
            str3 = Mimetypes.MIMETYPE_OCTET_STREAM;
        }
        sb.append(str3);
        return sb.toString().getBytes(str2);
    }
}
