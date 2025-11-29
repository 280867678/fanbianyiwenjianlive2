package com.coloros.ocs.base.common.api;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.common.api.Api.ApiOptions;
import com.coloros.ocs.base.common.api.ColorApi;
import com.coloros.ocs.base.common.api.TaskListenerHolder;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.p055a.C1203b;
import com.coloros.ocs.base.p055a.C1204c;
import com.coloros.ocs.base.task.Task;
import com.coloros.ocs.base.task.TaskImpl;

public abstract class ColorApi<O extends Api.ApiOptions, R extends ColorApi> {

    /* renamed from: a */
    O f1281a;

    /* renamed from: b */
    private Context f1282b;

    /* renamed from: c */
    private Api<O> f1283c;

    /* renamed from: d */
    private C1216c f1284d = C1216c.m1626a(this.f1282b);

    /* renamed from: e */
    private ClientSettings f1285e;

    public ColorApi(Context context, Api<O> api, O o, ClientSettings clientSettings) {
        C1204c.m1597a(context, "Null context is not permitted.");
        C1204c.m1597a(api, "Api must not be null.");
        this.f1282b = context.getApplicationContext();
        C1203b.m1591a(this.f1282b);
        this.f1283c = api;
        this.f1281a = o;
        this.f1285e = clientSettings;
        this.f1284d.mo21871a(this, this.f1285e);
    }

    /* access modifiers changed from: protected */
    public Api<O> getApi() {
        return this.f1283c;
    }

    /* access modifiers changed from: protected */
    public boolean isConnected() {
        return C1216c.m1631d(this);
    }

    public R addOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener) {
        addOnConnectionSucceedListener(onConnectionSucceedListener, new Handler(Looper.getMainLooper()));
        return this;
    }

    public R addOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, Handler handler) {
        this.f1284d.mo21870a(this, onConnectionSucceedListener, handler);
        return this;
    }

    /* access modifiers changed from: protected */
    public <TResult> Task<TResult> doRegisterListener(Looper looper, TaskListenerHolder.SuccessNotifier<TResult> successNotifier, TaskListenerHolder.FailureNotifier<TResult> failureNotifier) {
        C1203b.m1592a("color doRegisterListener");
        TaskImpl taskImpl = new TaskImpl();
        C1216c.m1629a(this, new TaskListenerHolder(looper, taskImpl, successNotifier, failureNotifier));
        return taskImpl;
    }
}
