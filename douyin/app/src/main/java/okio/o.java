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

/* compiled from: Okio.java */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a  reason: collision with root package name */
    static final Logger f10578a = Logger.getLogger(o.class.getName());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Okio.java */
    /* loaded from: classes2.dex */
    public final class a implements w {
        final /* synthetic */ y o0;
        final /* synthetic */ OutputStream p0;

        a(y yVar, OutputStream outputStream) {
            this.o0 = yVar;
            this.p0 = outputStream;
        }

        @Override // okio.w
        public y a() {
            return this.o0;
        }

        @Override // okio.w
        public void b(okio.c cVar, long j) throws IOException {
            a0.a(cVar.p0, 0L, j);
            while (j > 0) {
                this.o0.e();
                t tVar = cVar.o0;
                int min = (int) Math.min(j, tVar.f10585c - tVar.f10584b);
                this.p0.write(tVar.f10583a, tVar.f10584b, min);
                tVar.f10584b += min;
                long j2 = min;
                j -= j2;
                cVar.p0 -= j2;
                if (tVar.f10584b == tVar.f10585c) {
                    cVar.o0 = tVar.b();
                    u.a(tVar);
                }
            }
        }

        @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.p0.close();
        }

        @Override // okio.w, java.io.Flushable
        public void flush() throws IOException {
            this.p0.flush();
        }

        public String toString() {
            return "sink(" + this.p0 + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Okio.java */
    /* loaded from: classes2.dex */
    public final class b implements x {
        final /* synthetic */ y o0;
        final /* synthetic */ InputStream p0;

        b(y yVar, InputStream inputStream) {
            this.o0 = yVar;
            this.p0 = inputStream;
        }

        @Override // okio.x
        public y a() {
            return this.o0;
        }

        @Override // okio.x
        public long c(okio.c cVar, long j) throws IOException {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (i == 0) {
                return 0L;
            } else {
                try {
                    this.o0.e();
                    t e = cVar.e(1);
                    int read = this.p0.read(e.f10583a, e.f10585c, (int) Math.min(j, 8192 - e.f10585c));
                    if (read == -1) {
                        return -1L;
                    }
                    e.f10585c += read;
                    long j2 = read;
                    cVar.p0 += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (o.a(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.p0.close();
        }

        public String toString() {
            return "source(" + this.p0 + ")";
        }
    }

    /* compiled from: Okio.java */
    /* loaded from: classes2.dex */
    final class c implements w {
        c() {
        }

        @Override // okio.w
        public y a() {
            return y.f10590d;
        }

        @Override // okio.w
        public void b(okio.c cVar, long j) throws IOException {
            cVar.skip(j);
        }

        @Override // okio.w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // okio.w, java.io.Flushable
        public void flush() throws IOException {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Okio.java */
    /* loaded from: classes2.dex */
    public final class d extends okio.a {
        final /* synthetic */ Socket l;

        d(Socket socket) {
            this.l = socket;
        }

        @Override // okio.a
        protected IOException b(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // okio.a
        protected void i() {
            try {
                this.l.close();
            } catch (AssertionError e) {
                if (o.a(e)) {
                    Logger logger = o.f10578a;
                    Level level = Level.WARNING;
                    logger.log(level, "Failed to close timed out socket " + this.l, (Throwable) e);
                    return;
                }
                throw e;
            } catch (Exception e2) {
                Logger logger2 = o.f10578a;
                Level level2 = Level.WARNING;
                logger2.log(level2, "Failed to close timed out socket " + this.l, (Throwable) e2);
            }
        }
    }

    private o() {
    }

    public static e a(x xVar) {
        return new s(xVar);
    }

    @IgnoreJRERequirement
    public static x b(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return a(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static x c(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static okio.d a(w wVar) {
        return new r(wVar);
    }

    public static w a(OutputStream outputStream) {
        return a(outputStream, new y());
    }

    public static w b(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    private static okio.a c(Socket socket) {
        return new d(socket);
    }

    private static w a(OutputStream outputStream, y yVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        } else if (yVar != null) {
            return new a(yVar, outputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static x b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            okio.a c2 = c(socket);
            return c2.a(a(socket.getInputStream(), c2));
        } else {
            throw new IOException("socket's input stream == null");
        }
    }

    public static w a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            okio.a c2 = c(socket);
            return c2.a(a(socket.getOutputStream(), c2));
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    public static x a(InputStream inputStream) {
        return a(inputStream, new y());
    }

    private static x a(InputStream inputStream, y yVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (yVar != null) {
            return new b(yVar, inputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static w a(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    @IgnoreJRERequirement
    public static w a(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return a(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static w a() {
        return new c();
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
