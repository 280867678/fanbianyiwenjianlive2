package com.coloros.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.coloros.ocs.base.a.b;
import com.coloros.ocs.base.a.c;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.common.api.Api.ApiOptions;
import com.coloros.ocs.base.common.api.ColorApi;
import com.coloros.ocs.base.common.api.TaskListenerHolder;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.task.Task;
import com.coloros.ocs.base.task.TaskImpl;

/* loaded from: classes2.dex */
public abstract class ColorApi<O extends Api.ApiOptions, R extends ColorApi> {

    /* renamed from: a  reason: collision with root package name */
    O f474a;

    /* renamed from: b  reason: collision with root package name */
    private Context f475b;
    private Api<O> c;
    private c d;
    private ClientSettings e;

    public ColorApi(Context context, Api<O> api, O o, ClientSettings clientSettings) {
        c.a(context, "Null context is not permitted.");
        c.a(api, "Api must not be null.");
        this.f475b = context.getApplicationContext();
        b.a(this.f475b);
        this.c = api;
        this.f474a = o;
        this.e = clientSettings;
        this.d = c.a(this.f475b);
        this.d.a(this, this.e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Api<O> getApi() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isConnected() {
        return c.d(this);
    }

    public R addOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener) {
        addOnConnectionSucceedListener(onConnectionSucceedListener, new Handler(Looper.getMainLooper()));
        return this;
    }

    public R addOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        this.d.a(this, onConnectionSucceedListener, handler);
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <TResult> Task<TResult> doRegisterListener(Looper looper, TaskListenerHolder.SuccessNotifier<TResult> successNotifier, TaskListenerHolder.FailureNotifier<TResult> failureNotifier) {
        b.a("color doRegisterListener");
        TaskImpl taskImpl = new TaskImpl();
        c.a(this, new TaskListenerHolder(looper, taskImpl, successNotifier, failureNotifier));
        return taskImpl;
    }
}
