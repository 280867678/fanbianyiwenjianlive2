package com.xiaomi.push;

import android.util.Pair;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.push.service.AbstractC6681az;
import com.xiaomi.push.service.C6671av;
import com.xiaomi.push.service.XMPushService;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.xiaomi.push.fl */
/* loaded from: classes2.dex */
public abstract class AbstractC6485fl {

    /* renamed from: a */
    private static final AtomicInteger f24620a = new AtomicInteger(0);

    /* renamed from: a */
    public static boolean f24621a;

    /* renamed from: a */
    protected C6487fm f24624a;

    /* renamed from: a */
    protected XMPushService f24626a;

    /* renamed from: a */
    protected int f24622a = 0;

    /* renamed from: a */
    protected long f24623a = -1;

    /* renamed from: b */
    protected volatile long f24632b = 0;

    /* renamed from: c */
    protected volatile long f24636c = 0;

    /* renamed from: a */
    private LinkedList<Pair<Integer, Long>> f24629a = new LinkedList<>();

    /* renamed from: a */
    private final Collection<AbstractC6489fo> f24628a = new CopyOnWriteArrayList();

    /* renamed from: a */
    protected final Map<AbstractC6491fq, C6486a> f24630a = new ConcurrentHashMap();

    /* renamed from: b */
    protected final Map<AbstractC6491fq, C6486a> f24634b = new ConcurrentHashMap();

    /* renamed from: a */
    protected AbstractC6498fx f24625a = null;

    /* renamed from: a */
    protected String f24627a = "";

    /* renamed from: b */
    protected String f24633b = "";

    /* renamed from: c */
    private int f24635c = 2;

    /* renamed from: b */
    protected final int f24631b = f24620a.getAndIncrement();

    /* renamed from: e */
    private long f24638e = 0;

    /* renamed from: d */
    protected long f24637d = 0;

    /* renamed from: com.xiaomi.push.fl$a */
    /* loaded from: classes2.dex */
    public static class C6486a {

        /* renamed from: a */
        private AbstractC6491fq f24639a;

        /* renamed from: a */
        private AbstractC6499fy f24640a;

        public C6486a(AbstractC6491fq fqVar, AbstractC6499fy fyVar) {
            this.f24639a = fqVar;
            this.f24640a = fyVar;
        }

        /* renamed from: a */
        public void m1859a(C6469fa faVar) {
            this.f24639a.mo556a(faVar);
        }

        /* renamed from: a */
        public void m1858a(AbstractC6506gc gcVar) {
            AbstractC6499fy fyVar = this.f24640a;
            if (fyVar == null || fyVar.mo26337a(gcVar)) {
                this.f24639a.mo26337a(gcVar);
            }
        }
    }

