package cn.jiguang.p084aq;

import android.location.GpsStatus;
import android.location.Location;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p099be.C1054b;

/* renamed from: cn.jiguang.aq.i */
/* loaded from: classes.dex */
class C0970i implements GpsStatus.Listener {

    /* renamed from: a */
    private C0958a f5375a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C0970i(C0958a aVar) {
        this.f5375a = aVar;
    }

    @Override // android.location.GpsStatus.Listener
    public void onGpsStatusChanged(int i) {
        final Location a;
        if (i == 1) {
            C0972a.m20678b("GpsStatuListener", "onGpsStatus start");
            this.f5375a.f5320d = System.currentTimeMillis() - (C0961c.f5347m * 1000);
        } else if (i == 4) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                if (currentTimeMillis - this.f5375a.f5320d > C0961c.f5347m * 1000) {
                    this.f5375a.f5320d = currentTimeMillis;
                    this.f5375a.f5322f = 0;
                }
                if (this.f5375a.f5322f < 3 && currentTimeMillis - this.f5375a.f5321e >= 2000) {
                    this.f5375a.f5322f++;
                    this.f5375a.f5321e = currentTimeMillis;
                    if (C0962d.m20715a().m20712b() && (a = this.f5375a.m20737a(true)) != null && "gps".equals(a.getProvider())) {
                        if (this.f5375a.f5317a == null || a.distanceTo(this.f5375a.f5317a) >= C0961c.f5348n) {
                            C1054b.m20235d(new Runnable() { // from class: cn.jiguang.aq.i.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    C0970i.this.f5375a.f5319c.m20706a(a);
                                }
                            }, new int[0]);
                            this.f5375a.f5317a = new Location(a);
                        }
                    }
                }
            } catch (Throwable th) {
                C0972a.m20675e("GpsStatuListener", "onGpsStatus error:" + th);
            }
        }
    }
}
