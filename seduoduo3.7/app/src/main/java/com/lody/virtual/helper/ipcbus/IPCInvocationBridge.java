package com.lody.virtual.helper.ipcbus;

import android.os.IBinder;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class IPCInvocationBridge implements InvocationHandler {
    public String VA_DEBUG_TAG = "VA_DEBUG_TAG";
    public IBinder binder;
    public ServerInterface serverInterface;

    public IPCInvocationBridge(ServerInterface serverInterface, IBinder iBinder) {
        this.serverInterface = serverInterface;
        this.binder = iBinder;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        IPCMethod iPCMethod = this.serverInterface.getIPCMethod(method);
        if (iPCMethod != null) {
            return iPCMethod.callRemote(this.binder, objArr);
        }
        throw new IllegalStateException("Can not found the ipc method : " + method.getDeclaringClass().getName() + "@" + method.getName());
    }
}
