package com.lody.virtual.client.hook.proxies.view;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.os.IInterface;
import android.util.Log;
import com.lody.virtual.client.hook.base.BinderInvocationProxy;
import com.lody.virtual.client.hook.base.MethodProxy;
import com.lody.virtual.client.hook.base.ReplaceLastPkgMethodProxy;
import com.lody.virtual.helper.utils.ArrayUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import mirror.android.view.IAutoFillManager;

/* loaded from: classes2.dex */
public class AutoFillManagerStub extends BinderInvocationProxy {
    public static final String AUTO_FILL_NAME = "autofill";
    public static final String TAG = "AutoFillManagerStub";

    /* loaded from: classes2.dex */
    static class ReplacePkgAndComponentProxy extends ReplaceLastPkgMethodProxy {
        public ReplacePkgAndComponentProxy(String str) {
            super(str);
        }

        public static ComponentName replaceLastAppComponent(Object[] objArr, String str) {
            int indexOfLast = ArrayUtils.indexOfLast(objArr, ComponentName.class);
            if (indexOfLast == -1) {
                return null;
            }
            ComponentName componentName = new ComponentName(str, ((ComponentName) objArr[indexOfLast]).getClassName());
            objArr[indexOfLast] = componentName;
            return componentName;
        }

        @Override // com.lody.virtual.client.hook.base.ReplaceLastPkgMethodProxy, com.lody.virtual.client.hook.base.MethodProxy
        public boolean beforeCall(Object obj, Method method, Object... objArr) {
            replaceLastAppComponent(objArr, MethodProxy.getHostPkg());
            return super.beforeCall(obj, method, objArr);
        }
    }

    public AutoFillManagerStub() {
        super(IAutoFillManager.Stub.asInterface, AUTO_FILL_NAME);
    }

    @Override // com.lody.virtual.client.hook.base.BinderInvocationProxy, com.lody.virtual.client.hook.base.MethodInvocationProxy, com.lody.virtual.client.interfaces.IInjector
    @SuppressLint({"WrongConstant"})
    public void inject() throws Throwable {
        super.inject();
        try {
            Object systemService = getContext().getSystemService(AUTO_FILL_NAME);
            if (systemService != null) {
                IInterface proxyInterface = getInvocationStub().getProxyInterface();
                if (proxyInterface != null) {
                    Field declaredField = systemService.getClass().getDeclaredField("mService");
                    declaredField.setAccessible(true);
                    declaredField.set(systemService, proxyInterface);
                    addMethodProxy(new ReplacePkgAndComponentProxy("startSession"));
                    addMethodProxy(new ReplacePkgAndComponentProxy("updateOrRestartSession"));
                    addMethodProxy(new ReplaceLastPkgMethodProxy("isServiceEnabled"));
                    return;
                }
                throw new NullPointerException("AutoFillManagerProxy is null.");
            }
            throw new NullPointerException("AutoFillManagerInstance is null.");
        } catch (Throwable th) {
            Log.e(TAG, "AutoFillManagerStub inject error.", th);
        }
    }
}
