package com.ksad.download.b;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.Message;
import com.ksad.download.DownloadTask;
import com.ksad.download.c;
import com.ksad.download.d;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.h.a {

    /* renamed from: a  reason: collision with root package name */
    private d f1334a;
    private Service c;

    /* renamed from: b  reason: collision with root package name */
    private final Map<String, Integer> f1335b = new ConcurrentHashMap();
    private final HandlerC0057a d = new HandlerC0057a(this);

    /* renamed from: com.ksad.download.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    static class HandlerC0057a extends Handler {

        /* renamed from: a  reason: collision with root package name */
        final WeakReference<a> f1336a;

        public HandlerC0057a(a aVar) {
            this.f1336a = new WeakReference<>(aVar);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            a aVar = this.f1336a.get();
            if (aVar != null && message.what == 1) {
                if (aVar.f1334a == null || !aVar.f1334a.b()) {
                    sendEmptyMessageDelayed(1, 30000L);
                } else {
                    aVar.c.stopSelf();
                }
            }
        }
    }

    private void a(Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            int intExtra = intent.getIntExtra("download_service_type_tag", 0);
            String stringExtra = intent.getStringExtra("download_service_id_tag");
            DownloadTask.DownloadRequest downloadRequest = (DownloadTask.DownloadRequest) intent.getSerializableExtra("download_service_args_tag");
            Integer num = this.f1335b.get(stringExtra);
            if (intExtra == 1) {
                this.f1335b.put(stringExtra, Integer.valueOf(this.f1334a.a(downloadRequest, (c) null)));
            } else if (intExtra == 2) {
                this.f1334a.c(num.intValue());
            } else if (intExtra == 3) {
                this.f1334a.d(num.intValue());
            } else if (intExtra != 4) {
            } else {
                this.f1334a.b(num.intValue());
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.kwad.sdk.h.a, com.kwad.sdk.api.proxy.IServiceProxy
    public void onCreate(Service service) {
        if (service == null) {
            return;
        }
        this.c = service;
        this.f1334a = d.a();
        this.d.sendEmptyMessageDelayed(1, 30000L);
    }

    @Override // com.kwad.sdk.h.a, com.kwad.sdk.api.proxy.IServiceProxy
    public int onStartCommand(Service service, Intent intent, int i, int i2) {
        a(intent);
        return super.onStartCommand(service, intent, i, i2);
    }
}
