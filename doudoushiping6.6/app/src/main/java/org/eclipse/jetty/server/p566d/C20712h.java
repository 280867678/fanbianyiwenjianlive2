package org.eclipse.jetty.server.p566d;

import com.fasterxml.jackson.core.C4781d;
import io.fabric.sdk.android.services.p462b.AbstractC17582d;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicReference;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSessionEvent;
import javax.servlet.http.HttpSessionListener;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.C20975u;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.d.h */
/* loaded from: classes.dex */
public class C20712h extends AbstractC20699c {

    /* renamed from: N */
    private static final AbstractC20904e f64427N = C20902d.m3444a(C20712h.class);

    /* renamed from: L */
    protected C20709g f64428L = null;

    /* renamed from: M */
    protected long f64429M = 60;

    /* renamed from: O */
    private ConcurrentHashMap<String, AbstractC20696a> f64430O;

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: G */
    protected void mo4751G() {
    }

    /* renamed from: a */
    public void m4743a(C20715b bVar) {
    }

    /* renamed from: org.eclipse.jetty.server.d.h$b */
    /* loaded from: classes.dex */
    public class C20715b extends AbstractC20696a {

        /* renamed from: c */
        private static final long f64438c = 5208464051134226143L;

        /* renamed from: d */
        private boolean f64440d = false;

        /* renamed from: e */
        private long f64441e;

        /* renamed from: f */
        private long f64442f;

        /* renamed from: g */
        private long f64443g;

        /* renamed from: h */
        private String f64444h;

        /* renamed from: i */
        private String f64445i;

        /* renamed from: j */
        private String f64446j;

        /* renamed from: k */
        private String f64447k;

        protected C20715b(HttpServletRequest httpServletRequest) {
            super(C20712h.this, httpServletRequest);
            int e = mo4919e();
            this.f64442f = e <= 0 ? 0L : System.currentTimeMillis() + (e * 1000);
            this.f64445i = C20712h.m4736b(C20712h.this.f64365x);
            this.f64447k = C20712h.m4725i(C20712h.this.f64365x.mo4446a());
            this.f64444h = C20712h.this.mo4859d().mo3943a();
        }

        protected C20715b(String str, String str2, long j, long j2) {
            super(C20712h.this, j, j2, str);
            this.f64446j = str2;
        }

        /* renamed from: D */
        protected synchronized String m4724D() {
            return this.f64446j;
        }

        /* renamed from: f */
        protected synchronized void m4708f(String str) {
            this.f64446j = str;
        }

        /* renamed from: g */
        public synchronized void m4707g(String str) {
            this.f64445i = str;
        }

        /* renamed from: E */
        public synchronized String m4723E() {
            return this.f64445i;
        }

        /* renamed from: F */
        public synchronized long m4722F() {
            return this.f64443g;
        }

        /* renamed from: c */
        public synchronized void m4713c(long j) {
            this.f64443g = j;
        }

        /* renamed from: d */
        public synchronized void m4710d(long j) {
            this.f64442f = j;
        }

        /* renamed from: G */
        public synchronized long m4721G() {
            return this.f64442f;
        }

        /* renamed from: h */
        public synchronized void m4706h(String str) {
            this.f64447k = str;
        }

        /* renamed from: H */
        public synchronized String m4720H() {
            return this.f64447k;
        }

        /* renamed from: e */
        public void m4709e(long j) {
            this.f64441e = j;
        }

        /* renamed from: I */
        public synchronized long m4719I() {
            return this.f64441e;
        }

        /* renamed from: i */
        public synchronized void m4705i(String str) {
            this.f64444h = str;
        }

        /* renamed from: J */
        public synchronized String m4718J() {
            return this.f64444h;
        }

        @Override // org.eclipse.jetty.server.p566d.AbstractC20696a, javax.servlet.http.HttpSession
        /* renamed from: a */
        public void mo4717a(String str, Object obj) {
            super.mo4717a(str, obj);
            this.f64440d = true;
        }

