package com.coloros.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.ConnectionResult;
import com.coloros.ocs.base.common.HandlerC1611a;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.common.api.Api.ApiOptions;
import com.coloros.ocs.base.common.constant.CommonStatusCodes;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.p026a.C1603b;
import com.coloros.ocs.base.p026a.C1604c;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.coloros.ocs.base.common.api.c */
/* loaded from: classes7.dex */
public class C1618c<O extends Api.ApiOptions> implements Handler.Callback {

    /* renamed from: d */
    private static volatile C1618c f985d;

    /* renamed from: e */
    private static Map<Api.ClientKey, ColorApiClient> f986e = new ConcurrentHashMap();

    /* renamed from: f */
    private static Map<Api.ClientKey, ColorApiClient> f987f = new ConcurrentHashMap();

    /* renamed from: a */
    HandlerC1611a f988a;

    /* renamed from: b */
    private Context f989b;

    /* renamed from: c */
    private Looper f990c;

    /* renamed from: a */
    public static C1618c m1708a(Context context) {
        if (f985d == null) {
            synchronized (C1618c.class) {
                if (f985d == null) {
                    HandlerThread handlerThread = new HandlerThread("ColorApiManager", 9);
                    handlerThread.start();
                    f985d = new C1618c(context, handlerThread.getLooper());
                }
            }
        }
        return f985d;
    }

