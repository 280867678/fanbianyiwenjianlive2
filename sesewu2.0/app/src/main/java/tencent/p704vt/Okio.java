package tencent.p704vt;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;
import tencent.p583s1.outline;

/* renamed from: tencent.vt.o */
/* loaded from: classes.dex */
public final class Okio {

    /* renamed from: a */
    public static final Logger f22808a = Logger.getLogger(Okio.class.getName());

    /* compiled from: Okio.java */
    /* renamed from: tencent.vt.o$a */
    /* loaded from: classes.dex */
    public class C5971a implements Sink {

        /* renamed from: a */
        public final /* synthetic */ Timeout f22809a;

        /* renamed from: b */
        public final /* synthetic */ OutputStream f22810b;

        public C5971a(Timeout zVar, OutputStream outputStream) {
            this.f22809a = zVar;
            this.f22810b = outputStream;
        }

        @Override // tencent.p704vt.Sink, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f22810b.close();
        }

        @Override // tencent.p704vt.Sink
        /* renamed from: d */
        public Timeout mo2043d() {
            return this.f22809a;
        }

        @Override // tencent.p704vt.Sink, java.io.Flushable
        public void flush() {
            this.f22810b.flush();
        }

        @Override // tencent.p704vt.Sink
        /* renamed from: i */
        public void mo2042i(C5969f fVar, long j) {
            C5965a0.m2142b(fVar.f22791b, 0L, j);
            while (j > 0) {
                this.f22809a.mo2034f();
                Segment uVar = fVar.f22790a;
                int min = (int) Math.min(j, uVar.f22825c - uVar.f22824b);
                this.f22810b.write(uVar.f22823a, uVar.f22824b, min);
                int i = uVar.f22824b + min;
                uVar.f22824b = i;
                long j2 = min;
                j -= j2;
                fVar.f22791b -= j2;
                if (i == uVar.f22825c) {
                    fVar.f22790a = uVar.m2062a();
                    SegmentPool.m2058a(uVar);
                }
            }
        }

        public String toString() {
            StringBuilder T = outline.m3646T("sink(");
            T.append(this.f22810b);
            T.append(")");
            return T.toString();
        }
    }

    /* compiled from: Okio.java */
    /* renamed from: tencent.vt.o$b */
    /* loaded from: classes.dex */
    public class C5972b implements AbstractC5977y {

        /* renamed from: a */
        public final /* synthetic */ Timeout f22811a;

        /* renamed from: b */
        public final /* synthetic */ InputStream f22812b;

        public C5972b(Timeout zVar, InputStream inputStream) {
            this.f22811a = zVar;
            this.f22812b = inputStream;
        }

        @Override // tencent.p704vt.AbstractC5977y
        /* renamed from: L */
        public long mo2041L(C5969f fVar, long j) {
            int i = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i < 0) {
                throw new IllegalArgumentException(outline.m3665A("byteCount < 0: ", j));
            } else if (i == 0) {
                return 0L;
            } else {
                try {
                    this.f22811a.mo2034f();
                    Segment u0 = fVar.m2116u0(1);
                    int read = this.f22812b.read(u0.f22823a, u0.f22825c, (int) Math.min(j, 8192 - u0.f22825c));
                    if (read == -1) {
                        return -1L;
                    }
                    u0.f22825c += read;
                    long j2 = read;
                    fVar.f22791b += j2;
                    return j2;
                } catch (AssertionError e) {
                    if (Okio.m2100b(e)) {
                        throw new IOException(e);
                    }
                    throw e;
                }
            }
        }

        @Override // tencent.p704vt.AbstractC5977y, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f22812b.close();
        }

        @Override // tencent.p704vt.AbstractC5977y
        /* renamed from: d */
        public Timeout mo2040d() {
            return this.f22811a;
        }

        public String toString() {
            StringBuilder T = outline.m3646T("source(");
            T.append(this.f22812b);
            T.append(")");
            return T.toString();
        }
    }

    /* renamed from: a */
    public static Sink m2101a(File file) {
        if (file != null) {
            return m2098d(new FileOutputStream(file, true), new Timeout());
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: b */
    public static boolean m2100b(AssertionError assertionError) {
        return (assertionError.getCause() == null || assertionError.getMessage() == null || !assertionError.getMessage().contains("getsockname failed")) ? false : true;
    }

    /* renamed from: c */
    public static Sink m2099c(File file) {
        if (file != null) {
            return m2098d(new FileOutputStream(file), new Timeout());
        }
        throw new IllegalArgumentException("file == null");
    }

    /* renamed from: d */
    public static Sink m2098d(OutputStream outputStream, Timeout zVar) {
        if (outputStream != null) {
            return new C5971a(zVar, outputStream);
        }
        throw new IllegalArgumentException("out == null");
    }

    /* renamed from: e */
    public static Sink m2097e(Socket socket) {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getOutputStream() != null) {
            C5974q qVar = new C5974q(socket);
            return new AsyncTimeout(qVar, m2098d(socket.getOutputStream(), qVar));
        } else {
            throw new IOException("socket's output stream == null");
        }
    }

    /* renamed from: f */
    public static AbstractC5977y m2096f(InputStream inputStream) {
        return m2095g(inputStream, new Timeout());
    }

    /* renamed from: g */
    public static AbstractC5977y m2095g(InputStream inputStream, Timeout zVar) {
        if (inputStream != null) {
            return new C5972b(zVar, inputStream);
        }
        throw new IllegalArgumentException("in == null");
    }

    /* renamed from: h */
    public static AbstractC5977y m2094h(Socket socket) {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        } else if (socket.getInputStream() != null) {
            C5974q qVar = new C5974q(socket);
            return new C5966b(qVar, m2095g(socket.getInputStream(), qVar));
        } else {
            throw new IOException("socket's input stream == null");
        }
    }
}
