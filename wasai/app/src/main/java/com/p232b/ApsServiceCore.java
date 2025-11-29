package com.p232b;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.Messenger;
import com.amap.api.location.APSServiceBase;

/* renamed from: com.b.cx */
/* loaded from: classes.dex */
public class ApsServiceCore implements APSServiceBase {

    /* renamed from: a */
    ApsManager f13041a;

    /* renamed from: b */
    Context f13042b;

    /* renamed from: c */
    Messenger f13043c = null;

    public ApsServiceCore(Context context) {
        this.f13041a = null;
        this.f13042b = null;
        this.f13042b = context.getApplicationContext();
        this.f13041a = new ApsManager(this.f13042b);
    }

    @Override // com.amap.api.location.APSServiceBase
    public IBinder onBind(Intent intent) {
        this.f13041a.m11929b(intent);
        this.f13041a.m11946a(intent);
        this.f13043c = new Messenger(this.f13041a.m11930b());
        return this.f13043c.getBinder();
    }

    @Override // com.amap.api.location.APSServiceBase
    public void onCreate() {
        try {
            ApsManager.m11917f();
            this.f13041a.f13021j = C2613cu.m11989b();
            this.f13041a.f13022k = C2613cu.m12012a();
            this.f13041a.m11948a();
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "onCreate");
        }
    }

    @Override // com.amap.api.location.APSServiceBase
    public void onDestroy() {
        try {
            if (this.f13041a != null) {
                this.f13041a.m11930b().sendEmptyMessage(11);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ApsServiceCore", "onDestroy");
        }
    }

    @Override // com.amap.api.location.APSServiceBase
    public int onStartCommand(Intent intent, int i, int i2) {
        return 0;
    }
}
