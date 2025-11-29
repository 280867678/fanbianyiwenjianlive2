package org.apache.http.p396io;

import org.apache.http.HttpMessage;

/* renamed from: org.apache.http.io.HttpMessageWriterFactory */
/* loaded from: classes3.dex */
public interface HttpMessageWriterFactory<T extends HttpMessage> {
    /* renamed from: a */
    HttpMessageWriter<T> mo747a(SessionOutputBuffer sessionOutputBuffer);
}
