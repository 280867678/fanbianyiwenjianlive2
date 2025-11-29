package i.a.a.a.a.h;

import d.g.a.a.t;
import i.a.a.a.a.e;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: ByteArrayBody.java */
/* loaded from: classes.dex */
public class b extends a {

    /* renamed from: d  reason: collision with root package name */
    private final byte[] f12581d;

    /* renamed from: e  reason: collision with root package name */
    private final String f12582e;

    public b(byte[] bArr, String str, String str2) {
        super(str);
        if (bArr != null) {
            this.f12581d = bArr;
            this.f12582e = str2;
            return;
        }
        throw new IllegalArgumentException("byte[] may not be null");
    }

    @Override // i.a.a.a.a.h.d
    public String a() {
        return e.ENC_BINARY;
    }

    @Override // i.a.a.a.a.h.d
    public String b() {
        return null;
    }

    @Override // i.a.a.a.a.h.c
    public String e() {
        return this.f12582e;
    }

    @Override // i.a.a.a.a.h.d
    public long getContentLength() {
        return this.f12581d.length;
    }

    @Override // i.a.a.a.a.h.c
    public void writeTo(OutputStream outputStream) throws IOException {
        outputStream.write(this.f12581d);
    }

    public b(byte[] bArr, String str) {
        this(bArr, t.APPLICATION_OCTET_STREAM, str);
    }
}
