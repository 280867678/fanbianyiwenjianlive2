package com.coloros.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.p026a.C1604b;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.coloros.ocs.base.common.api.d */
/* loaded from: classes6.dex */
public class C1622d implements ColorApiClient {

    /* renamed from: a */
    private static final String f996a = "d";

    /* renamed from: b */
    private Lock f997b = new ReentrantLock();

    /* renamed from: c */
    private Api f998c;

    /* renamed from: d */
    private Api.Client f999d;

    public C1622d(Context context, Api api, Api.ApiOptions apiOptions, ClientSettings clientSettings) {
        C1604b.m1868d(f996a, "init color client impl");
        this.f998c = api;
        this.f999d = this.f998c.getClientBuilder().buildClient(context, Looper.getMainLooper(), clientSettings, apiOptions);
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public Api getApi() {
        return this.f998c;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void connect() {
        C1604b.m1871a(f996a, "connect()");
        this.f997b.lock();
        try {
            try {
                if (this.f999d != null) {
                    this.f999d.connect();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f997b.unlock();
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void disconnect() {
        this.f997b.lock();
        try {
            try {
                if (this.f999d != null && this.f999d.isConnected()) {
                    this.f999d.disconnect();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.f997b.unlock();
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public Looper getLooper() {
        Api.Client client = this.f999d;
        if (client != null) {
            return client.getLooper();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public boolean isConnected() {
        Api.Client client = this.f999d;
        if (client != null) {
            return client.isConnected();
        }
        return false;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public boolean isConnecting() {
        Api.Client client = this.f999d;
        if (client != null) {
            return client.isConnecting();
        }
        return false;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public IBinder getRemoteService() {
        Api.Client client = this.f999d;
        if (client != null) {
            return client.getRemoteService();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public <T> void addQueue(TaskListenerHolder<T> taskListenerHolder) {
        Api.Client client = this.f999d;
        if (client != null) {
            client.addQueue(taskListenerHolder);
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public int getRemoteVersion() {
        Api.Client client = this.f999d;
        if (client != null) {
            return client.getMinApkVersion();
        }
        return 0;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public AuthResult getAuthResult() {
        Api.Client client = this.f999d;
        if (client != null) {
            return client.getAuthResult();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, @Nullable Handler handler) {
        Api.Client client = this.f999d;
        if (client != null) {
            client.setOnConnectionSucceedListener(onConnectionSucceedListener, handler);
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void setOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener, @Nullable Handler handler) {
        Api.Client client = this.f999d;
        if (client != null) {
            client.setOnConnectionFailedListener(onConnectionFailedListener, handler);
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void setOnClearListener(AbstractC1623e eVar) {
        Api.Client client = this.f999d;
        if (client != null) {
            client.setOnClearListener(eVar);
        }
    }
}
