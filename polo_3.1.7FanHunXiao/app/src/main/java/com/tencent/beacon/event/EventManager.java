package com.tencent.beacon.event;

import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.slzhibo.library.utils.picker.ImageSet;
import com.tencent.beacon.event.open.EventResult;
import com.tencent.beacon.event.p035a.EventDAO;
import com.tencent.beacon.event.p037c.EventUtils;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p024a.EventObserver;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p025b.AttaReport;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import java.util.Map;

/* renamed from: com.tencent.beacon.event.b */
/* loaded from: classes2.dex */
public class EventManager implements IEventManager, EventObserver {

    /* renamed from: a */
    public long f10066a = 2000;

    /* renamed from: b */
    public long f10067b = 3000;

    /* renamed from: c */
    public final Handler f10068c = AbsAsyncTask.m13063a().mo13052a(3000);

    /* renamed from: d */
    public final EventDAO f10069d = new EventDAO();

    /* renamed from: e */
    public final EventReportTask f10070e = new EventReportTask(2000, this.f10069d, true);

    /* renamed from: f */
    public final EventReportTask f10071f = new EventReportTask(1000, this.f10069d, false);

    /* compiled from: EventManager.java */
    /* renamed from: com.tencent.beacon.event.b$a */
    /* loaded from: classes2.dex */
    public class RunnableC3298a implements Runnable {

        /* renamed from: b */
        public final /* synthetic */ EventBean f10072b;

        public RunnableC3298a(EventBean eventBean) {
            this.f10072b = eventBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (EventManager.this.f10069d.m12688a(this.f10072b.getEventType())) {
                AttaReport b = AttaReport.m13056b();
                b.m13060a("602", "type: " + EventUtils.m12669a(this.f10072b.getEventType()) + " max db count!");
                ELog.m12911a("[EventModule]", 2, "event: %s. insert to DB false. reason: DB count max!", this.f10072b.getEventCode());
                return;
            }
            boolean a = EventManager.this.f10069d.m12686a(this.f10072b);
            ELog.m12911a("[EventModule]", 2, "event: %s. insert to DB %s", this.f10072b.getEventCode(), Boolean.valueOf(a));
            if (a) {
                EventManager.this.mo12642b();
            }
        }
    }

    public EventManager() {
        BeaconBus.m13071a().m13069a(2, this);
    }

    @Override // com.tencent.beacon.event.IEventManager
    /* renamed from: b */
    public void mo12642b() {
        AbsAsyncTask.m13063a().mo13045b(2000);
        AbsAsyncTask.m13063a().mo13045b(1000);
    }

    @Override // com.tencent.beacon.event.IEventManager
    /* renamed from: c */
    public void mo12641c() {
        AbsAsyncTask.m13063a().mo13050a(2000, false);
        AbsAsyncTask.m13063a().mo13050a(1000, false);
    }

    @Override // com.tencent.beacon.p023a.p024a.EventObserver
    public void onEvent(BusEvent cVar) {
        int i = cVar.f9803a;
        if (i == 2) {
            Map map = (Map) cVar.f9804b.get("d_m");
            if (map != null) {
                this.f10066a = CoreUtils.m12931a((String) map.get("realtimePollingTime"), this.f10066a, 500L, 5000L);
                this.f10067b = CoreUtils.m12931a((String) map.get("normalPollingTime"), this.f10067b, 1000L, 8000L);
            }
        } else if (i == 11) {
            Object obj = cVar.f9804b.get("u_c_r_p");
            if (obj != null) {
                long longValue = ((Long) obj).longValue();
                if (longValue <= 500) {
                    longValue = 500;
                }
                this.f10066a = longValue;
            }
            Object obj2 = cVar.f9804b.get("u_c_n_p");
            if (obj2 != null) {
                long longValue2 = ((Long) obj2).longValue();
                if (longValue2 <= 1000) {
                    longValue2 = 1000;
                }
                this.f10067b = longValue2;
            }
        }
        ELog.m12910a("[EventManager]", "pollingTime maybe change, realtime: %s normal: %s", Long.valueOf(this.f10066a), Long.valueOf(this.f10067b));
    }

    @Override // com.tencent.beacon.event.IEventManager
    /* renamed from: a */
    public EventResult mo12643a(@Nullable String str, @NonNull EventBean eventBean) {
        boolean a = mo12644a(new RunnableC3298a(eventBean));
        ELog.m12911a("[EventModule]", 1, "event: %s. go in EventManager(%s). offer: %s", eventBean.getEventCode(), eventBean.getAppKey(), Boolean.valueOf(a));
        if (!a) {
            return EventResult.C3305a.m12625a(103);
        }
        if (TextUtils.isEmpty(str)) {
            str = ImageSet.ID_ALL_MEDIA;
        }
        return EventResult.C3305a.m12624a(Long.parseLong(str));
    }

    @Override // com.tencent.beacon.event.IEventManager
    /* renamed from: a */
    public void mo12645a() {
        AbsAsyncTask.m13063a().mo13051a(2000, 0L, this.f10066a, this.f10070e);
        AbsAsyncTask.m13063a().mo13051a(1000, 0L, this.f10067b, this.f10071f);
    }

    @Override // com.tencent.beacon.event.IEventManager
    /* renamed from: a */
    public boolean mo12644a(Runnable runnable) {
        return this.f10068c.post(runnable);
    }
}
