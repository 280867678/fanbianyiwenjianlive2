package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.ConnectionClosedException;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpRequestFactory;
import org.apache.http.ParseException;
import org.apache.http.message.ParserCursor;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.CharArrayBuffer;

@Deprecated
/* renamed from: org.apache.http.impl.io.HttpRequestParser */
/* loaded from: classes3.dex */
public class HttpRequestParser extends AbstractMessageParser<HttpMessage> {

    /* renamed from: g */
    public final HttpRequestFactory f44026g;

    /* renamed from: h */
    public final CharArrayBuffer f44027h;

    @Override // org.apache.http.impl.p395io.AbstractMessageParser
    /* renamed from: a */
    public HttpMessage mo778a(SessionInputBuffer sessionInputBuffer) throws IOException, HttpException, ParseException {
        this.f44027h.clear();
        if (sessionInputBuffer.mo744a(this.f44027h) != -1) {
            return this.f44026g.mo1671a(this.f43958d.mo646c(this.f44027h, new ParserCursor(0, this.f44027h.length())));
        }
        throw new ConnectionClosedException("Client closed connection");
    }
}
