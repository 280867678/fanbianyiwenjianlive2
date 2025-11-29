package org.apache.mina.handler.stream;

import java.io.IOException;
import java.io.InputStream;
import org.apache.mina.core.buffer.IoBuffer;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;

/* loaded from: classes2.dex */
class IoSessionInputStream extends InputStream {
    private volatile boolean closed;
    private IOException exception;
    private volatile boolean released;
    private final Object mutex = new Object();
    private final IoBuffer buf = IoBuffer.allocate(16);

    public IoSessionInputStream() {
        this.buf.setAutoExpand(true);
        this.buf.limit(0);
    }

    @Override // java.io.InputStream
    public int available() {
        int remaining;
        if (this.released) {
            return 0;
        }
        synchronized (this.mutex) {
            remaining = this.buf.remaining();
        }
        return remaining;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!this.closed) {
            synchronized (this.mutex) {
                this.closed = true;
                releaseBuffer();
                this.mutex.notifyAll();
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        synchronized (this.mutex) {
            if (!waitForData()) {
                return -1;
            }
            return this.buf.get() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        synchronized (this.mutex) {
            if (!waitForData()) {
                return -1;
            }
            if (i2 > this.buf.remaining()) {
                i2 = this.buf.remaining();
            }
            this.buf.get(bArr, i, i2);
            return i2;
        }
    }

    private boolean waitForData() throws IOException {
        if (this.released) {
            return false;
        }
        synchronized (this.mutex) {
            while (!this.released && this.buf.remaining() == 0 && this.exception == null) {
                try {
                    this.mutex.wait();
                } catch (InterruptedException e) {
                    IOException iOException = new IOException("Interrupted while waiting for more data");
                    iOException.initCause(e);
                    throw iOException;
                }
            }
        }
        if (this.exception != null) {
            releaseBuffer();
            throw this.exception;
        } else if (!this.closed || this.buf.remaining() != 0) {
            return true;
        } else {
            releaseBuffer();
            return false;
        }
    }

    private void releaseBuffer() {
        if (!this.released) {
            this.released = true;
        }
    }

    public void write(IoBuffer ioBuffer) {
        synchronized (this.mutex) {
            if (!this.closed) {
                if (this.buf.hasRemaining()) {
                    this.buf.compact();
                    this.buf.put(ioBuffer);
                    this.buf.flip();
                } else {
                    this.buf.clear();
                    this.buf.put(ioBuffer);
                    this.buf.flip();
                    this.mutex.notifyAll();
                }
            }
        }
    }

    public void throwException(IOException iOException) {
        synchronized (this.mutex) {
            if (this.exception == null) {
                this.exception = iOException;
                this.mutex.notifyAll();
            }
        }
    }
}
