package org.apache.http.message;

import org.apache.http.HeaderElement;
import org.apache.http.ParseException;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public interface HeaderValueParser {
    /* renamed from: a */
    HeaderElement mo654a(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) throws ParseException;

    /* renamed from: b */
    HeaderElement[] mo653b(CharArrayBuffer charArrayBuffer, ParserCursor parserCursor) throws ParseException;
}
