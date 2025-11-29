package org.apache.http.impl.conn;

import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.config.MessageConstraints;
import org.apache.http.impl.DefaultHttpResponseFactory;
import org.apache.http.message.BasicLineParser;
import org.apache.http.message.LineParser;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.SessionInputBuffer;

/* loaded from: classes3.dex */
public class DefaultHttpResponseParserFactory implements HttpMessageParserFactory<HttpResponse> {

    /* renamed from: a */
    public static final DefaultHttpResponseParserFactory f43682a = new DefaultHttpResponseParserFactory();

    /* renamed from: b */
    public final LineParser f43683b;

    /* renamed from: c */
    public final HttpResponseFactory f43684c;

    public DefaultHttpResponseParserFactory(LineParser lineParser, HttpResponseFactory httpResponseFactory) {
        this.f43683b = lineParser == null ? BasicLineParser.f44099b : lineParser;
        this.f43684c = httpResponseFactory == null ? DefaultHttpResponseFactory.f43064a : httpResponseFactory;
    }

    @Override // org.apache.http.p396io.HttpMessageParserFactory
    /* renamed from: a */
    public HttpMessageParser<HttpResponse> mo749a(SessionInputBuffer sessionInputBuffer, MessageConstraints messageConstraints) {
        return new DefaultHttpResponseParser(sessionInputBuffer, this.f43683b, this.f43684c, messageConstraints);
    }

    public DefaultHttpResponseParserFactory() {
        this(null, null);
    }
}
