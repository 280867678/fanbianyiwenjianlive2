package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UShort;
import okhttp3.internal.http2.b;
import okio.ByteString;
import okio.c;
import okio.e;
import okio.x;
import okio.y;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Http2Reader.java */
/* loaded from: classes2.dex */
public final class f implements Closeable {
    static final Logger s0 = Logger.getLogger(c.class.getName());
    private final e o0;
    private final a p0;
    private final boolean q0;
    final b.a r0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* loaded from: classes2.dex */
    public static final class a implements x {
        private final e o0;
        int p0;
        byte q0;
        int r0;
        int s0;
        short t0;

        a(e eVar) {
            this.o0 = eVar;
        }

        private void b() throws IOException {
            int i = this.r0;
            int a2 = f.a(this.o0);
            this.s0 = a2;
            this.p0 = a2;
            byte readByte = (byte) (this.o0.readByte() & 255);
            this.q0 = (byte) (this.o0.readByte() & 255);
            if (f.s0.isLoggable(Level.FINE)) {
                f.s0.fine(c.a(true, this.r0, this.p0, readByte, this.q0));
            }
            this.r0 = this.o0.readInt() & Integer.MAX_VALUE;
            if (readByte != 9) {
                throw c.b("%s != TYPE_CONTINUATION", Byte.valueOf(readByte));
            } else if (this.r0 != i) {
                throw c.b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }

        @Override // okio.x
        public y a() {
            return this.o0.a();
        }

        @Override // okio.x
        public long c(c cVar, long j) throws IOException {
            while (true) {
                int i = this.s0;
                if (i == 0) {
                    this.o0.skip(this.t0);
                    this.t0 = (short) 0;
                    if ((this.q0 & 4) != 0) {
                        return -1L;
                    }
                    b();
                } else {
                    long c2 = this.o0.c(cVar, Math.min(j, i));
                    if (c2 == -1) {
                        return -1L;
                    }
                    this.s0 = (int) (this.s0 - c2);
                    return c2;
                }
            }
        }

        @Override // okio.x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* loaded from: classes2.dex */
    public interface b {
        void a();

        void a(int i, int i2, int i3, boolean z);

        void a(int i, int i2, List<okhttp3.internal.http2.a> list) throws IOException;

        void a(int i, long j);

        void a(int i, String str, ByteString byteString, String str2, int i2, long j);

        void a(int i, ErrorCode errorCode);

        void a(int i, ErrorCode errorCode, ByteString byteString);

        void a(boolean z, int i, int i2);

        void a(boolean z, int i, int i2, List<okhttp3.internal.http2.a> list);

        void a(boolean z, int i, e eVar, int i2) throws IOException;

        void a(boolean z, k kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(e eVar, boolean z) {
        this.o0 = eVar;
        this.q0 = z;
        this.p0 = new a(this.o0);
        this.r0 = new b.a(4096, this.p0);
    }

    private void b(b bVar, int i, byte b2, int i2) throws IOException {
        if (i < 8) {
            throw c.b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int readInt = this.o0.readInt();
            int readInt2 = this.o0.readInt();
            int i3 = i - 8;
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt2);
            if (fromHttp2 != null) {
                ByteString byteString = ByteString.EMPTY;
                if (i3 > 0) {
                    byteString = this.o0.e(i3);
                }
                bVar.a(readInt, fromHttp2, byteString);
                return;
            }
            throw c.b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(readInt2));
        } else {
            throw c.b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
    }

    private void c(b bVar, int i, byte b2, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = (b2 & 1) != 0;
            if ((b2 & 8) != 0) {
                s = (short) (this.o0.readByte() & 255);
            }
            if ((b2 & 32) != 0) {
                a(bVar, i2);
                i -= 5;
            }
            bVar.a(z, i2, -1, a(a(i, b2, s), s, b2, i2));
            return;
        }
        throw c.b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    private void d(b bVar, int i, byte b2, int i2) throws IOException {
        boolean z = false;
        if (i != 8) {
            throw c.b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int readInt = this.o0.readInt();
            int readInt2 = this.o0.readInt();
            if ((b2 & 1) != 0) {
                z = true;
            }
            bVar.a(z, readInt, readInt2);
        } else {
            throw c.b("TYPE_PING streamId != 0", new Object[0]);
        }
    }

    private void e(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 5) {
            throw c.b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        } else if (i2 != 0) {
            a(bVar, i2);
        } else {
            throw c.b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
    }

    private void f(b bVar, int i, byte b2, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            if ((b2 & 8) != 0) {
                s = (short) (this.o0.readByte() & 255);
            }
            bVar.a(i2, this.o0.readInt() & Integer.MAX_VALUE, a(a(i - 4, b2, s), s, b2, i2));
            return;
        }
        throw c.b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
    }

    private void g(b bVar, int i, byte b2, int i2) throws IOException {
        if (i != 4) {
            throw c.b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        } else if (i2 != 0) {
            int readInt = this.o0.readInt();
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(readInt);
            if (fromHttp2 != null) {
                bVar.a(i2, fromHttp2);
                return;
            }
            throw c.b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(readInt));
        } else {
            throw c.b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
    }

    private void h(b bVar, int i, byte b2, int i2) throws IOException {
        if (i2 != 0) {
            throw c.b("TYPE_SETTINGS streamId != 0", new Object[0]);
        } else if ((b2 & 1) != 0) {
            if (i == 0) {
                bVar.a();
                return;
            }
            throw c.b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
        } else if (i % 6 == 0) {
            k kVar = new k();
            for (int i3 = 0; i3 < i; i3 += 6) {
                int readShort = this.o0.readShort() & UShort.MAX_VALUE;
                int readInt = this.o0.readInt();
                switch (readShort) {
                    case 2:
                        if (!(readInt == 0 || readInt == 1)) {
                            throw c.b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                        break;
                    case 3:
                        readShort = 4;
                        break;
                    case 4:
                        readShort = 7;
                        if (readInt >= 0) {
                            break;
                        } else {
                            throw c.b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                    case 5:
                        if (readInt >= 16384 && readInt <= 16777215) {
                            break;
                        } else {
                            throw c.b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(readInt));
                        }
                        break;
                }
                kVar.a(readShort, readInt);
            }
            bVar.a(false, kVar);
        } else {
            throw c.b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
    }

    private void i(b bVar, int i, byte b2, int i2) throws IOException {
        if (i == 4) {
            long readInt = this.o0.readInt() & 2147483647L;
            if (readInt != 0) {
                bVar.a(i2, readInt);
                return;
            }
            throw c.b("windowSizeIncrement was 0", Long.valueOf(readInt));
        }
        throw c.b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
    }

    public void a(b bVar) throws IOException {
        if (!this.q0) {
            ByteString e = this.o0.e(c.f10478a.size());
            if (s0.isLoggable(Level.FINE)) {
                s0.fine(okhttp3.i0.c.a("<< CONNECTION %s", e.hex()));
            }
            if (!c.f10478a.equals(e)) {
                throw c.b("Expected a connection header but was %s", e.utf8());
            }
        } else if (!a(true, bVar)) {
            throw c.b("Required SETTINGS preface not received", new Object[0]);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.o0.close();
    }

    public boolean a(boolean z, b bVar) throws IOException {
        try {
            this.o0.i(9L);
            int a2 = a(this.o0);
            if (a2 < 0 || a2 > 16384) {
                throw c.b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a2));
            }
            byte readByte = (byte) (this.o0.readByte() & 255);
            if (!z || readByte == 4) {
                byte readByte2 = (byte) (this.o0.readByte() & 255);
                int readInt = this.o0.readInt() & Integer.MAX_VALUE;
                if (s0.isLoggable(Level.FINE)) {
                    s0.fine(c.a(true, readInt, a2, readByte, readByte2));
                }
                switch (readByte) {
                    case 0:
                        a(bVar, a2, readByte2, readInt);
                        break;
                    case 1:
                        c(bVar, a2, readByte2, readInt);
                        break;
                    case 2:
                        e(bVar, a2, readByte2, readInt);
                        break;
                    case 3:
                        g(bVar, a2, readByte2, readInt);
                        break;
                    case 4:
                        h(bVar, a2, readByte2, readInt);
                        break;
                    case 5:
                        f(bVar, a2, readByte2, readInt);
                        break;
                    case 6:
                        d(bVar, a2, readByte2, readInt);
                        break;
                    case 7:
                        b(bVar, a2, readByte2, readInt);
                        break;
                    case 8:
                        i(bVar, a2, readByte2, readInt);
                        break;
                    default:
                        this.o0.skip(a2);
                        break;
                }
                return true;
            }
            throw c.b("Expected a SETTINGS frame but was %s", Byte.valueOf(readByte));
        } catch (IOException unused) {
            return false;
        }
    }

    private List<okhttp3.internal.http2.a> a(int i, short s, byte b2, int i2) throws IOException {
        a aVar = this.p0;
        aVar.s0 = i;
        aVar.p0 = i;
        aVar.t0 = s;
        aVar.q0 = b2;
        aVar.r0 = i2;
        this.r0.d();
        return this.r0.a();
    }

    private void a(b bVar, int i, byte b2, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = true;
            boolean z2 = (b2 & 1) != 0;
            if ((b2 & 32) == 0) {
                z = false;
            }
            if (!z) {
                if ((b2 & 8) != 0) {
                    s = (short) (this.o0.readByte() & 255);
                }
                bVar.a(z2, i2, this.o0, a(i, b2, s));
                this.o0.skip(s);
                return;
            }
            throw c.b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        throw c.b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
    }

    private void a(b bVar, int i) throws IOException {
        int readInt = this.o0.readInt();
        bVar.a(i, readInt & Integer.MAX_VALUE, (this.o0.readByte() & 255) + 1, (Integer.MIN_VALUE & readInt) != 0);
    }

    static int a(e eVar) throws IOException {
        return (eVar.readByte() & 255) | ((eVar.readByte() & 255) << 16) | ((eVar.readByte() & 255) << 8);
    }

    static int a(int i, byte b2, short s) throws IOException {
        if ((b2 & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw c.b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
