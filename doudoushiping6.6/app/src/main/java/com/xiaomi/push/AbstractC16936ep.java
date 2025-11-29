package com.xiaomi.push;

import android.util.Pair;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.service.AbstractC17120aa;
import com.xiaomi.push.service.C17145av;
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

/* renamed from: com.xiaomi.push.ep */
/* loaded from: classes5.dex */
public abstract class AbstractC16936ep {

    /* renamed from: a */
    public static boolean f53190a;

    /* renamed from: o */
    private static final AtomicInteger f53191o = new AtomicInteger(0);

    /* renamed from: l */
    protected C16938eq f53202l;

    /* renamed from: m */
    protected XMPushService f53203m;

    /* renamed from: b */
    protected int f53192b = 0;

    /* renamed from: c */
    protected long f53193c = -1;

    /* renamed from: d */
    protected volatile long f53194d = 0;

    /* renamed from: e */
    protected volatile long f53195e = 0;

    /* renamed from: p */
    private LinkedList<Pair<Integer, Long>> f53205p = new LinkedList<>();

    /* renamed from: q */
    private final Collection<AbstractC16940es> f53206q = new CopyOnWriteArrayList();

    /* renamed from: f */
    protected final Map<AbstractC16942eu, C16937a> f53196f = new ConcurrentHashMap();

    /* renamed from: g */
    protected final Map<AbstractC16942eu, C16937a> f53197g = new ConcurrentHashMap();

    /* renamed from: h */
    protected AbstractC16953fe f53198h = null;

    /* renamed from: i */
    protected String f53199i = "";

    /* renamed from: j */
    protected String f53200j = "";

    /* renamed from: r */
    private int f53207r = 2;

    /* renamed from: k */
    protected final int f53201k = f53191o.getAndIncrement();

    /* renamed from: s */
    private long f53208s = 0;

    /* renamed from: n */
    protected long f53204n = 0;

    /* renamed from: com.xiaomi.push.ep$a */
    /* loaded from: classes5.dex */
    public static class C16937a {

        /* renamed from: a */
        private AbstractC16942eu f53209a;

        /* renamed from: b */
        private AbstractC16954ff f53210b;

        public C16937a(AbstractC16942eu euVar, AbstractC16954ff ffVar) {
            this.f53209a = euVar;
            this.f53210b = ffVar;
        }

        /* renamed from: a */
        public void m20644a(C16920ee eeVar) {
            this.f53209a.mo19411a(eeVar);
        }

        /* renamed from: a */
        public void m20643a(AbstractC16959fj fjVar) {
            AbstractC16954ff ffVar = this.f53210b;
            if (ffVar == null || ffVar.mo19378a(fjVar)) {
                this.f53209a.mo19410b(fjVar);
            }
        }
    }

