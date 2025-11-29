package com.amazonaws.util;

import com.amazonaws.internal.SdkFilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.http.client.HttpClient;

class HttpClientWrappingInputStream extends SdkFilterInputStream {
    private final HttpClient client;

    public HttpClientWrappingInputStream(HttpClient httpClient, InputStream inputStream) {
        super(inputStream);
        this.client = httpClient;
    }

    @Override // java.io.FilterInputStream, java.io.Closeable, com.amazonaws.internal.SdkFilterInputStream, java.lang.AutoCloseable, java.io.InputStream
    public void close() throws IOException {
        try {
            super.close();
        } finally {
            this.client.getConnectionManager().shutdown();
        }
    }
}
