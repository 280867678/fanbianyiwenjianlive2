package cn.jiguang.p103bi;

import android.content.Context;
import android.os.Message;
import android.os.SystemClock;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p094b.C1002a;
import cn.jiguang.p096bb.C1027b;
import cn.jiguang.p097bc.C1037c;
import cn.jiguang.p107bm.AbstractC1126a;
import cn.jiguang.p107bm.C1127b;
import cn.jiguang.p117g.C1192a;
import cn.jiguang.p117g.C1193b;
import com.p416ut.device.AidConstants;

/* renamed from: cn.jiguang.bi.g */
/* loaded from: classes.dex */
public class C1104g {

    /* renamed from: a */
    private static volatile C1104g f5819a;

    /* renamed from: b */
    private static final Object f5820b = new Object();

    /* renamed from: c */
    private Context f5821c;

    /* renamed from: d */
    private AbstractC1126a f5822d = new AbstractC1126a() { // from class: cn.jiguang.bi.g.1
        @Override // cn.jiguang.p107bm.AbstractC1126a
        /* renamed from: a */
        public void mo18996a(Message message) {
            C1037c.m20344c("PeriodWorker", "time is up, next period=" + (C1106h.m19962a().m19933g() * AidConstants.EVENT_REQUEST_STARTED));
            C1104g gVar = C1104g.this;
            gVar.m19963c(gVar.f5821c);
        }
    };

    /* renamed from: e */
    private long f5823e;

    private C1104g() {
    }

    /* renamed from: a */
    public static C1104g m19970a() {
        if (f5819a == null) {
            synchronized (f5820b) {
                if (f5819a == null) {
                    f5819a = new C1104g();
                }
            }
        }
        return f5819a;
    }

    /* renamed from: b */
    private void m19964b(Context context) {
        this.f5823e = SystemClock.elapsedRealtime();
        if (((Boolean) C1193b.m19325a(context, C1192a.m19387D())).booleanValue()) {
            C1098a.m19996a(context);
        } else {
            C1098a.m19995b(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m19963c(Context context) {
        C1037c.m20344c("PeriodWorker", "periodTask...");
        m19964b(context);
        C0909a.m20886a(context, false, 0L);
        C1099b.m19994a().m19991a(context, 19, 0, "periodTask");
        C1102e.m19972a(context, "periodtask", null);
        C1002a.m20540a(context);
        C1027b.m20409a(context);
    }

    /* renamed from: a */
    public void m19969a(Context context) {
        this.f5821c = context;
        C1127b.m19834a().m19832a(8000, C1106h.m19962a().m19935f() * AidConstants.EVENT_REQUEST_STARTED, this.f5822d);
    }

    /* renamed from: a */
    public void m19968a(Context context, boolean z) {
        C1037c.m20340e("PeriodWorker", "PeriodWorker resume");
        if (this.f5823e > 0 && SystemClock.elapsedRealtime() > this.f5823e + ((C1106h.m19962a().m19935f() + 5) * AidConstants.EVENT_REQUEST_STARTED)) {
            C1037c.m20340e("PeriodWorker", "schedule time is expired, execute now");
            m19969a(context);
            m19963c(context);
        } else if (z) {
            m19969a(context);
            m19964b(context);
        } else {
            C1037c.m20344c("PeriodWorker", "need not change period task");
        }
    }

    /* renamed from: b */
    public void m19965b() {
        this.f5823e = SystemClock.elapsedRealtime();
        C1098a.m19996a(this.f5821c);
        C1127b.m19834a().m19832a(8000, C1106h.m19962a().m19935f() * AidConstants.EVENT_REQUEST_STARTED, this.f5822d);
    }
}
