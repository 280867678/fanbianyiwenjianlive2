package org.apache.http.entity.mime;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;

@Deprecated
/* loaded from: classes3.dex */
public class HttpMultipart extends AbstractMultipartForm {

    /* renamed from: f */
    public final HttpMultipartMode f42986f;

    /* renamed from: g */
    public final List<FormBodyPart> f42987g;

    /* renamed from: org.apache.http.entity.mime.HttpMultipart$1 */
    /* loaded from: classes3.dex */
    static /* synthetic */ class C53121 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42988a = new int[HttpMultipartMode.values().length];

        static {
            try {
                f42988a[HttpMultipartMode.BROWSER_COMPATIBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // org.apache.http.entity.mime.AbstractMultipartForm
    /* renamed from: a */
    public void mo1714a(FormBodyPart formBodyPart, OutputStream outputStream) throws IOException {
        Header b = formBodyPart.m1717b();
        if (C53121.f42988a[this.f42986f.ordinal()] != 1) {
            Iterator<MinimalField> it = b.iterator();
            while (it.hasNext()) {
                AbstractMultipartForm.m1722a(it.next(), outputStream);
            }
            return;
        }
        AbstractMultipartForm.m1721a(b.m1716a("Content-Disposition"), this.f42978d, outputStream);
        if (formBodyPart.m1718a().mo1705a() != null) {
            AbstractMultipartForm.m1721a(b.m1716a("Content-Type"), this.f42978d, outputStream);
        }
    }

    @Override // org.apache.http.entity.mime.AbstractMultipartForm
    /* renamed from: a */
    public List<FormBodyPart> mo1715a() {
        return this.f42987g;
    }
}
