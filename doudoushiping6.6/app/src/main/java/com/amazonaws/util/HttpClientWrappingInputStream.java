package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.HttpClient;

/* loaded from: classes2.dex */
class HttpClientWrappingInputStream extends SdkFilterInputStream {

    /* renamed from: a */
    private final HttpClient f9170a;

    public HttpClientWrappingInputStream(HttpClient httpClient, InputStream inputStream) {
        super(inputStream);
        this.f9170a = httpClient;
    }

    @Override // com.amazonaws.internal.SdkFilterInputStream, java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            this.f9170a.getConnectionManager().shutdown();
        }
    }
}
