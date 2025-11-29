package org.eclipse.jetty.client;

import com.xiaomi.mipush.sdk.C16737c;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import org.eclipse.jetty.client.C20496g;
import org.eclipse.jetty.client.C20510m;
import org.eclipse.jetty.client.p557a.AbstractC20478a;
import org.eclipse.jetty.client.p557a.C20485h;
import org.eclipse.jetty.http.C20537g;
import org.eclipse.jetty.http.C20551j;
import org.eclipse.jetty.http.C20552k;
import org.eclipse.jetty.http.C20553l;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.p561io.AbstractC20592e;
import org.eclipse.jetty.p561io.AbstractC20604n;
import org.eclipse.jetty.p561io.C20599j;
import org.eclipse.jetty.util.p573b.AbstractC20893e;
import org.eclipse.jetty.util.p573b.C20886b;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.client.h */
/* loaded from: classes.dex */
public class C20500h implements AbstractC20893e {

    /* renamed from: a */
    private static final AbstractC20904e f63125a = C20902d.m3444a(C20500h.class);

    /* renamed from: f */
    private final C20496g f63130f;

    /* renamed from: g */
    private final C20487b f63131g;

    /* renamed from: h */
    private final boolean f63132h;

    /* renamed from: i */
    private final C20599j f63133i;

    /* renamed from: j */
    private volatile int f63134j;

    /* renamed from: k */
    private volatile int f63135k;

    /* renamed from: n */
    private volatile C20487b f63138n;

    /* renamed from: o */
    private AbstractC20478a f63139o;

    /* renamed from: p */
    private PathMap f63140p;

    /* renamed from: q */
    private List<C20537g> f63141q;

    /* renamed from: b */
    private final List<C20504k> f63126b = new LinkedList();

    /* renamed from: c */
    private final List<AbstractC20473a> f63127c = new LinkedList();

    /* renamed from: d */
    private final BlockingQueue<Object> f63128d = new ArrayBlockingQueue(10, true);

    /* renamed from: e */
    private final List<AbstractC20473a> f63129e = new ArrayList();

    /* renamed from: l */
    private int f63136l = 0;

    /* renamed from: m */
    private int f63137m = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C20500h(C20496g gVar, C20487b bVar, boolean z) {
        this.f63130f = gVar;
        this.f63131g = bVar;
        this.f63132h = z;
        this.f63134j = this.f63130f.m5910j();
        this.f63135k = this.f63130f.m5908k();
        String a = bVar.m5978a();
        if (bVar.m5976b() != (this.f63132h ? 443 : 80)) {
            a = a + C16737c.f52579I + bVar.m5976b();
        }
        this.f63133i = new C20599j(a);
    }

    /* renamed from: a */
    public C20496g m5891a() {
        return this.f63130f;
    }

    /* renamed from: b */
    public C20487b m5878b() {
        return this.f63131g;
    }

    /* renamed from: c */
    public boolean m5872c() {
        return this.f63132h;
    }

    /* renamed from: d */
    public AbstractC20592e m5870d() {
        return this.f63133i;
    }

    /* renamed from: e */
    public int m5868e() {
        return this.f63134j;
    }

    /* renamed from: a */
    public void m5890a(int i) {
        this.f63134j = i;
    }

    /* renamed from: f */
    public int m5867f() {
        return this.f63135k;
    }

    /* renamed from: b */
    public void m5877b(int i) {
        this.f63135k = i;
    }

    /* renamed from: g */
    public int m5866g() {
        int size;
        synchronized (this) {
            size = this.f63127c.size();
        }
        return size;
    }

    /* renamed from: h */
    public int m5865h() {
        int size;
        synchronized (this) {
            size = this.f63129e.size();
        }
        return size;
    }

    /* renamed from: a */
    public void m5888a(String str, AbstractC20478a aVar) {
        synchronized (this) {
            if (this.f63140p == null) {
                this.f63140p = new PathMap();
            }
            this.f63140p.put(str, aVar);
        }
    }

    /* renamed from: a */
    public void m5879a(C20537g gVar) {
        synchronized (this) {
            if (this.f63141q == null) {
                this.f63141q = new ArrayList();
            }
            this.f63141q.add(gVar);
        }
    }

