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
import com.coloros.ocs.base.common.AuthResult;
import com.coloros.ocs.base.common.api.Api;
import com.coloros.ocs.base.common.api.Api.ApiOptions;
import com.coloros.ocs.base.common.api.ColorApi;
import com.coloros.ocs.base.common.api.TaskListenerHolder;
import com.coloros.ocs.base.internal.ClientSettings;
import com.coloros.ocs.base.p026a.C1603b;
import com.coloros.ocs.base.p026a.C1604c;
import com.coloros.ocs.base.p026a.C1605d;
import com.coloros.ocs.base.task.Task;
import com.coloros.ocs.base.task.TaskImpl;

/* loaded from: classes7.dex */
public abstract class ColorApi<O extends Api.ApiOptions, R extends ColorApi> {

    /* renamed from: a */
    O f966a;

    /* renamed from: b */
    private Context f967b;

    /* renamed from: c */
    private Api<O> f968c;

    /* renamed from: d */
    private C1618c f969d;

    /* renamed from: e */
    private ClientSettings f970e;

    public abstract int getVersion();

    public abstract boolean hasFeature(String str);

    protected abstract void init();

    protected ColorApi(@NonNull Context context, Api<O> api, ClientSettings clientSettings) {
        C1604c.m1740a(context, "Null context is not permitted.");
        C1604c.m1740a(api, "Api must not be null.");
        this.f967b = context.getApplicationContext();
        C1603b.m1746a(this.f967b);
        this.f968c = api;
        this.f970e = clientSettings;
        this.f969d = C1618c.m1708a(this.f967b);
        this.f969d.m1702a(this, this.f970e);
    }

    @MainThread
    public ColorApi(@NonNull Activity activity, Api<O> api, @Nullable O o, ClientSettings clientSettings) {
        C1604c.m1740a(activity, "Null activity is not permitted.");
        C1604c.m1740a(api, "Api must not be null.");
        this.f967b = activity.getApplicationContext();
        C1603b.m1746a(this.f967b);
        this.f968c = api;
        this.f966a = o;
        this.f970e = clientSettings;
        this.f969d = C1618c.m1708a(this.f967b);
        this.f969d.m1702a(this, this.f970e);
    }

    public ColorApi(@NonNull Context context, Api<O> api, @Nullable O o, ClientSettings clientSettings) {
        C1604c.m1740a(context, "Null context is not permitted.");
        C1604c.m1740a(api, "Api must not be null.");
        this.f967b = context.getApplicationContext();
        C1603b.m1746a(this.f967b);
        this.f968c = api;
        this.f966a = o;
        this.f970e = clientSettings;
        this.f969d = C1618c.m1708a(this.f967b);
        this.f969d.m1702a(this, this.f970e);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Api<O> getApi() {
        return this.f968c;
    }

    protected IBinder getRemoteService() {
        C1603b.m1745a("getRemoteService");
        return C1618c.m1706a(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isConnected() {
        return C1618c.m1697d(this);
    }

    protected void releaseClientKey() {
        C1618c.m1707a(this.f968c.getClientKey());
        C1618c.m1700b(this.f968c.getClientKey());
    }

    protected int getRemoteVersion() {
        return C1618c.m1699b(this);
    }

    protected void addThis2Cache() {
        C1603b.m1745a("color api add to cache");
        this.f969d.m1702a(this, this.f970e);
    }

    protected void disconnect() {
        C1603b.m1745a("color api disconnect");
        C1618c cVar = this.f969d;
        C1603b.m1743b("ColorApiManager", "handleDisconnect");
        Message obtainMessage = cVar.f988a.obtainMessage();
        obtainMessage.what = 1;
        obtainMessage.obj = this;
        cVar.f988a.sendMessage(obtainMessage);
    }

    protected boolean checkExist() {
        return C1605d.m1736a(this.f967b, "com.coloros.ocs.opencapabilityservice");
    }

    protected AuthResult getAuthResult() {
        return C1618c.m1698c(this);
    }

    public R addOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener) {
        return addOnConnectionSucceedListener(onConnectionSucceedListener, new Handler(Looper.getMainLooper()));
    }

    public R addOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener) {
        return addOnConnectionFailedListener(onConnectionFailedListener, new Handler(Looper.getMainLooper()));
    }

    public R addOnConnectionSucceedListener(OnConnectionSucceedListener onConnectionSucceedListener, @Nullable Handler handler) {
        this.f969d.m1704a(this, onConnectionSucceedListener, handler);
        return this;
    }

    public R addOnConnectionFailedListener(OnConnectionFailedListener onConnectionFailedListener, @Nullable Handler handler) {
        C1618c.m1705a(this, onConnectionFailedListener, handler);
        return this;
    }

    protected <TResult> Task<TResult> doRegisterListener(TaskListenerHolder.SuccessNotifier<TResult> successNotifier, TaskListenerHolder.FailureNotifier<TResult> failureNotifier) {
        return doRegisterListener(Looper.getMainLooper(), successNotifier, failureNotifier);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public <TResult> Task<TResult> doRegisterListener(Looper looper, TaskListenerHolder.SuccessNotifier<TResult> successNotifier, TaskListenerHolder.FailureNotifier<TResult> failureNotifier) {
        C1603b.m1745a("color doRegisterListener");
        TaskImpl taskImpl = new TaskImpl();
        C1618c.m1703a(this, new TaskListenerHolder(looper, taskImpl, successNotifier, failureNotifier));
        return taskImpl;
    }
}
