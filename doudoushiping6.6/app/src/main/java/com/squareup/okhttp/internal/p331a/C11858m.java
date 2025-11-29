package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.Protocol;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.spdy.C11897c;
import com.squareup.okhttp.internal.spdy.C11920m;
import com.squareup.okhttp.internal.spdy.C11932n;
import com.squareup.okhttp.internal.spdy.ErrorCode;
import com.tomatolive.library.utils.ConstantUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.net.CacheRequest;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import javax.xml.transform.OutputKeys;
import okio.AbstractC20203v;
import okio.AbstractC20204w;
import okio.ByteString;
import okio.C20173c;
import okio.C20205x;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20559q;

/* renamed from: com.squareup.okhttp.internal.a.m */
/* loaded from: classes5.dex */
public final class C11858m implements AbstractC11861o {

    /* renamed from: b */
    private static final List<ByteString> f40284b = C11892i.m32353a(ByteString.encodeUtf8("connection"), ByteString.encodeUtf8("host"), ByteString.encodeUtf8(C20551j.f63430e), ByteString.encodeUtf8("proxy-connection"), ByteString.encodeUtf8("transfer-encoding"));

    /* renamed from: c */
    private static final List<ByteString> f40285c = C11892i.m32353a(ByteString.encodeUtf8("connection"), ByteString.encodeUtf8("host"), ByteString.encodeUtf8(C20551j.f63430e), ByteString.encodeUtf8("proxy-connection"), ByteString.encodeUtf8("te"), ByteString.encodeUtf8("transfer-encoding"), ByteString.encodeUtf8(OutputKeys.ENCODING), ByteString.encodeUtf8("upgrade"));

    /* renamed from: d */
    private final C11849f f40286d;

    /* renamed from: e */
    private final C11920m f40287e;

