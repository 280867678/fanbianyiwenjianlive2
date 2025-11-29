package d.l.c;

import android.util.Pair;
import com.xiaomi.push.service.XMPushService;
import com.xiaomi.push.service.m;
import com.xiaomi.push.service.q;
import d.l.a.a.a.c;
import java.io.Reader;
import java.io.Writer;
import java.util.Collection;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public abstract class s4 {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f10816a;
    private static final AtomicInteger s = new AtomicInteger(0);
    protected t4 o;
    protected XMPushService p;

    /* renamed from: b  reason: collision with root package name */
    protected int f10817b = 0;

    /* renamed from: c  reason: collision with root package name */
    protected long f10818c = -1;

    /* renamed from: d  reason: collision with root package name */
    protected volatile long f10819d = 0;

    /* renamed from: e  reason: collision with root package name */
    protected volatile long f10820e = 0;

    /* renamed from: f  reason: collision with root package name */
    private LinkedList<Pair<Integer, Long>> f10821f = new LinkedList<>();

    /* renamed from: g  reason: collision with root package name */
    private final Collection<v4> f10822g = new CopyOnWriteArrayList();

    /* renamed from: h  reason: collision with root package name */
    protected final Map<x4, a> f10823h = new ConcurrentHashMap();

    /* renamed from: i  reason: collision with root package name */
    protected final Map<x4, a> f10824i = new ConcurrentHashMap();

    /* renamed from: j  reason: collision with root package name */
    protected e5 f10825j = null;

    /* renamed from: k  reason: collision with root package name */
    protected String f10826k = "";
    protected String l = "";
    private int m = 2;
    protected final int n = s.getAndIncrement();
    private long q = 0;
    protected long r = 0;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        private x4 f10827a;

        /* renamed from: b  reason: collision with root package name */
        private f5 f10828b;

        public a(x4 x4Var, f5 f5Var) {
            this.f10827a = x4Var;
            this.f10828b = f5Var;
        }

        public void a(k5 k5Var) {
            f5 f5Var = this.f10828b;
            if (f5Var == null || f5Var.mo5810a(k5Var)) {
                this.f10827a.mo5810a(k5Var);
            }
        }

        public void a(l4 l4Var) {
            this.f10827a.a(l4Var);
        }
    }

    static {
        f10816a = false;
        try {
            f10816a = Boolean.getBoolean("smack.debugEnabled");
        } catch (Exception unused) {
        }
        y4.m5989a();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public s4(XMPushService xMPushService, t4 t4Var) {
        this.o = t4Var;
        this.p = xMPushService;
        m5901b();
    }

    private String a(int i2) {
        return i2 == 1 ? "connected" : i2 == 0 ? "connecting" : i2 == 2 ? "disconnected" : "unknown";
    }

    private void b(int i2) {
        synchronized (this.f10821f) {
            if (i2 == 1) {
                this.f10821f.clear();
            } else {
                this.f10821f.add(new Pair<>(Integer.valueOf(i2), Long.valueOf(System.currentTimeMillis())));
                if (this.f10821f.size() > 6) {
                    this.f10821f.remove(0);
                }
            }
        }
    }

    /* renamed from: a */
    public int mo6007a() {
        return this.f10817b;
    }

    public long a() {
        return this.f10820e;
    }

    /* renamed from: a  reason: collision with other method in class */
    public t4 m5897a() {
        return this.o;
    }

    /* renamed from: a  reason: collision with other method in class */
    public String m5898a() {
        return this.o.c();
    }

    public void a(int i2, int i3, Exception exc) {
        int i4 = this.m;
        if (i2 != i4) {
            c.m5604a(String.format("update the connection status. %1$s -> %2$s : %3$s ", a(i4), a(i2), q.a(i3)));
        }
        if (t.b(this.p)) {
            b(i2);
        }
        if (i2 == 1) {
            this.p.a(10);
            if (this.m != 0) {
                c.m5604a("try set connected while not connecting.");
            }
            this.m = i2;
            for (v4 v4Var : this.f10822g) {
                v4Var.a(this);
            }
        } else if (i2 == 0) {
            if (this.m != 2) {
                c.m5604a("try set connecting while not disconnected.");
            }
            this.m = i2;
            for (v4 v4Var2 : this.f10822g) {
                v4Var2.b(this);
            }
        } else if (i2 == 2) {
            this.p.a(10);
            int i5 = this.m;
            if (i5 == 0) {
                for (v4 v4Var3 : this.f10822g) {
                    v4Var3.a(this, exc == null ? new CancellationException("disconnect while connecting") : exc);
                }
            } else if (i5 == 1) {
                for (v4 v4Var4 : this.f10822g) {
                    v4Var4.a(this, i3, exc);
                }
            }
            this.m = i2;
        }
    }

    public abstract void a(int i2, Exception exc);

    public abstract void a(m.b bVar);

    public abstract void a(k5 k5Var);

    public abstract void a(l4 l4Var);

    public void a(v4 v4Var) {
        if (v4Var != null && !this.f10822g.contains(v4Var)) {
            this.f10822g.add(v4Var);
        }
    }

    public void a(x4 x4Var, f5 f5Var) {
        if (x4Var != null) {
            this.f10823h.put(x4Var, new a(x4Var, f5Var));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    public synchronized void a(String str) {
        if (this.m == 0) {
            c.m5604a("setChallenge hash = " + y.a(str).substring(0, 8));
            this.f10826k = str;
            a(1, 0, null);
        } else {
            c.m5604a("ignore setChallenge because connection was disconnected");
        }
    }

    public abstract void a(String str, String str2);

    public abstract void a(boolean z);

    public abstract void a(l4[] l4VarArr);

    /* renamed from: a  reason: collision with other method in class */
    public boolean m5899a() {
        return false;
    }

    public synchronized boolean a(long j2) {
        return this.q >= j2;
    }

    public int b() {
        return this.m;
    }

    /* renamed from: b  reason: collision with other method in class */
    public String m5900b() {
        return this.o.b();
    }

    /* renamed from: b  reason: collision with other method in class */
    protected void m5901b() {
        String str;
        if (this.o.m5939a() && this.f10825j == null) {
            Class<?> cls = null;
            try {
                str = System.getProperty("smack.debuggerClass");
            } catch (Throwable unused) {
                str = null;
            }
            if (str != null) {
                try {
                    cls = Class.forName(str);
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
            if (cls == null) {
                this.f10825j = new k0(this);
                return;
            }
            try {
                this.f10825j = (e5) cls.getConstructor(s4.class, Writer.class, Reader.class).newInstance(this);
            } catch (Exception e3) {
                throw new IllegalArgumentException("Can't initialize the configured debugger!", e3);
            }
        }
    }

    public void b(v4 v4Var) {
        this.f10822g.remove(v4Var);
    }

    public void b(x4 x4Var, f5 f5Var) {
        if (x4Var != null) {
            this.f10824i.put(x4Var, new a(x4Var, f5Var));
            return;
        }
        throw new NullPointerException("Packet listener is null.");
    }

    /* renamed from: b  reason: collision with other method in class */
    public boolean m5902b() {
        return this.m == 0;
    }

    public synchronized void c() {
        this.q = System.currentTimeMillis();
    }

    /* renamed from: c  reason: collision with other method in class */
    public boolean m5903c() {
        return this.m == 1;
    }

    public void d() {
        synchronized (this.f10821f) {
            this.f10821f.clear();
        }
    }

    /* renamed from: d  reason: collision with other method in class */
    public synchronized boolean m5904d() {
        return System.currentTimeMillis() - this.q < ((long) y4.a());
    }

    public synchronized boolean e() {
        boolean z;
        z = true;
        if (System.currentTimeMillis() - this.r >= (y4.a() << 1)) {
            z = false;
        }
        return z;
    }
}
