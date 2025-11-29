package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.UShort;
import okhttp3.internal.C7516c;
import okhttp3.internal.http2.Hpack;
import okio.AbstractC7607x;
import okio.BufferedSource;
import okio.ByteString;
import okio.C7593c;
import okio.C7608y;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: okhttp3.internal.http2.f */
/* loaded from: classes2.dex */
public final class Http2Reader implements Closeable {

    /* renamed from: a */
    static final Logger f37078a = Logger.getLogger(Http2.class.getName());

    /* renamed from: b */
    final Hpack.C7538a f37079b;

    /* renamed from: c */
    private final BufferedSource f37080c;

    /* renamed from: d */
    private final C7555a f37081d;

    /* renamed from: e */
    private final boolean f37082e;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* renamed from: okhttp3.internal.http2.f$b */
    /* loaded from: classes2.dex */
    public interface AbstractC7556b {
        /* renamed from: a */
        void mo1319a();

        /* renamed from: a */
        void mo1318a(int i, int i2, int i3, boolean z);

        /* renamed from: a */
        void mo1317a(int i, int i2, List<Header> list) throws IOException;

        /* renamed from: a */
        void mo1316a(int i, long j);

        /* renamed from: a */
        void mo1315a(int i, String str, ByteString byteString, String str2, int i2, long j);

        /* renamed from: a */
        void mo1314a(int i, ErrorCode errorCode);

        /* renamed from: a */
        void mo1313a(int i, ErrorCode errorCode, ByteString byteString);

        /* renamed from: a */
        void mo1312a(boolean z, int i, int i2);

        /* renamed from: a */
        void mo1311a(boolean z, int i, int i2, List<Header> list);

        /* renamed from: a */
        void mo1310a(boolean z, int i, BufferedSource eVar, int i2) throws IOException;

