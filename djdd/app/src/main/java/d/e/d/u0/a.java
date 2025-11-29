package d.e.d.u0;

import com.duoduo.dj.App;
import com.duoduo.util.t;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: ClockExit.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: c  reason: collision with root package name */
    private static a f9068c;

    /* renamed from: d  reason: collision with root package name */
    private static Timer f9069d = new Timer(true);

    /* renamed from: e  reason: collision with root package name */
    private static long[] f9070e = {0, 10, 20, 30, 45, 60, 90, 120, 180};

    /* renamed from: a  reason: collision with root package name */
    private long f9071a = 0;

    /* renamed from: b  reason: collision with root package name */
    private long f9072b = 0;

    /* compiled from: ClockExit.java */
    /* renamed from: d.e.d.u0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class C0254a extends TimerTask {
        C0254a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (d.e.b.a.CLOCK_EXIT_VALUE != 0) {
                a.b(a.this);
                if (a.this.f9072b == a.this.f9071a) {
                    App.e().a();
                }
            }
        }
    }

    private a() {
        f9069d = new Timer(true);
        f9069d.schedule(new C0254a(), 0L, t.T_MS_MINUTE);
    }

    static /* synthetic */ long b(a aVar) {
        long j2 = aVar.f9071a;
        aVar.f9071a = 1 + j2;
        return j2;
    }

    public static a b() {
        if (f9068c == null) {
            f9068c = new a();
        }
        return f9068c;
    }

    public void a() {
        this.f9071a = 0L;
        this.f9072b = f9070e[d.e.b.a.CLOCK_EXIT_VALUE];
    }
}
