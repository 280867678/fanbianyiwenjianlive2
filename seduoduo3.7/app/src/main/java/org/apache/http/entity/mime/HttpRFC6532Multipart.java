package org.apache.http.entity.mime;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class HttpRFC6532Multipart extends AbstractMultipartForm {

    /* renamed from: f */
    public final List<FormBodyPart> f42993f;

    public HttpRFC6532Multipart(Charset charset, String str, List<FormBodyPart> list) {
        super(charset, str);
        this.f42993f = list;
    }

    @Override // org.apache.http.entity.mime.AbstractMultipartForm
    /* renamed from: a */
    public List<FormBodyPart> mo1715a() {
        return this.f42993f;
    }

    @Override // org.apache.http.entity.mime.AbstractMultipartForm
    /* renamed from: a */
    public void mo1714a(FormBodyPart formBodyPart, OutputStream outputStream) throws IOException {
        Iterator<MinimalField> it = formBodyPart.m1717b().iterator();
        while (it.hasNext()) {
            AbstractMultipartForm.m1721a(it.next(), MIME.f42996b, outputStream);
        }
    }
}
