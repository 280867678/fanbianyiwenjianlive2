package org.eclipse.jetty.server.p566d;

import java.io.DataInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import javax.servlet.http.HttpServletRequest;
import org.eclipse.jetty.server.handler.C20751d;
import org.eclipse.jetty.util.C20950k;
import org.eclipse.jetty.util.p574c.AbstractC20904e;

/* renamed from: org.eclipse.jetty.server.d.e */
/* loaded from: classes.dex */
public class C20704e extends AbstractC20699c {

    /* renamed from: L */
    static final AbstractC20904e f64370L = C20716i.f64448a;

    /* renamed from: R */
    private static int f64371R;

    /* renamed from: Q */
    File f64376Q;

    /* renamed from: S */
    private Timer f64377S;

    /* renamed from: U */
    private TimerTask f64379U;

    /* renamed from: V */
    private TimerTask f64380V;

    /* renamed from: M */
    protected final ConcurrentMap<String, C20708f> f64372M = new ConcurrentHashMap();

    /* renamed from: T */
    private boolean f64378T = false;

    /* renamed from: N */
    long f64373N = 30000;

    /* renamed from: O */
    long f64374O = 0;

    /* renamed from: P */
    long f64375P = 0;

    /* renamed from: W */
    private boolean f64381W = false;

    /* renamed from: X */
    private volatile boolean f64382X = false;

