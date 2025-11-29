package okio;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* loaded from: classes3.dex */
public final class Okio {

    /* renamed from: a */
    public static final Logger f42212a = Logger.getLogger(Okio.class.getName());

    /* renamed from: a */
    public static BufferedSource m2498a(Source source) {
        return new RealBufferedSource(source);
    }

    /* renamed from: b */
    public static Sink m2497b(File file) throws FileNotFoundException {
        if (file != null) {
            return m2503a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: c */
    public static Source m2495c(File file) throws FileNotFoundException {
        if (file != null) {
            return m2505a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: a */
    public static BufferedSink m2499a(Sink sink) {
        return new RealBufferedSink(sink);
    }

    /* renamed from: a */
    public static Sink m2503a(OutputStream outputStream) {
        return m2502a(outputStream, new Timeout());
    }

    /* renamed from: b */
    public static Source m2496b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            AsyncTimeout c = m2494c(socket);
            return c.m2562a(m2504a(socket.getInputStream(), c));
        } else {
            throw new IOException("socket's input stream == null");
        }
    }

    /* renamed from: c */
    public static AsyncTimeout m2494c(final Socket socket) {
        return new AsyncTimeout() { // from class: okio.Okio.4
            @Override // okio.AsyncTimeout
            /* renamed from: b */
            public IOException mo2493b(IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // okio.AsyncTimeout
            /* renamed from: j */
            public void mo2492j() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (Okio.m2501a(e)) {
                        Logger logger = Okio.f42212a;
                        Level level = Level.WARNING;
                        logger.log(level, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    Logger logger2 = Okio.f42212a;
                    Level level2 = Level.WARNING;
                    logger2.log(level2, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    /* renamed from: a */
    public static Sink m2502a(final OutputStream outputStream, final Timeout timeout) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        } else if (timeout != null) {
            return new Sink() { // from class: okio.Okio.1
                @Override // okio.Sink
                /* renamed from: b */
                public void mo2430b(Buffer buffer, long j) throws IOException {
                    Util.m2416a(buffer.f42175c, 0L, j);
                    while (j > 0) {
                        Timeout.this.mo2418e();
                        Segment segment = buffer.f42174b;
                        int min = (int) Math.min(j, segment.f42245c - segment.f42244b);
                        outputStream.write(segment.f42243a, segment.f42244b, min);
                        segment.f42244b += min;
                        long j2 = min;
                        j -= j2;
                        buffer.f42175c -= j2;
                        if (segment.f42244b == segment.f42245c) {
                            buffer.f42174b = segment.m2451b();
                            SegmentPool.m2447a(segment);
                        }
                    }
                }

                @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    outputStream.close();
                }

                @Override // okio.Sink, java.io.Flushable
                public void flush() throws IOException {
                    outputStream.flush();
                }

                @Override // okio.Sink
                /* renamed from: l */
                public Timeout mo2429l() {
                    return Timeout.this;
                }

                public String toString() {
                    return "sink(" + outputStream + ")";
                }
            };
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    /* renamed from: a */
    public static Sink m2500a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            AsyncTimeout c = m2494c(socket);
            return c.m2563a(m2502a(socket.getOutputStream(), c));
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    /* renamed from: a */
    public static Source m2505a(InputStream inputStream) {
        return m2504a(inputStream, new Timeout());
    }

    /* renamed from: a */
    public static Source m2504a(final InputStream inputStream, final Timeout timeout) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (timeout != null) {
            return new Source() { // from class: okio.Okio.2
                @Override // okio.Source
                /* renamed from: c */
                public long mo225c(Buffer buffer, long j) throws IOException {
                    int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i < 0) {
                        throw new IllegalArgumentException("byteCount < 0: " + j);
                    } else if (i == 0) {
                        return 0L;
                    } else {
                        try {
                            Timeout.this.mo2418e();
                            Segment c = buffer.m2539c(1);
                            int read = inputStream.read(c.f42243a, c.f42245c, (int) Math.min(j, 8192 - c.f42245c));
                            if (read == -1) {
                                return -1L;
                            }
                            c.f42245c += read;
                            long j2 = read;
                            buffer.f42175c += j2;
                            return j2;
                        } catch (AssertionError e) {
                            if (Okio.m2501a(e)) {
                                throw new IOException(e);
                            }
                            throw e;
                        }
                    }
                }

                @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    inputStream.close();
                }

                @Override // okio.Source
                /* renamed from: l */
                public Timeout mo2428l() {
                    return Timeout.this;
                }

                public String toString() {
                    return "source(" + inputStream + ")";
                }
            };
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    /* renamed from: a */
    public static Sink m2506a(File file) throws FileNotFoundException {
        if (file != null) {
            return m2503a(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: a */
    public static Sink m2507a() {
        return new Sink() { // from class: okio.Okio.3
            @Override // okio.Sink
            /* renamed from: b */
            public void mo2430b(Buffer buffer, long j) throws IOException {
                buffer.skip(j);
            }

            @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
            }

            @Override // okio.Sink, java.io.Flushable
            public void flush() throws IOException {
            }

            @Override // okio.Sink
            /* renamed from: l */
            public Timeout mo2429l() {
                return Timeout.f42254a;
            }
        };
    }

    /* renamed from: a */
    public static boolean m2501a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
