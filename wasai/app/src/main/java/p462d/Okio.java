package p462d;

import com.pili.pldroid.player.AVOptions;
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
import javax.annotation.Nullable;

/* renamed from: d.l */
/* loaded from: classes2.dex */
public final class Okio {

    /* renamed from: a */
    static final Logger f26245a = Logger.getLogger(Okio.class.getName());

    private Okio() {
    }

    /* renamed from: a */
    public static BufferedSource m259a(Source sVar) {
        return new RealBufferedSource(sVar);
    }

    /* renamed from: a */
    public static BufferedSink m260a(Sink rVar) {
        return new RealBufferedSink(rVar);
    }

    /* renamed from: a */
    public static Sink m255a(OutputStream outputStream) {
        return m254a(outputStream, new Timeout());
    }

    /* renamed from: a */
    private static Sink m254a(final OutputStream outputStream, final Timeout tVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        } else if (tVar != null) {
            return new Sink() { // from class: d.l.1
                @Override // p462d.Sink
                public void write(Buffer cVar, long j) throws IOException {
                    C6835u.m173a(cVar.f26227b, 0L, j);
                    while (j > 0) {
                        Timeout.this.mo176g();
                        Segment oVar = cVar.f26226a;
                        int min = (int) Math.min(j, oVar.f26260c - oVar.f26259b);
                        outputStream.write(oVar.f26258a, oVar.f26259b, min);
                        oVar.f26259b += min;
                        long j2 = min;
                        j -= j2;
                        cVar.f26227b -= j2;
                        if (oVar.f26259b == oVar.f26260c) {
                            cVar.f26226a = oVar.m206a();
                            SegmentPool.m200a(oVar);
                        }
                    }
                }

                @Override // p462d.Sink, java.io.Flushable
                public void flush() throws IOException {
                    outputStream.flush();
                }

                @Override // p462d.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    outputStream.close();
                }

                @Override // p462d.Sink
                public Timeout timeout() {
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
    public static Sink m252a(Socket socket) throws IOException {
        if (socket != null) {
            AsyncTimeout c = m249c(socket);
            return c.m322a(m254a(socket.getOutputStream(), c));
        }
        throw new IllegalArgumentException("socket == null");
    }

    /* renamed from: a */
    public static Source m257a(InputStream inputStream) {
        return m256a(inputStream, new Timeout());
    }

    /* renamed from: a */
    private static Source m256a(final InputStream inputStream, final Timeout tVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (tVar != null) {
            return new Source() { // from class: d.l.2
                @Override // p462d.Source
                /* renamed from: a */
                public long mo184a(Buffer cVar, long j) throws IOException {
                    int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i < 0) {
                        throw new IllegalArgumentException("byteCount < 0: " + j);
                    } else if (i == 0) {
                        return 0L;
                    } else {
                        try {
                            Timeout.this.mo176g();
                            Segment f = cVar.m292f(1);
                            int read = inputStream.read(f.f26258a, f.f26260c, (int) Math.min(j, 8192 - f.f26260c));
                            if (read == -1) {
                                return -1L;
                            }
                            f.f26260c += read;
                            long j2 = read;
                            cVar.f26227b += j2;
                            return j2;
                        } catch (AssertionError e) {
                            if (Okio.m253a(e)) {
                                throw new IOException(e);
                            }
                            throw e;
                        }
                    }
                }

                @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    inputStream.close();
                }

                @Override // p462d.Source
                public Timeout timeout() {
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
    public static Source m258a(File file) throws FileNotFoundException {
        if (file != null) {
            return m257a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: b */
    public static Sink m251b(File file) throws FileNotFoundException {
        if (file != null) {
            return m255a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: b */
    public static Source m250b(Socket socket) throws IOException {
        if (socket != null) {
            AsyncTimeout c = m249c(socket);
            return c.m321a(m256a(socket.getInputStream(), c));
        }
        throw new IllegalArgumentException("socket == null");
    }

    /* renamed from: c */
    private static AsyncTimeout m249c(final Socket socket) {
        return new AsyncTimeout() { // from class: d.l.3
            @Override // p462d.AsyncTimeout
            /* renamed from: a */
            protected IOException mo247a(@Nullable IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException(AVOptions.KEY_PREPARE_TIMEOUT);
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // p462d.AsyncTimeout
            /* renamed from: a */
            protected void mo248a() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (Okio.m253a(e)) {
                        Logger logger = Okio.f26245a;
                        Level level = Level.WARNING;
                        logger.log(level, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    Logger logger2 = Okio.f26245a;
                    Level level2 = Level.WARNING;
                    logger2.log(level2, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    /* renamed from: a */
    static boolean m253a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
