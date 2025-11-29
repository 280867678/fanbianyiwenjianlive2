package org.apache.http.impl.p395io;

import org.apache.http.HttpRequest;
import org.apache.http.message.BasicLineFormatter;
import org.apache.http.message.LineFormatter;
import org.apache.http.p396io.HttpMessageWriter;
import org.apache.http.p396io.HttpMessageWriterFactory;
import org.apache.http.p396io.SessionOutputBuffer;

/* renamed from: org.apache.http.impl.io.DefaultHttpRequestWriterFactory */
/* loaded from: classes3.dex */
public class DefaultHttpRequestWriterFactory implements HttpMessageWriterFactory<HttpRequest> {

    /* renamed from: a */
    public static final DefaultHttpRequestWriterFactory f44016a = new DefaultHttpRequestWriterFactory();

    /* renamed from: b */
    public final LineFormatter f44017b;

    public DefaultHttpRequestWriterFactory(LineFormatter lineFormatter) {
        this.f44017b = lineFormatter == null ? BasicLineFormatter.f44097b : lineFormatter;
    }

    @Override // org.apache.http.p396io.HttpMessageWriterFactory
    /* renamed from: a */
    public HttpMessageWriter<HttpRequest> mo747a(SessionOutputBuffer sessionOutputBuffer) {
        return new DefaultHttpRequestWriter(sessionOutputBuffer, this.f44017b);
    }

    public DefaultHttpRequestWriterFactory() {
        this(null);
    }
}