    /* renamed from: b */
    private AbstractC20473a m5876b(long j) throws IOException {
        AbstractC20473a aVar = null;
        while (aVar == null) {
            aVar = m5864i();
            if (aVar != null || j <= 0) {
                break;
            }
            boolean z = false;
            synchronized (this) {
                if (this.f63127c.size() + this.f63136l < this.f63134j) {
                    this.f63137m++;
                    z = true;
                }
            }
            if (z) {
                m5863j();
                try {
                    Object take = this.f63128d.take();
                    if (!(take instanceof AbstractC20473a)) {
                        throw ((IOException) take);
                        break;
                    }
                    aVar = (AbstractC20473a) take;
                } catch (InterruptedException e) {
                    f63125a.mo3390d(e);
                }
            } else {
                try {
                    Thread.currentThread();
                    Thread.sleep(200L);
                    j -= 200;
                } catch (InterruptedException e2) {
                    f63125a.mo3390d(e2);
                }
            }
        }
        return aVar;
    }

    /* renamed from: a */
    public AbstractC20473a m5889a(long j) throws IOException {
        AbstractC20473a b = m5876b(j);
        if (b != null) {
            b.m5999a(true);
        }
        return b;
    }

    /* renamed from: i */
    public AbstractC20473a m5864i() throws IOException {
        AbstractC20473a aVar = null;
        do {
            synchronized (this) {
                if (aVar != null) {
                    this.f63127c.remove(aVar);
                    aVar.m5994j();
                    aVar = null;
                }
                if (this.f63129e.size() > 0) {
                    aVar = this.f63129e.remove(this.f63129e.size() - 1);
                }
            }
            if (aVar == null) {
                return null;
            }
        } while (!aVar.m5992l());
        return aVar;
    }

    /* renamed from: j */
    protected void m5863j() {
        try {
            synchronized (this) {
                this.f63136l++;
            }
            C20496g.AbstractC20498a aVar = this.f63130f.f63102d;
            if (aVar != null) {
                aVar.mo5832a(this);
            }
        } catch (Exception e) {
            f63125a.mo3393c(e);
            m5887a(e);
        }
    }

    /* renamed from: a */
    public void m5887a(Throwable th) {
        boolean z;
        Throwable th2;
        synchronized (this) {
            this.f63136l--;
            z = false;
            th2 = null;
            if (this.f63137m > 0) {
                this.f63137m--;
                th2 = th;
            } else if (this.f63126b.size() > 0) {
                C20504k remove = this.f63126b.remove(0);
                if (remove.setStatus(9)) {
                    remove.getEventListener().mo5846a(th);
                }
                if (!this.f63126b.isEmpty() && this.f63130f.isStarted()) {
                    z = true;
                }
            }
        }
        if (z) {
            m5863j();
        }
        if (th2 != null) {
            try {
                this.f63128d.put(th2);
            } catch (InterruptedException e) {
                f63125a.mo3390d(e);
            }
        }
    }

    /* renamed from: b */
    public void m5875b(Throwable th) {
        synchronized (this) {
            this.f63136l--;
            if (this.f63126b.size() > 0) {
                C20504k remove = this.f63126b.remove(0);
                if (remove.setStatus(9)) {
                    remove.getEventListener().mo5842b(th);
                }
            }
        }
    }

    /* renamed from: a */
    public void m5885a(AbstractC20473a aVar) throws IOException {
        synchronized (this) {
            this.f63136l--;
            this.f63127c.add(aVar);
            if (this.f63137m > 0) {
                this.f63137m--;
            } else {
                AbstractC20604n q = aVar.m5474q();
                if (m5859o() && (q instanceof C20510m.C20513c)) {
                    C20501a aVar2 = new C20501a(m5878b(), (C20510m.C20513c) q);
                    aVar2.setAddress(m5861l());
                    f63125a.mo3394c("Establishing tunnel to {} via {}", m5878b(), m5861l());
                    m5884a(aVar, aVar2);
                } else if (this.f63126b.size() == 0) {
                    f63125a.mo3394c("No exchanges for new connection {}", aVar);
                    aVar.m5993k();
                    this.f63129e.add(aVar);
                } else {
                    m5884a(aVar, this.f63126b.remove(0));
                }
                aVar = null;
            }
        }
        if (aVar != null) {
            try {
                this.f63128d.put(aVar);
            } catch (InterruptedException e) {
                f63125a.mo3390d(e);
            }
        }
    }

