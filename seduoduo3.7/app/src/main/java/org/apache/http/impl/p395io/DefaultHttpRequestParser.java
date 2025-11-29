package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.ConnectionClosedException;
import org.apache.http.HttpException;
import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestFactory;
import org.apache.http.ParseException;
import org.apache.http.config.MessageConstraints;
import org.apache.http.impl.DefaultHttpRequestFactory;
import org.apache.http.message.LineParser;
import org.apache.http.message.ParserCursor;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.impl.io.DefaultHttpRequestParser */
/* loaded from: classes3.dex */
public class DefaultHttpRequestParser extends AbstractMessageParser<HttpRequest> {

    /* renamed from: g */
    public final HttpRequestFactory f44011g;

    /* renamed from: h */
    public final CharArrayBuffer f44012h;

    public DefaultHttpRequestParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, HttpRequestFactory httpRequestFactory, MessageConstraints messageConstraints) {
        super(sessionInputBuffer, lineParser, messageConstraints);
        this.f44011g = httpRequestFactory == null ? DefaultHttpRequestFactory.f43059a : httpRequestFactory;
        this.f44012h = new CharArrayBuffer(128);
    }

    @Override // org.apache.http.impl.p395io.AbstractMessageParser
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public HttpRequest mo778a(SessionInputBuffer sessionInputBuffer) throws IOException, HttpException, ParseException {
        this.f44012h.clear();
        if (sessionInputBuffer.mo744a(this.f44012h) != -1) {
            return this.f44011g.mo1671a(this.f43958d.mo646c(this.f44012h, new ParserCursor(0, this.f44012h.length())));
        }
        throw new ConnectionClosedException("Client closed connection");
    }
}
