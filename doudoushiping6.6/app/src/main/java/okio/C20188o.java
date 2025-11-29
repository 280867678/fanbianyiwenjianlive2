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
/* loaded from: classes3.dex */
public final class C20188o {

    /* renamed from: a */
    static final Logger f62434a = Logger.getLogger(C20188o.class.getName());

    private C20188o() {
    }

    /* renamed from: a */
    public static AbstractC20178e m7401a(AbstractC20204w wVar) {
        return new C20199s(wVar);
    }

    /* renamed from: a */
    public static AbstractC20177d m7402a(AbstractC20203v vVar) {
        return new C20197r(vVar);
    }

    /* renamed from: a */
    public static AbstractC20203v m7407a(OutputStream outputStream) {
        return m7406a(outputStream, new C20205x());
    }

    /* renamed from: a */
    private static AbstractC20203v m7406a(final OutputStream outputStream, final C20205x xVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        } else if (xVar != null) {
            return new AbstractC20203v() { // from class: okio.o.1
                @Override // okio.AbstractC20203v
                public void write(C20173c cVar, long j) throws IOException {
                    C20208z.m7300a(cVar.f62393c, 0L, j);
                    while (j > 0) {
                        C20205x.this.mo7305g();
                        C20201t tVar = cVar.f62392b;
                        int min = (int) Math.min(j, tVar.f62464e - tVar.f62463d);
                        outputStream.write(tVar.f62462c, tVar.f62463d, min);
                        tVar.f62463d += min;
                        long j2 = min;
                        j -= j2;
                        cVar.f62393c -= j2;
                        if (tVar.f62463d == tVar.f62464e) {
                            cVar.f62392b = tVar.m7318c();
                            C20202u.m7315a(tVar);
                        }
                    }
                }

                @Override // okio.AbstractC20203v, java.io.Flushable
                public void flush() throws IOException {
                    outputStream.flush();
                }

                @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    outputStream.close();
                }

                @Override // okio.AbstractC20203v
                public C20205x timeout() {
                    return C20205x.this;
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
    public static AbstractC20203v m7404a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            C20167a c = m7396c(socket);
            return c.m7506a(m7406a(socket.getOutputStream(), c));
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    /* renamed from: a */
    public static AbstractC20204w m7409a(InputStream inputStream) {
        return m7408a(inputStream, new C20205x());
    }

    /* renamed from: a */
    private static AbstractC20204w m7408a(final InputStream inputStream, final C20205x xVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (xVar != null) {
            return new AbstractC20204w() { // from class: okio.o.2
                @Override // okio.AbstractC20204w
                /* renamed from: b */
                public long mo345b(C20173c cVar, long j) throws IOException {
                    if (j < 0) {
                        throw new IllegalArgumentException("byteCount < 0: " + j);
                    } else if (j == 0) {
                        return 0L;
                    } else {
                        try {
                            C20205x.this.mo7305g();
                            C20201t g = cVar.m7455g(1);
                            int read = inputStream.read(g.f62462c, g.f62464e, (int) Math.min(j, 8192 - g.f62464e));
                            if (read == -1) {
                                return -1L;
                            }
                            g.f62464e += read;
                            long j2 = read;
                            cVar.f62393c += j2;
                            return j2;
                        } catch (AssertionError e) {
                            if (C20188o.m7405a(e)) {
                                throw new IOException(e);
                            }
                            throw e;
                        }
                    }
                }

                @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    inputStream.close();
                }

                @Override // okio.AbstractC20204w
                public C20205x timeout() {
                    return C20205x.this;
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
    public static AbstractC20204w m7410a(File file) throws FileNotFoundException {
        if (file != null) {
            return m7409a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    @IgnoreJRERequirement
    /* renamed from: a */
    public static AbstractC20204w m7403a(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return m7409a(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    /* renamed from: b */
    public static AbstractC20203v m7400b(File file) throws FileNotFoundException {
        if (file != null) {
            return m7407a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: c */
    public static AbstractC20203v m7397c(File file) throws FileNotFoundException {
        if (file != null) {
            return m7407a(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    @IgnoreJRERequirement
    /* renamed from: b */
    public static AbstractC20203v m7398b(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return m7407a(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    /* renamed from: a */
    public static AbstractC20203v m7411a() {
        return new AbstractC20203v() { // from class: okio.o.3
            @Override // okio.AbstractC20203v, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
            }

            @Override // okio.AbstractC20203v, java.io.Flushable
            public void flush() throws IOException {
            }

            @Override // okio.AbstractC20203v
            public void write(C20173c cVar, long j) throws IOException {
                cVar.mo7338i(j);
            }

            @Override // okio.AbstractC20203v
            public C20205x timeout() {
                return C20205x.f62472c;
            }
        };
    }

    /* renamed from: b */
    public static AbstractC20204w m7399b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            C20167a c = m7396c(socket);
            return c.m7505a(m7408a(socket.getInputStream(), c));
        } else {
            throw new IOException("socket's input stream == null");
        }
    }

    /* renamed from: c */
    private static C20167a m7396c(final Socket socket) {
        return new C20167a() { // from class: okio.o.4
            @Override // okio.C20167a
            /* renamed from: a */
            protected IOException mo7394a(@Nullable IOException iOException) {
                SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
                if (iOException != null) {
                    socketTimeoutException.initCause(iOException);
                }
                return socketTimeoutException;
            }

            @Override // okio.C20167a
            /* renamed from: a */
            protected void mo7395a() {
                try {
                    socket.close();
                } catch (AssertionError e) {
                    if (C20188o.m7405a(e)) {
                        Logger logger = C20188o.f62434a;
                        Level level = Level.WARNING;
                        logger.log(level, "Failed to close timed out socket " + socket, (Throwable) e);
                        return;
                    }
                    throw e;
                } catch (Exception e2) {
                    Logger logger2 = C20188o.f62434a;
                    Level level2 = Level.WARNING;
                    logger2.log(level2, "Failed to close timed out socket " + socket, (Throwable) e2);
                }
            }
        };
    }

    /* renamed from: a */
    static boolean m7405a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
