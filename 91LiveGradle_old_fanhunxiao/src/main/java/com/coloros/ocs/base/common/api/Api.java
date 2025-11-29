package com.coloros.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.api.Api.ApiOptions;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.p055a.C1204c;

public class Api<O extends ApiOptions> {
    private AbstractClientBuilder<?, O> mClientBuilder;
    private ClientKey<?> mClientKey;

    public static abstract class AbstractClientBuilder<T extends Client, O> extends BaseClientBuilder<T, O> {
        public abstract T buildClient(Context context, Looper looper, ClientSettings clientSettings, O o);
    }

    public interface AnyClient {
    }

    public static class AnyClientKey<C extends AnyClient> {
    }

    public interface ApiOptions {
    }

    public static abstract class BaseClientBuilder<T extends AnyClient, O> {
    }

    public interface Client extends AnyClient {
        <T> void addQueue(TaskListenerHolder<T> taskListenerHolder);

        void connect();

        void disconnect();

        AuthResult getAuthResult();

        boolean isConnected();

        void setOnClearListener(AbstractC1220e eVar);

        void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, Handler handler);
    }

    public static class ClientKey<C extends Client> extends AnyClientKey<C> {
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.coloros.ocs.base.common.api.Api$AbstractClientBuilder<C extends com.coloros.ocs.base.common.api.Api$Client, O extends com.coloros.ocs.base.common.api.Api$ApiOptions> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: com.coloros.ocs.base.common.api.Api$ClientKey<C extends com.coloros.ocs.base.common.api.Api$Client> */
    /* JADX WARN: Multi-variable type inference failed */
    public <C extends Client> Api(String str, AbstractClientBuilder<C, O> abstractClientBuilder, ClientKey<C> clientKey) {
        C1204c.m1597a(abstractClientBuilder, "can not construct whit the null AbstractClientBuilder");
        C1204c.m1597a(clientKey, "can not construct with the null ClientKey");
        this.mClientBuilder = abstractClientBuilder;
        this.mClientKey = clientKey;
    }

    public AbstractClientBuilder<?, O> getClientBuilder() {
        C1204c.m1599a(this.mClientBuilder != null, "The ClientBuilder is null");
        return this.mClientBuilder;
    }

    public ClientKey<?> getClientKey() {
        ClientKey<?> clientKey = this.mClientKey;
        if (clientKey != null) {
            return clientKey;
        }
        throw new IllegalStateException("This API was constructed with null clientKey.");
    }
}
