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
import java.nio.file.Files;
import java.nio.file.OpenOption;
import java.nio.file.Path;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* renamed from: okio.o */
/* loaded from: classes2.dex */
public final class Okio {

    /* renamed from: a */
    static final Logger f37485a = Logger.getLogger(Okio.class.getName());

    private Okio() {
    }

    /* renamed from: a */
    public static BufferedSource m707a(AbstractC7607x xVar) {
        return new RealBufferedSource(xVar);
    }

    /* renamed from: a */
    public static BufferedSink m708a(Sink wVar) {
        return new RealBufferedSink(wVar);
    }

    /* renamed from: a */
    public static Sink m713a(OutputStream outputStream) {
        return m712a(outputStream, new C7608y());
    }

    /* renamed from: a */
    private static Sink m712a(final OutputStream outputStream, final C7608y yVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        } else if (yVar != null) {
            return new Sink() { // from class: okio.o.1
                @Override // okio.Sink
                /* renamed from: a_ */
                public void mo615a_(C7593c cVar, long j) throws IOException {
                    C7591aa.m811a(cVar.f37443c, 0L, j);
                    while (j > 0) {
                        C7608y.this.mo606g();
                        C7606t tVar = cVar.f37442b;
                        int min = (int) Math.min(j, tVar.f37515e - tVar.f37514d);
                        outputStream.write(tVar.f37513c, tVar.f37514d, min);
                        tVar.f37514d += min;
                        long j2 = min;
                        j -= j2;
                        cVar.f37443c -= j2;
                        if (tVar.f37514d == tVar.f37515e) {
                            cVar.f37442b = tVar.m624c();
                            SegmentPool.m621a(tVar);
                        }
                    }
                }

                @Override // okio.Sink, java.io.Flushable
                public void flush() throws IOException {
                    outputStream.flush();
                }

                @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    outputStream.close();
                }

                @Override // okio.Sink
                /* renamed from: a */
                public C7608y mo616a() {
                    return C7608y.this;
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
    public static Sink m710a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            AsyncTimeout c = m702c(socket);
            return c.m820a(m712a(socket.getOutputStream(), c));
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    /* renamed from: a */
    public static AbstractC7607x m715a(InputStream inputStream) {
        return m714a(inputStream, new C7608y());
    }

    /* renamed from: a */
    private static AbstractC7607x m714a(final InputStream inputStream, final C7608y yVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (yVar != null) {
            return new AbstractC7607x() { // from class: okio.o.2
                @Override // okio.AbstractC7607x
                /* renamed from: a */
                public long mo613a(C7593c cVar, long j) throws IOException {
                    int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
                    if (i < 0) {
                        throw new IllegalArgumentException("byteCount < 0: " + j);
                    } else if (i == 0) {
                        return 0L;
                    } else {
                        try {
                            C7608y.this.mo606g();
                            C7606t g = cVar.m761g(1);
                            int read = inputStream.read(g.f37513c, g.f37515e, (int) Math.min(j, 8192 - g.f37515e));
                            if (read == -1) {
                                return -1L;
                            }
                            g.f37515e += read;
                            long j2 = read;
                            cVar.f37443c += j2;
                            return j2;
                        } catch (AssertionError e) {
                            if (Okio.m711a(e)) {
                                throw new IOException(e);
                            }
                            throw e;
                        }
                    }
                }

                @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    inputStream.close();
                }

                @Override // okio.AbstractC7607x
                /* renamed from: a */
                public C7608y mo614a() {
                    return C7608y.this;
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
    public static AbstractC7607x m716a(File file) throws FileNotFoundException {
        if (file != null) {
            return m715a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    @IgnoreJRERequirement
    /* renamed from: a */
    public static AbstractC7607x m709a(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return m715a(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    /* renamed from: b */
    public static Sink m706b(File file) throws FileNotFoundException {
        if (file != null) {
            return m713a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: c */
    public static Sink m703c(File file) throws FileNotFoundException {
        if (file != null) {
            return m713a(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    @IgnoreJRERequirement
    /* renamed from: b */
    public static Sink m704b(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return m713a(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    /* renamed from: a */
    public static Sink m717a() {
        return new Sink() { // from class: okio.o.3
            @Override // okio.Sink, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
            }

            @Override // okio.Sink, java.io.Flushable
            public void flush() throws IOException {
            }

            @Override // okio.Sink
            /* renamed from: a_ */
            public void mo615a_(C7593c cVar, long j) throws IOException {
                cVar.mo645i(j);
            }

            @Override // okio.Sink
            /* renamed from: a */
            public C7608y mo616a() {
                return C7608y.f37525c;
            }
        };
    }

    /* renamed from: b */
    public static AbstractC7607x m705b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            AsyncTimeout c = m702c(socket);
            return c.m819a(m714a(socket.getInputStream(), c));
        } else {
            throw new IOException("socket's input stream == null");
        }
    }

    /* renamed from: c */
    private static AsyncTimeout m702c(final Socket socket) {
        return new AsyncTimeout() { // from class: okio.o.4
            @Override // okio.AsyncTimeout
            /* renamed from: a */
            protected IOException mo700a(@Nullable IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // okio.AsyncTimeout
            /* renamed from: a */
            protected void mo701a() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (Okio.m711a(e)) {
                        Logger logger = Okio.f37485a;
                        Level level = Level.WARNING;
                        logger.log(level, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    Logger logger2 = Okio.f37485a;
                    Level level2 = Level.WARNING;
                    logger2.log(level2, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    /* renamed from: a */
    static boolean m711a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
