package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okhttp3.internal.C20026c;
import okhttp3.internal.http2.C20079b;
import okio.AbstractC20178e;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import okio.C20205x;
import org.eclipse.jetty.http.AbstractC20557o;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.http2.f */
/* loaded from: classes.dex */
public final class C20100f implements Closeable {

    /* renamed from: a */
    static final Logger f62014a = Logger.getLogger(C20082c.class.getName());

    /* renamed from: b */
    final C20079b.C20080a f62015b;

    /* renamed from: c */
    private final AbstractC20178e f62016c;

    /* renamed from: d */
    private final C20101a f62017d;

    /* renamed from: e */
    private final boolean f62018e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.http2.f$b */
    /* loaded from: classes.dex */
    public interface AbstractC20102b {
        /* renamed from: a */
        void mo8026a();

        /* renamed from: a */
        void mo8025a(int i, int i2, int i3, boolean z);

        /* renamed from: a */
        void mo8024a(int i, int i2, List<C20077a> list) throws IOException;

        /* renamed from: a */
        void mo8023a(int i, long j);

        /* renamed from: a */
        void mo8022a(int i, String str, ByteString byteString, String str2, int i2, long j);

        /* renamed from: a */
        void mo8021a(int i, ErrorCode errorCode);

        /* renamed from: a */
        void mo8020a(int i, ErrorCode errorCode, ByteString byteString);

        /* renamed from: a */
        void mo8019a(boolean z, int i, int i2);

        /* renamed from: a */
        void mo8018a(boolean z, int i, int i2, List<C20077a> list);

        /* renamed from: a */
        void mo8017a(boolean z, int i, AbstractC20178e eVar, int i2) throws IOException;

