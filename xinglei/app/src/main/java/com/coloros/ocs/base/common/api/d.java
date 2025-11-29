package com.coloros.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.a.b;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.internal.ClientSettings;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public class d implements ColorApiClient {
    private static final String a = "d";
    private Lock b = new ReentrantLock();
    private Api c;
    private Api.Client d;

    public d(Context context, Api api, Api.ApiOptions apiOptions, ClientSettings clientSettings) {
        b.d(a, "init color client impl");
        this.c = api;
        this.d = this.c.getClientBuilder().buildClient(context, Looper.getMainLooper(), clientSettings, apiOptions);
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public Api getApi() {
        return this.c;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void connect() {
        b.a(a, "connect()");
        this.b.lock();
        try {
            try {
                if (this.d != null) {
                    this.d.connect();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.b.unlock();
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void disconnect() {
        this.b.lock();
        try {
            try {
                if (this.d != null && this.d.isConnected()) {
                    this.d.disconnect();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } finally {
            this.b.unlock();
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public Looper getLooper() {
        Api.Client client = this.d;
        if (client != null) {
            return client.getLooper();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public boolean isConnected() {
        Api.Client client = this.d;
        if (client != null) {
            return client.isConnected();
        }
        return false;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public boolean isConnecting() {
        Api.Client client = this.d;
        if (client != null) {
            return client.isConnecting();
        }
        return false;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public IBinder getRemoteService() {
        Api.Client client = this.d;
        if (client != null) {
            return client.getRemoteService();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public <T> void addQueue(TaskListenerHolder<T> taskListenerHolder) {
        Api.Client client = this.d;
        if (client != null) {
            client.addQueue(taskListenerHolder);
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public int getRemoteVersion() {
        Api.Client client = this.d;
        if (client != null) {
            return client.getMinApkVersion();
        }
        return 0;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public AuthResult getAuthResult() {
        Api.Client client = this.d;
        if (client != null) {
            return client.getAuthResult();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, @Nullable Handler handler) {
        Api.Client client = this.d;
        if (client != null) {
            client.setOnConnectionSucceedListener(onConnectionSucceedListener, handler);
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void setOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener, @Nullable Handler handler) {
        Api.Client client = this.d;
        if (client != null) {
            client.setOnConnectionFailedListener(onConnectionFailedListener, handler);
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void setOnClearListener(e eVar) {
        Api.Client client = this.d;
        if (client != null) {
            client.setOnClearListener(eVar);
        }
    }
}
