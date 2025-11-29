package org.apache.http.impl.p395io;

import org.apache.http.HttpResponse;
import org.apache.http.message.BasicLineFormatter;
import org.apache.http.message.LineFormatter;
import org.apache.http.p396io.HttpMessageWriter;
import org.apache.http.p396io.HttpMessageWriterFactory;
import org.apache.http.p396io.SessionOutputBuffer;

/* renamed from: org.apache.http.impl.io.DefaultHttpResponseWriterFactory */
/* loaded from: classes3.dex */
public class DefaultHttpResponseWriterFactory implements HttpMessageWriterFactory<HttpResponse> {

    /* renamed from: a */
    public static final DefaultHttpResponseWriterFactory f44023a = new DefaultHttpResponseWriterFactory();

    /* renamed from: b */
    public final LineFormatter f44024b;

    public DefaultHttpResponseWriterFactory(LineFormatter lineFormatter) {
        this.f44024b = lineFormatter == null ? BasicLineFormatter.f44097b : lineFormatter;
    }

    @Override // org.apache.http.p396io.HttpMessageWriterFactory
    /* renamed from: a */
    public HttpMessageWriter<HttpResponse> mo747a(SessionOutputBuffer sessionOutputBuffer) {
        return new DefaultHttpResponseWriter(sessionOutputBuffer, this.f44024b);
    }

    public DefaultHttpResponseWriterFactory() {
        this(null);
    }
}
