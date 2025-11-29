package h;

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
/* loaded from: classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    static final Logger f12513a = Logger.getLogger(p.class.getName());

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Okio.java */
    /* loaded from: classes.dex */
    public final class a implements x {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z f12514a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ OutputStream f12515b;

        a(z zVar, OutputStream outputStream) {
            this.f12514a = zVar;
            this.f12515b = outputStream;
        }

        @Override // h.x
        public z U() {
            return this.f12514a;
        }

        @Override // h.x
        public void b(h.c cVar, long j2) throws IOException {
            b0.a(cVar.f12468b, 0L, j2);
            while (j2 > 0) {
                this.f12514a.e();
                u uVar = cVar.f12467a;
                int min = (int) Math.min(j2, uVar.f12543c - uVar.f12542b);
                this.f12515b.write(uVar.f12541a, uVar.f12542b, min);
                uVar.f12542b += min;
                long j3 = min;
                j2 -= j3;
                cVar.f12468b -= j3;
                if (uVar.f12542b == uVar.f12543c) {
                    cVar.f12467a = uVar.b();
                    v.a(uVar);
                }
            }
        }

        @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f12515b.close();
        }

        @Override // h.x, java.io.Flushable
        public void flush() throws IOException {
            this.f12515b.flush();
        }

        public String toString() {
            return "sink(" + this.f12515b + ")";
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Okio.java */
    /* loaded from: classes.dex */
    public final class b implements y {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ z f12516a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ InputStream f12517b;

        b(z zVar, InputStream inputStream) {
            this.f12516a = zVar;
            this.f12517b = inputStream;
        }

        @Override // h.y
        public z U() {
            return this.f12516a;
        }

        @Override // h.y
        public long c(h.c cVar, long j2) throws IOException {
            if (j2 < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j2);
            } else if (j2 == 0) {
                return 0L;
            } else {
                try {
                    this.f12516a.e();
                    u e2 = cVar.e(1);
                    int read = this.f12517b.read(e2.f12541a, e2.f12543c, (int) Math.min(j2, 8192 - e2.f12543c));
                    if (read == -1) {
                        return -1L;
                    }
                    e2.f12543c += read;
                    long j3 = read;
                    cVar.f12468b += j3;
                    return j3;
                } catch (AssertionError e3) {
                    if (p.a(e3)) {
                        throw new IOException(e3);
                    }
                    throw e3;
                }
            }
        }

        @Override // h.y, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f12517b.close();
        }

        public String toString() {
            return "source(" + this.f12517b + ")";
        }
    }

    /* compiled from: Okio.java */
    /* loaded from: classes.dex */
    final class c implements x {
        c() {
        }

        @Override // h.x
        public z U() {
            return z.NONE;
        }

        @Override // h.x
        public void b(h.c cVar, long j2) throws IOException {
            cVar.skip(j2);
        }

        @Override // h.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // h.x, java.io.Flushable
        public void flush() throws IOException {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Okio.java */
    /* loaded from: classes.dex */
    public final class d extends h.a {

        /* renamed from: k  reason: collision with root package name */
        final /* synthetic */ Socket f12518k;

        d(Socket socket) {
            this.f12518k = socket;
        }

        @Override // h.a
        protected IOException b(@Nullable IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        @Override // h.a
        protected void i() {
            try {
                this.f12518k.close();
            } catch (AssertionError e2) {
                if (p.a(e2)) {
                    Logger logger = p.f12513a;
                    Level level = Level.WARNING;
                    logger.log(level, "Failed to close timed out socket " + this.f12518k, (Throwable) e2);
                    return;
                }
                throw e2;
            } catch (Exception e3) {
                Logger logger2 = p.f12513a;
                Level level2 = Level.WARNING;
                logger2.log(level2, "Failed to close timed out socket " + this.f12518k, (Throwable) e3);
            }
        }
    }

    private p() {
    }

    public static e a(y yVar) {
        return new t(yVar);
    }

    @IgnoreJRERequirement
    public static y b(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return a(Files.newInputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static y c(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileInputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    public static h.d a(x xVar) {
        return new s(xVar);
    }

    public static x a(OutputStream outputStream) {
        return a(outputStream, new z());
    }

    public static x b(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileOutputStream(file));
        }
        throw new IllegalArgumentException("file == null");
    }

    private static h.a c(Socket socket) {
        return new d(socket);
    }

    private static x a(OutputStream outputStream, z zVar) {
        if (outputStream == null) {
            throw new IllegalArgumentException("out == null");
        } else if (zVar != null) {
            return new a(zVar, outputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static y b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            h.a c2 = c(socket);
            return c2.a(a(socket.getInputStream(), c2));
        } else {
            throw new IOException("socket's input stream == null");
        }
    }

    public static x a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            h.a c2 = c(socket);
            return c2.a(a(socket.getOutputStream(), c2));
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    public static y a(InputStream inputStream) {
        return a(inputStream, new z());
    }

    private static y a(InputStream inputStream, z zVar) {
        if (inputStream == null) {
            throw new IllegalArgumentException("in == null");
        } else if (zVar != null) {
            return new b(zVar, inputStream);
        } else {
            throw new IllegalArgumentException("timeout == null");
        }
    }

    public static x a(File file) throws FileNotFoundException {
        if (file != null) {
            return a(new FileOutputStream(file, true));
        }
        throw new IllegalArgumentException("file == null");
    }

    @IgnoreJRERequirement
    public static x a(Path path, OpenOption... openOptionArr) throws IOException {
        if (path != null) {
            return a(Files.newOutputStream(path, openOptionArr));
        }
        throw new IllegalArgumentException("path == null");
    }

    public static x a() {
        return new c();
    }

    static boolean a(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }
}
