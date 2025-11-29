package com.squareup.okhttp.internal.http;

import com.squareup.okhttp.internal.Util;
import java.io.IOException;
import java.net.ProtocolException;
import okio.Buffer;
import okio.BufferedSink;
import okio.Sink;
import okio.Timeout;

public final class RetryableSink implements Sink {
    private boolean closed;
    private final Buffer content;
    private final int limit;

    public void flush() throws IOException {
    }

    public RetryableSink(int i) {
        this.content = new Buffer();
        this.limit = i;
    }

    public RetryableSink() {
        this(-1);
    }

    public void close() throws IOException {
        if (!this.closed) {
            this.closed = true;
            if (this.content.size() < ((long) this.limit)) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("content-length promised ");
                stringBuilder.append(this.limit);
                stringBuilder.append(" bytes, but received ");
                stringBuilder.append(this.content.size());
                throw new ProtocolException(stringBuilder.toString());
            }
        }
    }

    public void write(Buffer buffer, long j) throws IOException {
        if (this.closed) {
            throw new IllegalStateException("closed");
        }
        Util.checkOffsetAndCount(buffer.size(), 0, j);
        if (this.limit != -1) {
            if (this.content.size() > ((long) this.limit) - j) {
                j = new StringBuilder();
                j.append("exceeded content-length limit of ");
                j.append(this.limit);
                j.append(" bytes");
                throw new ProtocolException(j.toString());
            }
        }
        this.content.write(buffer, j);
    }

    public Timeout timeout() {
        return Timeout.NONE;
    }

    public long contentLength() throws IOException {
        return this.content.size();
    }

    public void writeToSocket(BufferedSink bufferedSink) throws IOException {
        bufferedSink.writeAll(this.content.clone());
    }
}
