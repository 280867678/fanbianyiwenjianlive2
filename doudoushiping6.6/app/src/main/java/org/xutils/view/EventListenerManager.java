package org.xutils.view;

import android.text.TextUtils;
import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.xutils.common.util.DoubleKeyValueMap;
import org.xutils.common.util.LogUtil;
import org.xutils.view.annotation.Event;

/* loaded from: classes.dex */
final class EventListenerManager {

    /* renamed from: a */
    private static final long f67096a = 300;

    /* renamed from: b */
    private static final HashSet<String> f67097b = new HashSet<>(2);

    /* renamed from: c */
    private static final DoubleKeyValueMap<C21619b, Class<?>, Object> f67098c = new DoubleKeyValueMap<>();

    static {
        f67097b.add("onClick");
        f67097b.add("onItemClick");
    }

    private EventListenerManager() {
    }

    /* renamed from: a */
    public static void m854a(C21618a aVar, C21619b bVar, Event event, Object obj, Method method) {
        boolean z;
        try {
            View a = aVar.m849a(bVar);
            if (a != null) {
                Class<?> type = event.type();
                String str = event.setter();
                if (TextUtils.isEmpty(str)) {
                    str = "set" + type.getSimpleName();
                }
                String method2 = event.method();
                Object obj2 = f67098c.get(bVar, type);
                if (obj2 != null) {
                    DynamicHandler dynamicHandler = (DynamicHandler) Proxy.getInvocationHandler(obj2);
                    z = obj.equals(dynamicHandler.getHandler());
                    if (z) {
                        dynamicHandler.addMethod(method2, method);
                    }
                } else {
                    z = false;
                }
                if (!z) {
                    DynamicHandler dynamicHandler2 = new DynamicHandler(obj);
                    dynamicHandler2.addMethod(method2, method);
                    obj2 = Proxy.newProxyInstance(type.getClassLoader(), new Class[]{type}, dynamicHandler2);
                    f67098c.put(bVar, type, obj2);
                }
                a.getClass().getMethod(str, type).invoke(a, obj2);
            }
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
    }

    /* loaded from: classes.dex */
    public static class DynamicHandler implements InvocationHandler {

        /* renamed from: c */
        private static long f67099c;

        /* renamed from: a */
        private WeakReference<Object> f67100a;

        /* renamed from: b */
        private final HashMap<String, Method> f67101b = new HashMap<>(1);

        public DynamicHandler(Object obj) {
            this.f67100a = new WeakReference<>(obj);
        }

        public void addMethod(String str, Method method) {
            this.f67101b.put(str, method);
        }

        public Object getHandler() {
            return this.f67100a.get();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = this.f67100a.get();
            if (obj2 != null) {
                String name = method.getName();
                if ("toString".equals(name)) {
                    return DynamicHandler.class.getSimpleName();
                }
                Method method2 = this.f67101b.get(name);
                if (method2 == null && this.f67101b.size() == 1) {
                    Iterator<Map.Entry<String, Method>> it2 = this.f67101b.entrySet().iterator();
                    if (it2.hasNext()) {
                        Map.Entry<String, Method> next = it2.next();
                        if (TextUtils.isEmpty(next.getKey())) {
                            method2 = next.getValue();
                        }
                    }
                }
                if (method2 != null) {
                    if (EventListenerManager.f67097b.contains(name)) {
                        long currentTimeMillis = System.currentTimeMillis() - f67099c;
                        if (currentTimeMillis < 300) {
                            LogUtil.m976d("onClick cancelled: " + currentTimeMillis);
                            return null;
                        }
                        f67099c = System.currentTimeMillis();
                    }
                    try {
                        return method2.invoke(obj2, objArr);
                    } catch (Throwable th) {
                        throw new RuntimeException("invoke method error:" + obj2.getClass().getName() + "#" + method2.getName(), th);
                    }
                } else {
                    LogUtil.m968w("method not impl: " + name + "(" + obj2.getClass().getSimpleName() + ")");
                }
            }
            return null;
        }
    }
}
