package org.apache.http.entity.mime;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.List;

/* loaded from: classes3.dex */
public class HttpBrowserCompatibleMultipart extends AbstractMultipartForm {

    /* renamed from: f */
    public final List<FormBodyPart> f42985f;

    public HttpBrowserCompatibleMultipart(Charset charset, String str, List<FormBodyPart> list) {
        super(charset, str);
        this.f42985f = list;
    }

    @Override // org.apache.http.entity.mime.AbstractMultipartForm
    /* renamed from: a */
    public List<FormBodyPart> mo1715a() {
        return this.f42985f;
    }

    @Override // org.apache.http.entity.mime.AbstractMultipartForm
    /* renamed from: a */
    public void mo1714a(FormBodyPart formBodyPart, OutputStream outputStream) throws IOException {
        Header b = formBodyPart.m1717b();
        AbstractMultipartForm.m1721a(b.m1716a("Content-Disposition"), this.f42978d, outputStream);
        if (formBodyPart.m1718a().mo1705a() != null) {
            AbstractMultipartForm.m1721a(b.m1716a("Content-Type"), this.f42978d, outputStream);
        }
    }
}
