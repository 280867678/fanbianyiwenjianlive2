package d.c.c.c.i;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Printer;
import android.util.SparseArray;
import d.c.c.c.m.j;
import java.lang.reflect.Field;
import java.util.LinkedList;
import java.util.List;

/* compiled from: LooperMessageManager.java */
/* loaded from: classes.dex */
public class g implements Handler.Callback {

    /* renamed from: j  reason: collision with root package name */
    private static Printer f7609j;

    /* renamed from: k  reason: collision with root package name */
    private static g f7610k;
    private static final Printer l = new a();

    /* renamed from: c  reason: collision with root package name */
    private long f7613c;

    /* renamed from: d  reason: collision with root package name */
    private long f7614d;

    /* renamed from: i  reason: collision with root package name */
    private boolean f7619i;

    /* renamed from: b  reason: collision with root package name */
    private int f7612b = 0;

    /* renamed from: e  reason: collision with root package name */
    private final SparseArray<List<Runnable>> f7615e = new SparseArray<>();

    /* renamed from: f  reason: collision with root package name */
    private final List<Printer> f7616f = new LinkedList();

    /* renamed from: g  reason: collision with root package name */
    private final List<Printer> f7617g = new LinkedList();

    /* renamed from: h  reason: collision with root package name */
    private boolean f7618h = false;

    /* renamed from: a  reason: collision with root package name */
    private Handler f7611a = new Handler(i.a().getLooper(), this);

    /* compiled from: LooperMessageManager.java */
    /* loaded from: classes.dex */
    static class a implements Printer {
        a() {
        }

        @Override // android.util.Printer
        public void println(String str) {
            if (str != null) {
                if (str.startsWith(">>>>> Dispatching")) {
                    g.b().a(str);
                } else if (str.startsWith("<<<<< Finished")) {
                    g.b().b(str);
                }
                if (g.f7609j != null && g.f7609j != g.l) {
                    g.f7609j.println(str);
                }
            }
        }
    }

    private g() {
        a();
    }

    public static g b() {
        if (f7610k == null) {
            synchronized (g.class) {
                if (f7610k == null) {
                    f7610k = new g();
                }
            }
        }
        return f7610k;
    }

    private Printer e() {
        try {
            Field declaredField = Class.forName("android.os.Looper").getDeclaredField("mLogging");
            declaredField.setAccessible(true);
            return (Printer) declaredField.get(Looper.getMainLooper());
        } catch (Exception e2) {
            j.b(e2);
            return null;
        }
    }

    public void a() {
        if (!this.f7618h) {
            this.f7618h = true;
            f7609j = e();
            if (f7609j == l) {
                f7609j = null;
            }
            Looper.getMainLooper().setMessageLogging(l);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        if (this.f7611a.hasMessages(0)) {
            return true;
        }
        int i2 = message.what;
        if (i2 == 0) {
            this.f7612b = 0;
            if (this.f7615e.size() != 0 && this.f7615e.keyAt(0) == 0) {
                a(this.f7615e.valueAt(0));
                this.f7612b++;
            }
        } else if (i2 == 1) {
            this.f7611a.removeMessages(2);
            if (this.f7615e.size() != 0) {
                SparseArray<List<Runnable>> sparseArray = this.f7615e;
                if (sparseArray.keyAt(sparseArray.size() - 1) == 0) {
                    a(this.f7615e.get(Integer.MAX_VALUE));
                }
            }
            return true;
        } else if (i2 == 2) {
            a(this.f7615e.valueAt(this.f7612b));
            this.f7612b++;
        }
        if (this.f7612b >= this.f7615e.size()) {
            return true;
        }
        long keyAt = this.f7615e.keyAt(this.f7612b);
        if (keyAt != 2147483647L) {
            this.f7611a.sendEmptyMessageAtTime(2, this.f7613c + keyAt);
        }
        return true;
    }

    public void a(long j2, Runnable runnable) {
        a(j2, runnable, 1, 0L);
    }

    public synchronized void b(Printer printer) {
        this.f7616f.add(printer);
    }

    public void a(long j2, Runnable runnable, int i2, long j3) {
        if (j2 >= 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = (int) j2;
                List<Runnable> list = this.f7615e.get(i4);
                if (list == null) {
                    synchronized (this.f7615e) {
                        list = this.f7615e.get(i4);
                        if (list == null) {
                            list = new LinkedList<>();
                            this.f7615e.put(i4, list);
                        }
                    }
                }
                list.add(runnable);
                j2 += j3;
            }
        }
    }

    void b(String str) {
        this.f7614d = SystemClock.uptimeMillis();
        try {
            this.f7611a.removeMessages(2);
            a(this.f7617g, str);
            this.f7611a.sendEmptyMessage(1);
        } catch (Exception e2) {
            j.b(e2);
        }
    }

    public void a(Printer printer) {
        this.f7617g.add(printer);
    }

    void a(String str) {
        if (!this.f7619i) {
            h.a(32L);
            this.f7619i = true;
        }
        this.f7613c = SystemClock.uptimeMillis();
        try {
            a(this.f7616f, str);
            this.f7611a.sendEmptyMessage(0);
        } catch (Exception e2) {
            j.a(e2);
        }
    }

    private static void a(List<? extends Runnable> list) {
        if (list != null && !list.isEmpty()) {
            try {
                for (Runnable runnable : list) {
                    runnable.run();
                }
            } catch (Exception e2) {
                j.a(e2);
            }
        }
    }

    private synchronized void a(List<? extends Printer> list, String str) {
        if (list != null) {
            if (!list.isEmpty()) {
                try {
                    for (Printer printer : list) {
                        printer.println(str);
                    }
                } catch (Exception e2) {
                    j.a(e2);
                }
            }
        }
    }
}
