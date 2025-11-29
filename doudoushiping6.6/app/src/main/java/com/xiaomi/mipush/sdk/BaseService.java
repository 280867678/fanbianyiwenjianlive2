package com.xiaomi.mipush.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public abstract class BaseService extends Service {

    /* renamed from: a */
    private HandlerC16687a f52444a;

    /* renamed from: com.xiaomi.mipush.sdk.BaseService$a */
    /* loaded from: classes3.dex */
    public static class HandlerC16687a extends Handler {

        /* renamed from: a */
        private WeakReference<BaseService> f52445a;

        public HandlerC16687a(WeakReference<BaseService> weakReference) {
            this.f52445a = weakReference;
        }

        /* renamed from: a */
        public void m21917a() {
            if (hasMessages(1001)) {
                removeMessages(1001);
            }
            sendEmptyMessageDelayed(1001, 1000L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<BaseService> weakReference;
            BaseService baseService;
            if (message.what == 1001 && (weakReference = this.f52445a) != null && (baseService = weakReference.get()) != null) {
                AbstractC16662c.m22015c("TimeoutHandler" + baseService.toString() + "  kill self");
                if (!baseService.mo21906a()) {
                    baseService.stopSelf();
                    return;
                }
                AbstractC16662c.m22015c("TimeoutHandler has job");
                sendEmptyMessageDelayed(1001, 1000L);
            }
        }
    }

    /* renamed from: a */
    protected abstract boolean mo21906a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (this.f52444a == null) {
            this.f52444a = new HandlerC16687a(new WeakReference(this));
        }
        this.f52444a.m21917a();
    }
}
