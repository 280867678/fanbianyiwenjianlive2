package com.coloros.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.p055a.C1203b;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: com.coloros.ocs.base.common.api.d */
public class C1219d implements ColorApiClient {

    /* renamed from: a */
    private static final String f1308a = "d";

    /* renamed from: b */
    private Lock f1309b = new ReentrantLock();

    /* renamed from: c */
    private Api f1310c;

    /* renamed from: d */
    private Api.Client f1311d;

    public C1219d(Context context, Api api, Api.ApiOptions apiOptions, ClientSettings clientSettings) {
        C1203b.m1596d(f1308a, "init color client impl");
        this.f1310c = api;
        this.f1311d = this.f1310c.getClientBuilder().buildClient(context, Looper.getMainLooper(), clientSettings, apiOptions);
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void connect() {
        C1203b.m1593a(f1308a, "connect()");
        this.f1309b.lock();
        try {
            if (this.f1311d != null) {
                this.f1311d.connect();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            this.f1309b.unlock();
            throw th;
        }
        this.f1309b.unlock();
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void disconnect() {
        this.f1309b.lock();
        try {
            if (this.f1311d != null && this.f1311d.isConnected()) {
                this.f1311d.disconnect();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            this.f1309b.unlock();
            throw th;
        }
        this.f1309b.unlock();
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public boolean isConnected() {
        Api.Client client = this.f1311d;
        if (client != null) {
            return client.isConnected();
        }
        return false;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public <T> void addQueue(TaskListenerHolder<T> taskListenerHolder) {
        Api.Client client = this.f1311d;
        if (client != null) {
            client.addQueue(taskListenerHolder);
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public AuthResult getAuthResult() {
        Api.Client client = this.f1311d;
        if (client != null) {
            return client.getAuthResult();
        }
        return null;
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        Api.Client client = this.f1311d;
        if (client != null) {
            client.setOnConnectionSucceedListener(onConnectionSucceedListener, handler);
        }
    }

    @Override // com.coloros.ocs.base.common.api.ColorApiClient
    public void setOnClearListener(AbstractC1220e eVar) {
        Api.Client client = this.f1311d;
        if (client != null) {
            client.setOnClearListener(eVar);
        }
    }
}
