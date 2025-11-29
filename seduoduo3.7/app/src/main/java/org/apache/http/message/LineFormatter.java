package org.apache.http.message;

import org.apache.http.Header;
import org.apache.http.RequestLine;
import org.apache.http.StatusLine;
import org.apache.http.util.CharArrayBuffer;

/* loaded from: classes3.dex */
public interface LineFormatter {
    /* renamed from: a */
    CharArrayBuffer mo652a(CharArrayBuffer charArrayBuffer, Header header);

    /* renamed from: a */
    CharArrayBuffer mo651a(CharArrayBuffer charArrayBuffer, RequestLine requestLine);

    /* renamed from: a */
    CharArrayBuffer mo650a(CharArrayBuffer charArrayBuffer, StatusLine statusLine);
}
