package com.squareup.okhttp.internal.spdy;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.spdy.AbstractC11894a;
import com.squareup.okhttp.internal.spdy.C11898d;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import okio.C20205x;
import org.eclipse.jetty.http.AbstractC20557o;

/* renamed from: com.squareup.okhttp.internal.spdy.e */
/* loaded from: classes5.dex */
public final class C11901e implements AbstractC11937o {

    /* renamed from: a */
    static final int f40434a = 16383;

    /* renamed from: b */
    static final byte f40435b = 0;

    /* renamed from: c */
    static final byte f40436c = 1;

    /* renamed from: d */
    static final byte f40437d = 2;

    /* renamed from: e */
    static final byte f40438e = 3;

    /* renamed from: f */
    static final byte f40439f = 4;

    /* renamed from: g */
    static final byte f40440g = 5;

    /* renamed from: h */
    static final byte f40441h = 6;

    /* renamed from: i */
    static final byte f40442i = 7;

    /* renamed from: j */
    static final byte f40443j = 8;

    /* renamed from: k */
    static final byte f40444k = 9;

    /* renamed from: l */
    static final byte f40445l = 10;

    /* renamed from: m */
    static final byte f40446m = 11;

    /* renamed from: n */
    static final byte f40447n = 0;

    /* renamed from: o */
    static final byte f40448o = 1;

    /* renamed from: p */
    static final byte f40449p = 1;

    /* renamed from: q */
    static final byte f40450q = 2;

    /* renamed from: r */
    static final byte f40451r = 4;

    /* renamed from: s */
    static final byte f40452s = 4;

    /* renamed from: t */
    static final byte f40453t = 8;

    /* renamed from: u */
    static final byte f40454u = 16;

    /* renamed from: v */
    static final byte f40455v = 32;

    /* renamed from: w */
    static final byte f40456w = 32;

    /* renamed from: x */
    private static final Logger f40457x = Logger.getLogger(C11901e.class.getName());

    /* renamed from: y */
    private static final ByteString f40458y = ByteString.encodeUtf8("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");

    @Override // com.squareup.okhttp.internal.spdy.AbstractC11937o
    /* renamed from: b */
    public int mo32101b() {
        return f40434a;
    }

    @Override // com.squareup.okhttp.internal.spdy.AbstractC11937o
    /* renamed from: a */
    public Protocol mo32104a() {
        return Protocol.HTTP_2;
    }

    @Override // com.squareup.okhttp.internal.spdy.AbstractC11937o
    /* renamed from: a */
    public AbstractC11894a mo32102a(AbstractC20178e eVar, boolean z) {
        return new C11904c(eVar, 4096, z);
    }

    @Override // com.squareup.okhttp.internal.spdy.AbstractC11937o
    /* renamed from: a */
    public AbstractC11896b mo32103a(AbstractC20177d dVar, boolean z) {
        return new C11905d(dVar, z);
    }

    /* renamed from: com.squareup.okhttp.internal.spdy.e$c */
    /* loaded from: classes5.dex */
    static final class C11904c implements AbstractC11894a {

        /* renamed from: a */
        final C11898d.C11899a f40468a;

        /* renamed from: b */
        private final AbstractC20178e f40469b;

        /* renamed from: c */
        private final C11902a f40470c;

        /* renamed from: d */
        private final boolean f40471d;

