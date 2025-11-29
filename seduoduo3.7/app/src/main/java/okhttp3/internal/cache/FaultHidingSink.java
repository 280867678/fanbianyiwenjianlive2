package okhttp3.internal.cache;

import java.io.IOException;
import okio.Buffer;
import okio.ForwardingSink;
import okio.Sink;

/* loaded from: classes3.dex */
public class FaultHidingSink extends ForwardingSink {

    /* renamed from: b */
    public boolean f41761b;

    public FaultHidingSink(Sink sink) {
        super(sink);
    }

    /* renamed from: a */
    public void mo2992a(IOException iOException) {
    }

    @Override // okio.ForwardingSink, okio.Sink
    /* renamed from: b */
    public void mo2430b(Buffer buffer, long j) throws IOException {
        if (this.f41761b) {
            buffer.skip(j);
            return;
        }
        try {
            super.mo2430b(buffer, j);
        } catch (IOException e) {
            this.f41761b = true;
            mo2992a(e);
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f41761b) {
            try {
                super.close();
            } catch (IOException e) {
                this.f41761b = true;
                mo2992a(e);
            }
        }
    }

    @Override // okio.ForwardingSink, okio.Sink, java.io.Flushable
    public void flush() throws IOException {
        if (!this.f41761b) {
            try {
                super.flush();
            } catch (IOException e) {
                this.f41761b = true;
                mo2992a(e);
            }
        }
    }
}
