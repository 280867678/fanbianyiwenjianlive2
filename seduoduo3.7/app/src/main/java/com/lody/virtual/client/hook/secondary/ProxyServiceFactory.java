package com.lody.virtual.client.hook.secondary;

import android.content.ComponentName;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes2.dex */
public class ProxyServiceFactory {
    public static final String TAG = "ProxyServiceFactory";
    public static Map<String, ServiceFetcher> sHookSecondaryServiceMap = new HashMap();

    /* loaded from: classes2.dex */
    private interface ServiceFetcher {
        IBinder getService(Context context, ClassLoader classLoader, IBinder iBinder);
    }

    static {
        sHookSecondaryServiceMap.put("com.google.android.auth.IAuthManagerService", new ServiceFetcher() { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.1
            @Override // com.lody.virtual.client.hook.secondary.ProxyServiceFactory.ServiceFetcher
            public IBinder getService(Context context, ClassLoader classLoader, IBinder iBinder) {
                return new StubBinder(classLoader, iBinder) { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.1.1
                    @Override // com.lody.virtual.client.hook.secondary.StubBinder
                    public InvocationHandler createHandler(Class<?> cls, final IInterface iInterface) {
                        return new InvocationHandler() { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.1.1.1
                            @Override // java.lang.reflect.InvocationHandler
                            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                                try {
                                    return method.invoke(iInterface, objArr);
                                } catch (InvocationTargetException e) {
                                    if (e.getCause() == null) {
                                        return null;
                                    }
                                    e.printStackTrace();
                                    return null;
                                }
                            }
                        };
                    }
                };
            }
        });
        sHookSecondaryServiceMap.put("com.android.vending.billing.IInAppBillingService", new ServiceFetcher() { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.2
            @Override // com.lody.virtual.client.hook.secondary.ProxyServiceFactory.ServiceFetcher
            public IBinder getService(Context context, ClassLoader classLoader, IBinder iBinder) {
                return new StubBinder(classLoader, iBinder) { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.2.1
                    @Override // com.lody.virtual.client.hook.secondary.StubBinder
                    public InvocationHandler createHandler(Class<?> cls, final IInterface iInterface) {
                        return new InvocationHandler() { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.2.1.1
                            @Override // java.lang.reflect.InvocationHandler
                            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                                try {
                                    return method.invoke(iInterface, objArr);
                                } catch (InvocationTargetException e) {
                                    if (e.getCause() == null) {
                                        return null;
                                    }
                                    e.printStackTrace();
                                    return null;
                                }
                            }
                        };
                    }
                };
            }
        });
        sHookSecondaryServiceMap.put("com.google.android.gms.common.internal.IGmsServiceBroker", new ServiceFetcher() { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.3
            @Override // com.lody.virtual.client.hook.secondary.ProxyServiceFactory.ServiceFetcher
            public IBinder getService(Context context, ClassLoader classLoader, IBinder iBinder) {
                return new StubBinder(classLoader, iBinder) { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.3.1
                    @Override // com.lody.virtual.client.hook.secondary.StubBinder
                    public InvocationHandler createHandler(Class<?> cls, final IInterface iInterface) {
                        return new InvocationHandler() { // from class: com.lody.virtual.client.hook.secondary.ProxyServiceFactory.3.1.1
                            @Override // java.lang.reflect.InvocationHandler
                            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                                try {
                                    return method.invoke(iInterface, objArr);
                                } catch (InvocationTargetException e) {
                                    if (e.getCause() == null) {
                                        return null;
                                    }
                                    e.printStackTrace();
                                    return null;
                                }
                            }
                        };
                    }
                };
            }
        });
    }

    public static IBinder getProxyService(Context context, ComponentName componentName, IBinder iBinder) {
        if (!(context == null || iBinder == null)) {
            try {
                ServiceFetcher serviceFetcher = sHookSecondaryServiceMap.get(iBinder.getInterfaceDescriptor());
                if (serviceFetcher != null) {
                    IBinder service = serviceFetcher.getService(context, context.getClassLoader(), iBinder);
                    if (service != null) {
                        return service;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return null;
    }
}
