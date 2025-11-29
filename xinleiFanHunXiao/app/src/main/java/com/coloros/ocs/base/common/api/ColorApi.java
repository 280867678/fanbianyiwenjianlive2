package com.coloros.ocs.base.common.api;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.coloros.ocs.base.a.b;
import com.coloros.ocs.base.a.c;
import com.coloros.ocs.base.a.d;
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.common.api.Api.ApiOptions;
import com.coloros.ocs.base.common.api.ColorApi;
import com.coloros.ocs.base.common.api.TaskListenerHolder;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.task.Task;
import com.coloros.ocs.base.task.TaskImpl;

/* loaded from: classes6.dex */
public abstract class ColorApi<O extends Api.ApiOptions, R extends ColorApi> {
    O a;
    private Context b;
    private Api<O> c;
    private c d;
    private ClientSettings e;

    public abstract int getVersion();

    public abstract boolean hasFeature(String str);

    protected abstract void init();

    protected ColorApi(@NonNull Context context, Api<O> api, ClientSettings clientSettings) {
        c.a(context, "Null context is not permitted.");
        c.a(api, "Api must not be null.");
        this.b = context.getApplicationContext();
        b.a(this.b);
        this.c = api;
        this.e = clientSettings;
        this.d = c.a(this.b);
        this.d.a(this, this.e);
    }

    @MainThread
    public ColorApi(@NonNull Activity activity, Api<O> api, @Nullable O o, ClientSettings clientSettings) {
        c.a(activity, "Null activity is not permitted.");
        c.a(api, "Api must not be null.");
        this.b = activity.getApplicationContext();
        b.a(this.b);
        this.c = api;
        this.a = o;
        this.e = clientSettings;
        this.d = c.a(this.b);
        this.d.a(this, this.e);
    }

    public ColorApi(@NonNull Context context, Api<O> api, @Nullable O o, ClientSettings clientSettings) {
        c.a(context, "Null context is not permitted.");
        c.a(api, "Api must not be null.");
        this.b = context.getApplicationContext();
        b.a(this.b);
        this.c = api;
        this.a = o;
        this.e = clientSettings;
        this.d = c.a(this.b);
        this.d.a(this, this.e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Api<O> getApi() {
        return this.c;
    }

    protected IBinder getRemoteService() {
        b.a("getRemoteService");
        return c.a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isConnected() {
        return c.d(this);
    }

    protected void releaseClientKey() {
        c.a(this.c.getClientKey());
        c.b(this.c.getClientKey());
    }

    protected int getRemoteVersion() {
        return c.b(this);
    }

    protected void addThis2Cache() {
        b.a("color api add to cache");
        this.d.a(this, this.e);
    }

    protected void disconnect() {
        b.a("color api disconnect");
        c cVar = this.d;
        b.b("ColorApiManager", "handleDisconnect");
        Message obtainMessage = cVar.a.obtainMessage();
        obtainMessage.what = 1;
        obtainMessage.obj = this;
        cVar.a.sendMessage(obtainMessage);
    }

    protected boolean checkExist() {
        return d.a(this.b, "com.coloros.ocs.opencapabilityservice");
    }

    protected AuthResult getAuthResult() {
        return c.c(this);
    }

    public R addOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener) {
        return addOnConnectionSucceedListener(onConnectionSucceedListener, new Handler(Looper.getMainLooper()));
    }

    public R addOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener) {
        return addOnConnectionFailedListener(onConnectionFailedListener, new Handler(Looper.getMainLooper()));
    }

    public R addOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, @Nullable Handler handler) {
        this.d.a(this, onConnectionSucceedListener, handler);
        return this;
    }

    public R addOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener, @Nullable Handler handler) {
        c.a(this, onConnectionFailedListener, handler);
        return this;
    }

    protected <TResult> Task<TResult> doRegisterListener(TaskListenerHolder.SuccessNotifier<TResult> successNotifier, TaskListenerHolder.FailureNotifier<TResult> failureNotifier) {
        return doRegisterListener(Looper.getMainLooper(), successNotifier, failureNotifier);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <TResult> Task<TResult> doRegisterListener(Looper looper, TaskListenerHolder.SuccessNotifier<TResult> successNotifier, TaskListenerHolder.FailureNotifier<TResult> failureNotifier) {
        b.a("color doRegisterListener");
        TaskImpl taskImpl = new TaskImpl();
        c.a(this, new TaskListenerHolder(looper, taskImpl, successNotifier, failureNotifier));
        return taskImpl;
    }
}