    private C1618c(Context context, Looper looper) {
        this.f989b = context.getApplicationContext();
        this.f990c = looper;
        this.f988a = new HandlerC1611a(this.f990c, this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m1702a(final ColorApi colorApi, ClientSettings clientSettings) {
        C1604c.m1740a(colorApi, "colorApi not be null");
        C1604c.m1740a(clientSettings, "clientsettings not be null");
        if (!f986e.containsKey(colorApi.getApi().getClientKey())) {
            C1603b.m1743b("ColorApiManager", "addColorClient");
            final C1621d dVar = new C1621d(this.f989b, colorApi.getApi(), colorApi.f966a, clientSettings);
            dVar.setOnClearListener(new AbstractC1622e() { // from class: com.coloros.ocs.base.common.api.c.1
                @Override // com.coloros.ocs.base.common.api.AbstractC1622e
                /* renamed from: a */
                public final void mo1696a() {
                    C1618c.m1707a(colorApi.getApi().getClientKey());
                    C1618c.f987f.put(colorApi.getApi().getClientKey(), dVar);
                }
            });
            C1603b.m1744a("TAG", "getClientKey " + colorApi.getApi().getClientKey());
            f986e.put(colorApi.getApi().getClientKey(), dVar);
            C1603b.m1743b("ColorApiManager", "handlerConnect");
            Message obtainMessage = this.f988a.obtainMessage();
            obtainMessage.what = 0;
            obtainMessage.obj = colorApi;
            this.f988a.sendMessage(obtainMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m1704a(ColorApi colorApi, final OnConnectionSucceedListener onConnectionSucceedListener, @Nullable Handler handler) {
        ColorApiClient colorApiClient;
        C1604c.m1740a(colorApi, "colorApi not be null");
        if (f986e.containsKey(colorApi.getApi().getClientKey()) && (colorApiClient = f986e.get(colorApi.getApi().getClientKey())) != null) {
            if (colorApi.isConnected()) {
                new Handler(handler == null ? Looper.getMainLooper() : handler.getLooper()) { // from class: com.coloros.ocs.base.common.api.c.2
                    @Override // android.os.Handler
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

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m1705a(ColorApi colorApi, OnConnectionFailedListener onConnectionFailedListener, @Nullable Handler handler) {
        ColorApiClient colorApiClient;
        C1604c.m1740a(colorApi, "colorApi not be null");
        if (f986e.containsKey(colorApi.getApi().getClientKey())) {
            ColorApiClient colorApiClient2 = f986e.get(colorApi.getApi().getClientKey());
            if (colorApiClient2 != null) {
                colorApiClient2.setOnConnectionFailedListener(onConnectionFailedListener, handler);
            }
        } else if (f987f.containsKey(colorApi.getApi().getClientKey()) && (colorApiClient = f987f.get(colorApi.getApi().getClientKey())) != null && onConnectionFailedListener != null) {
            onConnectionFailedListener.onConnectionFailed(new ConnectionResult(m1701a(colorApiClient)));
        }
    }

    /* renamed from: a */
    private static int m1701a(@NonNull ColorApiClient colorApiClient) {
        if (colorApiClient.getAuthResult() != null) {
            return colorApiClient.getAuthResult().getErrrorCode();
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static IBinder m1706a(ColorApi colorApi) {
        ColorApiClient colorApiClient;
        C1604c.m1740a(colorApi, "colorApi not be null");
        if (!f986e.containsKey(colorApi.getApi().getClientKey()) || (colorApiClient = f986e.get(colorApi.getApi().getClientKey())) == null) {
            return null;
        }
        return colorApiClient.getRemoteService();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static int m1699b(ColorApi colorApi) {
        ColorApiClient colorApiClient;
        C1604c.m1740a(colorApi, "colorApi not be null");
        if (!f986e.containsKey(colorApi.getApi().getClientKey()) || (colorApiClient = f986e.get(colorApi.getApi().getClientKey())) == null) {
            return 0;
        }
        return colorApiClient.getRemoteVersion();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public static AuthResult m1698c(ColorApi colorApi) {
        ColorApiClient colorApiClient;
        C1604c.m1740a(colorApi, "colorApi not be null");
        if (!f986e.containsKey(colorApi.getApi().getClientKey()) || (colorApiClient = f986e.get(colorApi.getApi().getClientKey())) == null) {
            return null;
        }
        return colorApiClient.getAuthResult();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static boolean m1697d(ColorApi colorApi) {
        ColorApiClient colorApiClient;
        C1604c.m1740a(colorApi, "colorApi not be null");
        if (!f986e.containsKey(colorApi.getApi().getClientKey()) || (colorApiClient = f986e.get(colorApi.getApi().getClientKey())) == null) {
            return false;
        }
        return colorApiClient.isConnected();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static <T> void m1703a(ColorApi colorApi, TaskListenerHolder<T> taskListenerHolder) {
        ColorApiClient colorApiClient;
        C1603b.m1743b("ColorApiManager", "addQueue " + colorApi.getClass().getSimpleName());
        C1604c.m1740a(colorApi, "colorApi not be null");
        if (f986e.containsKey(colorApi.getApi().getClientKey())) {
            ColorApiClient colorApiClient2 = f986e.get(colorApi.getApi().getClientKey());
            if (colorApiClient2 != null) {
                colorApiClient2.addQueue(taskListenerHolder);
            }
        } else if (f987f.containsKey(colorApi.getApi().getClientKey()) && (colorApiClient = f987f.get(colorApi.getApi().getClientKey())) != null && taskListenerHolder.getFailureNotifier() != null) {
            int a = m1701a(colorApiClient);
            taskListenerHolder.getFailureNotifier().onNotifyListenerFailed(taskListenerHolder.getTask(), a, CommonStatusCodes.getStatusCodeString(a));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m1707a(Api.ClientKey clientKey) {
        f986e.remove(clientKey);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static void m1700b(Api.ClientKey clientKey) {
        f987f.remove(clientKey);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        ColorApiClient colorApiClient;
        ColorApi colorApi;
        ColorApiClient colorApiClient2;
        C1603b.m1743b("ColorApiManager", "handle message " + message.what);
        int i = message.what;
        if (i == 0) {
            C1603b.m1743b("ColorApiManager", "handle connect");
            ColorApi colorApi2 = (ColorApi) message.obj;
            if (colorApi2 == null || colorApi2.getApi().getClientKey() == null || (colorApiClient = f986e.get(colorApi2.getApi().getClientKey())) == null) {
                return false;
            }
            C1603b.m1744a("ColorApiManager", "colorApiClient is not null,will connect");
            colorApiClient.connect();
            return false;
        } else if (i != 1 || (colorApi = (ColorApi) message.obj) == null || colorApi.getApi().getClientKey() == null || (colorApiClient2 = f986e.get(colorApi.getApi().getClientKey())) == null) {
            return false;
        } else {
            C1603b.m1744a("ColorApiManager", "colorApiClient is not null,will disconnect");
            colorApiClient2.disconnect();
            m1707a(colorApi.getApi().getClientKey());
            m1700b(colorApi.getApi().getClientKey());
            return false;
        }
    }
}
