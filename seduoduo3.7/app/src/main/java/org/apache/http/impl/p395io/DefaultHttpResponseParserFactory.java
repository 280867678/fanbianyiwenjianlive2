package org.apache.http.impl.p395io;

import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.config.MessageConstraints;
import org.apache.http.impl.DefaultHttpResponseFactory;
import org.apache.http.message.BasicLineParser;
import org.apache.http.message.LineParser;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.SessionInputBuffer;

/* renamed from: org.apache.http.impl.io.DefaultHttpResponseParserFactory */
/* loaded from: classes3.dex */
public class DefaultHttpResponseParserFactory implements HttpMessageParserFactory<HttpResponse> {

    /* renamed from: a */
    public static final DefaultHttpResponseParserFactory f44020a = new DefaultHttpResponseParserFactory();

    /* renamed from: b */
    public final LineParser f44021b;

    /* renamed from: c */
    public final HttpResponseFactory f44022c;

    public DefaultHttpResponseParserFactory(LineParser lineParser, HttpResponseFactory httpResponseFactory) {
        this.f44021b = lineParser == null ? BasicLineParser.f44099b : lineParser;
        this.f44022c = httpResponseFactory == null ? DefaultHttpResponseFactory.f43064a : httpResponseFactory;
    }

    @Override // org.apache.http.p396io.HttpMessageParserFactory
    /* renamed from: a */
    public HttpMessageParser<HttpResponse> mo749a(SessionInputBuffer sessionInputBuffer, MessageConstraints messageConstraints) {
        return new DefaultHttpResponseParser(sessionInputBuffer, this.f44021b, this.f44022c, messageConstraints);
    }

    public DefaultHttpResponseParserFactory() {
        this(null, null);
    }
}
