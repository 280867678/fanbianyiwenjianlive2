package com.squareup.okhttp.internal.spdy;

import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.spdy.AbstractC11894a;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.ProtocolException;
import java.util.List;
import java.util.zip.Deflater;
import okio.AbstractC20177d;
import okio.AbstractC20178e;
import okio.AbstractC20203v;
import okio.ByteString;
import okio.C20173c;
import okio.C20179f;
import okio.C20188o;

/* renamed from: com.squareup.okhttp.internal.spdy.l */
/* loaded from: classes5.dex */
public final class C11917l implements AbstractC11937o {

    /* renamed from: a */
    static final int f40516a = 0;

    /* renamed from: b */
    static final int f40517b = 1;

    /* renamed from: c */
    static final int f40518c = 2;

    /* renamed from: d */
    static final int f40519d = 3;

    /* renamed from: e */
    static final int f40520e = 4;

    /* renamed from: f */
    static final int f40521f = 6;

    /* renamed from: g */
    static final int f40522g = 7;

    /* renamed from: h */
    static final int f40523h = 8;

    /* renamed from: i */
    static final int f40524i = 9;

    /* renamed from: j */
    static final int f40525j = 1;

    /* renamed from: k */
    static final int f40526k = 2;

    /* renamed from: l */
    static final int f40527l = 3;

    /* renamed from: m */
    static final byte[] f40528m;

    @Override // com.squareup.okhttp.internal.spdy.AbstractC11937o
    /* renamed from: b */
    public int mo32101b() {
        return 16383;
    }

    @Override // com.squareup.okhttp.internal.spdy.AbstractC11937o
    /* renamed from: a */
    public Protocol mo32104a() {
        return Protocol.SPDY_3;
    }

