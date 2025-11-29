package org.apache.http.impl.p395io;

import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestFactory;
import org.apache.http.config.MessageConstraints;
import org.apache.http.impl.DefaultHttpRequestFactory;
import org.apache.http.message.BasicLineParser;
import org.apache.http.message.LineParser;
import org.apache.http.p396io.HttpMessageParser;
import org.apache.http.p396io.HttpMessageParserFactory;
import org.apache.http.p396io.SessionInputBuffer;

/* renamed from: org.apache.http.impl.io.DefaultHttpRequestParserFactory */
/* loaded from: classes3.dex */
public class DefaultHttpRequestParserFactory implements HttpMessageParserFactory<HttpRequest> {

    /* renamed from: a */
    public static final DefaultHttpRequestParserFactory f44013a = new DefaultHttpRequestParserFactory();

    /* renamed from: b */
    public final LineParser f44014b;

    /* renamed from: c */
    public final HttpRequestFactory f44015c;

    public DefaultHttpRequestParserFactory(LineParser lineParser, HttpRequestFactory httpRequestFactory) {
        this.f44014b = lineParser == null ? BasicLineParser.f44099b : lineParser;
        this.f44015c = httpRequestFactory == null ? DefaultHttpRequestFactory.f43059a : httpRequestFactory;
    }

    @Override // org.apache.http.p396io.HttpMessageParserFactory
    /* renamed from: a */
    public HttpMessageParser<HttpRequest> mo749a(SessionInputBuffer sessionInputBuffer, MessageConstraints messageConstraints) {
        return new DefaultHttpRequestParser(sessionInputBuffer, this.f44014b, this.f44015c, messageConstraints);
    }

    public DefaultHttpRequestParserFactory() {
        this(null, null);
    }
}