    static {
        f24621a = false;
        try {
            f24621a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        C6492fr.m1845a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC6485fl(XMPushService xMPushService, C6487fm fmVar) {
        this.f24624a = fmVar;
        this.f24626a = xMPushService;
        m1866b();
    }

    /* renamed from: a */
    private String m1877a(int i) {
        return i == 1 ? "connected" : i == 0 ? "connecting" : i == 2 ? "disconnected" : "unknown";
    }

    /* renamed from: a */
    private void m1876a(int i) {
        synchronized (this.f24629a) {
            if (i == 1) {
                this.f24629a.clear();
            } else {
                this.f24629a.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                if (this.f24629a.size() > 6) {
                    this.f24629a.remove(0);
                }
            }
        }
    }

    /* renamed from: a */
    public int mo26338a() {
        return this.f24622a;
    }

    /* renamed from: a */
    public long m1882a() {
        return this.f24636c;
    }

    /* renamed from: a */
    public C6487fm m1881a() {
        return this.f24624a;
    }

    /* renamed from: a */
    public String m1880a() {
        return this.f24624a.m1849c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Map<AbstractC6491fq, C6486a> m1879a() {
        return this.f24630a;
    }

    /* renamed from: a */
    public void m1875a(int i, int i2, Exception exc) {
        int i3 = this.f24635c;
        if (i != i3) {
            AbstractC6188c.m3173a(String.format("update the connection status. %1$s -> %2$s : %3$s ", m1877a(i3), m1877a(i), AbstractC6681az.m624a(i2)));
        }
        if (C6337bg.m2563b(this.f24626a)) {
            m1876a(i);
        }
        if (i == 1) {
            this.f24626a.m890a(10);
            if (this.f24635c != 0) {
                AbstractC6188c.m3173a("try set connected while not connecting.");
            }
            this.f24635c = i;
            for (AbstractC6489fo foVar : this.f24628a) {
                foVar.mo852b(this);
            }
        } else if (i == 0) {
            if (this.f24635c != 2) {
                AbstractC6188c.m3173a("try set connecting while not disconnected.");
            }
            this.f24635c = i;
            for (AbstractC6489fo foVar2 : this.f24628a) {
                foVar2.mo882a(this);
            }
        } else if (i == 2) {
            this.f24626a.m890a(10);
            int i4 = this.f24635c;
            if (i4 == 0) {
                for (AbstractC6489fo foVar3 : this.f24628a) {
                    foVar3.mo880a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                for (AbstractC6489fo foVar4 : this.f24628a) {
                    foVar4.mo881a(this, i2, exc);
                }
            }
            this.f24635c = i;
        }
    }

    /* renamed from: a */
    public void m1873a(AbstractC6489fo foVar) {
        if (foVar != null && !this.f24628a.contains(foVar)) {
            this.f24628a.add(foVar);
        }
    }

    /* renamed from: a */
    public void m1872a(AbstractC6491fq fqVar, AbstractC6499fy fyVar) {
        if (fqVar != null) {
            this.f24630a.put(fqVar, new C6486a(fqVar, fyVar));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    /* renamed from: a */
    public abstract void mo1871a(AbstractC6506gc gcVar);

    /* renamed from: a */
    public abstract void mo1870a(C6671av.C6673b bVar);

    /* renamed from: a */
    public synchronized void mo1836a(String str) {
        if (this.f24635c == 0) {
            AbstractC6188c.m3173a("setChallenge hash = " + C6346bl.m2524a(str).substring(0, 8));
            this.f24627a = str;
            m1875a(1, 0, null);
        } else {
            AbstractC6188c.m3173a("ignore setChallenge because connection was disconnected");
        }
    }

    /* renamed from: a */
    public abstract void mo1869a(String str, String str2);

    /* renamed from: a */
    public abstract void mo1832a(C6469fa[] faVarArr);

    /* renamed from: a */
    public boolean m1878a() {
        return false;
    }

    /* renamed from: a */
    public synchronized boolean m1874a(long j) {
        return this.f24638e >= j;
    }

    /* renamed from: b */
    public int m1868b() {
        return this.f24635c;
    }

    /* renamed from: b */
    public String m1867b() {
        return this.f24624a.m1851b();
    }

    /* renamed from: b */
    protected void m1866b() {
        String str;
        if (this.f24624a.m1856a() && this.f24625a == null) {
            Class<?> cls = null;
            try {
                str = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                str = null;
            }
            if (str != null) {
                try {
                    cls = Class.forName(str);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            if (cls == null) {
                this.f24625a = new C6482fj(this);
                return;
            }
            try {
                this.f24625a = (AbstractC6498fx) cls.getConstructor(AbstractC6485fl.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e2) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e2);
            }
        }
    }

    /* renamed from: b */
    public abstract void mo1831b(int i, Exception exc);

    /* renamed from: b */
    public abstract void mo1864b(C6469fa faVar);

    /* renamed from: b */
    public void m1863b(AbstractC6489fo foVar) {
        this.f24628a.remove(foVar);
    }

    /* renamed from: b */
    public void m1862b(AbstractC6491fq fqVar, AbstractC6499fy fyVar) {
        if (fqVar != null) {
            this.f24634b.put(fqVar, new C6486a(fqVar, fyVar));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    /* renamed from: b */
    public abstract void mo1830b(boolean z);

    /* renamed from: b */
    public boolean m1865b() {
        return this.f24635c == 0;
    }

    /* renamed from: c */
    public synchronized void mo1829c() {
        this.f24638e = System.currentTimeMillis();
    }

    /* renamed from: c */
    public boolean m1861c() {
        return this.f24635c == 1;
    }

    /* renamed from: d */
    public void m1860d() {
        synchronized (this.f24629a) {
            this.f24629a.clear();
        }
    }
}