        @Override // org.eclipse.jetty.server.p566d.AbstractC20696a, javax.servlet.http.HttpSession
        /* renamed from: c */
        public void mo4712c(String str) {
            super.mo4712c(str);
            this.f64440d = true;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.server.p566d.AbstractC20696a
        /* renamed from: z */
        public void mo4702z() {
            this.f64441e = m4911m();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.server.p566d.AbstractC20696a
        /* renamed from: b */
        public boolean mo4715b(long j) {
            synchronized (this) {
                if (!super.mo4715b(j)) {
                    return false;
                }
                int e = mo4919e();
                this.f64442f = e <= 0 ? 0L : j + (e * 1000);
                return true;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.server.p566d.AbstractC20696a
        /* renamed from: t */
        public void mo4704t() {
            synchronized (this) {
                super.mo4704t();
                try {
                    if (m4902y()) {
                        if (this.f64440d) {
                            m4935B();
                            C20712h.this.m4735c(this);
                            m4934C();
                        } else if (m4911m() - this.f64443g >= C20712h.this.m4750M() * 1000) {
                            C20712h.this.m4729f(this);
                        }
                    }
                } catch (Exception e) {
                    AbstractC20904e eVar = f64316a;
                    eVar.mo3415a("Problem persisting changed session data id=" + mo4928b(), e);
                }
                this.f64440d = false;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.eclipse.jetty.server.p566d.AbstractC20696a
        /* renamed from: u */
        public void mo4703u() throws IllegalStateException {
            if (f64316a.mo3403b()) {
                AbstractC20904e eVar = f64316a;
                eVar.mo3394c("Timing out session id=" + m4906r(), new Object[0]);
            }
            super.mo4703u();
        }

        @Override // org.eclipse.jetty.server.p566d.AbstractC20696a
        public String toString() {
            return "Session rowId=" + this.f64446j + ",id=" + mo4928b() + ",lastNode=" + this.f64444h + ",created=" + mo4933a() + ",accessed=" + m4911m() + ",lastAccessed=" + mo4924c() + ",cookieSet=" + this.f64441e + ",lastSaved=" + this.f64443g + ",expiry=" + this.f64442f;
        }
    }

    /* renamed from: org.eclipse.jetty.server.d.h$a */
    /* loaded from: classes.dex */
    protected class C20714a extends ObjectInputStream {
        public C20714a(InputStream inputStream) throws IOException {
            super(inputStream);
        }

        public C20714a() throws IOException {
        }

        @Override // java.io.ObjectInputStream
        public Class<?> resolveClass(ObjectStreamClass objectStreamClass) throws IOException, ClassNotFoundException {
            try {
                return Class.forName(objectStreamClass.getName(), false, Thread.currentThread().getContextClassLoader());
            } catch (ClassNotFoundException unused) {
                return super.resolveClass(objectStreamClass);
            }
        }
    }

    /* renamed from: a */
    public void m4747a(long j) {
        this.f64429M = j;
    }

    /* renamed from: M */
    public long m4750M() {
        return this.f64429M;
    }

    /* renamed from: f */
    public C20715b mo4734d(String str) {
        C20715b bVar;
        C20715b bVar2;
        C20715b bVar3 = (C20715b) this.f64430O.get(str);
        synchronized (this) {
            long currentTimeMillis = System.currentTimeMillis();
            if (f64427N.mo3403b()) {
                if (bVar3 == null) {
                    AbstractC20904e eVar = f64427N;
                    StringBuilder sb = new StringBuilder();
                    sb.append("getSession(");
                    sb.append(str);
                    sb.append("): not in session map,");
                    sb.append(" now=");
                    sb.append(currentTimeMillis);
                    sb.append(" lastSaved=");
                    sb.append(bVar3 == null ? 0L : bVar3.f64443g);
                    sb.append(" interval=");
                    sb.append(this.f64429M * 1000);
                    eVar.mo3394c(sb.toString(), new Object[0]);
                } else {
                    AbstractC20904e eVar2 = f64427N;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("getSession(");
                    sb2.append(str);
                    sb2.append("): in session map, ");
                    sb2.append(" now=");
                    sb2.append(currentTimeMillis);
                    sb2.append(" lastSaved=");
                    sb2.append(bVar3 == null ? 0L : bVar3.f64443g);
                    sb2.append(" interval=");
                    sb2.append(this.f64429M * 1000);
                    sb2.append(" lastNode=");
                    sb2.append(bVar3.f64444h);
                    sb2.append(" thisNode=");
                    sb2.append(mo4859d().mo3943a());
                    sb2.append(" difference=");
                    sb2.append(currentTimeMillis - bVar3.f64443g);
                    eVar2.mo3394c(sb2.toString(), new Object[0]);
                }
            }
            bVar = null;
            try {
                if (bVar3 == null) {
                    AbstractC20904e eVar3 = f64427N;
                    eVar3.mo3394c("getSession(" + str + "): no session in session map. Reloading session data from db.", new Object[0]);
                    bVar2 = m4746a(str, m4725i(this.f64365x.mo4446a()), m4736b(this.f64365x));
                } else if (currentTimeMillis - bVar3.f64443g >= this.f64429M * 1000) {
                    AbstractC20904e eVar4 = f64427N;
                    eVar4.mo3394c("getSession(" + str + "): stale session. Reloading session data from db.", new Object[0]);
                    bVar2 = m4746a(str, m4725i(this.f64365x.mo4446a()), m4736b(this.f64365x));
                } else {
                    AbstractC20904e eVar5 = f64427N;
                    eVar5.mo3394c("getSession(" + str + "): session in session map", new Object[0]);
                    bVar2 = bVar3;
                }
                if (bVar2 != null) {
                    if (bVar2.m4718J().equals(mo4859d().mo3943a()) && bVar3 != null) {
                        f64427N.mo3394c("getSession({}): Session not stale {}", str, bVar2);
                    }
                    try {
                        if (bVar2.f64442f > 0 && bVar2.f64442f <= currentTimeMillis) {
                            f64427N.mo3394c("getSession ({}): Session has expired", str);
                        }
                        m4733d(bVar2);
                        bVar2.m4934C();
                    } catch (Exception e) {
                        AbstractC20904e eVar6 = f64427N;
                        eVar6.mo3415a("Unable to update freshly loaded session " + str, e);
                        return null;
                    }
                    if (f64427N.mo3403b()) {
                        AbstractC20904e eVar7 = f64427N;
                        eVar7.mo3394c("getSession(" + str + "): lastNode=" + bVar2.m4718J() + " thisNode=" + mo4859d().mo3943a(), new Object[0]);
                    }
                    bVar2.m4705i(mo4859d().mo3943a());
                    this.f64430O.put(str, bVar2);
                } else {
                    f64427N.mo3394c("getSession({}): No session in database matching id={}", str, str);
                }
                bVar = bVar2;
            } catch (Exception e2) {
                AbstractC20904e eVar8 = f64427N;
                eVar8.mo3415a("Unable to load session " + str, e2);
                return null;
            }
        }
        return bVar;
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: D */
    public int mo4752D() {
        int size;
        synchronized (this) {
            size = this.f64430O.size();
        }
        return size;
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        if (this.f64359r != null) {
            this.f64428L = (C20709g) this.f64359r;
            this.f64430O = new ConcurrentHashMap<>();
            super.doStart();
            return;
        }
        throw new IllegalStateException("No session id manager defined");
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f64430O.clear();
        this.f64430O = null;
        super.doStop();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: g */
    public void m4728g(String str) {
        C20715b bVar;
        synchronized (this) {
            bVar = (C20715b) this.f64430O.get(str);
        }
        if (bVar != null) {
            bVar.mo4913i();
        }
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: e */
    protected boolean mo4732e(String str) {
        boolean z;
        synchronized (this) {
            C20715b bVar = (C20715b) this.f64430O.remove(str);
            if (bVar != null) {
                try {
                    m4731e(bVar);
                } catch (Exception e) {
                    AbstractC20904e eVar = f64427N;
                    eVar.mo3415a("Problem deleting session id=" + str, e);
                }
            }
            z = bVar != null;
        }
        return z;
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: a */
    protected void mo4744a(AbstractC20696a aVar) {
        if (aVar != null) {
            synchronized (this) {
                this.f64430O.put(aVar.m4906r(), aVar);
            }
            try {
                synchronized (aVar) {
                    aVar.m4935B();
                    m4737b((C20715b) aVar);
                    aVar.m4934C();
                }
            } catch (Exception e) {
                AbstractC20904e eVar = f64427N;
                eVar.mo3415a("Unable to store new session id=" + aVar.mo4928b(), e);
            }
        }
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: b */
    protected AbstractC20696a mo4739b(HttpServletRequest httpServletRequest) {
        return new C20715b(httpServletRequest);
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: b */
    public void mo4738b(AbstractC20696a aVar, boolean z) {
        boolean z2;
        synchronized (this) {
            if (mo4734d(aVar.m4906r()) != null) {
                z2 = true;
                mo4732e(aVar.m4906r());
            } else {
                z2 = false;
            }
        }
        if (z2) {
            this.f64359r.mo3937b(aVar);
            if (z) {
                this.f64359r.mo3938b(aVar.m4906r());
            }
            if (z && !this.f64363v.isEmpty()) {
                HttpSessionEvent httpSessionEvent = new HttpSessionEvent(aVar);
                for (HttpSessionListener httpSessionListener : this.f64363v) {
                    httpSessionListener.mo5178b(httpSessionEvent);
                }
            }
            if (!z) {
                aVar.m4935B();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4745a(List<?> list) {
        if (!isStopping() && !isStopped()) {
            Thread currentThread = Thread.currentThread();
            ClassLoader contextClassLoader = currentThread.getContextClassLoader();
            ListIterator<?> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                try {
                    String str = (String) listIterator.next();
                    if (f64427N.mo3403b()) {
                        AbstractC20904e eVar = f64427N;
                        eVar.mo3394c("Expiring session id " + str, new Object[0]);
                    }
                    C20715b bVar = (C20715b) this.f64430O.get(str);
                    if (bVar != null) {
                        bVar.mo4703u();
                        listIterator.remove();
                    } else if (f64427N.mo3403b()) {
                        AbstractC20904e eVar2 = f64427N;
                        eVar2.mo3394c("Unrecognized session id=" + str, new Object[0]);
                    }
                } catch (Throwable th) {
                    try {
                        f64427N.mo3415a("Problem expiring sessions", th);
                    } finally {
                        currentThread.setContextClassLoader(contextClassLoader);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    protected C20715b m4746a(final String str, final String str2, final String str3) throws Exception {
        final AtomicReference atomicReference = new AtomicReference();
        final AtomicReference atomicReference2 = new AtomicReference();
        Runnable runnable = new Runnable() { // from class: org.eclipse.jetty.server.d.h.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00f5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public void run() {
                /*
                    Method dump skipped, instructions count: 258
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.p566d.C20712h.RunnableC207131.run():void");
            }
        };
        if (this.f64365x == null) {
            runnable.run();
        } else {
            this.f64365x.m4416s().m4510a(runnable);
        }
        if (atomicReference2.get() == null) {
            return (C20715b) atomicReference.get();
        }
        this.f64428L.m4772h(str);
        throw ((Exception) atomicReference2.get());
    }

    /* renamed from: b */
    protected void m4737b(C20715b bVar) throws Exception {
        if (bVar != null) {
            Connection O = m4748O();
            try {
                String g = m4727g(bVar);
                long currentTimeMillis = System.currentTimeMillis();
                O.setAutoCommit(true);
                PreparedStatement prepareStatement = O.prepareStatement(this.f64428L.f64394C);
                prepareStatement.setString(1, g);
                prepareStatement.setString(2, bVar.mo4928b());
                prepareStatement.setString(3, bVar.m4720H());
                prepareStatement.setString(4, bVar.m4723E());
                prepareStatement.setString(5, mo4859d().mo3943a());
                prepareStatement.setLong(6, bVar.m4911m());
                prepareStatement.setLong(7, bVar.mo4924c());
                prepareStatement.setLong(8, bVar.mo4933a());
                prepareStatement.setLong(9, bVar.m4719I());
                prepareStatement.setLong(10, currentTimeMillis);
                prepareStatement.setLong(11, bVar.m4721G());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream).writeObject(bVar.m4905s());
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                prepareStatement.setBinaryStream(12, (InputStream) new ByteArrayInputStream(byteArray), byteArray.length);
                prepareStatement.executeUpdate();
                bVar.m4708f(g);
                bVar.m4713c(currentTimeMillis);
                if (f64427N.mo3403b()) {
                    AbstractC20904e eVar = f64427N;
                    eVar.mo3394c("Stored session " + bVar, new Object[0]);
                }
            } finally {
                if (O != null) {
                    O.close();
                }
            }
        }
    }

    /* renamed from: c */
    protected void m4735c(C20715b bVar) throws Exception {
        if (bVar != null) {
            Connection O = m4748O();
            try {
                long currentTimeMillis = System.currentTimeMillis();
                O.setAutoCommit(true);
                PreparedStatement prepareStatement = O.prepareStatement(this.f64428L.f64396E);
                prepareStatement.setString(1, mo4859d().mo3943a());
                prepareStatement.setLong(2, bVar.m4911m());
                prepareStatement.setLong(3, bVar.mo4924c());
                prepareStatement.setLong(4, currentTimeMillis);
                prepareStatement.setLong(5, bVar.m4721G());
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                new ObjectOutputStream(byteArrayOutputStream).writeObject(bVar.m4905s());
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                prepareStatement.setBinaryStream(6, (InputStream) new ByteArrayInputStream(byteArray), byteArray.length);
                prepareStatement.setString(7, bVar.m4724D());
                prepareStatement.executeUpdate();
                bVar.m4713c(currentTimeMillis);
                if (f64427N.mo3403b()) {
                    AbstractC20904e eVar = f64427N;
                    eVar.mo3394c("Updated session " + bVar, new Object[0]);
                }
            } finally {
                if (O != null) {
                    O.close();
                }
            }
        }
    }

    /* renamed from: d */
    protected void m4733d(C20715b bVar) throws Exception {
        String a = mo4859d().mo3943a();
        Connection O = m4748O();
        try {
            O.setAutoCommit(true);
            PreparedStatement prepareStatement = O.prepareStatement(this.f64428L.f64397F);
            prepareStatement.setString(1, a);
            prepareStatement.setString(2, bVar.m4724D());
            prepareStatement.executeUpdate();
            prepareStatement.close();
            if (f64427N.mo3403b()) {
                AbstractC20904e eVar = f64427N;
                eVar.mo3394c("Updated last node for session id=" + bVar.mo4928b() + ", lastNode = " + a, new Object[0]);
            }
        } finally {
            if (O != null) {
                O.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m4729f(C20715b bVar) throws Exception {
        Connection O = m4748O();
        try {
            long currentTimeMillis = System.currentTimeMillis();
            O.setAutoCommit(true);
            PreparedStatement prepareStatement = O.prepareStatement(this.f64428L.f64398G);
            prepareStatement.setString(1, mo4859d().mo3943a());
            prepareStatement.setLong(2, bVar.m4911m());
            prepareStatement.setLong(3, bVar.mo4924c());
            prepareStatement.setLong(4, currentTimeMillis);
            prepareStatement.setLong(5, bVar.m4721G());
            prepareStatement.setString(6, bVar.m4724D());
            prepareStatement.executeUpdate();
            bVar.m4713c(currentTimeMillis);
            prepareStatement.close();
            if (f64427N.mo3403b()) {
                AbstractC20904e eVar = f64427N;
                eVar.mo3394c("Updated access time session id=" + bVar.mo4928b(), new Object[0]);
            }
        } finally {
            if (O != null) {
                O.close();
            }
        }
    }

    /* renamed from: e */
    protected void m4731e(C20715b bVar) throws Exception {
        Connection O = m4748O();
        try {
            O.setAutoCommit(true);
            PreparedStatement prepareStatement = O.prepareStatement(this.f64428L.f64395D);
            prepareStatement.setString(1, bVar.m4724D());
            prepareStatement.executeUpdate();
            if (f64427N.mo3403b()) {
                AbstractC20904e eVar = f64427N;
                eVar.mo3394c("Deleted Session " + bVar, new Object[0]);
            }
        } finally {
            if (O != null) {
                O.close();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: O */
    public Connection m4748O() throws SQLException {
        return ((C20709g) mo4859d()).m4765l();
    }

    /* renamed from: g */
    private String m4727g(C20715b bVar) {
        return (m4725i(this.f64365x.mo4446a()) + AbstractC17582d.f55805a + m4736b(this.f64365x)) + AbstractC17582d.f55805a + bVar.mo4928b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static String m4736b(C20751d.C20757f fVar) {
        String[] f;
        if (fVar == null || (f = fVar.m4416s().m4474f()) == null || f.length == 0 || f[0] == null) {
            return C20975u.f65392a;
        }
        return f[0];
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public static String m4725i(String str) {
        return str == null ? "" : str.replace(C4781d.f14060a, '_').replace('.', '_').replace('\\', '_');
    }
}
