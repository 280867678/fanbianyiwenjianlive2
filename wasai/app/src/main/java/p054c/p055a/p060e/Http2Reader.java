package p054c.p055a.p060e;

import com.zhihu.matisse.filter.Filter;
import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.apache.mina.proxy.handlers.socks.SocksProxyConstants;
import p054c.p055a.Util;
import p054c.p055a.p060e.Hpack;
import p462d.Buffer;
import p462d.BufferedSource;
import p462d.ByteString;
import p462d.Source;
import p462d.Timeout;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: c.a.e.h */
/* loaded from: classes.dex */
public final class Http2Reader implements Closeable {

    /* renamed from: a */
    static final Logger f4700a = Logger.getLogger(Http2.class.getName());

    /* renamed from: b */
    final Hpack.C0842a f4701b;

    /* renamed from: c */
    private final BufferedSource f4702c;

    /* renamed from: d */
    private final C0859a f4703d;

    /* renamed from: e */
    private final boolean f4704e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* renamed from: c.a.e.h$b */
    /* loaded from: classes.dex */
    public interface AbstractC0860b {
        /* renamed from: a */
        void mo21325a();

        /* renamed from: a */
        void mo21324a(int i, int i2, int i3, boolean z);

        /* renamed from: a */
        void mo21323a(int i, int i2, List<Header> list) throws IOException;

        /* renamed from: a */
        void mo21322a(int i, long j);

        /* renamed from: a */
        void mo21321a(int i, ErrorCode bVar);

        /* renamed from: a */
        void mo21320a(int i, ErrorCode bVar, ByteString fVar);

        /* renamed from: a */
        void mo21319a(boolean z, int i, int i2);

        /* renamed from: a */
        void mo21318a(boolean z, int i, int i2, List<Header> list);

        /* renamed from: a */
        void mo21317a(boolean z, int i, BufferedSource eVar, int i2) throws IOException;

