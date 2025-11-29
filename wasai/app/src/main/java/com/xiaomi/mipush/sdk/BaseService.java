package com.xiaomi.mipush.sdk;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.lang.ref.WeakReference;

/* loaded from: classes2.dex */
public abstract class BaseService extends Service {

    /* renamed from: a */
    private HandlerC6213a f23798a;

    /* renamed from: com.xiaomi.mipush.sdk.BaseService$a */
    /* loaded from: classes2.dex */
    public static class HandlerC6213a extends Handler {

        /* renamed from: a */
        private WeakReference<BaseService> f23799a;

        public HandlerC6213a(WeakReference<BaseService> weakReference) {
            this.f23799a = weakReference;
        }

        /* renamed from: a */
        public void m3075a() {
            if (hasMessages(1001)) {
                removeMessages(1001);
            }
            sendEmptyMessageDelayed(1001, 1000L);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            WeakReference<BaseService> weakReference;
            BaseService baseService;
            if (message.what == 1001 && (weakReference = this.f23799a) != null && (baseService = weakReference.get()) != null) {
                AbstractC6188c.m3165c("TimeoutHandler" + baseService.toString() + "  kill self");
                if (!baseService.mo3064a()) {
                    baseService.stopSelf();
                    return;
                }
                AbstractC6188c.m3165c("TimeoutHandler has job");
                sendEmptyMessageDelayed(1001, 1000L);
            }
        }
    }

    /* renamed from: a */
    protected abstract boolean mo3064a();

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        super.onStart(intent, i);
        if (this.f23798a == null) {
            this.f23798a = new HandlerC6213a(new WeakReference(this));
        }
        this.f23798a.m3075a();
    }
}