        /* renamed from: a */
        void mo8016a(boolean z, C20112k kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20100f(AbstractC20178e eVar, boolean z) {
        this.f62016c = eVar;
        this.f62018e = z;
        this.f62017d = new C20101a(this.f62016c);
        this.f62015b = new C20079b.C20080a(4096, this.f62017d);
    }

    /* renamed from: a */
    public void m8040a(AbstractC20102b bVar) throws IOException {
        if (!this.f62018e) {
            ByteString d = this.f62016c.mo7345d(C20082c.f61909a.size());
            if (f62014a.isLoggable(Level.FINE)) {
                f62014a.fine(C20026c.m8325a("<< CONNECTION %s", d.hex()));
            }
            if (!C20082c.f61909a.equals(d)) {
                throw C20082c.m8098b("Expected a connection header but was %s", d.utf8());
            }
        } else if (!m8036a(true, bVar)) {
            throw C20082c.m8098b("Required SETTINGS preface not received", new Object[0]);
        }
    }

    /* renamed from: a */
    public boolean m8036a(boolean z, AbstractC20102b bVar) throws IOException {
        try {
            this.f62016c.mo7362a(9L);
            int a = m8037a(this.f62016c);
            if (a < 0 || a > 16384) {
                throw C20082c.m8098b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a));
            }
            byte i = (byte) (this.f62016c.mo7339i() & 255);
            if (!z || i == 4) {
                byte i2 = (byte) (this.f62016c.mo7339i() & 255);
                int k = this.f62016c.mo7336k() & Integer.MAX_VALUE;
                if (f62014a.isLoggable(Level.FINE)) {
                    f62014a.fine(C20082c.m8099a(true, k, a, i, i2));
                }
                switch (i) {
                    case 0:
                        m8035b(bVar, a, i2, k);
                        break;
                    case 1:
                        m8038a(bVar, a, i2, k);
                        break;
                    case 2:
                        m8034c(bVar, a, i2, k);
                        break;
                    case 3:
                        m8033d(bVar, a, i2, k);
                        break;
                    case 4:
                        m8032e(bVar, a, i2, k);
                        break;
                    case 5:
                        m8031f(bVar, a, i2, k);
                        break;
                    case 6:
                        m8030g(bVar, a, i2, k);
                        break;
                    case 7:
                        m8029h(bVar, a, i2, k);
                        break;
                    case 8:
                        m8028i(bVar, a, i2, k);
                        break;
                    default:
                        this.f62016c.mo7338i(a);
                        break;
                }
                return true;
            }
            throw C20082c.m8098b("Expected a SETTINGS frame but was %s", Byte.valueOf(i));
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private void m8038a(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = (b & 1) != 0;
            if ((b & 8) != 0) {
                s = (short) (this.f62016c.mo7339i() & 255);
            }
            if ((b & AbstractC20557o.f63715b) != 0) {
                m8039a(bVar, i2);
                i -= 5;
            }
            bVar.mo8018a(z, i2, -1, m8041a(m8042a(i, b, s), s, b, i2));
            return;
        }
        throw C20082c.m8098b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    /* renamed from: a */
    private List<C20077a> m8041a(int i, short s, byte b, int i2) throws IOException {
        C20101a aVar = this.f62017d;
        aVar.f62022d = i;
        aVar.f62019a = i;
        aVar.f62023e = s;
        aVar.f62020b = b;
        aVar.f62021c = i2;
        this.f62015b.m8123b();
        return this.f62015b.m8121c();
    }

    /* renamed from: b */
    private void m8035b(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = true;
            boolean z2 = (b & 1) != 0;
            if ((b & AbstractC20557o.f63715b) == 0) {
                z = false;
            }
            if (!z) {
                if ((b & 8) != 0) {
                    s = (short) (this.f62016c.mo7339i() & 255);
                }
                bVar.mo8017a(z2, i2, this.f62016c, m8042a(i, b, s));
                this.f62016c.mo7338i(s);
                return;
            }
            throw C20082c.m8098b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        throw C20082c.m8098b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
    }

    /* renamed from: c */
    private void m8034c(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        if (i != 5) {
            throw C20082c.m8098b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        } else if (i2 != 0) {
            m8039a(bVar, i2);
        } else {
            throw C20082c.m8098b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
    }

    /* renamed from: a */
    private void m8039a(AbstractC20102b bVar, int i) throws IOException {
        int k = this.f62016c.mo7336k();
        bVar.mo8025a(i, k & Integer.MAX_VALUE, (this.f62016c.mo7339i() & 255) + 1, (Integer.MIN_VALUE & k) != 0);
    }

    /* renamed from: d */
    private void m8033d(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw C20082c.m8098b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        } else if (i2 != 0) {
            int k = this.f62016c.mo7336k();
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(k);
            if (fromHttp2 != null) {
                bVar.mo8021a(i2, fromHttp2);
                return;
            }
            throw C20082c.m8098b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(k));
        } else {
            throw C20082c.m8098b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
    }

    /* renamed from: e */
    private void m8032e(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            throw C20082c.m8098b("TYPE_SETTINGS streamId != 0", new Object[0]);
        } else if ((b & 1) != 0) {
            if (i == 0) {
                bVar.mo8026a();
                return;
            }
            throw C20082c.m8098b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
        } else if (i % 6 == 0) {
            C20112k kVar = new C20112k();
            for (int i3 = 0; i3 < i; i3 += 6) {
                int j = this.f62016c.mo7337j() & 65535;
                int k = this.f62016c.mo7336k();
                switch (j) {
                    case 2:
                        if (!(k == 0 || k == 1)) {
                            throw C20082c.m8098b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                        break;
                    case 3:
                        j = 4;
                        break;
                    case 4:
                        j = 7;
                        if (k >= 0) {
                            break;
                        } else {
                            throw C20082c.m8098b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                    case 5:
                        if (k >= 16384 && k <= 16777215) {
                            break;
                        } else {
                            throw C20082c.m8098b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(k));
                        }
                        break;
                }
                kVar.m7955a(j, k);
            }
            bVar.mo8016a(false, kVar);
        } else {
            throw C20082c.m8098b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
    }

    /* renamed from: f */
    private void m8031f(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            if ((b & 8) != 0) {
                s = (short) (this.f62016c.mo7339i() & 255);
            }
            bVar.mo8024a(i2, this.f62016c.mo7336k() & Integer.MAX_VALUE, m8041a(m8042a(i - 4, b, s), s, b, i2));
            return;
        }
        throw C20082c.m8098b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
    }

    /* renamed from: g */
    private void m8030g(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        boolean z = false;
        if (i != 8) {
            throw C20082c.m8098b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int k = this.f62016c.mo7336k();
            int k2 = this.f62016c.mo7336k();
            if ((b & 1) != 0) {
                z = true;
            }
            bVar.mo8019a(z, k, k2);
        } else {
            throw C20082c.m8098b("TYPE_PING streamId != 0", new Object[0]);
        }
    }

    /* renamed from: h */
    private void m8029h(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        if (i < 8) {
            throw C20082c.m8098b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int k = this.f62016c.mo7336k();
            int k2 = this.f62016c.mo7336k();
            int i3 = i - 8;
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(k2);
            if (fromHttp2 != null) {
                ByteString byteString = ByteString.EMPTY;
                if (i3 > 0) {
                    byteString = this.f62016c.mo7345d(i3);
                }
                bVar.mo8020a(k, fromHttp2, byteString);
                return;
            }
            throw C20082c.m8098b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(k2));
        } else {
            throw C20082c.m8098b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
    }

    /* renamed from: i */
    private void m8028i(AbstractC20102b bVar, int i, byte b, int i2) throws IOException {
        if (i == 4) {
            long k = this.f62016c.mo7336k() & 2147483647L;
            if (k != 0) {
                bVar.mo8023a(i2, k);
                return;
            }
            throw C20082c.m8098b("windowSizeIncrement was 0", Long.valueOf(k));
        }
        throw C20082c.m8098b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f62016c.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: okhttp3.internal.http2.f$a */
    /* loaded from: classes.dex */
    public static final class C20101a implements AbstractC20204w {

        /* renamed from: a */
        int f62019a;

        /* renamed from: b */
        byte f62020b;

        /* renamed from: c */
        int f62021c;

        /* renamed from: d */
        int f62022d;

        /* renamed from: e */
        short f62023e;

        /* renamed from: f */
        private final AbstractC20178e f62024f;

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        C20101a(AbstractC20178e eVar) {
            this.f62024f = eVar;
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            while (true) {
                int i = this.f62022d;
                if (i == 0) {
                    this.f62024f.mo7338i(this.f62023e);
                    this.f62023e = (short) 0;
                    if ((this.f62020b & 4) != 0) {
                        return -1L;
                    }
                    m8027a();
                } else {
                    long b = this.f62024f.mo345b(cVar, Math.min(j, i));
                    if (b == -1) {
                        return -1L;
                    }
                    this.f62022d = (int) (this.f62022d - b);
                    return b;
                }
            }
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return this.f62024f.timeout();
        }

        /* renamed from: a */
        private void m8027a() throws IOException {
            int i = this.f62021c;
            int a = C20100f.m8037a(this.f62024f);
            this.f62022d = a;
            this.f62019a = a;
            byte i2 = (byte) (this.f62024f.mo7339i() & 255);
            this.f62020b = (byte) (this.f62024f.mo7339i() & 255);
            if (C20100f.f62014a.isLoggable(Level.FINE)) {
                C20100f.f62014a.fine(C20082c.m8099a(true, this.f62021c, this.f62019a, i2, this.f62020b));
            }
            this.f62021c = this.f62024f.mo7336k() & Integer.MAX_VALUE;
            if (i2 != 9) {
                throw C20082c.m8098b("%s != TYPE_CONTINUATION", Byte.valueOf(i2));
            } else if (this.f62021c != i) {
                throw C20082c.m8098b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    static int m8037a(AbstractC20178e eVar) throws IOException {
        return (eVar.mo7339i() & 255) | ((eVar.mo7339i() & 255) << 16) | ((eVar.mo7339i() & 255) << 8);
    }

    /* renamed from: a */
    static int m8042a(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw C20082c.m8098b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