    static {
        try {
            f40528m = "\u0000\u0000\u0000\u0007options\u0000\u0000\u0000\u0004head\u0000\u0000\u0000\u0004post\u0000\u0000\u0000\u0003put\u0000\u0000\u0000\u0006delete\u0000\u0000\u0000\u0005trace\u0000\u0000\u0000\u0006accept\u0000\u0000\u0000\u000eaccept-charset\u0000\u0000\u0000\u000faccept-encoding\u0000\u0000\u0000\u000faccept-language\u0000\u0000\u0000\raccept-ranges\u0000\u0000\u0000\u0003age\u0000\u0000\u0000\u0005allow\u0000\u0000\u0000\rauthorization\u0000\u0000\u0000\rcache-control\u0000\u0000\u0000\nconnection\u0000\u0000\u0000\fcontent-base\u0000\u0000\u0000\u0010content-encoding\u0000\u0000\u0000\u0010content-language\u0000\u0000\u0000\u000econtent-length\u0000\u0000\u0000\u0010content-location\u0000\u0000\u0000\u000bcontent-md5\u0000\u0000\u0000\rcontent-range\u0000\u0000\u0000\fcontent-type\u0000\u0000\u0000\u0004date\u0000\u0000\u0000\u0004etag\u0000\u0000\u0000\u0006expect\u0000\u0000\u0000\u0007expires\u0000\u0000\u0000\u0004from\u0000\u0000\u0000\u0004host\u0000\u0000\u0000\bif-match\u0000\u0000\u0000\u0011if-modified-since\u0000\u0000\u0000\rif-none-match\u0000\u0000\u0000\bif-range\u0000\u0000\u0000\u0013if-unmodified-since\u0000\u0000\u0000\rlast-modified\u0000\u0000\u0000\blocation\u0000\u0000\u0000\fmax-forwards\u0000\u0000\u0000\u0006pragma\u0000\u0000\u0000\u0012proxy-authenticate\u0000\u0000\u0000\u0013proxy-authorization\u0000\u0000\u0000\u0005range\u0000\u0000\u0000\u0007referer\u0000\u0000\u0000\u000bretry-after\u0000\u0000\u0000\u0006server\u0000\u0000\u0000\u0002te\u0000\u0000\u0000\u0007trailer\u0000\u0000\u0000\u0011transfer-encoding\u0000\u0000\u0000\u0007upgrade\u0000\u0000\u0000\nuser-agent\u0000\u0000\u0000\u0004vary\u0000\u0000\u0000\u0003via\u0000\u0000\u0000\u0007warning\u0000\u0000\u0000\u0010www-authenticate\u0000\u0000\u0000\u0006method\u0000\u0000\u0000\u0003get\u0000\u0000\u0000\u0006status\u0000\u0000\u0000\u0006200 OK\u0000\u0000\u0000\u0007version\u0000\u0000\u0000\bHTTP/1.1\u0000\u0000\u0000\u0003url\u0000\u0000\u0000\u0006public\u0000\u0000\u0000\nset-cookie\u0000\u0000\u0000\nkeep-alive\u0000\u0000\u0000\u0006origin100101201202205206300302303304305306307402405406407408409410411412413414415416417502504505203 Non-Authoritative Information204 No Content301 Moved Permanently400 Bad Request401 Unauthorized403 Forbidden404 Not Found500 Internal Server Error501 Not Implemented503 Service UnavailableJan Feb Mar Apr May Jun Jul Aug Sept Oct Nov Dec 00:00:00 Mon, Tue, Wed, Thu, Fri, Sat, Sun, GMTchunked,text/html,image/png,image/jpg,image/gif,application/xml,application/xhtml+xml,text/plain,text/javascript,publicprivatemax-age=gzip,deflate,sdchcharset=utf-8charset=iso-8859-1,utf-,*,enq=0.".getBytes(C11892i.f40402d.name());
        } catch (UnsupportedEncodingException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.squareup.okhttp.internal.spdy.AbstractC11937o
    /* renamed from: a */
    public AbstractC11894a mo32102a(AbstractC20178e eVar, boolean z) {
        return new C11918a(eVar, z);
    }

    @Override // com.squareup.okhttp.internal.spdy.AbstractC11937o
    /* renamed from: a */
    public AbstractC11896b mo32103a(AbstractC20177d dVar, boolean z) {
        return new C11919b(dVar, z);
    }

    /* renamed from: com.squareup.okhttp.internal.spdy.l$a */
    /* loaded from: classes5.dex */
    static final class C11918a implements AbstractC11894a {

        /* renamed from: a */
        private final AbstractC20178e f40529a;

        /* renamed from: b */
        private final boolean f40530b;

        /* renamed from: c */
        private final C11910h f40531c;

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a
        /* renamed from: a */
        public void mo32246a() {
        }

        C11918a(AbstractC20178e eVar, boolean z) {
            this.f40529a = eVar;
            this.f40531c = new C11910h(this.f40529a);
            this.f40530b = z;
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11894a
        /* renamed from: a */
        public boolean mo32245a(AbstractC11894a.AbstractC11895a aVar) throws IOException {
            boolean z = false;
            try {
                int k = this.f40529a.mo7336k();
                int k2 = this.f40529a.mo7336k();
                int i = ((-16777216) & k2) >>> 24;
                int i2 = k2 & 16777215;
                if ((Integer.MIN_VALUE & k) != 0) {
                    int i3 = (2147418112 & k) >>> 16;
                    int i4 = k & 65535;
                    if (i3 == 3) {
                        switch (i4) {
                            case 1:
                                m32244a(aVar, i, i2);
                                return true;
                            case 2:
                                m32242b(aVar, i, i2);
                                return true;
                            case 3:
                                m32241c(aVar, i, i2);
                                return true;
                            case 4:
                                m32236h(aVar, i, i2);
                                return true;
                            case 5:
                            default:
                                this.f40529a.mo7338i(i2);
                                return true;
                            case 6:
                                m32238f(aVar, i, i2);
                                return true;
                            case 7:
                                m32237g(aVar, i, i2);
                                return true;
                            case 8:
                                m32240d(aVar, i, i2);
                                return true;
                            case 9:
                                m32239e(aVar, i, i2);
                                return true;
                        }
                    } else {
                        throw new ProtocolException("version != 3: " + i3);
                    }
                } else {
                    int i5 = k & Integer.MAX_VALUE;
                    if ((i & 1) != 0) {
                        z = true;
                    }
                    aVar.mo32150a(z, i5, this.f40529a, i2);
                    return true;
                }
            } catch (IOException unused) {
                return false;
            }
        }

        /* renamed from: a */
        private void m32244a(AbstractC11894a.AbstractC11895a aVar, int i, int i2) throws IOException {
            int k = this.f40529a.mo7336k() & Integer.MAX_VALUE;
            int k2 = this.f40529a.mo7336k() & Integer.MAX_VALUE;
            this.f40529a.mo7337j();
            List<C11897c> a = this.f40531c.m32281a(i2 - 10);
            aVar.mo32148a((i & 2) != 0, (i & 1) != 0, k, k2, a, HeadersMode.SPDY_SYN_STREAM);
        }

        /* renamed from: b */
        private void m32242b(AbstractC11894a.AbstractC11895a aVar, int i, int i2) throws IOException {
            aVar.mo32148a(false, (i & 1) != 0, this.f40529a.mo7336k() & Integer.MAX_VALUE, -1, this.f40531c.m32281a(i2 - 4), HeadersMode.SPDY_REPLY);
        }

        /* renamed from: c */
        private void m32241c(AbstractC11894a.AbstractC11895a aVar, int i, int i2) throws IOException {
            if (i2 == 8) {
                int k = this.f40529a.mo7336k() & Integer.MAX_VALUE;
                int k2 = this.f40529a.mo7336k();
                ErrorCode fromSpdy3Rst = ErrorCode.fromSpdy3Rst(k2);
                if (fromSpdy3Rst != null) {
                    aVar.mo32154a(k, fromSpdy3Rst);
                    return;
                }
                throw m32243a("TYPE_RST_STREAM unexpected error code: %d", Integer.valueOf(k2));
            }
            throw m32243a("TYPE_RST_STREAM length: %d != 8", Integer.valueOf(i2));
        }

        /* renamed from: d */
        private void m32240d(AbstractC11894a.AbstractC11895a aVar, int i, int i2) throws IOException {
            aVar.mo32148a(false, false, this.f40529a.mo7336k() & Integer.MAX_VALUE, -1, this.f40531c.m32281a(i2 - 4), HeadersMode.SPDY_HEADERS);
        }

        /* renamed from: e */
        private void m32239e(AbstractC11894a.AbstractC11895a aVar, int i, int i2) throws IOException {
            if (i2 == 8) {
                int k = this.f40529a.mo7336k() & Integer.MAX_VALUE;
                long k2 = this.f40529a.mo7336k() & Integer.MAX_VALUE;
                if (k2 != 0) {
                    aVar.mo32155a(k, k2);
                    return;
                }
                throw m32243a("windowSizeIncrement was 0", Long.valueOf(k2));
            }
            throw m32243a("TYPE_WINDOW_UPDATE length: %d != 8", Integer.valueOf(i2));
        }

        /* renamed from: f */
        private void m32238f(AbstractC11894a.AbstractC11895a aVar, int i, int i2) throws IOException {
            boolean z = true;
            if (i2 == 4) {
                int k = this.f40529a.mo7336k();
                if (this.f40530b != ((k & 1) == 1)) {
                    z = false;
                }
                aVar.mo32151a(z, k, 0);
                return;
            }
            throw m32243a("TYPE_PING length: %d != 4", Integer.valueOf(i2));
        }

        /* renamed from: g */
        private void m32237g(AbstractC11894a.AbstractC11895a aVar, int i, int i2) throws IOException {
            if (i2 == 8) {
                int k = this.f40529a.mo7336k() & Integer.MAX_VALUE;
                int k2 = this.f40529a.mo7336k();
                ErrorCode fromSpdyGoAway = ErrorCode.fromSpdyGoAway(k2);
                if (fromSpdyGoAway != null) {
                    aVar.mo32153a(k, fromSpdyGoAway, ByteString.EMPTY);
                    return;
                }
                throw m32243a("TYPE_GOAWAY unexpected error code: %d", Integer.valueOf(k2));
            }
            throw m32243a("TYPE_GOAWAY length: %d != 8", Integer.valueOf(i2));
        }

        /* renamed from: h */
        private void m32236h(AbstractC11894a.AbstractC11895a aVar, int i, int i2) throws IOException {
            int k = this.f40529a.mo7336k();
            boolean z = false;
            if (i2 == (k * 8) + 4) {
                C11916k kVar = new C11916k();
                for (int i3 = 0; i3 < k; i3++) {
                    int k2 = this.f40529a.mo7336k();
                    kVar.m32265a(k2 & 16777215, ((-16777216) & k2) >>> 24, this.f40529a.mo7336k());
                }
                if ((i & 1) != 0) {
                    z = true;
                }
                aVar.mo32149a(z, kVar);
                return;
            }
            throw m32243a("TYPE_SETTINGS length: %d != 4 + 8 * %d", Integer.valueOf(i2), Integer.valueOf(k));
        }

        /* renamed from: a */
        private static IOException m32243a(String str, Object... objArr) throws IOException {
            throw new IOException(String.format(str, objArr));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.f40531c.m32282a();
        }
    }

    /* renamed from: com.squareup.okhttp.internal.spdy.l$b */
    /* loaded from: classes5.dex */
    static final class C11919b implements AbstractC11896b {

        /* renamed from: a */
        private final AbstractC20177d f40532a;

        /* renamed from: b */
        private final C20173c f40533b = new C20173c();

        /* renamed from: c */
        private final AbstractC20177d f40534c;

        /* renamed from: d */
        private final boolean f40535d;

        /* renamed from: e */
        private boolean f40536e;

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public void mo32234a(int i, int i2, List<C11897c> list) throws IOException {
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: b */
        public void mo32221b() {
        }

        C11919b(AbstractC20177d dVar, boolean z) {
            this.f40532a = dVar;
            this.f40535d = z;
            Deflater deflater = new Deflater();
            deflater.setDictionary(C11917l.f40528m);
            this.f40534c = C20188o.m7402a(new C20179f((AbstractC20203v) this.f40533b, deflater));
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32235a() {
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: c */
        public synchronized void mo32220c() throws IOException {
            if (!this.f40536e) {
                this.f40532a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32222a(boolean z, boolean z2, int i, int i2, List<C11897c> list) throws IOException {
            if (!this.f40536e) {
                m32227a(list);
                int a = (int) (this.f40533b.m7488a() + 10);
                int i3 = (z ? 1 : 0) | (z2 ? 2 : 0);
                this.f40532a.mo7374j(-2147287039);
                this.f40532a.mo7374j(((i3 & 255) << 24) | (a & 16777215));
                this.f40532a.mo7374j(i & Integer.MAX_VALUE);
                this.f40532a.mo7374j(Integer.MAX_VALUE & i2);
                this.f40532a.mo7372l(0);
                this.f40532a.mo7386a(this.f40533b);
                this.f40532a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32225a(boolean z, int i, List<C11897c> list) throws IOException {
            if (!this.f40536e) {
                m32227a(list);
                int i2 = z ? 1 : 0;
                int a = (int) (this.f40533b.m7488a() + 4);
                this.f40532a.mo7374j(-2147287038);
                this.f40532a.mo7374j(((i2 & 255) << 24) | (a & 16777215));
                this.f40532a.mo7374j(i & Integer.MAX_VALUE);
                this.f40532a.mo7386a(this.f40533b);
                this.f40532a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32229a(int i, List<C11897c> list) throws IOException {
            if (!this.f40536e) {
                m32227a(list);
                int a = (int) (this.f40533b.m7488a() + 4);
                this.f40532a.mo7374j(-2147287032);
                this.f40532a.mo7374j((a & 16777215) | 0);
                this.f40532a.mo7374j(i & Integer.MAX_VALUE);
                this.f40532a.mo7386a(this.f40533b);
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32231a(int i, ErrorCode errorCode) throws IOException {
            if (this.f40536e) {
                throw new IOException("closed");
            } else if (errorCode.spdyRstCode != -1) {
                this.f40532a.mo7374j(-2147287037);
                this.f40532a.mo7374j(8);
                this.f40532a.mo7374j(i & Integer.MAX_VALUE);
                this.f40532a.mo7374j(errorCode.spdyRstCode);
                this.f40532a.flush();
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
            m32233a(i, z ? 1 : 0, cVar, i2);
        }

        /* renamed from: a */
        void m32233a(int i, int i2, C20173c cVar, int i3) throws IOException {
            if (!this.f40536e) {
                long j = i3;
                if (j <= 16777215) {
                    this.f40532a.mo7374j(i & Integer.MAX_VALUE);
                    this.f40532a.mo7374j(((i2 & 255) << 24) | (16777215 & i3));
                    if (i3 > 0) {
                        this.f40532a.write(cVar, j);
                        return;
                    }
                    return;
                }
                throw new IllegalArgumentException("FRAME_TOO_LARGE max size is 16Mib: " + i3);
            }
            throw new IOException("closed");
        }

        /* renamed from: a */
        private void m32227a(List<C11897c> list) throws IOException {
            if (this.f40533b.m7488a() == 0) {
                this.f40534c.mo7374j(list.size());
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ByteString byteString = list.get(i).f40415h;
                    this.f40534c.mo7374j(byteString.size());
                    this.f40534c.mo7376g(byteString);
                    ByteString byteString2 = list.get(i).f40416i;
                    this.f40534c.mo7374j(byteString2.size());
                    this.f40534c.mo7376g(byteString2);
                }
                this.f40534c.flush();
                return;
            }
            throw new IllegalStateException();
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32228a(C11916k kVar) throws IOException {
            if (!this.f40536e) {
                int b = kVar.m32262b();
                this.f40532a.mo7374j(-2147287036);
                this.f40532a.mo7374j((((b * 8) + 4) & 16777215) | 0);
                this.f40532a.mo7374j(b);
                for (int i = 0; i <= 10; i++) {
                    if (kVar.m32266a(i)) {
                        this.f40532a.mo7374j(((kVar.m32258c(i) & 255) << 24) | (i & 16777215));
                        this.f40532a.mo7374j(kVar.m32261b(i));
                    }
                }
                this.f40532a.flush();
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32226a(boolean z, int i, int i2) throws IOException {
            if (!this.f40536e) {
                boolean z2 = false;
                if (this.f40535d != ((i & 1) == 1)) {
                    z2 = true;
                }
                if (z == z2) {
                    this.f40532a.mo7374j(-2147287034);
                    this.f40532a.mo7374j(4);
                    this.f40532a.mo7374j(i);
                    this.f40532a.flush();
                } else {
                    throw new IllegalArgumentException("payload != reply");
                }
            } else {
                throw new IOException("closed");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32230a(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
            if (this.f40536e) {
                throw new IOException("closed");
            } else if (errorCode.spdyGoAwayCode != -1) {
                this.f40532a.mo7374j(-2147287033);
                this.f40532a.mo7374j(8);
                this.f40532a.mo7374j(i);
                this.f40532a.mo7374j(errorCode.spdyGoAwayCode);
                this.f40532a.flush();
            } else {
                throw new IllegalArgumentException("errorCode.spdyGoAwayCode == -1");
            }
        }

        @Override // com.squareup.okhttp.internal.spdy.AbstractC11896b
        /* renamed from: a */
        public synchronized void mo32232a(int i, long j) throws IOException {
            if (this.f40536e) {
                throw new IOException("closed");
            } else if (j == 0 || j > 2147483647L) {
                throw new IllegalArgumentException("windowSizeIncrement must be between 1 and 0x7fffffff: " + j);
            } else {
                this.f40532a.mo7374j(-2147287031);
                this.f40532a.mo7374j(8);
                this.f40532a.mo7374j(i);
                this.f40532a.mo7374j((int) j);
                this.f40532a.flush();
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.f40536e = true;
            C11892i.m32365a((Closeable) this.f40532a, (Closeable) this.f40534c);
        }
    }
}
