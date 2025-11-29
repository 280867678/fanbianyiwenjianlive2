package com.xiaomi.push;

import android.content.Context;
import android.os.IBinder;
import com.xiaomi.push.C16778ad;

/* renamed from: com.xiaomi.push.ag */
/* loaded from: classes3.dex */
class RunnableC16784ag implements Runnable {

    /* renamed from: a */
    final /* synthetic */ IBinder f52737a;

    /* renamed from: b */
    final /* synthetic */ C16778ad.ServiceConnectionC16780b f52738b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16784ag(C16778ad.ServiceConnectionC16780b bVar, IBinder iBinder) {
        this.f52738b = bVar;
        this.f52737a = iBinder;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Context context;
        String h;
        Object obj5;
        Object obj6;
        try {
            context = C16778ad.this.f52715b;
            String packageName = context.getPackageName();
            h = C16778ad.this.m21444h();
            C16778ad.C16779a aVar = new C16778ad.C16779a();
            aVar.f52720a = C16778ad.C16781c.m21443a(this.f52737a, packageName, h, "GUID");
            aVar.f52721b = C16778ad.C16781c.m21443a(this.f52737a, packageName, h, "OUID");
            aVar.f52722c = C16778ad.C16781c.m21443a(this.f52737a, packageName, h, "DUID");
            aVar.f52723d = C16778ad.C16781c.m21443a(this.f52737a, packageName, h, "AUID");
            C16778ad.this.f52718e = aVar;
            C16778ad.this.m21445g();
            C16778ad.this.f52717d = 2;
            obj5 = C16778ad.this.f52719f;
            synchronized (obj5) {
                try {
                    obj6 = C16778ad.this.f52719f;
                    obj6.notifyAll();
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            C16778ad.this.m21445g();
            C16778ad.this.f52717d = 2;
            obj = C16778ad.this.f52719f;
            synchronized (obj) {
                try {
                    obj2 = C16778ad.this.f52719f;
                    obj2.notifyAll();
                } catch (Exception unused3) {
                }
            }
        } catch (Throwable th) {
            C16778ad.this.m21445g();
            C16778ad.this.f52717d = 2;
            obj3 = C16778ad.this.f52719f;
            synchronized (obj3) {
                try {
                    obj4 = C16778ad.this.f52719f;
                    obj4.notifyAll();
                } catch (Exception unused4) {
                }
                throw th;
            }
        }
    }
}
