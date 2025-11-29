package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.ParseException;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public interface LineParser {
    /* renamed from: a */
    Header mo649a(CharArrayBuffer charArrayBuffer) throws ParseException;

    /* renamed from: a */
    boolean mo648a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor);

    /* renamed from: b */
    StatusLine mo647b(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) throws ParseException;

    /* renamed from: c */
    RequestLine mo646c(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) throws ParseException;
}
