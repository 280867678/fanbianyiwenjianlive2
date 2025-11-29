package com.kwad.sdk.collector.a;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.webkit.WebView;
import com.kwad.sdk.api.proxy.app.ServiceProxyRemote;
import com.kwad.sdk.collector.AppStatusRules;
import com.kwad.sdk.collector.d;
import com.kwad.sdk.core.d.b;
import com.kwad.sdk.utils.SystemUtil;
import com.kwad.sdk.utils.ak;
import com.kwad.sdk.utils.f;
import com.kwad.sdk.utils.r;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* loaded from: classes6.dex */
public class a extends com.kwad.sdk.h.a {

    /* renamed from: a */
    public static volatile Message f3125a;
    private static AtomicBoolean d = new AtomicBoolean(false);

    /* renamed from: b */
    private HandlerC0305a f3126b = new HandlerC0305a((byte) 0);
    private Messenger c = new Messenger(this.f3126b);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.kwad.sdk.collector.a.a$a */
    /* loaded from: classes6.dex */
    public static class HandlerC0305a extends Handler {

        /* renamed from: a */
        private WeakReference<Service> f3128a;

        private HandlerC0305a() {
        }

        /* synthetic */ HandlerC0305a(byte b2) {
            this();
        }

        public final void a(Service service) {
            if (service != null) {
                this.f3128a = new WeakReference<>(service);
            } else {
                this.f3128a = null;
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            b.a("RemoteService", "handleMessage");
            WeakReference<Service> weakReference = this.f3128a;
            Service service = weakReference != null ? weakReference.get() : null;
            if (service == null) {
                return;
            }
            if (!a.a().get()) {
                b.a("RemoteService", "save buffered message");
                a.f3125a = Message.obtain(message);
                return;
            }
            final Messenger messenger = message.replyTo;
            int i = message.what;
            b.a("RemoteService", "handleMessage what: " + i);
            if (i != 100) {
                return;
            }
            final Bundle bundle = new Bundle();
            f.a(service, new f.b() { // from class: com.kwad.sdk.collector.a.a.a.1
                {
                    HandlerC0305a.this = this;
                }

                @Override // com.kwad.sdk.utils.f.b
                public final void a(List<com.kwad.sdk.collector.model.b> list) {
                    b.a("RemoteService", "RemoteService: onAppStatusResult list: " + list);
                    if (list != null && !list.isEmpty()) {
                        b.a("RemoteService", "RemoteService: onAppStatusResult: " + list.size());
                        JSONArray a2 = f.a.a(list);
                        String str = null;
                        String jSONArray = a2 != null ? a2.toString() : null;
                        b.a("RemoteService", "resultJson :" + jSONArray);
                        if (jSONArray != null) {
                            AppStatusRules a3 = f.a();
                            ArrayList<AppStatusRules.Strategy> allStrategy = a3 != null ? a3.getAllStrategy() : null;
                            if (allStrategy != null) {
                                str = r.b(allStrategy).toString();
                            }
                            bundle.putString("resultJson", jSONArray);
                            bundle.putString("allStrategyJson", str);
                        }
                    }
                    try {
                        Message obtain = Message.obtain();
                        obtain.what = 101;
                        obtain.setData(bundle);
                        messenger.send(obtain);
                    } catch (RemoteException unused) {
                    }
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                    for (com.kwad.sdk.collector.model.b bVar : list) {
                        bVar.destroy();
                    }
                }
            });
        }
    }

    public static AtomicBoolean a() {
        return d;
    }

    public static void a(Context context, ServiceConnection serviceConnection) {
        b.a("RemoteService", "bindASService");
        context.bindService(new Intent(context, ServiceProxyRemote.class), serviceConnection, 1);
    }

    private static boolean a(Context context) {
        String a2 = ak.a(context);
        return a2 != null && !context.getPackageName().equals(a2);
    }

    public static void b(Context context, ServiceConnection serviceConnection) {
        b.a("RemoteService", "unbindASService");
        try {
            context.unbindService(serviceConnection);
        } catch (Exception e) {
            b.a(e);
        }
    }

    @Override // com.kwad.sdk.h.a, com.kwad.sdk.api.proxy.IServiceProxy
    public IBinder onBind(Service service, Intent intent) {
        return this.c.getBinder();
    }

    @Override // com.kwad.sdk.h.a, com.kwad.sdk.api.proxy.IServiceProxy
    public void onCreate(Service service) {
        super.onCreate(service);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WebView.setDataDirectorySuffix(ak.a(service.getApplicationContext()));
            } catch (Exception e) {
                b.a("RemoteService", "WebView has already been initialized " + e.getMessage());
            }
        }
        b.a("RemoteService", "onCreate processName:" + ak.a(service));
        if (!SystemUtil.c(service)) {
            d.a(service, new d.a() { // from class: com.kwad.sdk.collector.a.a.1
                {
                    a.this = this;
                }

                @Override // com.kwad.sdk.collector.d.a
                public final void a() {
                    b.a("RemoteService", "onLoaded");
                    a.d.set(true);
                    if (a.f3125a != null) {
                        a.this.f3126b.handleMessage(a.f3125a);
                        a.f3125a = null;
                    }
                }

                @Override // com.kwad.sdk.collector.d.a
                public final void a(String str) {
                    b.e("RemoteService", "onLoadError: " + str);
                    a.d.set(false);
                }
            });
        } else {
            d.set(true);
        }
        this.f3126b.a(service);
    }

    @Override // com.kwad.sdk.h.a, com.kwad.sdk.api.proxy.IServiceProxy
    public void onDestroy(Service service) {
        super.onDestroy(service);
        b.a("RemoteService", "onDestroy");
        this.f3126b.a(null);
        if (a(service)) {
            b.a("RemoteService", "goto kill myself");
            Process.killProcess(Process.myPid());
        }
    }
}