    static {
        f53190a = false;
        try {
            f53190a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        C16947ez.m20593a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC16936ep(XMPushService xMPushService, C16938eq eqVar) {
        this.f53202l = eqVar;
        this.f53203m = xMPushService;
        m20651i();
    }

    /* renamed from: a */
    private String m20669a(int i) {
        return i == 1 ? "connected" : i == 0 ? "connecting" : i == 2 ? "disconnected" : "unknown";
    }

    /* renamed from: b */
    private void m20659b(int i) {
        synchronized (this.f53205p) {
            if (i == 1) {
                this.f53205p.clear();
            } else {
                this.f53205p.add(new Pair<>(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis())));
                if (this.f53205p.size() > 6) {
                    this.f53205p.remove(0);
                }
            }
        }
    }

    /* renamed from: a */
    public void m20668a(int i, int i2, Exception exc) {
        int i3 = this.f53207r;
        if (i != i3) {
            AbstractC16662c.m22023a(String.format("update the connection status. %1$s -> %2$s : %3$s ", m20669a(i3), m20669a(i), AbstractC17120aa.m19477a(i2)));
        }
        if (C16790am.m21398c(this.f53203m)) {
            m20659b(i);
        }
        if (i == 1) {
            this.f53203m.m19584a(10);
            if (this.f53207r != 0) {
                AbstractC16662c.m22023a("try set connected while not connecting.");
            }
            this.f53207r = i;
            for (AbstractC16940es esVar : this.f53206q) {
                esVar.mo19577a(this);
            }
        } else if (i == 0) {
            if (this.f53207r != 2) {
                AbstractC16662c.m22023a("try set connecting while not disconnected.");
            }
            this.f53207r = i;
            for (AbstractC16940es esVar2 : this.f53206q) {
                esVar2.mo19555b(this);
            }
        } else if (i == 2) {
            this.f53203m.m19584a(10);
            int i4 = this.f53207r;
            if (i4 == 0) {
                for (AbstractC16940es esVar3 : this.f53206q) {
                    esVar3.mo19575a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i4 == 1) {
                for (AbstractC16940es esVar4 : this.f53206q) {
                    esVar4.mo19576a(this, i2, exc);
                }
            }
            this.f53207r = i;
        }
    }

    /* renamed from: a */
    public void m20666a(AbstractC16940es esVar) {
        if (esVar != null && !this.f53206q.contains(esVar)) {
            this.f53206q.add(esVar);
        }
    }

    /* renamed from: a */
    public void m20665a(AbstractC16942eu euVar, AbstractC16954ff ffVar) {
        if (euVar != null) {
            this.f53196f.put(euVar, new C16937a(euVar, ffVar));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    /* renamed from: a */
    public abstract void mo20664a(AbstractC16959fj fjVar);

    /* renamed from: a */
    public abstract void mo20663a(C17145av.C17147b bVar);

    /* renamed from: a */
    public synchronized void m20662a(String str) {
        if (this.f53207r == 0) {
            AbstractC16662c.m22023a("setChallenge hash = " + C16799ar.m21357a(str).substring(0, 8));
            this.f53199i = str;
            m20668a(1, 0, null);
        } else {
            AbstractC16662c.m22023a("ignore setChallenge because connection was disconnected");
        }
    }

    /* renamed from: a */
    public abstract void mo20661a(String str, String str2);

    /* renamed from: a */
    public abstract void mo20579a(C16920ee[] eeVarArr);

    /* renamed from: a */
    public synchronized boolean m20667a(long j) {
        return this.f53208s >= j;
    }

    /* renamed from: b */
    public abstract void mo20578b(int i, Exception exc);

    /* renamed from: b */
    public abstract void mo20658b(C16920ee eeVar);

    /* renamed from: b */
    public void m20657b(AbstractC16940es esVar) {
        this.f53206q.remove(esVar);
    }

    /* renamed from: b */
    public void m20656b(AbstractC16942eu euVar, AbstractC16954ff ffVar) {
        if (euVar != null) {
            this.f53197g.put(euVar, new C16937a(euVar, ffVar));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    /* renamed from: b */
    public abstract void mo20576b(boolean z);

    /* renamed from: b */
    public boolean mo20660b() {
        return false;
    }

    /* renamed from: d */
    public C16938eq m20655d() {
        return this.f53202l;
    }

    /* renamed from: e */
    public String mo20573e() {
        return this.f53202l.m20634e();
    }

    /* renamed from: f */
    public String m20654f() {
        return this.f53202l.m20638b();
    }

    /* renamed from: g */
    public long m20653g() {
        return this.f53195e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: h */
    public Map<AbstractC16942eu, C16937a> m20652h() {
        return this.f53196f;
    }

    /* renamed from: i */
    protected void m20651i() {
        String str;
        if (this.f53202l.m20633f() && this.f53198h == null) {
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
                this.f53198h = new C16933en(this);
                return;
            }
            try {
                this.f53198h = (AbstractC16953fe) cls.getConstructor(AbstractC16936ep.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e2) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e2);
            }
        }
    }

    /* renamed from: j */
    public boolean m20650j() {
        return this.f53207r == 0;
    }

    /* renamed from: k */
    public boolean m20649k() {
        return this.f53207r == 1;
    }

    /* renamed from: l */
    public int m20648l() {
        return this.f53192b;
    }

    /* renamed from: m */
    public int m20647m() {
        return this.f53207r;
    }

    /* renamed from: n */
    public synchronized void m20646n() {
        this.f53208s = System.currentTimeMillis();
    }

    /* renamed from: o */
    public void m20645o() {
        synchronized (this.f53205p) {
            this.f53205p.clear();
        }
    }
}
