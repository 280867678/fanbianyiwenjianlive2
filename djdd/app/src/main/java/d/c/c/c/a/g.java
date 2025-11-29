package d.c.c.c.a;

import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.MessageQueue;
import android.os.Process;
import android.os.SystemClock;
import android.util.Log;
import android.util.Printer;
import d.c.c.c.i.h;
import d.c.c.c.i.i;
import d.c.c.c.m.j;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: LooperMonitor.java */
/* loaded from: classes.dex */
public class g {

    /* renamed from: c  reason: collision with root package name */
    private static boolean f7512c = false;

    /* renamed from: d  reason: collision with root package name */
    private static boolean f7513d = true;

    /* renamed from: e  reason: collision with root package name */
    private static int f7514e;

    /* renamed from: f  reason: collision with root package name */
    private static List<d> f7515f;

    /* renamed from: i  reason: collision with root package name */
    private static long f7518i;

    /* renamed from: j  reason: collision with root package name */
    private static HandlerThread f7519j;

    /* renamed from: k  reason: collision with root package name */
    private static long f7520k;
    private static long l;
    private static Handler m;
    private static int n;
    private static boolean o;

    /* renamed from: g  reason: collision with root package name */
    private static volatile AtomicLong f7516g = new AtomicLong(-1);

    /* renamed from: h  reason: collision with root package name */
    private static long f7517h = 100;
    private static volatile String p = null;
    private static volatile boolean q = false;
    private static int r = -1;

    /* renamed from: a  reason: collision with root package name */
    public static long f7510a = -1;