    /* renamed from: f */
    private C11932n f40288f;

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: c */
    public void mo32506c() {
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: d */
    public boolean mo32505d() {
        return true;
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: e */
    public void mo32504e() {
    }

    public C11858m(C11849f fVar, C11920m mVar) {
        this.f40286d = fVar;
        this.f40287e = mVar;
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public AbstractC20203v mo32510a(C11952s sVar) throws IOException {
        mo32507b(sVar);
        return this.f40288f.m32119k();
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: b */
    public void mo32507b(C11952s sVar) throws IOException {
        if (this.f40288f == null) {
            this.f40286d.m32578b();
            boolean c = this.f40286d.m32574c();
            String a = C11855j.m32540a(this.f40286d.m32566k().m32667m());
            C11920m mVar = this.f40287e;
            this.f40288f = mVar.m32197a(m32519a(sVar, mVar.m32219a(), a), c, true);
            this.f40288f.m32123h().mo7306a(this.f40286d.f40234b.m32033b(), TimeUnit.MILLISECONDS);
        }
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public void mo32511a(C11856k kVar) throws IOException {
        throw new UnsupportedOperationException();
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public void mo32513a() throws IOException {
        this.f40288f.m32119k().close();
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: b */
    public C11958u.C11960a mo32508b() throws IOException {
        return m32517a(this.f40288f.m32127f(), this.f40287e.m32219a());
    }

    /* renamed from: a */
    public static List<C11897c> m32519a(C11952s sVar, Protocol protocol, String str) {
        C11942n e = sVar.m31978e();
        ArrayList arrayList = new ArrayList(e.m32080a() + 10);
        arrayList.add(new C11897c(C11897c.f40409b, sVar.m31980d()));
        arrayList.add(new C11897c(C11897c.f40410c, C11855j.m32537a(sVar.m31988a())));
        String a = C11849f.m32580a(sVar.m31988a());
        if (Protocol.SPDY_3 == protocol) {
            arrayList.add(new C11897c(C11897c.f40414g, str));
            arrayList.add(new C11897c(C11897c.f40413f, a));
        } else if (Protocol.HTTP_2 == protocol) {
            arrayList.add(new C11897c(C11897c.f40412e, a));
        } else {
            throw new AssertionError();
        }
        arrayList.add(new C11897c(C11897c.f40411d, sVar.m31988a().getProtocol()));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i = 0; i < e.m32080a(); i++) {
            ByteString encodeUtf8 = ByteString.encodeUtf8(e.m32079a(i).toLowerCase(Locale.US));
            String b = e.m32074b(i);
            if (!m32520a(protocol, encodeUtf8) && !encodeUtf8.equals(C11897c.f40409b) && !encodeUtf8.equals(C11897c.f40410c) && !encodeUtf8.equals(C11897c.f40411d) && !encodeUtf8.equals(C11897c.f40412e) && !encodeUtf8.equals(C11897c.f40413f) && !encodeUtf8.equals(C11897c.f40414g)) {
                if (linkedHashSet.add(encodeUtf8)) {
                    arrayList.add(new C11897c(encodeUtf8, b));
                } else {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= arrayList.size()) {
                            break;
                        } else if (((C11897c) arrayList.get(i2)).f40415h.equals(encodeUtf8)) {
                            arrayList.set(i2, new C11897c(encodeUtf8, m32518a(((C11897c) arrayList.get(i2)).f40416i.utf8(), b)));
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String m32518a(String str, String str2) {
        return str + (char) 0 + str2;
    }

    /* renamed from: a */
    public static C11958u.C11960a m32517a(List<C11897c> list, Protocol protocol) throws IOException {
        C11942n.C11944a aVar = new C11942n.C11944a();
        aVar.m32065b(C11853i.f40261d, protocol.toString());
        String str = null;
        String str2 = C20559q.f63754c;
        int i = 0;
        while (i < list.size()) {
            ByteString byteString = list.get(i).f40415h;
            String utf8 = list.get(i).f40416i.utf8();
            String str3 = str2;
            String str4 = str;
            int i2 = 0;
            while (i2 < utf8.length()) {
                int indexOf = utf8.indexOf(0, i2);
                if (indexOf == -1) {
                    indexOf = utf8.length();
                }
                String substring = utf8.substring(i2, indexOf);
                if (byteString.equals(C11897c.f40408a)) {
                    str4 = substring;
                } else if (byteString.equals(C11897c.f40414g)) {
                    str3 = substring;
                } else if (!m32520a(protocol, byteString)) {
                    aVar.m32067a(byteString.utf8(), substring);
                }
                i2 = indexOf + 1;
            }
            i++;
            str = str4;
            str2 = str3;
        }
        if (str == null) {
            throw new ProtocolException("Expected ':status' header not present");
        } else if (str2 != null) {
            C11860n a = C11860n.m32514a(str2 + ConstantUtils.PLACEHOLDER_STR_ONE + str);
            return new C11958u.C11960a().m31913a(a.f40297c).m31914a(a.f40298d).m31906a(a.f40299e).m31911a(aVar.m32070a());
        } else {
            throw new ProtocolException("Expected ':version' header not present");
        }
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public AbstractC20204w mo32509a(CacheRequest cacheRequest) throws IOException {
        return new C11859a(this.f40288f, cacheRequest);
    }

    @Override // com.squareup.okhttp.internal.p331a.AbstractC11861o
    /* renamed from: a */
    public void mo32512a(C11849f fVar) throws IOException {
        this.f40288f.m32143a(ErrorCode.CANCEL);
    }

    /* renamed from: a */
    private static boolean m32520a(Protocol protocol, ByteString byteString) {
        if (protocol == Protocol.SPDY_3) {
            return f40284b.contains(byteString);
        }
        if (protocol == Protocol.HTTP_2) {
            return f40285c.contains(byteString);
        }
        throw new AssertionError(protocol);
    }

    /* renamed from: com.squareup.okhttp.internal.a.m$a */
    /* loaded from: classes5.dex */
    private static class C11859a implements AbstractC20204w {

        /* renamed from: a */
        private final C11932n f40289a;

        /* renamed from: b */
        private final AbstractC20204w f40290b;

        /* renamed from: c */
        private final CacheRequest f40291c;

        /* renamed from: d */
        private final OutputStream f40292d;

        /* renamed from: e */
        private boolean f40293e;

        /* renamed from: f */
        private boolean f40294f;

        C11859a(C11932n nVar, CacheRequest cacheRequest) throws IOException {
            this.f40289a = nVar;
            this.f40290b = nVar.m32120j();
            CacheRequest cacheRequest2 = null;
            OutputStream body = cacheRequest != null ? cacheRequest.getBody() : null;
            cacheRequest2 = body != null ? cacheRequest : cacheRequest2;
            this.f40292d = body;
            this.f40291c = cacheRequest2;
        }

        @Override // okio.AbstractC20204w
        /* renamed from: b */
        public long mo345b(C20173c cVar, long j) throws IOException {
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: " + j);
            } else if (this.f40294f) {
                throw new IllegalStateException("closed");
            } else if (this.f40293e) {
                return -1L;
            } else {
                long b = this.f40290b.mo345b(cVar, j);
                if (b == -1) {
                    this.f40293e = true;
                    if (this.f40291c != null) {
                        this.f40292d.close();
                    }
                    return -1L;
                }
                OutputStream outputStream = this.f40292d;
                if (outputStream != null) {
                    cVar.m7481a(outputStream, cVar.m7488a() - b, b);
                }
                return b;
            }
        }

        @Override // okio.AbstractC20204w
        public C20205x timeout() {
            return this.f40290b.timeout();
        }

        @Override // okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (!this.f40294f) {
                if (!this.f40293e && this.f40292d != null) {
                    m32516a();
                }
                this.f40294f = true;
                if (!this.f40293e) {
                    this.f40289a.m32137b(ErrorCode.CANCEL);
                    CacheRequest cacheRequest = this.f40291c;
                    if (cacheRequest != null) {
                        cacheRequest.abort();
                    }
                }
            }
        }

        /* renamed from: a */
        private boolean m32516a() {
            boolean z;
            long D_ = this.f40289a.m32123h().mo7314D_();
            this.f40289a.m32123h().mo7306a(100L, TimeUnit.MILLISECONDS);
            try {
                C11892i.m32354a(this, 100);
                z = true;
            } catch (IOException unused) {
                z = false;
            } catch (Throwable th) {
                this.f40289a.m32123h().mo7306a(D_, TimeUnit.NANOSECONDS);
                throw th;
            }
            this.f40289a.m32123h().mo7306a(D_, TimeUnit.NANOSECONDS);
            return z;
        }
    }
}