        /* renamed from: a */
        void mo21316a(boolean z, Settings nVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Http2Reader(BufferedSource eVar, boolean z) {
        this.f4702c = eVar;
        this.f4704e = z;
        this.f4703d = new C0859a(this.f4702c);
        this.f4701b = new Hpack.C0842a(4096, this.f4703d);
    }

    /* renamed from: a */
    public void m21339a(AbstractC0860b bVar) throws IOException {
        if (!this.f4704e) {
            ByteString d = this.f4702c.mo220d(Http2.f4618a.mo187g());
            if (f4700a.isLoggable(Level.FINE)) {
                f4700a.fine(Util.m21471a("<< CONNECTION %s", d.mo189e()));
            }
            if (!Http2.f4618a.equals(d)) {
                throw Http2.m21381b("Expected a connection header but was %s", d.mo199a());
            }
        } else if (!m21335a(true, bVar)) {
            throw Http2.m21381b("Required SETTINGS preface not received", new Object[0]);
        }
    }

    /* renamed from: a */
    public boolean m21335a(boolean z, AbstractC0860b bVar) throws IOException {
        try {
            this.f4702c.mo230a(9L);
            int a = m21336a(this.f4702c);
            if (a < 0 || a > 16384) {
                throw Http2.m21381b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a));
            }
            byte g = (byte) (this.f4702c.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            if (!z || g == 4) {
                byte g2 = (byte) (this.f4702c.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
                int i = this.f4702c.mo214i() & Filter.MAX;
                if (f4700a.isLoggable(Level.FINE)) {
                    f4700a.fine(Http2.m21382a(true, i, a, g, g2));
                }
                switch (g) {
                    case 0:
                        m21334b(bVar, a, g2, i);
                        break;
                    case 1:
                        m21337a(bVar, a, g2, i);
                        break;
                    case 2:
                        m21333c(bVar, a, g2, i);
                        break;
                    case 3:
                        m21332d(bVar, a, g2, i);
                        break;
                    case 4:
                        m21331e(bVar, a, g2, i);
                        break;
                    case 5:
                        m21330f(bVar, a, g2, i);
                        break;
                    case 6:
                        m21329g(bVar, a, g2, i);
                        break;
                    case 7:
                        m21328h(bVar, a, g2, i);
                        break;
                    case 8:
                        m21327i(bVar, a, g2, i);
                        break;
                    default:
                        this.f4702c.mo213i(a);
                        break;
                }
                return true;
            }
            throw Http2.m21381b("Expected a SETTINGS frame but was %s", Byte.valueOf(g));
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private void m21337a(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = (b & 1) != 0;
            if ((b & 8) != 0) {
                s = (short) (this.f4702c.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            }
            if ((b & 32) != 0) {
                m21338a(bVar, i2);
                i -= 5;
            }
            bVar.mo21318a(z, i2, -1, m21340a(m21341a(i, b, s), s, b, i2));
            return;
        }
        throw Http2.m21381b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    /* renamed from: a */
    private List<Header> m21340a(int i, short s, byte b, int i2) throws IOException {
        C0859a aVar = this.f4703d;
        aVar.f4708d = i;
        aVar.f4705a = i;
        aVar.f4709e = s;
        aVar.f4706b = b;
        aVar.f4707c = i2;
        this.f4701b.m21409a();
        return this.f4701b.m21405b();
    }

    /* renamed from: b */
    private void m21334b(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = true;
            boolean z2 = (b & 1) != 0;
            if ((b & 32) == 0) {
                z = false;
            }
            if (!z) {
                if ((b & 8) != 0) {
                    s = (short) (this.f4702c.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
                }
                bVar.mo21317a(z2, i2, this.f4702c, m21341a(i, b, s));
                this.f4702c.mo213i(s);
                return;
            }
            throw Http2.m21381b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        throw Http2.m21381b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
    }

    /* renamed from: c */
    private void m21333c(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        if (i != 5) {
            throw Http2.m21381b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        } else if (i2 != 0) {
            m21338a(bVar, i2);
        } else {
            throw Http2.m21381b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
    }

    /* renamed from: a */
    private void m21338a(AbstractC0860b bVar, int i) throws IOException {
        int i2 = this.f4702c.mo214i();
        bVar.mo21324a(i, i2 & Filter.MAX, (this.f4702c.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) + 1, (Integer.MIN_VALUE & i2) != 0);
    }

    /* renamed from: d */
    private void m21332d(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw Http2.m21381b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        } else if (i2 != 0) {
            int i3 = this.f4702c.mo214i();
            ErrorCode a = ErrorCode.m21412a(i3);
            if (a != null) {
                bVar.mo21321a(i2, a);
                return;
            }
            throw Http2.m21381b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(i3));
        } else {
            throw Http2.m21381b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
    }

    /* renamed from: e */
    private void m21331e(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            throw Http2.m21381b("TYPE_SETTINGS streamId != 0", new Object[0]);
        } else if ((b & 1) != 0) {
            if (i == 0) {
                bVar.mo21325a();
                return;
            }
            throw Http2.m21381b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
        } else if (i % 6 == 0) {
            Settings nVar = new Settings();
            for (int i3 = 0; i3 < i; i3 += 6) {
                short h = this.f4702c.mo216h();
                int i4 = this.f4702c.mo214i();
                switch (h) {
                    case 2:
                        if (!(i4 == 0 || i4 == 1)) {
                            throw Http2.m21381b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                        break;
                    case 3:
                        h = 4;
                        break;
                    case 4:
                        h = 7;
                        if (i4 >= 0) {
                            break;
                        } else {
                            throw Http2.m21381b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                    case 5:
                        if (i4 >= 16384 && i4 <= 16777215) {
                            break;
                        } else {
                            throw Http2.m21381b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(i4));
                        }
                        break;
                }
                nVar.m21259a(h, i4);
            }
            bVar.mo21316a(false, nVar);
        } else {
            throw Http2.m21381b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
    }

    /* renamed from: f */
    private void m21330f(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            if ((b & 8) != 0) {
                s = (short) (this.f4702c.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            }
            bVar.mo21323a(i2, this.f4702c.mo214i() & Filter.MAX, m21340a(m21341a(i - 4, b, s), s, b, i2));
            return;
        }
        throw Http2.m21381b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
    }

    /* renamed from: g */
    private void m21329g(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        boolean z = false;
        if (i != 8) {
            throw Http2.m21381b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int i3 = this.f4702c.mo214i();
            int i4 = this.f4702c.mo214i();
            if ((b & 1) != 0) {
                z = true;
            }
            bVar.mo21319a(z, i3, i4);
        } else {
            throw Http2.m21381b("TYPE_PING streamId != 0", new Object[0]);
        }
    }

    /* renamed from: h */
    private void m21328h(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        if (i < 8) {
            throw Http2.m21381b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int i3 = this.f4702c.mo214i();
            int i4 = this.f4702c.mo214i();
            int i5 = i - 8;
            ErrorCode a = ErrorCode.m21412a(i4);
            if (a != null) {
                ByteString fVar = ByteString.f26230b;
                if (i5 > 0) {
                    fVar = this.f4702c.mo220d(i5);
                }
                bVar.mo21320a(i3, a, fVar);
                return;
            }
            throw Http2.m21381b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(i4));
        } else {
            throw Http2.m21381b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
    }

    /* renamed from: i */
    private void m21327i(AbstractC0860b bVar, int i, byte b, int i2) throws IOException {
        if (i == 4) {
            long i3 = this.f4702c.mo214i() & 2147483647L;
            if (i3 != 0) {
                bVar.mo21322a(i2, i3);
                return;
            }
            throw Http2.m21381b("windowSizeIncrement was 0", Long.valueOf(i3));
        }
        throw Http2.m21381b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f4702c.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* renamed from: c.a.e.h$a */
    /* loaded from: classes.dex */
    public static final class C0859a implements Source {

        /* renamed from: a */
        int f4705a;

        /* renamed from: b */
        byte f4706b;

        /* renamed from: c */
        int f4707c;

        /* renamed from: d */
        int f4708d;

        /* renamed from: e */
        short f4709e;

        /* renamed from: f */
        private final BufferedSource f4710f;

        @Override // p462d.Source, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        C0859a(BufferedSource eVar) {
            this.f4710f = eVar;
        }

        @Override // p462d.Source
        /* renamed from: a */
        public long mo184a(Buffer cVar, long j) throws IOException {
            while (true) {
                int i = this.f4708d;
                if (i == 0) {
                    this.f4710f.mo213i(this.f4709e);
                    this.f4709e = (short) 0;
                    if ((this.f4706b & 4) != 0) {
                        return -1L;
                    }
                    m21326a();
                } else {
                    long a = this.f4710f.mo184a(cVar, Math.min(j, i));
                    if (a == -1) {
                        return -1L;
                    }
                    this.f4708d = (int) (this.f4708d - a);
                    return a;
                }
            }
        }

        @Override // p462d.Source
        public Timeout timeout() {
            return this.f4710f.timeout();
        }

        /* renamed from: a */
        private void m21326a() throws IOException {
            int i = this.f4707c;
            int a = Http2Reader.m21336a(this.f4710f);
            this.f4708d = a;
            this.f4705a = a;
            byte g = (byte) (this.f4710f.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            this.f4706b = (byte) (this.f4710f.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD);
            if (Http2Reader.f4700a.isLoggable(Level.FINE)) {
                Http2Reader.f4700a.fine(Http2.m21382a(true, this.f4707c, this.f4705a, g, this.f4706b));
            }
            this.f4707c = this.f4710f.mo214i() & Filter.MAX;
            if (g != 9) {
                throw Http2.m21381b("%s != TYPE_CONTINUATION", Byte.valueOf(g));
            } else if (this.f4707c != i) {
                throw Http2.m21381b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    static int m21336a(BufferedSource eVar) throws IOException {
        return (eVar.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) | ((eVar.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 16) | ((eVar.mo217g() & SocksProxyConstants.NO_ACCEPTABLE_AUTH_METHOD) << 8);
    }

    /* renamed from: a */
    static int m21341a(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw Http2.m21381b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
