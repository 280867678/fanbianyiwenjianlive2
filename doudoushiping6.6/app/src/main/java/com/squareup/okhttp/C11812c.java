package com.squareup.okhttp;

import com.squareup.okhttp.C11942n;
import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.C11958u;
import com.squareup.okhttp.internal.AbstractC11884e;
import com.squareup.okhttp.internal.C11862b;
import com.squareup.okhttp.internal.C11892i;
import com.squareup.okhttp.internal.p331a.C11835b;
import com.squareup.okhttp.internal.p331a.C11851g;
import com.squareup.okhttp.internal.p331a.C11853i;
import com.squareup.okhttp.internal.p331a.C11860n;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.net.CacheRequest;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okio.AbstractC20178e;
import okio.AbstractC20181h;
import okio.ByteString;
import okio.C20188o;

/* renamed from: com.squareup.okhttp.c */
/* loaded from: classes5.dex */
public final class C11812c {

    /* renamed from: b */
    private static final int f40095b = 201105;

    /* renamed from: c */
    private static final int f40096c = 0;

    /* renamed from: d */
    private static final int f40097d = 1;

    /* renamed from: e */
    private static final int f40098e = 2;

    /* renamed from: a */
    final AbstractC11884e f40099a = new AbstractC11884e() { // from class: com.squareup.okhttp.c.1
        @Override // com.squareup.okhttp.internal.AbstractC11884e
        /* renamed from: a */
        public C11958u mo32390a(C11952s sVar) throws IOException {
            return C11812c.this.m32743a(sVar);
        }

        @Override // com.squareup.okhttp.internal.AbstractC11884e
        /* renamed from: a */
        public CacheRequest mo32389a(C11958u uVar) throws IOException {
            return C11812c.this.m32742a(uVar);
        }

        @Override // com.squareup.okhttp.internal.AbstractC11884e
        /* renamed from: b */
        public void mo32387b(C11952s sVar) throws IOException {
            C11812c.this.m32733c(sVar);
        }

        @Override // com.squareup.okhttp.internal.AbstractC11884e
        /* renamed from: a */
        public void mo32388a(C11958u uVar, C11958u uVar2) throws IOException {
            C11812c.this.m32741a(uVar, uVar2);
        }

        @Override // com.squareup.okhttp.internal.AbstractC11884e
        /* renamed from: a */
        public void mo32392a() {
            C11812c.this.m32723m();
        }

        @Override // com.squareup.okhttp.internal.AbstractC11884e
        /* renamed from: a */
        public void mo32391a(C11835b bVar) {
            C11812c.this.m32745a(bVar);
        }
    };

    /* renamed from: f */
    private final C11862b f40100f;

    /* renamed from: g */
    private int f40101g;

    /* renamed from: h */
    private int f40102h;

    /* renamed from: i */
    private int f40103i;

    /* renamed from: j */
    private int f40104j;

    /* renamed from: k */
    private int f40105k;

    /* renamed from: b */
    static /* synthetic */ int m32738b(C11812c cVar) {
        int i = cVar.f40101g;
        cVar.f40101g = i + 1;
        return i;
    }

    /* renamed from: c */
    static /* synthetic */ int m32734c(C11812c cVar) {
        int i = cVar.f40102h;
        cVar.f40102h = i + 1;
        return i;
    }

    public C11812c(File file, long j) throws IOException {
        this.f40100f = C11862b.m32495a(file, f40095b, 2, j);
    }

    /* renamed from: b */
    private static String m32737b(C11952s sVar) {
        return C11892i.m32351b(sVar.m31982c());
    }

