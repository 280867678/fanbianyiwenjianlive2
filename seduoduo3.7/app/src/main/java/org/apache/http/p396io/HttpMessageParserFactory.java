package org.apache.http.p396io;

import org.apache.http.HttpMessage;
import org.apache.http.config.MessageConstraints;

/* renamed from: org.apache.http.io.HttpMessageParserFactory */
/* loaded from: classes3.dex */
public interface HttpMessageParserFactory<T extends HttpMessage> {
    /* renamed from: a */
    HttpMessageParser<T> mo749a(SessionInputBuffer sessionInputBuffer, MessageConstraints messageConstraints);
}
