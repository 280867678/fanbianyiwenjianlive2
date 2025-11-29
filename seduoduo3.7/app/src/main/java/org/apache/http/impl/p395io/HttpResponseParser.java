package org.apache.http.impl.p395io;

import java.io.IOException;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.HttpResponseFactory;
import org.apache.http.NoHttpResponseException;
import org.apache.http.ParseException;
import org.apache.http.message.ParserCursor;
import org.apache.http.p396io.SessionInputBuffer;
import org.apache.http.util.CharArrayBuffer;

@Deprecated
/* renamed from: org.apache.http.impl.io.HttpResponseParser */
/* loaded from: classes3.dex */
public class HttpResponseParser extends AbstractMessageParser<HttpMessage> {

    /* renamed from: g */
    public final HttpResponseFactory f44028g;

    /* renamed from: h */
    public final CharArrayBuffer f44029h;

    @Override // org.apache.http.impl.p395io.AbstractMessageParser
    /* renamed from: a */
    public HttpMessage mo778a(SessionInputBuffer sessionInputBuffer) throws IOException, HttpException, ParseException {
        this.f44029h.clear();
        if (sessionInputBuffer.mo744a(this.f44029h) != -1) {
            return this.f44028g.mo1668a(this.f43958d.mo647b(this.f44029h, new ParserCursor(0, this.f44029h.length())), null);
        }
        throw new NoHttpResponseException("The target server failed to respond");
    }
}
