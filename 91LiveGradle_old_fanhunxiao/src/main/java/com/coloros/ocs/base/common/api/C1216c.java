package com.coloros.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.coloros.ocs.base.common.HandlerC1210a;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.common.api.Api.ApiOptions;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.p055a.C1203b;
import com.coloros.ocs.base.p055a.C1204c;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.api.c */
public class C1216c<O extends Api.ApiOptions> implements Handler.Callback {

    /* renamed from: d */
    private static volatile C1216c f1299d;

    /* renamed from: e */
    private static Map<Api.ClientKey, ColorApiClient> f1300e = new ConcurrentHashMap();

    /* renamed from: f */
    private static Map<Api.ClientKey, ColorApiClient> f1301f = new ConcurrentHashMap();

    /* renamed from: a */
    HandlerC1210a f1302a = new HandlerC1210a(this.f1304c, this);

    /* renamed from: b */
    private Context f1303b;

    /* renamed from: c */
    private Looper f1304c;

    /* renamed from: a */
    public static C1216c m1626a(Context context) {
        if (f1299d == null) {
            synchronized (C1216c.class) {
                if (f1299d == null) {
                    HandlerThread handlerThread = new HandlerThread("ColorApiManager", 9);
                    handlerThread.start();
                    f1299d = new C1216c(context, handlerThread.getLooper());
                }
            }
        }
        return f1299d;
    }

    private C1216c(Context context, Looper looper) {
        this.f1303b = context.getApplicationContext();
        this.f1304c = looper;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public final void mo21871a(final ColorApi colorApi, ClientSettings clientSettings) {
        C1204c.m1597a(colorApi, "colorApi not be null");
        C1204c.m1597a(clientSettings, "clientsettings not be null");
        if (!f1300e.containsKey(colorApi.getApi().getClientKey())) {
            C1203b.m1594b("ColorApiManager", "addColorClient");
            final C1219d dVar = new C1219d(this.f1303b, colorApi.getApi(), colorApi.f1281a, clientSettings);
            dVar.setOnClearListener(new AbstractC1220e(this) {
                /* class com.coloros.ocs.base.common.api.C1216c.C12171 */

                @Override // com.coloros.ocs.base.common.api.AbstractC1220e
                /* renamed from: a */
                public final void mo21873a() {
                    C1216c.m1628a(colorApi.getApi().getClientKey());
                    C1216c.f1301f.put(colorApi.getApi().getClientKey(), dVar);
                }
            });
            C1203b.m1593a("TAG", "getClientKey " + colorApi.getApi().getClientKey());
            f1300e.put(colorApi.getApi().getClientKey(), dVar);
            C1203b.m1594b("ColorApiManager", "handlerConnect");
            Message obtainMessage = this.f1302a.obtainMessage();
            obtainMessage.what = 0;
            obtainMessage.obj = colorApi;
            this.f1302a.sendMessage(obtainMessage);
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public final void mo21870a(ColorApi colorApi, final OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        ColorApiClient colorApiClient;
        C1204c.m1597a(colorApi, "colorApi not be null");
        if (f1300e.containsKey(colorApi.getApi().getClientKey()) && (colorApiClient = f1300e.get(colorApi.getApi().getClientKey())) != null) {
            if (colorApi.isConnected()) {
                new Handler(this, handler == null ? Looper.getMainLooper() : handler.getLooper()) {
                    /* class com.coloros.ocs.base.common.api.C1216c.HandlerC12182 */

                    public final void handleMessage(Message message) {
                        super.handleMessage(message);
                        onConnectionSucceedListener.onConnectionSucceed();
                    }
                }.sendEmptyMessage(0);
            } else {
                colorApiClient.setOnConnectionSucceedListener(onConnectionSucceedListener, handler);
            }
        }
    }

    /* renamed from: a */
    private static int m1625a(ColorApiClient colorApiClient) {
        if (colorApiClient.getAuthResult() != null) {
            return colorApiClient.getAuthResult().getErrrorCode();
        }
        return -1;
    }

    /* renamed from: d */
    static boolean m1631d(ColorApi colorApi) {
        ColorApiClient colorApiClient;
        C1204c.m1597a(colorApi, "colorApi not be null");
        if (!f1300e.containsKey(colorApi.getApi().getClientKey()) || (colorApiClient = f1300e.get(colorApi.getApi().getClientKey())) == null) {
            return false;
        }
        return colorApiClient.isConnected();
    }

    /* renamed from: a */
    static <T> void m1629a(ColorApi colorApi, TaskListenerHolder<T> taskListenerHolder) {
        ColorApiClient colorApiClient;
        C1203b.m1594b("ColorApiManager", "addQueue " + colorApi.getClass().getSimpleName());
        C1204c.m1597a(colorApi, "colorApi not be null");
        if (f1300e.containsKey(colorApi.getApi().getClientKey())) {
            ColorApiClient colorApiClient2 = f1300e.get(colorApi.getApi().getClientKey());
            if (colorApiClient2 != null) {
                colorApiClient2.addQueue(taskListenerHolder);
            }
        } else if (f1301f.containsKey(colorApi.getApi().getClientKey()) && (colorApiClient = f1301f.get(colorApi.getApi().getClientKey())) != null && taskListenerHolder.getFailureNotifier() != null) {
            int a = m1625a(colorApiClient);
            taskListenerHolder.getFailureNotifier().onNotifyListenerFailed(taskListenerHolder.getTask(), a, CommonStatusCodes.getStatusCodeString(a));
        }
    }

    /* renamed from: a */
    static void m1628a(Api.ClientKey clientKey) {
        f1300e.remove(clientKey);
    }

    /* renamed from: b */
    static void m1630b(Api.ClientKey clientKey) {
        f1301f.remove(clientKey);
    }

    public boolean handleMessage(Message message) {
        ColorApiClient colorApiClient;
        ColorApi colorApi;
        ColorApiClient colorApiClient2;
        C1203b.m1594b("ColorApiManager", "handle message " + message.what);
        int i = message.what;
        if (i == 0) {
            C1203b.m1594b("ColorApiManager", "handle connect");
            ColorApi colorApi2 = (ColorApi) message.obj;
            if (colorApi2 == null || colorApi2.getApi().getClientKey() == null || (colorApiClient = f1300e.get(colorApi2.getApi().getClientKey())) == null) {
                return false;
            }
            C1203b.m1593a("ColorApiManager", "colorApiClient is not null,will connect");
            colorApiClient.connect();
            return false;
        } else if (i != 1 || (colorApi = (ColorApi) message.obj) == null || colorApi.getApi().getClientKey() == null || (colorApiClient2 = f1300e.get(colorApi.getApi().getClientKey())) == null) {
            return false;
        } else {
            C1203b.m1593a("ColorApiManager", "colorApiClient is not null,will disconnect");
            colorApiClient2.disconnect();
            m1628a(colorApi.getApi().getClientKey());
            m1630b(colorApi.getApi().getClientKey());
            return false;
        }
    }
}
