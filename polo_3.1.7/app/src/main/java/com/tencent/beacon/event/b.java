package com.tencent.beacon.event;

import android.os.Handler;
import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.text.TextUtils;
import com.slzhibo.library.utils.picker.ImageSet;
import com.tencent.beacon.a.a.d;
import com.tencent.beacon.event.c.c;
import com.tencent.beacon.event.open.EventResult;
import java.util.Map;

/* compiled from: EventManager.java */
/* loaded from: classes2.dex */
public class b implements f, d {

    /* renamed from: a  reason: collision with root package name */
    public long f6135a = 2000;

    /* renamed from: b  reason: collision with root package name */
    public long f6136b = 3000;

    /* renamed from: c  reason: collision with root package name */
    public final Handler f6137c = com.tencent.beacon.a.b.a.a().a(3000);

    /* renamed from: d  reason: collision with root package name */
    public final com.tencent.beacon.event.a.a f6138d = new com.tencent.beacon.event.a.a();

    /* renamed from: e  reason: collision with root package name */
    public final e f6139e = new e(2000, this.f6138d, true);

    /* renamed from: f  reason: collision with root package name */
    public final e f6140f = new e(1000, this.f6138d, false);

    /* compiled from: EventManager.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ EventBean f6141b;

        public a(EventBean eventBean) {
            this.f6141b = eventBean;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b.this.f6138d.a(this.f6141b.getEventType())) {
                com.tencent.beacon.a.b.d b2 = com.tencent.beacon.a.b.d.b();
                b2.a("602", "type: " + c.a(this.f6141b.getEventType()) + " max db count!");
                com.tencent.beacon.a.e.c.a("[EventModule]", 2, "event: %s. insert to DB false. reason: DB count max!", this.f6141b.getEventCode());
                return;
            }
            boolean a2 = b.this.f6138d.a(this.f6141b);
            com.tencent.beacon.a.e.c.a("[EventModule]", 2, "event: %s. insert to DB %s", this.f6141b.getEventCode(), Boolean.valueOf(a2));
            if (a2) {
                b.this.b();
            }
        }
    }

    public b() {
        com.tencent.beacon.a.a.b.a().a(2, this);
    }

    @Override // com.tencent.beacon.event.f
    public void b() {
        com.tencent.beacon.a.b.a.a().b(2000);
        com.tencent.beacon.a.b.a.a().b(1000);
    }

    @Override // com.tencent.beacon.event.f
    public void c() {
        com.tencent.beacon.a.b.a.a().a(2000, false);
        com.tencent.beacon.a.b.a.a().a(1000, false);
    }

    @Override // com.tencent.beacon.a.a.d
    public void onEvent(com.tencent.beacon.a.a.c cVar) {
        int i2 = cVar.f5902a;
        if (i2 == 2) {
            Map map = (Map) cVar.f5903b.get("d_m");
            if (map != null) {
                this.f6135a = com.tencent.beacon.a.e.b.a((String) map.get("realtimePollingTime"), this.f6135a, 500L, 5000L);
                this.f6136b = com.tencent.beacon.a.e.b.a((String) map.get("normalPollingTime"), this.f6136b, 1000L, 8000L);
            }
        } else if (i2 == 11) {
            Object obj = cVar.f5903b.get("u_c_r_p");
            if (obj != null) {
                long longValue = ((Long) obj).longValue();
                if (longValue <= 500) {
                    longValue = 500;
                }
                this.f6135a = longValue;
            }
            Object obj2 = cVar.f5903b.get("u_c_n_p");
            if (obj2 != null) {
                long longValue2 = ((Long) obj2).longValue();
                if (longValue2 <= 1000) {
                    longValue2 = 1000;
                }
                this.f6136b = longValue2;
            }
        }
        com.tencent.beacon.a.e.c.a("[EventManager]", "pollingTime maybe change, realtime: %s normal: %s", Long.valueOf(this.f6135a), Long.valueOf(this.f6136b));
    }

    @Override // com.tencent.beacon.event.f
    public EventResult a(@Nullable String str, @NonNull EventBean eventBean) {
        boolean a2 = a(new a(eventBean));
        com.tencent.beacon.a.e.c.a("[EventModule]", 1, "event: %s. go in EventManager(%s). offer: %s", eventBean.getEventCode(), eventBean.getAppKey(), Boolean.valueOf(a2));
        if (!a2) {
            return EventResult.a.a(103);
        }
        if (TextUtils.isEmpty(str)) {
            str = ImageSet.ID_ALL_MEDIA;
        }
        return EventResult.a.a(Long.parseLong(str));
    }

    @Override // com.tencent.beacon.event.f
    public void a() {
        com.tencent.beacon.a.b.a.a().a(2000, 0L, this.f6135a, this.f6139e);
        com.tencent.beacon.a.b.a.a().a(1000, 0L, this.f6136b, this.f6140f);
    }

    @Override // com.tencent.beacon.event.f
    public boolean a(Runnable runnable) {
        return this.f6137c.post(runnable);
    }
}
