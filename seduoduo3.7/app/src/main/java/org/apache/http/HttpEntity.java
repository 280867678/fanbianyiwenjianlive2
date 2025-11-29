package org.apache.http;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public interface HttpEntity {
    /* renamed from: c */
    Header mo815c();

    /* renamed from: d */
    boolean mo814d();

    InputStream getContent() throws IOException, UnsupportedOperationException;

    long getContentLength();

    Header getContentType();

    boolean isRepeatable();

    boolean isStreaming();

    void writeTo(OutputStream outputStream) throws IOException;
}
