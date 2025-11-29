package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.p445b.p448c.AbstractC16680a;
import com.xiaomi.p445b.p448c.AbstractC16681b;
import com.xiaomi.p445b.p448c.AbstractC16684e;

/* renamed from: com.xiaomi.push.av */
/* loaded from: classes3.dex */
public class RunnableC16803av implements Runnable {

    /* renamed from: a */
    private AbstractC16684e f52770a;

    /* renamed from: b */
    private Context f52771b;

    /* renamed from: a */
    public void m21340a(Context context) {
        this.f52771b = context;
    }

    /* renamed from: a */
    public void m21339a(AbstractC16684e eVar) {
        this.f52770a = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C16807az a;
        String str;
        long currentTimeMillis;
        try {
            if (this.f52770a != null) {
                this.f52770a.mo21930a();
            }
            AbstractC16662c.m22015c("begin read and send perf / event");
            if (this.f52770a instanceof AbstractC16680a) {
                a = C16807az.m21329a(this.f52771b);
                str = "event_last_upload_time";
                currentTimeMillis = System.currentTimeMillis();
            } else if (this.f52770a instanceof AbstractC16681b) {
                a = C16807az.m21329a(this.f52771b);
                str = "perf_last_upload_time";
                currentTimeMillis = System.currentTimeMillis();
            } else {
                return;
            }
            a.m21328a("sp_client_report_status", str, currentTimeMillis);
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
    }
}
