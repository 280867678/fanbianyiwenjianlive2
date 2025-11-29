package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpResponse;
import org.apache.http.HttpResponseFactory;
import org.apache.http.NoHttpResponseException;
import org.apache.http.ParseException;
import org.apache.http.config.MessageConstraints;
import org.apache.http.impl.DefaultHttpResponseFactory;
import org.apache.http.message.LineParser;
import org.apache.http.message.ParserCursor;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.params.HttpParams;
import org.apache.http.util.Args;
import org.apache.http.util.CharArrayBuffer;

/* renamed from: org.apache.http.impl.io.DefaultHttpResponseParser */
/* loaded from: classes3.dex */
public class DefaultHttpResponseParser extends AbstractMessageParser<HttpResponse> {

    /* renamed from: g */
    public final HttpResponseFactory f44018g;

    /* renamed from: h */
    public final CharArrayBuffer f44019h;

    @Deprecated
    public DefaultHttpResponseParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, HttpResponseFactory httpResponseFactory, HttpParams httpParams) {
        super(sessionInputBuffer, lineParser, httpParams);
        Args.m475a(httpResponseFactory, "Response factory");
        this.f44018g = httpResponseFactory;
        this.f44019h = new CharArrayBuffer(128);
    }

    @Override // org.apache.http.impl.p395io.AbstractMessageParser
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public HttpResponse mo778a(SessionInputBuffer sessionInputBuffer) throws IOException, HttpException, ParseException {
        this.f44019h.clear();
        if (sessionInputBuffer.mo744a(this.f44019h) != -1) {
            return this.f44018g.mo1668a(this.f43958d.mo647b(this.f44019h, new ParserCursor(0, this.f44019h.length())), null);
        }
        throw new NoHttpResponseException("The target server failed to respond");
    }

    public DefaultHttpResponseParser(SessionInputBuffer sessionInputBuffer, LineParser lineParser, HttpResponseFactory httpResponseFactory, MessageConstraints messageConstraints) {
        super(sessionInputBuffer, lineParser, messageConstraints);
        this.f44018g = httpResponseFactory == null ? DefaultHttpResponseFactory.f43064a : httpResponseFactory;
        this.f44019h = new CharArrayBuffer(128);
    }
}
