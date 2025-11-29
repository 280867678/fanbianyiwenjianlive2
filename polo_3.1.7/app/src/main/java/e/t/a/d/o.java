package e.t.a.d;

import android.os.Process;
import com.slzhibo.library.analytics.SensorsDataAPI;
import e.t.a.d.x.e;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import org.json.JSONObject;

/* compiled from: SensorsDataExceptionHandler.java */
/* loaded from: classes2.dex */
public class o implements Thread.UncaughtExceptionHandler {

    /* renamed from: c  reason: collision with root package name */
    public static o f11767c = null;

    /* renamed from: d  reason: collision with root package name */
    public static boolean f11768d = false;

    /* renamed from: b  reason: collision with root package name */
    public Thread.UncaughtExceptionHandler f11769b = Thread.getDefaultUncaughtExceptionHandler();

    /* compiled from: SensorsDataExceptionHandler.java */
    /* loaded from: classes2.dex */
    public class a implements SensorsDataAPI.g {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Throwable f11770a;

        public a(o oVar, Throwable th) {
            this.f11770a = th;
        }

        @Override // com.slzhibo.library.analytics.SensorsDataAPI.g
        public void a(SensorsDataAPI sensorsDataAPI) {
            if (o.f11768d) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        StringWriter stringWriter = new StringWriter();
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        this.f11770a.printStackTrace(printWriter);
                        for (Throwable cause = this.f11770a.getCause(); cause != null; cause = cause.getCause()) {
                            cause.printStackTrace(printWriter);
                        }
                        printWriter.close();
                        jSONObject.put("appCrashedReason", stringWriter.toString());
                    } catch (Exception unused) {
                    }
                    sensorsDataAPI.a("AppCrashed", jSONObject);
                } catch (Exception unused2) {
                }
            }
            e.c().b();
            e.t.a.d.v.a.i().a(System.currentTimeMillis());
            e.t.a.d.v.a.i().a(0);
            sensorsDataAPI.i();
        }
    }

    public o() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static void c() {
        f11768d = true;
    }

    public static synchronized void d() {
        synchronized (o.class) {
            if (f11767c == null) {
                f11767c = new o();
            }
        }
    }

    public final void a() {
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        try {
            SensorsDataAPI.a(new a(this, th));
            try {
                Thread.sleep(3000L);
            } catch (InterruptedException unused) {
            }
            if (this.f11769b != null) {
                this.f11769b.uncaughtException(thread, th);
            } else {
                a();
            }
        } catch (Exception unused2) {
        }
    }
}
