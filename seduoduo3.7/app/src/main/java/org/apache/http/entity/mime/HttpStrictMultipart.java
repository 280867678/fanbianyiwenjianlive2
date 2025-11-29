package org.apache.http.entity.mime;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class HttpStrictMultipart extends AbstractMultipartForm {

    /* renamed from: f */
    public final List<FormBodyPart> f42994f;

    public HttpStrictMultipart(Charset charset, String str, List<FormBodyPart> list) {
        super(charset, str);
        this.f42994f = list;
    }

    @Override // org.apache.http.entity.mime.AbstractMultipartForm
    /* renamed from: a */
    public List<FormBodyPart> mo1715a() {
        return this.f42994f;
    }

    @Override // org.apache.http.entity.mime.AbstractMultipartForm
    /* renamed from: a */
    public void mo1714a(FormBodyPart formBodyPart, OutputStream outputStream) throws IOException {
        Iterator<MinimalField> it = formBodyPart.m1717b().iterator();
        while (it.hasNext()) {
            AbstractMultipartForm.m1722a(it.next(), outputStream);
        }
    }
}