    /* renamed from: Y */
    private boolean f64383Y = false;

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
        this.f64378T = false;
        C20751d.C20757f a = C20751d.m4513a();
        if (a != null) {
            this.f64377S = (Timer) a.mo4419l("org.eclipse.jetty.server.session.timer");
        }
        if (this.f64377S == null) {
            this.f64378T = true;
            StringBuilder sb = new StringBuilder();
            sb.append("HashSessionScavenger-");
            int i = f64371R;
            f64371R = i + 1;
            sb.append(i);
            this.f64377S = new Timer(sb.toString(), true);
        }
        m4800e(m4814M());
        File file = this.f64376Q;
        if (file != null) {
            if (!file.exists()) {
                this.f64376Q.mkdirs();
            }
            if (!this.f64381W) {
                m4807T();
            }
        }
        m4801d(m4812O());
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        synchronized (this) {
            if (this.f64380V != null) {
                this.f64380V.cancel();
            }
            this.f64380V = null;
            if (this.f64379U != null) {
                this.f64379U.cancel();
            }
            this.f64379U = null;
            if (this.f64377S != null && this.f64378T) {
                this.f64377S.cancel();
            }
            this.f64377S = null;
        }
        super.doStop();
        this.f64372M.clear();
    }

    /* renamed from: M */
    public int m4814M() {
        return (int) (this.f64373N / 1000);
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: D */
    public int mo4752D() {
        int D = super.mo4752D();
        if (f64370L.mo3403b() && this.f64372M.size() != D) {
            AbstractC20904e eVar = f64370L;
            eVar.mo3414a("sessions: " + this.f64372M.size() + "!=" + D, new Object[0]);
        }
        return D;
    }

    /* renamed from: N */
    public int m4813N() {
        long j = this.f64375P;
        if (j <= 0) {
            return 0;
        }
        return (int) (j / 1000);
    }

    /* renamed from: c */
    public void m4802c(int i) {
        this.f64375P = i * 1000;
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c, org.eclipse.jetty.server.AbstractC20666aa
    /* renamed from: a */
    public void mo4806a(int i) {
        super.mo4806a(i);
        if (this.f64356o > 0 && this.f64373N > this.f64356o * 1000) {
            m4800e((this.f64356o + 9) / 10);
        }
    }

    /* renamed from: d */
    public void m4801d(int i) {
        long j = i * 1000;
        if (j < 0) {
            j = 0;
        }
        this.f64374O = j;
        if (this.f64377S != null) {
            synchronized (this) {
                if (this.f64380V != null) {
                    this.f64380V.cancel();
                }
                if (this.f64374O > 0 && this.f64376Q != null) {
                    this.f64380V = new TimerTask() { // from class: org.eclipse.jetty.server.d.e.1
                        @Override // java.util.TimerTask, java.lang.Runnable
                        public void run() {
                            try {
                                C20704e.this.m4796h(true);
                            } catch (Exception e) {
                                C20704e.f64370L.mo3407a(e);
                            }
                        }
                    };
                    this.f64377S.schedule(this.f64380V, this.f64374O, this.f64374O);
                }
            }
        }
    }

    /* renamed from: O */
    public int m4812O() {
        long j = this.f64374O;
        if (j <= 0) {
            return 0;
        }
        return (int) (j / 1000);
    }

    /* renamed from: e */
    public void m4800e(int i) {
        if (i == 0) {
            i = 60;
        }
        long j = this.f64373N;
        long j2 = i * 1000;
        if (j2 > 60000) {
            j2 = 60000;
        }
        if (j2 < 1000) {
            j2 = 1000;
        }
        this.f64373N = j2;
        if (this.f64377S == null) {
            return;
        }
        if (j2 != j || this.f64379U == null) {
            synchronized (this) {
                if (this.f64379U != null) {
                    this.f64379U.cancel();
                }
                this.f64379U = new TimerTask() { // from class: org.eclipse.jetty.server.d.e.2
                    @Override // java.util.TimerTask, java.lang.Runnable
                    public void run() {
                        C20704e.this.m4811P();
                    }
                };
                this.f64377S.schedule(this.f64379U, this.f64373N, this.f64373N);
            }
        }
    }

    /* renamed from: P */
    protected void m4811P() {
        long currentTimeMillis;
        if (!(isStopping() || isStopped())) {
            Thread currentThread = Thread.currentThread();
            ClassLoader contextClassLoader = currentThread.getContextClassLoader();
            try {
                if (this.f64364w != null) {
                    currentThread.setContextClassLoader(this.f64364w);
                }
                currentTimeMillis = System.currentTimeMillis();
            } finally {
                currentThread.setContextClassLoader(contextClassLoader);
            }
            for (C20708f fVar : this.f64372M.values()) {
                long e = fVar.mo4919e() * 1000;
                if (e > 0 && fVar.m4911m() + e < currentTimeMillis) {
                    try {
                        fVar.mo4703u();
                    } catch (Exception e2) {
                        f64370L.mo3415a("Problem scavenging sessions", e2);
                    }
                } else if (this.f64375P > 0 && fVar.m4911m() + this.f64375P < currentTimeMillis) {
                    try {
                        fVar.m4794E();
                    } catch (Exception e3) {
                        AbstractC20904e eVar = f64370L;
                        eVar.mo3415a("Problem idling session " + fVar.mo4928b(), e3);
                    }
                }
                currentThread.setContextClassLoader(contextClassLoader);
            }
        }
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: a */
    protected void mo4744a(AbstractC20696a aVar) {
        if (isRunning()) {
            this.f64372M.put(aVar.m4906r(), (C20708f) aVar);
        }
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: d */
    public AbstractC20696a mo4734d(String str) {
        if (this.f64381W && !this.f64382X) {
            try {
                m4807T();
            } catch (Exception e) {
                f64370L.mo3407a(e);
            }
        }
        ConcurrentMap<String, C20708f> concurrentMap = this.f64372M;
        if (concurrentMap == null) {
            return null;
        }
        C20708f fVar = concurrentMap.get(str);
        if (fVar == null && this.f64381W) {
            fVar = m4799f(str);
        }
        if (fVar == null) {
            return null;
        }
        if (this.f64375P != 0) {
            fVar.m4795D();
        }
        return fVar;
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: G */
    protected void mo4751G() throws Exception {
        File file;
        ArrayList arrayList = new ArrayList(this.f64372M.values());
        int i = 100;
        while (arrayList.size() > 0) {
            i--;
            if (i > 0) {
                if (!isStopping() || (file = this.f64376Q) == null || !file.exists() || !this.f64376Q.canWrite()) {
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        ((C20708f) it2.next()).mo4913i();
                    }
                } else {
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        C20708f fVar = (C20708f) it3.next();
                        fVar.m4788b(false);
                        mo4738b((AbstractC20696a) fVar, false);
                    }
                }
                arrayList = new ArrayList(this.f64372M.values());
            } else {
                return;
            }
        }
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: b */
    protected AbstractC20696a mo4739b(HttpServletRequest httpServletRequest) {
        return new C20708f(this, httpServletRequest);
    }

    /* renamed from: a */
    protected AbstractC20696a m4805a(long j, long j2, String str) {
        return new C20708f(this, j, j2, str);
    }

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c
    /* renamed from: e */
    protected boolean mo4732e(String str) {
        return this.f64372M.remove(str) != null;
    }

    /* renamed from: a */
    public void m4804a(File file) throws IOException {
        this.f64376Q = file.getCanonicalFile();
    }

    /* renamed from: Q */
    public File m4810Q() {
        return this.f64376Q;
    }

    /* renamed from: f */
    public void m4798f(boolean z) {
        this.f64381W = z;
    }

    /* renamed from: R */
    public boolean m4809R() {
        return this.f64381W;
    }

    /* renamed from: S */
    public boolean m4808S() {
        return this.f64383Y;
    }

    /* renamed from: g */
    public void m4797g(boolean z) {
        this.f64383Y = z;
    }

    /* renamed from: T */
    public void m4807T() throws Exception {
        this.f64382X = true;
        File file = this.f64376Q;
        if (file != null && file.exists()) {
            if (!this.f64376Q.canRead()) {
                AbstractC20904e eVar = f64370L;
                eVar.mo3414a("Unable to restore Sessions: Cannot read from Session storage directory " + this.f64376Q.getAbsolutePath(), new Object[0]);
                return;
            }
            String[] list = this.f64376Q.list();
            for (int i = 0; list != null && i < list.length; i++) {
                m4799f(list[i]);
            }
        }
    }

    /* renamed from: f */
    protected synchronized C20708f m4799f(String str) {
        Exception e;
        InputStream inputStream;
        Throwable th;
        File file = new File(this.f64376Q, str);
        InputStream inputStream2 = null;
        try {
        } catch (Exception e2) {
            e = e2;
            inputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (file.exists()) {
            inputStream = new FileInputStream(file);
            try {
                C20708f a = m4803a(inputStream, (C20708f) null);
                m4875a((AbstractC20696a) a, false);
                a.m4934C();
                C20950k.m3084b(inputStream);
                file.delete();
                return a;
            } catch (Exception e3) {
                e = e3;
                if (inputStream != null) {
                    C20950k.m3084b(inputStream);
                }
                if (!m4808S() || !file.exists() || !file.getParentFile().equals(this.f64376Q)) {
                    f64370L.mo3415a("Problem restoring session " + str, e);
                } else {
                    file.delete();
                    f64370L.mo3415a("Deleting file for unrestorable session " + str, e);
                }
                return null;
            } catch (Throwable th3) {
                th = th3;
                inputStream2 = inputStream;
                if (inputStream2 != null) {
                    C20950k.m3084b(inputStream2);
                }
                file.delete();
                throw th;
            }
        } else {
            file.delete();
            return null;
        }
    }

    /* renamed from: h */
    public void m4796h(boolean z) throws Exception {
        File file = this.f64376Q;
        if (file != null && file.exists()) {
            if (!this.f64376Q.canWrite()) {
                AbstractC20904e eVar = f64370L;
                eVar.mo3414a("Unable to save Sessions: Session persistence storage directory " + this.f64376Q.getAbsolutePath() + " is not writeable", new Object[0]);
                return;
            }
            for (C20708f fVar : this.f64372M.values()) {
                fVar.m4788b(true);
            }
        }
    }

    /* renamed from: a */
    public C20708f m4803a(InputStream inputStream, C20708f fVar) throws Exception {
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            String readUTF = dataInputStream.readUTF();
            dataInputStream.readUTF();
            long readLong = dataInputStream.readLong();
            long readLong2 = dataInputStream.readLong();
            int readInt = dataInputStream.readInt();
            if (fVar == null) {
                fVar = (C20708f) m4805a(readLong, readLong2, readUTF);
            }
            fVar.m4927b(readInt);
            int readInt2 = dataInputStream.readInt();
            if (readInt2 > 0) {
                C20707a aVar = new C20707a(dataInputStream);
                for (int i = 0; i < readInt2; i++) {
                    fVar.mo4717a(aVar.readUTF(), aVar.readObject());
                }
                C20950k.m3084b(aVar);
            }
            return fVar;
        } finally {
            C20950k.m3084b(dataInputStream);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: org.eclipse.jetty.server.d.e$a */
    /* loaded from: classes.dex */
    public class C20707a extends ObjectInputStream {
        public C20707a(InputStream inputStream) throws IOException {
            super(inputStream);
        }

        public C20707a() throws IOException {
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
}