    /* renamed from: a */
    C11958u m32743a(C11952s sVar) {
        try {
            C11862b.C11868c a = this.f40100f.m32492a(m32737b(sVar));
            if (a == null) {
                return null;
            }
            try {
                C11818c cVar = new C11818c(a.m32441a(0));
                C11958u a2 = cVar.m32717a(sVar, a);
                if (cVar.m32716a(sVar, a2)) {
                    return a2;
                }
                C11892i.m32366a(a2.m31926h());
                return null;
            } catch (IOException unused) {
                C11892i.m32366a(a);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public CacheRequest m32742a(C11958u uVar) throws IOException {
        C11862b.C11865a aVar;
        String d = uVar.m31943a().m31980d();
        if (C11851g.m32557a(uVar.m31943a().m31980d())) {
            try {
                m32733c(uVar.m31943a());
            } catch (IOException unused) {
            }
            return null;
        } else if (!d.equals("GET") || C11853i.m32545b(uVar)) {
            return null;
        } else {
            C11818c cVar = new C11818c(uVar);
            try {
                aVar = this.f40100f.m32487b(m32737b(uVar.m31943a()));
                if (aVar == null) {
                    return null;
                }
                try {
                    cVar.m32718a(aVar);
                    return new C11814a(aVar);
                } catch (IOException unused2) {
                    m32744a(aVar);
                    return null;
                }
            } catch (IOException unused3) {
                aVar = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m32733c(C11952s sVar) throws IOException {
        this.f40100f.m32484c(m32737b(sVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m32741a(C11958u uVar, C11958u uVar2) {
        C11862b.C11865a aVar;
        C11818c cVar = new C11818c(uVar2);
        try {
            aVar = ((C11816b) uVar.m31926h()).f40115a.m32443a();
            if (aVar != null) {
                try {
                    cVar.m32718a(aVar);
                    aVar.a();
                } catch (IOException unused) {
                    m32744a(aVar);
                }
            }
        } catch (IOException unused2) {
            aVar = null;
        }
    }

    /* renamed from: a */
    private void m32744a(C11862b.C11865a aVar) {
        if (aVar != null) {
            try {
                aVar.m32463b();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: a */
    public void m32751a() throws IOException {
        this.f40100f.m32477f();
    }

    /* renamed from: b */
    public synchronized int m32739b() {
        return this.f40102h;
    }

    /* renamed from: c */
    public synchronized int m32735c() {
        return this.f40101g;
    }

    /* renamed from: d */
    public long m32732d() {
        return this.f40100f.m32486c();
    }

    /* renamed from: e */
    public long m32731e() {
        return this.f40100f.m32490b();
    }

    /* renamed from: f */
    public void m32730f() throws IOException {
        this.f40100f.m32480e();
    }

    /* renamed from: g */
    public void m32729g() throws IOException {
        this.f40100f.close();
    }

    /* renamed from: h */
    public File m32728h() {
        return this.f40100f.m32503a();
    }

    /* renamed from: i */
    public boolean m32727i() {
        return this.f40100f.m32483d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public synchronized void m32745a(C11835b bVar) {
        this.f40105k++;
        if (bVar.f40176a != null) {
            this.f40103i++;
        } else if (bVar.f40177b != null) {
            this.f40104j++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m */
    public synchronized void m32723m() {
        this.f40104j++;
    }

    /* renamed from: j */
    public synchronized int m32726j() {
        return this.f40103i;
    }

    /* renamed from: k */
    public synchronized int m32725k() {
        return this.f40104j;
    }

    /* renamed from: l */
    public synchronized int m32724l() {
        return this.f40105k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.c$a */
    /* loaded from: classes5.dex */
    public final class C11814a extends CacheRequest {

        /* renamed from: b */
        private final C11862b.C11865a f40108b;

        /* renamed from: c */
        private OutputStream f40109c;

        /* renamed from: d */
        private boolean f40110d;

        /* renamed from: e */
        private OutputStream f40111e;

        public C11814a(final C11862b.C11865a aVar) throws IOException {
            this.f40108b = aVar;
            this.f40109c = aVar.m32459c(1);
            this.f40111e = new FilterOutputStream(this.f40109c) { // from class: com.squareup.okhttp.c.a.1
                @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    synchronized (C11812c.this) {
                        if (!C11814a.this.f40110d) {
                            C11814a.this.f40110d = true;
                            C11812c.m32738b(C11812c.this);
                            super.close();
                            aVar.a();
                        }
                    }
                }

                @Override // java.io.FilterOutputStream, java.io.OutputStream
                public void write(byte[] bArr, int i, int i2) throws IOException {
                    this.out.write(bArr, i, i2);
                }
            };
        }

        @Override // java.net.CacheRequest
        public void abort() {
            synchronized (C11812c.this) {
                if (!this.f40110d) {
                    this.f40110d = true;
                    C11812c.m32734c(C11812c.this);
                    C11892i.m32366a(this.f40109c);
                    try {
                        this.f40108b.m32463b();
                    } catch (IOException unused) {
                    }
                }
            }
        }

        @Override // java.net.CacheRequest
        public OutputStream getBody() throws IOException {
            return this.f40111e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.c$c */
    /* loaded from: classes5.dex */
    public static final class C11818c {

        /* renamed from: a */
        private final String f40121a;

        /* renamed from: b */
        private final C11942n f40122b;

        /* renamed from: c */
        private final String f40123c;

        /* renamed from: d */
        private final Protocol f40124d;

        /* renamed from: e */
        private final int f40125e;

        /* renamed from: f */
        private final String f40126f;

        /* renamed from: g */
        private final C11942n f40127g;

        /* renamed from: h */
        private final C11941m f40128h;

        public C11818c(InputStream inputStream) throws IOException {
            try {
                AbstractC20178e a = C20188o.m7401a(C20188o.m7409a(inputStream));
                this.f40121a = a.mo7326u();
                this.f40123c = a.mo7326u();
                C11942n.C11944a aVar = new C11942n.C11944a();
                int b = C11812c.m32736b(a);
                for (int i = 0; i < b; i++) {
                    aVar.m32068a(a.mo7326u());
                }
                this.f40122b = aVar.m32070a();
                C11860n a2 = C11860n.m32514a(a.mo7326u());
                this.f40124d = a2.f40297c;
                this.f40125e = a2.f40298d;
                this.f40126f = a2.f40299e;
                C11942n.C11944a aVar2 = new C11942n.C11944a();
                int b2 = C11812c.m32736b(a);
                for (int i2 = 0; i2 < b2; i2++) {
                    aVar2.m32068a(a.mo7326u());
                }
                this.f40127g = aVar2.m32070a();
                if (m32719a()) {
                    String u = a.mo7326u();
                    if (u.length() <= 0) {
                        this.f40128h = C11941m.m32086a(a.mo7326u(), m32714a(a), m32714a(a));
                    } else {
                        throw new IOException("expected \"\" but was \"" + u + "\"");
                    }
                } else {
                    this.f40128h = null;
                }
            } finally {
                inputStream.close();
            }
        }

        public C11818c(C11958u uVar) {
            this.f40121a = uVar.m31943a().m31982c();
            this.f40122b = C11853i.m32543c(uVar);
            this.f40123c = uVar.m31943a().m31980d();
            this.f40124d = uVar.m31939b();
            this.f40125e = uVar.m31936c();
            this.f40126f = uVar.m31932e();
            this.f40127g = uVar.m31928g();
            this.f40128h = uVar.m31930f();
        }

        /* renamed from: a */
        public void m32718a(C11862b.C11865a aVar) throws IOException {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(aVar.m32459c(0), C11892i.f40402d));
            bufferedWriter.write(this.f40121a);
            bufferedWriter.write(10);
            bufferedWriter.write(this.f40123c);
            bufferedWriter.write(10);
            bufferedWriter.write(Integer.toString(this.f40122b.m32080a()));
            bufferedWriter.write(10);
            for (int i = 0; i < this.f40122b.m32080a(); i++) {
                bufferedWriter.write(this.f40122b.m32079a(i));
                bufferedWriter.write(": ");
                bufferedWriter.write(this.f40122b.m32074b(i));
                bufferedWriter.write(10);
            }
            bufferedWriter.write(new C11860n(this.f40124d, this.f40125e, this.f40126f).toString());
            bufferedWriter.write(10);
            bufferedWriter.write(Integer.toString(this.f40127g.m32080a()));
            bufferedWriter.write(10);
            for (int i2 = 0; i2 < this.f40127g.m32080a(); i2++) {
                bufferedWriter.write(this.f40127g.m32079a(i2));
                bufferedWriter.write(": ");
                bufferedWriter.write(this.f40127g.m32074b(i2));
                bufferedWriter.write(10);
            }
            if (m32719a()) {
                bufferedWriter.write(10);
                bufferedWriter.write(this.f40128h.m32087a());
                bufferedWriter.write(10);
                m32715a(bufferedWriter, this.f40128h.m32084b());
                m32715a(bufferedWriter, this.f40128h.m32082d());
            }
            bufferedWriter.close();
        }

        /* renamed from: a */
        private boolean m32719a() {
            return this.f40121a.startsWith("https://");
        }

        /* renamed from: a */
        private List<Certificate> m32714a(AbstractC20178e eVar) throws IOException {
            int b = C11812c.m32736b(eVar);
            if (b == -1) {
                return Collections.emptyList();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                ArrayList arrayList = new ArrayList(b);
                for (int i = 0; i < b; i++) {
                    arrayList.add(certificateFactory.generateCertificate(new ByteArrayInputStream(ByteString.decodeBase64(eVar.mo7326u()).toByteArray())));
                }
                return arrayList;
            } catch (CertificateException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: a */
        private void m32715a(Writer writer, List<Certificate> list) throws IOException {
            try {
                writer.write(Integer.toString(list.size()));
                writer.write(10);
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    writer.write(ByteString.m7513of(list.get(i).getEncoded()).base64());
                    writer.write(10);
                }
            } catch (CertificateEncodingException e) {
                throw new IOException(e.getMessage());
            }
        }

        /* renamed from: a */
        public boolean m32716a(C11952s sVar, C11958u uVar) {
            return this.f40121a.equals(sVar.m31982c()) && this.f40123c.equals(sVar.m31980d()) && C11853i.m32549a(uVar, this.f40122b, sVar);
        }

        /* renamed from: a */
        public C11958u m32717a(C11952s sVar, C11862b.C11868c cVar) {
            String a = this.f40127g.m32078a("Content-Type");
            String a2 = this.f40127g.m32078a("Content-Length");
            return new C11958u.C11960a().m31910a(new C11952s.C11954a().m31965a(this.f40121a).m31964a(this.f40126f, (AbstractC11955t) null).m31969a(this.f40122b).m31953d()).m31913a(this.f40124d).m31914a(this.f40125e).m31906a(this.f40126f).m31911a(this.f40127g).m31907a(new C11816b(cVar, a, a2)).m31912a(this.f40128h).m31915a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static int m32736b(AbstractC20178e eVar) throws IOException {
        String u = eVar.mo7326u();
        try {
            return Integer.parseInt(u);
        } catch (NumberFormatException unused) {
            throw new IOException("Expected an integer but was \"" + u + "\"");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.c$b */
    /* loaded from: classes5.dex */
    public static class C11816b extends AbstractC11961v {

        /* renamed from: a */
        private final C11862b.C11868c f40115a;

        /* renamed from: b */
        private final AbstractC20178e f40116b;

        /* renamed from: c */
        private final String f40117c;

        /* renamed from: d */
        private final String f40118d;

        public C11816b(final C11862b.C11868c cVar, String str, String str2) {
            this.f40115a = cVar;
            this.f40117c = str;
            this.f40118d = str2;
            this.f40116b = C20188o.m7401a(new AbstractC20181h(C20188o.m7409a(cVar.m32441a(1))) { // from class: com.squareup.okhttp.c.b.1
                @Override // okio.AbstractC20181h, okio.AbstractC20204w, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    cVar.close();
                    super.close();
                }
            });
        }

        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: a */
        public C11945o mo31889a() {
            String str = this.f40117c;
            if (str != null) {
                return C11945o.m32061a(str);
            }
            return null;
        }

        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: b */
        public long mo31888b() {
            try {
                if (this.f40118d != null) {
                    return Long.parseLong(this.f40118d);
                }
                return -1L;
            } catch (NumberFormatException unused) {
                return -1L;
            }
        }

        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: c */
        public AbstractC20178e mo31887c() {
            return this.f40116b;
        }
    }
}
