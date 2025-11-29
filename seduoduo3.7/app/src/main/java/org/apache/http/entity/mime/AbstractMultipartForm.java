package org.apache.http.entity.mime;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.List;
import org.apache.http.util.Args;
import org.apache.http.util.ByteArrayBuffer;

/* loaded from: classes3.dex */
public abstract class AbstractMultipartForm {

    /* renamed from: a */
    public static final ByteArrayBuffer f42975a = m1723a(MIME.f42995a, ": ");

    /* renamed from: b */
    public static final ByteArrayBuffer f42976b = m1723a(MIME.f42995a, "\r\n");

    /* renamed from: c */
    public static final ByteArrayBuffer f42977c = m1723a(MIME.f42995a, "--");

    /* renamed from: d */
    public final Charset f42978d;

    /* renamed from: e */
    public final String f42979e;

    public AbstractMultipartForm(Charset charset, String str) {
        Args.m475a(str, "Multipart boundary");
        this.f42978d = charset == null ? MIME.f42995a : charset;
        this.f42979e = str;
    }

    /* renamed from: a */
    public static ByteArrayBuffer m1723a(Charset charset, String str) {
        ByteBuffer encode = charset.encode(CharBuffer.wrap(str));
        ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer(encode.remaining());
        byteArrayBuffer.m463a(encode.array(), encode.position(), encode.remaining());
        return byteArrayBuffer;
    }

    /* renamed from: a */
    public abstract List<FormBodyPart> mo1715a();

    /* renamed from: a */
    public abstract void mo1714a(FormBodyPart formBodyPart, OutputStream outputStream) throws IOException;

    /* renamed from: b */
    public long m1719b() {
        ByteArrayOutputStream byteArrayOutputStream;
        long j = 0;
        for (FormBodyPart formBodyPart : mo1715a()) {
            long contentLength = formBodyPart.m1718a().getContentLength();
            if (contentLength < 0) {
                return -1L;
            }
            j += contentLength;
        }
        try {
            m1726a((OutputStream) new ByteArrayOutputStream(), false);
            return j + byteArrayOutputStream.toByteArray().length;
        } catch (IOException unused) {
            return -1L;
        }
    }

    /* renamed from: a */
    public static void m1720a(ByteArrayBuffer byteArrayBuffer, OutputStream outputStream) throws IOException {
        outputStream.write(byteArrayBuffer.m461b(), 0, byteArrayBuffer.length());
    }

    /* renamed from: a */
    public static void m1724a(String str, Charset charset, OutputStream outputStream) throws IOException {
        m1720a(m1723a(charset, str), outputStream);
    }

    /* renamed from: a */
    public static void m1725a(String str, OutputStream outputStream) throws IOException {
        m1720a(m1723a(MIME.f42995a, str), outputStream);
    }

    /* renamed from: a */
    public static void m1722a(MinimalField minimalField, OutputStream outputStream) throws IOException {
        m1725a(minimalField.m1712b(), outputStream);
        m1720a(f42975a, outputStream);
        m1725a(minimalField.m1713a(), outputStream);
        m1720a(f42976b, outputStream);
    }

    /* renamed from: a */
    public static void m1721a(MinimalField minimalField, Charset charset, OutputStream outputStream) throws IOException {
        m1724a(minimalField.m1712b(), charset, outputStream);
        m1720a(f42975a, outputStream);
        m1724a(minimalField.m1713a(), charset, outputStream);
        m1720a(f42976b, outputStream);
    }

    /* renamed from: a */
    public void m1726a(OutputStream outputStream, boolean z) throws IOException {
        ByteArrayBuffer a = m1723a(this.f42978d, this.f42979e);
        for (FormBodyPart formBodyPart : mo1715a()) {
            m1720a(f42977c, outputStream);
            m1720a(a, outputStream);
            m1720a(f42976b, outputStream);
            mo1714a(formBodyPart, outputStream);
            m1720a(f42976b, outputStream);
            if (z) {
                formBodyPart.m1718a().writeTo(outputStream);
            }
            m1720a(f42976b, outputStream);
        }
        m1720a(f42977c, outputStream);
        m1720a(a, outputStream);
        m1720a(f42977c, outputStream);
        m1720a(f42976b, outputStream);
    }

    /* renamed from: a */
    public void m1727a(OutputStream outputStream) throws IOException {
        m1726a(outputStream, true);
    }
}