    /* renamed from: a */
    public void m5883a(AbstractC20473a aVar, boolean z) throws IOException {
        boolean z2;
        if (aVar.m6002a()) {
            aVar.m5999a(false);
        }
        if (z) {
            try {
                aVar.m5994j();
            } catch (IOException e) {
                f63125a.mo3390d(e);
            }
        }
        if (this.f63130f.isStarted()) {
            if (z || !aVar.m5474q().mo5381t()) {
                synchronized (this) {
                    this.f63127c.remove(aVar);
                    z2 = !this.f63126b.isEmpty();
                }
                if (z2) {
                    m5863j();
                    return;
                }
                return;
            }
            synchronized (this) {
                if (this.f63126b.size() == 0) {
                    aVar.m5993k();
                    this.f63129e.add(aVar);
                } else {
                    m5884a(aVar, this.f63126b.remove(0));
                }
                notifyAll();
            }
        }
    }

    /* renamed from: b */
    public void m5874b(AbstractC20473a aVar) {
        aVar.mo4539a(aVar.m5474q() != null ? aVar.m5474q().mo5378w() : -1L);
        boolean z = false;
        synchronized (this) {
            this.f63129e.remove(aVar);
            this.f63127c.remove(aVar);
            if (!this.f63126b.isEmpty() && this.f63130f.isStarted()) {
                z = true;
            }
        }
        if (z) {
            m5863j();
        }
    }