        /* renamed from: a */
        void mo1309a(boolean z, Settings kVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Http2Reader(BufferedSource eVar, boolean z) {
        this.f37080c = eVar;
        this.f37082e = z;
        this.f37081d = new C7555a(this.f37080c);
        this.f37079b = new Hpack.C7538a(4096, this.f37081d);
    }

    /* renamed from: a */
    public void m1333a(AbstractC7556b bVar) throws IOException {
        if (!this.f37082e) {
            ByteString d = this.f37080c.mo651d(Http2.f36973a.size());
            if (f37078a.isLoggable(Level.FINE)) {
                f37078a.fine(C7516c.m1630a("<< CONNECTION %s", d.hex()));
            }
            if (!Http2.f36973a.equals(d)) {
                throw Http2.m1391b("Expected a connection header but was %s", d.utf8());
            }
        } else if (!m1329a(true, bVar)) {
            throw Http2.m1391b("Required SETTINGS preface not received", new Object[0]);
        }
    }

    /* renamed from: a */
    public boolean m1329a(boolean z, AbstractC7556b bVar) throws IOException {
        try {
            this.f37080c.mo668a(9L);
            int a = m1330a(this.f37080c);
            if (a < 0 || a > 16384) {
                throw Http2.m1391b("FRAME_SIZE_ERROR: %s", Integer.valueOf(a));
            }
            byte j = (byte) (this.f37080c.mo644j() & 255);
            if (!z || j == 4) {
                byte j2 = (byte) (this.f37080c.mo644j() & 255);
                int l = this.f37080c.mo642l() & Integer.MAX_VALUE;
                if (f37078a.isLoggable(Level.FINE)) {
                    f37078a.fine(Http2.m1392a(true, l, a, j, j2));
                }
                switch (j) {
                    case 0:
                        m1328b(bVar, a, j2, l);
                        break;
                    case 1:
                        m1331a(bVar, a, j2, l);
                        break;
                    case 2:
                        m1327c(bVar, a, j2, l);
                        break;
                    case 3:
                        m1326d(bVar, a, j2, l);
                        break;
                    case 4:
                        m1325e(bVar, a, j2, l);
                        break;
                    case 5:
                        m1324f(bVar, a, j2, l);
                        break;
                    case 6:
                        m1323g(bVar, a, j2, l);
                        break;
                    case 7:
                        m1322h(bVar, a, j2, l);
                        break;
                    case 8:
                        m1321i(bVar, a, j2, l);
                        break;
                    default:
                        this.f37080c.mo645i(a);
                        break;
                }
                return true;
            }
            throw Http2.m1391b("Expected a SETTINGS frame but was %s", Byte.valueOf(j));
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    private void m1331a(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = (b & 1) != 0;
            if ((b & 8) != 0) {
                s = (short) (this.f37080c.mo644j() & 255);
            }
            if ((b & 32) != 0) {
                m1332a(bVar, i2);
                i -= 5;
            }
            bVar.mo1311a(z, i2, -1, m1334a(m1335a(i, b, s), s, b, i2));
            return;
        }
        throw Http2.m1391b("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
    }

    /* renamed from: a */
    private List<Header> m1334a(int i, short s, byte b, int i2) throws IOException {
        C7555a aVar = this.f37081d;
        aVar.f37086d = i;
        aVar.f37083a = i;
        aVar.f37087e = s;
        aVar.f37084b = b;
        aVar.f37085c = i2;
        this.f37079b.m1416b();
        return this.f37079b.m1414c();
    }

    /* renamed from: b */
    private void m1328b(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            boolean z = true;
            boolean z2 = (b & 1) != 0;
            if ((b & 32) == 0) {
                z = false;
            }
            if (!z) {
                if ((b & 8) != 0) {
                    s = (short) (this.f37080c.mo644j() & 255);
                }
                bVar.mo1310a(z2, i2, this.f37080c, m1335a(i, b, s));
                this.f37080c.mo645i(s);
                return;
            }
            throw Http2.m1391b("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }
        throw Http2.m1391b("PROTOCOL_ERROR: TYPE_DATA streamId == 0", new Object[0]);
    }

    /* renamed from: c */
    private void m1327c(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        if (i != 5) {
            throw Http2.m1391b("TYPE_PRIORITY length: %d != 5", Integer.valueOf(i));
        } else if (i2 != 0) {
            m1332a(bVar, i2);
        } else {
            throw Http2.m1391b("TYPE_PRIORITY streamId == 0", new Object[0]);
        }
    }

    /* renamed from: a */
    private void m1332a(AbstractC7556b bVar, int i) throws IOException {
        int l = this.f37080c.mo642l();
        bVar.mo1318a(i, l & Integer.MAX_VALUE, (this.f37080c.mo644j() & 255) + 1, (Integer.MIN_VALUE & l) != 0);
    }

    /* renamed from: d */
    private void m1326d(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        if (i != 4) {
            throw Http2.m1391b("TYPE_RST_STREAM length: %d != 4", Integer.valueOf(i));
        } else if (i2 != 0) {
            int l = this.f37080c.mo642l();
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(l);
            if (fromHttp2 != null) {
                bVar.mo1314a(i2, fromHttp2);
                return;
            }
            throw Http2.m1391b("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(l));
        } else {
            throw Http2.m1391b("TYPE_RST_STREAM streamId == 0", new Object[0]);
        }
    }

    /* renamed from: e */
    private void m1325e(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        if (i2 != 0) {
            throw Http2.m1391b("TYPE_SETTINGS streamId != 0", new Object[0]);
        } else if ((b & 1) != 0) {
            if (i == 0) {
                bVar.mo1319a();
                return;
            }
            throw Http2.m1391b("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
        } else if (i % 6 == 0) {
            Settings kVar = new Settings();
            for (int i3 = 0; i3 < i; i3 += 6) {
                int k = this.f37080c.mo643k() & UShort.MAX_VALUE;
                int l = this.f37080c.mo642l();
                switch (k) {
                    case 2:
                        if (!(l == 0 || l == 1)) {
                            throw Http2.m1391b("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                        break;
                    case 3:
                        k = 4;
                        break;
                    case 4:
                        k = 7;
                        if (l >= 0) {
                            break;
                        } else {
                            throw Http2.m1391b("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                        }
                    case 5:
                        if (l >= 16384 && l <= 16777215) {
                            break;
                        } else {
                            throw Http2.m1391b("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: %s", Integer.valueOf(l));
                        }
                        break;
                }
                kVar.m1248a(k, l);
            }
            bVar.mo1309a(false, kVar);
        } else {
            throw Http2.m1391b("TYPE_SETTINGS length %% 6 != 0: %s", Integer.valueOf(i));
        }
    }

    /* renamed from: f */
    private void m1324f(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        short s = 0;
        if (i2 != 0) {
            if ((b & 8) != 0) {
                s = (short) (this.f37080c.mo644j() & 255);
            }
            bVar.mo1317a(i2, this.f37080c.mo642l() & Integer.MAX_VALUE, m1334a(m1335a(i - 4, b, s), s, b, i2));
            return;
        }
        throw Http2.m1391b("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
    }

    /* renamed from: g */
    private void m1323g(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        boolean z = false;
        if (i != 8) {
            throw Http2.m1391b("TYPE_PING length != 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int l = this.f37080c.mo642l();
            int l2 = this.f37080c.mo642l();
            if ((b & 1) != 0) {
                z = true;
            }
            bVar.mo1312a(z, l, l2);
        } else {
            throw Http2.m1391b("TYPE_PING streamId != 0", new Object[0]);
        }
    }

    /* renamed from: h */
    private void m1322h(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        if (i < 8) {
            throw Http2.m1391b("TYPE_GOAWAY length < 8: %s", Integer.valueOf(i));
        } else if (i2 == 0) {
            int l = this.f37080c.mo642l();
            int l2 = this.f37080c.mo642l();
            int i3 = i - 8;
            ErrorCode fromHttp2 = ErrorCode.fromHttp2(l2);
            if (fromHttp2 != null) {
                ByteString byteString = ByteString.EMPTY;
                if (i3 > 0) {
                    byteString = this.f37080c.mo651d(i3);
                }
                bVar.mo1313a(l, fromHttp2, byteString);
                return;
            }
            throw Http2.m1391b("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(l2));
        } else {
            throw Http2.m1391b("TYPE_GOAWAY streamId != 0", new Object[0]);
        }
    }

    /* renamed from: i */
    private void m1321i(AbstractC7556b bVar, int i, byte b, int i2) throws IOException {
        if (i == 4) {
            long l = this.f37080c.mo642l() & 2147483647L;
            if (l != 0) {
                bVar.mo1316a(i2, l);
                return;
            }
            throw Http2.m1391b("windowSizeIncrement was 0", Long.valueOf(l));
        }
        throw Http2.m1391b("TYPE_WINDOW_UPDATE length !=4: %s", Integer.valueOf(i));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f37080c.close();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Http2Reader.java */
    /* renamed from: okhttp3.internal.http2.f$a */
    /* loaded from: classes2.dex */
    public static final class C7555a implements AbstractC7607x {

        /* renamed from: a */
        int f37083a;

        /* renamed from: b */
        byte f37084b;

        /* renamed from: c */
        int f37085c;

        /* renamed from: d */
        int f37086d;

        /* renamed from: e */
        short f37087e;

        /* renamed from: f */
        private final BufferedSource f37088f;

        @Override // okio.AbstractC7607x, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        C7555a(BufferedSource eVar) {
            this.f37088f = eVar;
        }

        @Override // okio.AbstractC7607x
        /* renamed from: a */
        public long mo613a(C7593c cVar, long j) throws IOException {
            while (true) {
                int i = this.f37086d;
                if (i == 0) {
                    this.f37088f.mo645i(this.f37087e);
                    this.f37087e = (short) 0;
                    if ((this.f37084b & 4) != 0) {
                        return -1L;
                    }
                    m1320b();
                } else {
                    long a = this.f37088f.mo613a(cVar, Math.min(j, i));
                    if (a == -1) {
                        return -1L;
                    }
                    this.f37086d = (int) (this.f37086d - a);
                    return a;
                }
            }
        }

        @Override // okio.AbstractC7607x
        /* renamed from: a */
        public C7608y mo614a() {
            return this.f37088f.mo614a();
        }

        /* renamed from: b */
        private void m1320b() throws IOException {
            int i = this.f37085c;
            int a = Http2Reader.m1330a(this.f37088f);
            this.f37086d = a;
            this.f37083a = a;
            byte j = (byte) (this.f37088f.mo644j() & 255);
            this.f37084b = (byte) (this.f37088f.mo644j() & 255);
            if (Http2Reader.f37078a.isLoggable(Level.FINE)) {
                Http2Reader.f37078a.fine(Http2.m1392a(true, this.f37085c, this.f37083a, j, this.f37084b));
            }
            this.f37085c = this.f37088f.mo642l() & Integer.MAX_VALUE;
            if (j != 9) {
                throw Http2.m1391b("%s != TYPE_CONTINUATION", Byte.valueOf(j));
            } else if (this.f37085c != i) {
                throw Http2.m1391b("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    /* renamed from: a */
    static int m1330a(BufferedSource eVar) throws IOException {
        return (eVar.mo644j() & 255) | ((eVar.mo644j() & 255) << 16) | ((eVar.mo644j() & 255) << 8);
    }

    /* renamed from: a */
    static int m1335a(int i, byte b, short s) throws IOException {
        if ((b & 8) != 0) {
            i--;
        }
        if (s <= i) {
            return (short) (i - s);
        }
        throw Http2.m1391b("PROTOCOL_ERROR padding %s > remaining length %s", Short.valueOf(s), Integer.valueOf(i));
    }
}
