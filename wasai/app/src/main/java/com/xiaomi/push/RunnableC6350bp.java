package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import com.xiaomi.p449b.p452c.AbstractC6206a;
import com.xiaomi.p449b.p452c.AbstractC6207b;
import com.xiaomi.p449b.p452c.AbstractC6210e;

/* renamed from: com.xiaomi.push.bp */
/* loaded from: classes2.dex */
public class RunnableC6350bp implements Runnable {

    /* renamed from: a */
    private Context f24109a;

    /* renamed from: a */
    private AbstractC6210e f24110a;

    /* renamed from: a */
    public void m2507a(Context context) {
        this.f24109a = context;
    }

    /* renamed from: a */
    public void m2506a(AbstractC6210e eVar) {
        this.f24110a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C6354bt a;
        String str;
        String str2;
        long currentTimeMillis;
        try {
            if (this.f24110a != null) {
                this.f24110a.mo3088a();
            }
            AbstractC6188c.m3165c("begin read and send perf / event");
            if (this.f24110a instanceof AbstractC6206a) {
                a = C6354bt.m2496a(this.f24109a);
                str = "sp_client_report_status";
                str2 = "event_last_upload_time";
                currentTimeMillis = System.currentTimeMillis();
            } else if (this.f24110a instanceof AbstractC6207b) {
                a = C6354bt.m2496a(this.f24109a);
                str = "sp_client_report_status";
                str2 = "perf_last_upload_time";
                currentTimeMillis = System.currentTimeMillis();
            } else {
                return;
            }
            a.m2494a(str, str2, currentTimeMillis);
        } catch (Exception e) {
            AbstractC6188c.m3170a(e);
        }
    }
}