    /* renamed from: a */
    public void m5880a(C20504k kVar) throws IOException {
        LinkedList<String> h = this.f63130f.m5914h();
        if (h != null) {
            for (int size = h.size(); size > 0; size--) {
                String str = h.get(size - 1);
                try {
                    kVar.setEventListener((AbstractC20502i) Class.forName(str).getDeclaredConstructor(C20500h.class, C20504k.class).newInstance(this, kVar));
                } catch (Exception e) {
                    final String str2 = "Unable to instantiate registered listener for destination: " + str;
                    throw new IOException(str2) { // from class: org.eclipse.jetty.client.HttpDestination$1
                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            initCause(e);
                        }
                    };
                }
            }
        }
        if (this.f63130f.m5917g()) {
            kVar.setEventListener(new C20485h(this, kVar));
        }
        m5871c(kVar);
    }

    /* renamed from: b */
    public void m5873b(C20504k kVar) throws IOException {
        kVar.getEventListener().mo5840f();
        kVar.reset();
        m5871c(kVar);
    }

    /* renamed from: c */
    protected void m5871c(C20504k kVar) throws IOException {
        AbstractC20478a aVar;
        List<C20537g> list = this.f63141q;
        if (list != null) {
            StringBuilder sb = null;
            for (C20537g gVar : list) {
                if (sb == null) {
                    sb = new StringBuilder();
                } else {
                    sb.append("; ");
                }
                sb.append(gVar.m5744a());
                sb.append("=");
                sb.append(gVar.m5743b());
            }
            if (sb != null) {
                kVar.addRequestHeader("Cookie", sb.toString());
            }
        }
        PathMap pathMap = this.f63140p;
        if (!(pathMap == null || (aVar = (AbstractC20478a) pathMap.match(kVar.getRequestURI())) == null)) {
            aVar.mo5985a(kVar);
        }
        kVar.scheduleTimeout(this);
        AbstractC20473a i = m5864i();
        if (i != null) {
            m5884a(i, kVar);
            return;
        }
        boolean z = false;
        synchronized (this) {
            if (this.f63126b.size() != this.f63135k) {
                this.f63126b.add(kVar);
                if (this.f63127c.size() + this.f63136l < this.f63134j) {
                    z = true;
                }
            } else {
                throw new RejectedExecutionException("Queue full for address " + this.f63131g);
            }
        }
        if (z) {
            m5863j();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void m5869d(C20504k kVar) {
        synchronized (this) {
            this.f63126b.remove(kVar);
        }
    }

    /* renamed from: a */
    protected void m5884a(AbstractC20473a aVar, C20504k kVar) throws IOException {
        synchronized (this) {
            if (!aVar.mo5966a(kVar)) {
                if (kVar.getStatus() <= 1) {
                    this.f63126b.add(0, kVar);
                }
                m5874b(aVar);
            }
        }
    }

    public synchronized String toString() {
        return String.format("HttpDestination@%x//%s:%d(%d/%d,%d,%d/%d)%n", Integer.valueOf(hashCode()), this.f63131g.m5978a(), Integer.valueOf(this.f63131g.m5976b()), Integer.valueOf(this.f63127c.size()), Integer.valueOf(this.f63134j), Integer.valueOf(this.f63129e.size()), Integer.valueOf(this.f63126b.size()), Integer.valueOf(this.f63135k));
    }

    /* renamed from: k */
    public synchronized String m5862k() {
        StringBuilder sb;
        sb = new StringBuilder();
        sb.append(toString());
        sb.append('\n');
        synchronized (this) {
            for (AbstractC20473a aVar : this.f63127c) {
                sb.append(aVar.m5995i());
                if (this.f63129e.contains(aVar)) {
                    sb.append(" IDLE");
                }
                sb.append('\n');
            }
        }
        return sb.toString();
        sb.append("--");
        sb.append('\n');
        return sb.toString();
    }

    /* renamed from: a */
    public void m5882a(C20487b bVar) {
        this.f63138n = bVar;
    }

    /* renamed from: l */
    public C20487b m5861l() {
        return this.f63138n;
    }

    /* renamed from: n */
    public AbstractC20478a m5860n() {
        return this.f63139o;
    }

    /* renamed from: a */
    public void m5886a(AbstractC20478a aVar) {
        this.f63139o = aVar;
    }

    /* renamed from: o */
    public boolean m5859o() {
        return this.f63138n != null;
    }

    /* renamed from: p */
    public void m5858p() throws IOException {
        synchronized (this) {
            for (AbstractC20473a aVar : this.f63127c) {
                aVar.m5994j();
            }
        }
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: m */
    public String mo3150m() {
        return C20886b.m3490a((AbstractC20893e) this);
    }

    @Override // org.eclipse.jetty.util.p573b.AbstractC20893e
    /* renamed from: a */
    public void mo3151a(Appendable appendable, String str) throws IOException {
        synchronized (this) {
            appendable.append(String.valueOf(this));
            appendable.append("idle=");
            appendable.append(String.valueOf(this.f63129e.size()));
            appendable.append(" pending=");
            appendable.append(String.valueOf(this.f63136l));
            appendable.append("\n");
            C20886b.m3493a(appendable, str, this.f63127c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: org.eclipse.jetty.client.h$a */
    /* loaded from: classes.dex */
    public class C20501a extends C20495f {

        /* renamed from: b */
        private final C20510m.C20513c f63143b;

        public C20501a(C20487b bVar, C20510m.C20513c cVar) {
            this.f63143b = cVar;
            setMethod(C20553l.f63646h);
            String bVar2 = bVar.toString();
            setRequestURI(bVar2);
            addRequestHeader("Host", bVar2);
            addRequestHeader(C20552k.f63615e, C20551j.f63430e);
            addRequestHeader("User-Agent", "Jetty-Client");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.client.C20504k
        public void onResponseComplete() throws IOException {
            int responseStatus = getResponseStatus();
            if (responseStatus == 200) {
                this.f63143b.m5834a();
            } else if (responseStatus == 504) {
                onExpire();
            } else {
                onException(new ProtocolException("Proxy: " + this.f63143b.mo5385p() + C16737c.f52579I + this.f63143b.mo5383r() + " didn't return http return code 200, but " + responseStatus));
            }
        }

        @Override // org.eclipse.jetty.client.C20504k
        protected void onConnectionFailed(Throwable th) {
            C20500h.this.m5887a(th);
        }

        @Override // org.eclipse.jetty.client.C20504k
        protected void onException(Throwable th) {
            C20504k kVar;
            synchronized (C20500h.this) {
                kVar = !C20500h.this.f63126b.isEmpty() ? (C20504k) C20500h.this.f63126b.remove(0) : null;
            }
            if (kVar != null && kVar.setStatus(9)) {
                kVar.getEventListener().mo5842b(th);
            }
        }

        @Override // org.eclipse.jetty.client.C20504k
        protected void onExpire() {
            C20504k kVar;
            synchronized (C20500h.this) {
                kVar = !C20500h.this.f63126b.isEmpty() ? (C20504k) C20500h.this.f63126b.remove(0) : null;
            }
            if (kVar != null && kVar.setStatus(8)) {
                kVar.getEventListener().mo5847e();
            }
        }
    }
}