    /* renamed from: b  reason: collision with root package name */
    public static long f7511b = -1;
    private static int s = -1;
    private static MessageQueue t = null;
    private static Field u = null;
    private static Field v = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LooperMonitor.java */
    /* loaded from: classes.dex */
    public static class a implements Printer {
        a() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            int i2;
            if (g.f7513d) {
                String unused = g.p = str;
                if (!g.o) {
                    boolean unused2 = g.o = true;
                    int unused3 = g.r = Process.myTid();
                    g.u();
                }
                g.f7510a = g.f7516g.get();
                if (g.f7511b != -1) {
                    long j2 = g.f7510a - g.f7511b;
                    if (j2 <= 0) {
                        g.j();
                        return;
                    }
                    if (j2 == 1) {
                        if (g.n > 1) {
                            i2 = 7;
                        } else {
                            i2 = g.n == 1 ? 3 : 0;
                        }
                    } else if (g.n > 1) {
                        i2 = 5;
                    } else {
                        i2 = g.n == 1 ? 6 : 1;
                    }
                    long v = g.v();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (!g.q) {
                        g.b(g.t(), v - g.f7520k, uptimeMillis - g.l, j2, i2, g.n, null);
                    }
                    long unused4 = g.f7520k = v;
                    long unused5 = g.l = uptimeMillis;
                    int unused6 = g.n = 1;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LooperMonitor.java */
    /* loaded from: classes.dex */
    public static class b implements Printer {
        b() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            int i2;
            g.f7511b = g.f7516g.get();
            if (g.f7510a > 0) {
                long j2 = g.f7511b - g.f7510a;
                if (j2 > 0) {
                    long v = g.v();
                    long uptimeMillis = SystemClock.uptimeMillis();
                    if (j2 == 1 && g.n > 1) {
                        i2 = 9;
                    } else if (j2 == 1 && g.n == 1) {
                        i2 = 2;
                    } else if (j2 <= 1 || g.n <= 1) {
                        i2 = (j2 <= 1 || g.n != 1) ? 0 : 8;
                    } else {
                        i2 = 4;
                    }
                    if (!g.q) {
                        g.b(g.t(), v - g.f7520k, uptimeMillis - g.l, j2, i2, g.n, str);
                    }
                    long unused = g.f7520k = v;
                    long unused2 = g.l = uptimeMillis;
                    int unused3 = g.n = 0;
                    g.f7510a = -1L;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: LooperMonitor.java */
    /* loaded from: classes.dex */
    public static class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            long j2;
            g.f7516g.set((SystemClock.uptimeMillis() - g.f7518i) / g.f7517h);
            long uptimeMillis = (SystemClock.uptimeMillis() - g.f7518i) % g.f7517h;
            if (uptimeMillis >= 95) {
                g.f7516g.incrementAndGet();
                j2 = g.f7517h << 1;
            } else {
                j2 = g.f7517h;
            }
            g.m.postDelayed(this, j2 - uptimeMillis);
        }
    }

    /* compiled from: LooperMonitor.java */
    /* loaded from: classes.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public int f7521a;

        /* renamed from: b  reason: collision with root package name */
        public int f7522b;

        /* renamed from: c  reason: collision with root package name */
        public long f7523c;

        /* renamed from: d  reason: collision with root package name */
        public long f7524d;

        /* renamed from: e  reason: collision with root package name */
        public long f7525e;

        /* renamed from: f  reason: collision with root package name */
        public boolean f7526f;

        /* renamed from: g  reason: collision with root package name */
        public String f7527g;

        public String toString() {
            int i2 = this.f7522b;
            if (i2 == 0) {
                return "[[[ IDLE  ]]] cost " + this.f7523c + " tick , mDuration：" + this.f7524d + ",cpuTime:" + this.f7525e;
            } else if (i2 == 1) {
                return "[[[ Long IDLE  ]]] cost " + this.f7523c + " tick , mDuration：" + this.f7524d + ",cpuTime:" + this.f7525e;
            } else if (i2 == 2) {
                return "[[[  1 msg  ]]] cost " + this.f7523c + " tick , mDuration：" + this.f7524d + ",cpuTime:" + this.f7525e + ", msg:" + this.f7527g;
            } else if (i2 == 3) {
                return "[[[ 1 msg + IDLE  ]]] cost " + this.f7523c + " tick , mDuration：" + this.f7524d + ",cpuTime:" + this.f7525e;
            } else if (i2 == 4) {
                return "[[[ " + (this.f7521a - 1) + " msgs  ]]] cost less than 1 tick, [[[  last msg ]]] cost more than " + (this.f7523c - 1) + "tick ,, mDuration：" + this.f7524d + "cpuTime:" + this.f7525e + " msg:" + this.f7527g;
            } else if (i2 == 5) {
                return "[[[ " + this.f7521a + " msgs ]]] cost less than 1 tick but [[[  IDLE ]]] cost more than" + (this.f7523c - 1) + " ticks, , mDuration：" + this.f7524d + "cpuTime:" + this.f7525e;
            } else if (i2 == 6) {
                return "[[[  1 msg  ]]] cost less than 1 tick , but [[[  IDLE ]]] cost more than" + (this.f7523c - 1) + ", , mDuration：" + this.f7524d + "cpuTime:" + this.f7525e;
            } else if (i2 == 7) {
                return "[[[ " + this.f7521a + " msgs + IDLE  ]]] cost 1 tick , mDuration：" + this.f7524d + " cost cpuTime:" + this.f7525e;
            } else if (i2 == 8) {
                return "[[[ 1 msgs ]]] cost " + this.f7523c + " ticks , mDuration：" + this.f7524d + " cost cpuTime:" + this.f7525e + " msg:" + this.f7527g;
            } else if (i2 == 9) {
                return "[[[ " + this.f7521a + " msgs ]]] cost 1 tick , mDuration：" + this.f7524d + " cost cpuTime:" + this.f7525e;
            } else {
                return "=========   UNKNOW =========  Type:" + this.f7522b + " cost ticks " + this.f7523c + " msgs:" + this.f7521a;
            }
        }
    }

    public static MessageQueue d() {
        if (t == null && Looper.getMainLooper() != null) {
            Looper mainLooper = Looper.getMainLooper();
            if (mainLooper == Looper.myLooper()) {
                t = Looper.myQueue();
            } else if (Build.VERSION.SDK_INT >= 23) {
                t = mainLooper.getQueue();
            } else {
                try {
                    Field declaredField = mainLooper.getClass().getDeclaredField("mQueue");
                    declaredField.setAccessible(true);
                    t = (MessageQueue) declaredField.get(mainLooper);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
        return t;
    }

    public static long e() {
        long uptimeMillis;
        long j2;
        long j3;
        if (f7510a < 0) {
            uptimeMillis = SystemClock.uptimeMillis() - f7518i;
            j2 = f7511b;
            j3 = f7517h;
        } else {
            uptimeMillis = SystemClock.uptimeMillis() - f7518i;
            j2 = f7510a;
            j3 = f7517h;
        }
        return uptimeMillis - (j2 * j3);
    }

    static /* synthetic */ int j() {
        int i2 = n;
        n = i2 + 1;
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static d t() {
        int size = f7515f.size();
        int i2 = f7514e;
        if (size == i2) {
            s = (s + 1) % i2;
            return f7515f.get(s);
        }
        d dVar = new d();
        f7515f.add(dVar);
        s++;
        return dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void u() {
        f7519j = i.a();
        f7518i = SystemClock.uptimeMillis();
        m = new Handler(f7519j.getLooper());
        h.a(8L);
        m.postDelayed(new c(), f7517h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long v() {
        return d.c.c.c.i.d.a(r);
    }

    public static List<d> c() {
        if (f7515f == null) {
            return null;
        }
        q = true;
        ArrayList arrayList = new ArrayList();
        if (f7515f.size() == f7514e) {
            for (int i2 = s; i2 < f7515f.size(); i2++) {
                arrayList.add(f7515f.get(i2));
            }
            for (int i3 = 0; i3 < s; i3++) {
                arrayList.add(f7515f.get(i3));
            }
        } else {
            arrayList.addAll(f7515f);
        }
        q = false;
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(d dVar, long j2, long j3, long j4, int i2, int i3, String str) {
        dVar.f7525e = j2;
        dVar.f7523c = j4;
        dVar.f7524d = j3;
        dVar.f7526f = false;
        dVar.f7521a = i3;
        if (str != null) {
            dVar.f7527g = str;
        }
        dVar.f7522b = i2;
    }

    public static void a(int i2, int i3) {
        if (f7513d) {
            if (i2 > 10) {
                f7514e = i2;
            }
            if (i3 > 10) {
                f7517h = i3;
            }
            f7515f = new ArrayList();
            a();
            a(d());
        }
    }

    public static JSONArray b() {
        JSONArray jSONArray = new JSONArray();
        List<d> c2 = c();
        if (c2 == null) {
            return jSONArray;
        }
        int i2 = 0;
        for (d dVar : c2) {
            if (dVar != null) {
                i2++;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("msg", dVar.f7527g);
                    jSONObject.put("cpuDuration", dVar.f7525e);
                    jSONObject.put("duration", dVar.f7524d);
                    jSONObject.put("tick", dVar.f7523c);
                    jSONObject.put(com.heytap.mcssdk.n.d.TYPE, dVar.f7522b);
                    jSONObject.put("count", dVar.f7521a);
                    jSONObject.put("id", i2);
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    public static void a() {
        h.a(4L);
        d.c.c.c.i.g.b().a();
        d.c.c.c.i.g.b().b(new a());
        d.c.c.c.i.g.b().a(new b());
        f7520k = v();
        l = SystemClock.uptimeMillis();
    }

    private static Message a(MessageQueue messageQueue) {
        Field field = u;
        if (field == null) {
            try {
                u = Class.forName("android.os.MessageQueue").getDeclaredField("mMessages");
                u.setAccessible(true);
                return (Message) u.get(messageQueue);
            } catch (Exception unused) {
                return null;
            }
        } else {
            try {
                return (Message) field.get(messageQueue);
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    public static JSONArray a(int i2, long j2) {
        MessageQueue d2 = d();
        JSONArray jSONArray = new JSONArray();
        if (d2 == null) {
            return jSONArray;
        }
        synchronized (d2) {
            Message a2 = a(d2);
            if (a2 == null) {
                return jSONArray;
            }
            int i3 = 0;
            int i4 = 0;
            while (a2 != null && i3 < i2) {
                i3++;
                i4++;
                JSONObject a3 = a(a2, j2);
                try {
                    a3.put("id", i4);
                } catch (JSONException unused) {
                }
                jSONArray.put(a3);
                a2 = a(a2);
            }
            return jSONArray;
        }
    }

    public static JSONObject a(long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("message", p);
            jSONObject.put("currentMessageCost", e());
            jSONObject.put("currentMessageCpu", v() - f7520k);
            jSONObject.put("currentTick", f7516g.get());
        } catch (Throwable th) {
            j.a(th);
        }
        return jSONObject;
    }

    private static JSONObject a(Message message, long j2) {
        JSONObject jSONObject = new JSONObject();
        if (message == null) {
            return jSONObject;
        }
        try {
            jSONObject.put("when", message.getWhen() - j2);
            if (message.getCallback() != null) {
                jSONObject.put("callback", message.getCallback());
            }
            jSONObject.put("what", message.what);
            if (message.getTarget() != null) {
                jSONObject.put("target", message.getTarget());
            } else {
                jSONObject.put("barrier", message.arg1);
            }
            jSONObject.put("arg1", message.arg1);
            jSONObject.put("arg2", message.arg2);
            if (message.obj != null) {
                jSONObject.put("obj", message.obj);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    private static Message a(Message message) {
        Field field = v;
        if (field == null) {
            try {
                v = Class.forName("android.os.Message").getDeclaredField("next");
                v.setAccessible(true);
                Message message2 = (Message) v.get(message);
                if (f7512c) {
                    Log.i("LooperMonitor", "[getNextMessage] success get next msg :" + message2);
                }
                return message2;
            } catch (Exception unused) {
                return null;
            }
        } else {
            try {
                return (Message) field.get(message);
            } catch (Exception unused2) {
                return null;
            }
        }
    }
}
