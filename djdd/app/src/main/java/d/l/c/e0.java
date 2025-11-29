package d.l.c;

import android.content.Context;
import d.l.a.a.a.c;
import d.l.b.c.a;
import d.l.b.c.b;
import d.l.b.c.e;

/* loaded from: classes.dex */
public class e0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private e f10166a;

    /* renamed from: b  reason: collision with root package name */
    private Context f10167b;

    public void a(Context context) {
        this.f10167b = context;
    }

    public void a(e eVar) {
        this.f10166a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j0 a2;
        String str;
        long currentTimeMillis;
        try {
            if (this.f10166a != null) {
                this.f10166a.a();
            }
            c.c("begin read and send perf / event");
            if (this.f10166a instanceof a) {
                a2 = j0.a(this.f10167b);
                str = "event_last_upload_time";
                currentTimeMillis = System.currentTimeMillis();
            } else if (this.f10166a instanceof b) {
                a2 = j0.a(this.f10167b);
                str = "perf_last_upload_time";
                currentTimeMillis = System.currentTimeMillis();
            } else {
                return;
            }
            a2.m5748a("sp_client_report_status", str, currentTimeMillis);
        } catch (Exception e2) {
            c.a(e2);
        }
    }
}
