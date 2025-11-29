package com.google.android.exoplayer2.util;

import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* loaded from: classes5.dex */
public class p60 extends ForwardingSink {
    public boolean OooO0Oo;

    public p60(Sink sink) {
        super(sink);
    }

    public abstract void OooO00o(IOException iOException);

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.OooO0Oo) {
            try {
                super.close();
            } catch (IOException e) {
                this.OooO0Oo = true;
                OooO00o(e);
            }
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.OooO0Oo) {
            try {
                super.flush();
            } catch (IOException e) {
                this.OooO0Oo = true;
                OooO00o(e);
            }
        }
    }

    @Override // okio.ForwardingSink, okio.Sink
    public void write(Buffer buffer, long j) throws IOException {
        if (this.OooO0Oo) {
            buffer.skip(j);
            return;
        }
        try {
            super.write(buffer, j);
        } catch (IOException e) {
            this.OooO0Oo = true;
            OooO00o(e);
        }
    }
}
