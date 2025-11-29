package com.coloros.ocs.base.common.api;

import android.os.Handler;
import com.coloros.ocs.base.common.AuthResult;

public interface ColorApiClient {
    <T> void addQueue(TaskListenerHolder<T> taskListenerHolder);

    void connect();

    void disconnect();

    AuthResult getAuthResult();

    boolean isConnected();

    void setOnClearListener(AbstractC1220e eVar);

    void setOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, Handler handler);
}