        C11904c(AbstractC20178e eVar, int i, boolean z) {
            this.f40469b = eVar;
            this.f40471d = z;
            this.f40470c = new C11902a(this.f40469b);
            this.f40468a = new C11898d.C11899a(i, this.f40470c);
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a
        /* renamed from: a */
        public void mo32246a() throws IOException {
            if (!this.f40471d) {
                ByteString d = this.f40469b.mo7345d(C11901e.f40458y.size());
                if (C11901e.f40457x.isLoggable(Level.FINE)) {
                    C11901e.f40457x.fine(String.format("<< CONNECTION %s", d.hex()));
                }
                if (!C11901e.f40458y.equals(d)) {
                    throw C11901e.m32312d("Expected a connection header but was %s", d.utf8());
                }
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a
        /* renamed from: a */
        public boolean mo32245a(AbstractC11894a.AbstractC11895a aVar) throws IOException {
            try {
                int k = this.f40469b.mo7336k();
                short s = (short) ((1073676288 & k) >> 16);
                byte b = (byte) ((65280 & k) >> 8);
                byte b2 = (byte) (k & 255);
                int k2 = this.f40469b.mo7336k() & Integer.MAX_VALUE;
                if (C11901e.f40457x.isLoggable(Level.FINE)) {
                    C11901e.f40457x.fine(C11903b.m32309a(true, k2, s, b, b2));
                }
                switch (b) {
                    case 0:
                        m32305b(aVar, s, b2, k2);
                        break;
                    case 1:
                        m32307a(aVar, s, b2, k2);
                        break;
                    case 2:
                        m32304c(aVar, s, b2, k2);
                        break;
                    case 3:
                        m32303d(aVar, s, b2, k2);
                        break;
                    case 4:
                        m32302e(aVar, s, b2, k2);
                        break;
                    case 5:
                        m32301f(aVar, s, b2, k2);
                        break;
                    case 6:
                        m32300g(aVar, s, b2, k2);
                        break;
                    case 7:
                        m32299h(aVar, s, b2, k2);
                        break;
                    case 8:
                        m32298i(aVar, s, b2, k2);
                        break;
                    case 9:
                    default:
                        throw C11901e.m32312d("PROTOCOL_ERROR: unknown frame type %s", Byte.valueOf(b));
                    case 10:
                        m32297j(aVar, s, b2, k2);
                        break;
                    case 11:
                        if (s != 0) {
                            throw C11901e.m32312d("TYPE_BLOCKED length != 0: %s", Short.valueOf(s));
                        }
                        break;
                }
                return true;
            } catch (IOException unused) {
                return false;
            }
        }

        /* renamed from: a */
        private void m32307a(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            if (i != 0) {
                boolean z = (b & 1) != 0;
                short b2 = C11901e.m32317b(this.f40469b, b);
                if ((b & AbstractC20557o.f63715b) != 0) {
                    m32308a(aVar, i);
                    s = (short) (s - 5);
                }
                aVar.mo32148a(false, z, i, -1, m32306a(C11901e.m32316b(s, b, b2), b2, b, i), HeadersMode.HTTP_20_HEADERS);
                return;
            }
            throw C11901e.m32312d("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0", new Object[0]);
        }

        /* renamed from: a */
        private List<C11897c> m32306a(short s, short s2, byte b, int i) throws IOException {
            C11902a aVar = this.f40470c;
            aVar.f40462d = s;
            aVar.f40459a = s;
            aVar.f40463e = s2;
            aVar.f40460b = b;
            aVar.f40461c = i;
            this.f40468a.m32341b();
            this.f40468a.m32339c();
            return this.f40468a.m32337d();
        }

        /* renamed from: b */
        private void m32305b(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            boolean z = true;
            boolean z2 = (b & 1) != 0;
            if ((b & AbstractC20557o.f63715b) == 0) {
                z = false;
            }
            if (!z) {
                short b2 = C11901e.m32317b(this.f40469b, b);
                aVar.mo32150a(z2, i, this.f40469b, C11901e.m32316b(s, b, b2));
                this.f40469b.mo7338i(b2);
                return;
            }
            throw C11901e.m32312d("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA", new Object[0]);
        }

        /* renamed from: c */
        private void m32304c(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            if (s != 5) {
                throw C11901e.m32312d("TYPE_PRIORITY length: %d != 5", Short.valueOf(s));
            } else if (i != 0) {
                m32308a(aVar, i);
            } else {
                throw C11901e.m32312d("TYPE_PRIORITY streamId == 0", new Object[0]);
            }
        }

        /* renamed from: a */
        private void m32308a(AbstractC11894a.AbstractC11895a aVar, int i) throws IOException {
            int k = this.f40469b.mo7336k();
            aVar.mo32157a(i, k & Integer.MAX_VALUE, (this.f40469b.mo7339i() & 255) + 1, (Integer.MIN_VALUE & k) != 0);
        }

        /* renamed from: d */
        private void m32303d(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            if (s != 4) {
                throw C11901e.m32312d("TYPE_RST_STREAM length: %d != 4", Short.valueOf(s));
            } else if (i != 0) {
                int k = this.f40469b.mo7336k();
                ErrorCode fromHttp2 = ErrorCode.fromHttp2(k);
                if (fromHttp2 != null) {
                    aVar.mo32154a(i, fromHttp2);
                    return;
                }
                throw C11901e.m32312d("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(k));
            } else {
                throw C11901e.m32312d("TYPE_RST_STREAM streamId == 0", new Object[0]);
            }
        }

        /* renamed from: e */
        private void m32302e(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            if (i != 0) {
                throw C11901e.m32312d("TYPE_SETTINGS streamId != 0", new Object[0]);
            } else if ((b & 1) != 0) {
                if (s == 0) {
                    aVar.mo32158a();
                    return;
                }
                throw C11901e.m32312d("FRAME_SIZE_ERROR ack frame should be empty!", new Object[0]);
            } else if (s % 5 == 0) {
                C11916k kVar = new C11916k();
                for (int i2 = 0; i2 < s; i2 += 5) {
                    byte i3 = this.f40469b.mo7339i();
                    int k = this.f40469b.mo7336k();
                    if (i3 != 1) {
                        if (i3 != 2) {
                            if (i3 == 3) {
                                i3 = 4;
                            } else if (i3 == 4) {
                                i3 = 7;
                                if (k < 0) {
                                    throw C11901e.m32312d("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1", new Object[0]);
                                }
                            } else if (i3 != 5) {
                                throw C11901e.m32312d("PROTOCOL_ERROR invalid settings id: %s", Integer.valueOf(i3));
                            }
                        } else if (!(k == 0 || k == 1)) {
                            throw C11901e.m32312d("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1", new Object[0]);
                        }
                    }
                    kVar.m32265a(i3, 0, k);
                }
                aVar.mo32149a(false, kVar);
                if (kVar.m32259c() >= 0) {
                    this.f40468a.m32344a(kVar.m32259c());
                }
            } else {
                throw C11901e.m32312d("TYPE_SETTINGS length %% 5 != 0: %s", Short.valueOf(s));
            }
        }

        /* renamed from: f */
        private void m32301f(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            if (i != 0) {
                aVar.mo32156a(i, this.f40469b.mo7336k() & Integer.MAX_VALUE, m32306a((short) (s - 4), C11901e.m32317b(this.f40469b, b), b, i));
                return;
            }
            throw C11901e.m32312d("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0", new Object[0]);
        }

        /* renamed from: g */
        private void m32300g(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            boolean z = false;
            if (s != 8) {
                throw C11901e.m32312d("TYPE_PING length != 8: %s", Short.valueOf(s));
            } else if (i == 0) {
                int k = this.f40469b.mo7336k();
                int k2 = this.f40469b.mo7336k();
                if ((b & 1) != 0) {
                    z = true;
                }
                aVar.mo32151a(z, k, k2);
            } else {
                throw C11901e.m32312d("TYPE_PING streamId != 0", new Object[0]);
            }
        }

        /* renamed from: h */
        private void m32299h(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            if (s < 8) {
                throw C11901e.m32312d("TYPE_GOAWAY length < 8: %s", Short.valueOf(s));
            } else if (i == 0) {
                int k = this.f40469b.mo7336k();
                int k2 = this.f40469b.mo7336k();
                int i2 = s - 8;
                ErrorCode fromHttp2 = ErrorCode.fromHttp2(k2);
                if (fromHttp2 != null) {
                    ByteString byteString = ByteString.EMPTY;
                    if (i2 > 0) {
                        byteString = this.f40469b.mo7345d(i2);
                    }
                    aVar.mo32153a(k, fromHttp2, byteString);
                    return;
                }
                throw C11901e.m32312d("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(k2));
            } else {
                throw C11901e.m32312d("TYPE_GOAWAY streamId != 0", new Object[0]);
            }
        }

        /* renamed from: i */
        private void m32298i(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            if (s == 4) {
                long k = this.f40469b.mo7336k() & 2147483647L;
                if (k != 0) {
                    aVar.mo32155a(i, k);
                    return;
                }
                throw C11901e.m32312d("windowSizeIncrement was 0", Long.valueOf(k));
            }
            throw C11901e.m32312d("TYPE_WINDOW_UPDATE length !=4: %s", Short.valueOf(s));
        }

        /* renamed from: j */
        private void m32297j(AbstractC11894a.AbstractC11895a aVar, short s, byte b, int i) throws IOException {
            long k = this.f40469b.mo7336k() & 4294967295L;
            int j = this.f40469b.mo7337j() & 65535;
            this.f40469b.mo7339i();
            int i2 = this.f40469b.mo7339i() & 255;
            ByteString d = this.f40469b.mo7345d(i2);
            int i3 = this.f40469b.mo7339i() & 255;
            aVar.mo32152a(i, this.f40469b.mo7344e(((s - 9) - i2) - i3), d, this.f40469b.mo7344e(i3), j, k);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f40469b.close();
        }
    }

    /* renamed from: com.squareup.okhttp.internal.spdy.e$d */
    /* loaded from: classes5.dex */
    static final class C11905d implements AbstractC11896b {

        /* renamed from: a */
        private final AbstractC20177d f40472a;

        /* renamed from: b */
        private final boolean f40473b;

        /* renamed from: c */
        private final C20173c f40474c = new C20173c();

        /* renamed from: d */
        private final C11898d.C11900b f40475d = new C11898d.C11900b(this.f40474c);

        /* renamed from: e */
        private boolean f40476e;

        C11905d(AbstractC20177d dVar, boolean z) {
            this.f40472a = dVar;
            this.f40473b = z;
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: c */
        public synchronized void mo32220c() throws IOException {
            if (!this.f40476e) {
                this.f40472a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: b */
        public synchronized void mo32221b() throws IOException {
            if (!this.f40476e) {
                m32295a(0, 0, (byte) 4, (byte) 1);
                this.f40472a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32235a() throws IOException {
            if (this.f40476e) {
                throw new IOException("closed");
            } else if (this.f40473b) {
                if (C11901e.f40457x.isLoggable(Level.FINE)) {
                    C11901e.f40457x.fine(String.format(">> CONNECTION %s", C11901e.f40458y.hex()));
                }
                this.f40472a.mo7378d(C11901e.f40458y.toByteArray());
                this.f40472a.flush();
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32222a(boolean z, boolean z2, int i, int i2, List<C11897c> list) throws IOException {
            try {
                if (z2) {
                    throw new UnsupportedOperationException();
                } else if (!this.f40476e) {
                    m32293b(z, i, list);
                } else {
                    throw new IOException("closed");
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32225a(boolean z, int i, List<C11897c> list) throws IOException {
            if (!this.f40476e) {
                m32293b(z, i, list);
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32229a(int i, List<C11897c> list) throws IOException {
            if (!this.f40476e) {
                m32293b(false, i, list);
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32234a(int i, int i2, List<C11897c> list) throws IOException {
            if (this.f40476e) {
                throw new IOException("closed");
            } else if (this.f40474c.m7488a() == 0) {
                this.f40475d.m32323a(list);
                long a = this.f40474c.m7488a();
                int min = (int) Math.min(16379L, a);
                long j = min;
                m32295a(i, min + 4, (byte) 5, a == j ? (byte) 4 : (byte) 0);
                this.f40472a.mo7374j(i2 & Integer.MAX_VALUE);
                this.f40472a.write(this.f40474c, j);
                if (a > j) {
                    m32294b(i, a - j);
                }
            } else {
                throw new IllegalStateException();
            }
        }

        /* renamed from: b */
        void m32293b(boolean z, int i, List<C11897c> list) throws IOException {
            if (this.f40476e) {
                throw new IOException("closed");
            } else if (this.f40474c.m7488a() == 0) {
                this.f40475d.m32323a(list);
                long a = this.f40474c.m7488a();
                int min = (int) Math.min(16383L, a);
                long j = min;
                byte b = a == j ? (byte) 4 : (byte) 0;
                if (z) {
                    b = (byte) (b | 1);
                }
                m32295a(i, min, (byte) 1, b);
                this.f40472a.write(this.f40474c, j);
                if (a > j) {
                    m32294b(i, a - j);
                }
            } else {
                throw new IllegalStateException();
            }
        }

        /* renamed from: b */
        private void m32294b(int i, long j) throws IOException {
            while (j > 0) {
                int min = (int) Math.min(16383L, j);
                long j2 = min;
                j -= j2;
                m32295a(i, min, (byte) 9, j == 0 ? (byte) 4 : (byte) 0);
                this.f40472a.write(this.f40474c, j2);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32231a(int i, ErrorCode errorCode) throws IOException {
            if (this.f40476e) {
                throw new IOException("closed");
            } else if (errorCode.spdyRstCode != -1) {
                m32295a(i, 4, (byte) 3, (byte) 0);
                this.f40472a.mo7374j(errorCode.httpCode);
                this.f40472a.flush();
            } else {
                throw new IllegalArgumentException();
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32224a(boolean z, int i, C20173c cVar) throws IOException {
            mo32223a(z, i, cVar, (int) cVar.m7488a());
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32223a(boolean z, int i, C20173c cVar, int i2) throws IOException {
            if (!this.f40476e) {
                byte b = 0;
                if (z) {
                    b = (byte) 1;
                }
                m32296a(i, b, cVar, i2);
            } else {
                throw new IOException("closed");
            }
        }

        /* renamed from: a */
        void m32296a(int i, byte b, C20173c cVar, int i2) throws IOException {
            m32295a(i, i2, (byte) 0, b);
            if (i2 > 0) {
                this.f40472a.write(cVar, i2);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32228a(C11916k kVar) throws IOException {
            if (!this.f40476e) {
                int i = 0;
                m32295a(0, kVar.m32262b() * 5, (byte) 4, (byte) 0);
                while (i < 10) {
                    if (kVar.m32266a(i)) {
                        this.f40472a.mo7371m(i == 4 ? 3 : i == 7 ? 4 : i);
                        this.f40472a.mo7374j(kVar.m32261b(i));
                    }
                    i++;
                }
                this.f40472a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32226a(boolean z, int i, int i2) throws IOException {
            if (!this.f40476e) {
                m32295a(0, 8, (byte) 6, z ? (byte) 1 : (byte) 0);
                this.f40472a.mo7374j(i);
                this.f40472a.mo7374j(i2);
                this.f40472a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32230a(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
            if (this.f40476e) {
                throw new IOException("closed");
            } else if (errorCode.httpCode != -1) {
                m32295a(0, bArr.length + 8, (byte) 7, (byte) 0);
                this.f40472a.mo7374j(i);
                this.f40472a.mo7374j(errorCode.httpCode);
                if (bArr.length > 0) {
                    this.f40472a.mo7378d(bArr);
                }
                this.f40472a.flush();
            } else {
                throw C11901e.m32314c("errorCode.httpCode == -1", new Object[0]);
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32232a(int i, long j) throws IOException {
            if (this.f40476e) {
                throw new IOException("closed");
            } else if (j == 0 || j > 2147483647L) {
                throw C11901e.m32314c("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: %s", Long.valueOf(j));
            } else {
                m32295a(i, 4, (byte) 8, (byte) 0);
                this.f40472a.mo7374j((int) j);
                this.f40472a.flush();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.f40476e = true;
            this.f40472a.close();
        }

        /* renamed from: a */
        void m32295a(int i, int i2, byte b, byte b2) throws IOException {
            if (C11901e.f40457x.isLoggable(Level.FINE)) {
                C11901e.f40457x.fine(C11903b.m32309a(false, i, i2, b, b2));
            }
            if (i2 > C11901e.f40434a) {
                throw C11901e.m32314c("FRAME_SIZE_ERROR length > %d: %d", Integer.valueOf((int) C11901e.f40434a), Integer.valueOf(i2));
            } else if ((Integer.MIN_VALUE & i) == 0) {
                this.f40472a.mo7374j(((i2 & C11901e.f40434a) << 16) | ((b & 255) << 8) | (b2 & 255));
                this.f40472a.mo7374j(i & Integer.MAX_VALUE);
            } else {
                throw C11901e.m32314c("reserved bit set: %s", Integer.valueOf(i));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static IllegalArgumentException m32314c(String str, Object... objArr) {
        throw new IllegalArgumentException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static IOException m32312d(String str, Object... objArr) throws IOException {
        throw new IOException(String.format(str, objArr));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.squareup.okhttp.internal.spdy.e$a */
    /* loaded from: classes5.dex */
    public static final class C11902a implements AbstractC20204w {

        /* renamed from: a */
        short f40459a;

        /* renamed from: b */
        byte f40460b;

        /* renamed from: c */
        int f40461c;

        /* renamed from: d */
        short f40462d;

        /* renamed from: e */
        short f40463e;

        /* renamed from: f */
        private final AbstractC20178e f40464f;

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public C11902a(AbstractC20178e eVar) {
            this.f40464f = eVar;
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            while (true) {
                short s = this.f40462d;
                if (s == 0) {
                    this.f40464f.mo7338i(this.f40463e);
                    this.f40463e = (short) 0;
                    if ((this.f40460b & 4) != 0) {
                        return -1L;
                    }
                    m32311a();
                } else {
                    long b = this.f40464f.mo345b(cVar, Math.min(j, s));
                    if (b == -1) {
                        return -1L;
                    }
                    this.f40462d = (short) (this.f40462d - b);
                    return b;
                }
            }
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return this.f40464f.timeout();
        }

        /* renamed from: a */
        private void m32311a() throws IOException {
            int i = this.f40461c;
            int k = this.f40464f.mo7336k();
            int k2 = this.f40464f.mo7336k();
            this.f40459a = (short) ((1073676288 & k) >> 16);
            byte b = (byte) ((65280 & k) >> 8);
            this.f40460b = (byte) (k & 255);
            if (C11901e.f40457x.isLoggable(Level.FINE)) {
                C11901e.f40457x.fine(C11903b.m32309a(true, this.f40461c, this.f40459a, b, this.f40460b));
            }
            this.f40463e = C11901e.m32317b(this.f40464f, this.f40460b);
            short b2 = C11901e.m32316b(this.f40459a, this.f40460b, this.f40463e);
            this.f40462d = b2;
            this.f40459a = b2;
            this.f40461c = Integer.MAX_VALUE & k2;
            if (b != 9) {
                throw C11901e.m32312d("%s != TYPE_CONTINUATION", Byte.valueOf(b));
            } else if (this.f40461c != i) {
                throw C11901e.m32312d("TYPE_CONTINUATION streamId changed", new Object[0]);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static short m32317b(AbstractC20178e eVar, byte b) throws IOException {
        int i;
        int i2 = b & 16;
        if (i2 == 0 || (b & 8) != 0) {
            if (i2 != 0) {
                i = eVar.mo7337j() & 65535;
            } else {
                i = (b & 8) != 0 ? eVar.mo7339i() & 255 : 0;
            }
            if (i <= f40434a) {
                return (short) i;
            }
            throw m32312d("PROTOCOL_ERROR padding > %d: %d", Integer.valueOf((int) f40434a), Integer.valueOf(i));
        }
        throw m32312d("PROTOCOL_ERROR FLAG_PAD_HIGH set without FLAG_PAD_LOW", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0011  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0014  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static short m32316b(short r1, byte r2, short r3) throws java.io.IOException {
        /*
            r0 = r2 & 16
            if (r0 == 0) goto L8
            int r1 = r1 + (-2)
        L6:
            short r1 = (short) r1
            goto Lf
        L8:
            r2 = r2 & 8
            if (r2 == 0) goto Lf
            int r1 = r1 + (-1)
            goto L6
        Lf:
            if (r3 > r1) goto L14
            int r1 = r1 - r3
            short r1 = (short) r1
            return r1
        L14:
            r2 = 2
            java.lang.Object[] r2 = new java.lang.Object[r2]
            r0 = 0
            java.lang.Short r3 = java.lang.Short.valueOf(r3)
            r2[r0] = r3
            java.lang.Short r1 = java.lang.Short.valueOf(r1)
            r3 = 1
            r2[r3] = r1
            java.lang.String r1 = "PROTOCOL_ERROR padding %s > remaining length %s"
            java.io.IOException r1 = m32312d(r1, r2)
            goto L2d
        L2c:
            throw r1
        L2d:
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.internal.spdy.C11901e.m32316b(short, byte, short):short");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.squareup.okhttp.internal.spdy.e$b */
    /* loaded from: classes5.dex */
    public static final class C11903b {

        /* renamed from: a */
        private static final String[] f40465a = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION", "ALTSVC", "BLOCKED"};

        /* renamed from: b */
        private static final String[] f40466b = new String[64];

        /* renamed from: c */
        private static final String[] f40467c = new String[256];

        C11903b() {
        }

        /* renamed from: a */
        static String m32309a(boolean z, int i, int i2, byte b, byte b2) {
            String[] strArr = f40465a;
            String format = b < strArr.length ? strArr[b] : String.format("0x%02x", Byte.valueOf(b));
            String a = m32310a(b, b2);
            Object[] objArr = new Object[5];
            objArr[0] = z ? "<<" : ">>";
            objArr[1] = Integer.valueOf(i);
            objArr[2] = Integer.valueOf(i2);
            objArr[3] = format;
            objArr[4] = a;
            return String.format("%s 0x%08x %5d %-13s %s", objArr);
        }

        /* renamed from: a */
        static String m32310a(byte b, byte b2) {
            if (b2 == 0) {
                return "";
            }
            switch (b) {
                case 2:
                case 3:
                case 7:
                case 8:
                case 10:
                case 11:
                    return f40467c[b2];
                case 4:
                case 6:
                    return b2 == 1 ? "ACK" : f40467c[b2];
                case 5:
                case 9:
                default:
                    String[] strArr = f40466b;
                    String str = b2 < strArr.length ? strArr[b2] : f40467c[b2];
                    if (b != 5 || (b2 & 4) == 0) {
                        return (b != 0 || (b2 & AbstractC20557o.f63715b) == 0) ? str : str.replace("PRIORITY", "COMPRESSED");
                    }
                    return str.replace("HEADERS", "PUSH_PROMISE");
            }
        }

        static {
            int[] iArr;
            int i = 0;
            while (true) {
                String[] strArr = f40467c;
                if (i >= strArr.length) {
                    break;
                }
                strArr[i] = String.format("%8s", Integer.toBinaryString(i)).replace(' ', '0');
                i++;
            }
            String[] strArr2 = f40466b;
            strArr2[0] = "";
            strArr2[1] = "END_STREAM";
            strArr2[2] = "END_SEGMENT";
            strArr2[3] = "END_STREAM|END_SEGMENT";
            int[] iArr2 = {1, 2, 3};
            strArr2[8] = "PAD_LOW";
            strArr2[24] = "PAD_LOW|PAD_HIGH";
            int[] iArr3 = {8, 24};
            for (int i2 : iArr2) {
                for (int i3 : iArr3) {
                    f40466b[i2 | i3] = f40466b[i2] + '|' + f40466b[i3];
                }
            }
            String[] strArr3 = f40466b;
            strArr3[4] = "END_HEADERS";
            strArr3[32] = "PRIORITY";
            strArr3[36] = "END_HEADERS|PRIORITY";
            for (int i4 : new int[]{4, 32, 36}) {
                for (int i5 : iArr2) {
                    int i6 = i5 | i4;
                    f40466b[i6] = f40466b[i5] + '|' + f40466b[i4];
                    int length = iArr3.length;
                    for (int i7 = 0; i7 < length; i7++) {
                        int i8 = iArr3[i7];
                        StringBuilder sb = new StringBuilder();
                        iArr3 = iArr3;
                        sb.append(f40466b[i5]);
                        sb.append('|');
                        sb.append(f40466b[i4]);
                        sb.append('|');
                        sb.append(f40466b[i8]);
                        f40466b[i6 | i8] = sb.toString();
                    }
                }
            }
            int i9 = 0;
            while (true) {
                String[] strArr4 = f40466b;
                if (i9 < strArr4.length) {
                    if (strArr4[i9] == null) {
                        strArr4[i9] = f40467c[i9];
                    }
                    i9++;
                } else {
                    return;
                }
            }
        }
    }
}
