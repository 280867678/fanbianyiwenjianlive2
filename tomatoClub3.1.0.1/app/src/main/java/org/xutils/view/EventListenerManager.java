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

/* loaded from: classes2.dex */
final class EventListenerManager {
    private static final HashSet<String> a = new HashSet<>(2);
    private static final DoubleKeyValueMap<b, Class<?>, Object> b = new DoubleKeyValueMap<>();

    /* loaded from: classes2.dex */
    public static class DynamicHandler implements InvocationHandler {
        private static long c;
        private WeakReference<Object> a;
        private final HashMap<String, Method> b = new HashMap<>(1);

        public DynamicHandler(Object obj) {
            this.a = new WeakReference<>(obj);
        }

        public void addMethod(String str, Method method) {
            this.b.put(str, method);
        }

        public Object getHandler() {
            return this.a.get();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            Object obj2 = this.a.get();
            if (obj2 != null) {
                String name = method.getName();
                if ("toString".equals(name)) {
                    return DynamicHandler.class.getSimpleName();
                }
                Method method2 = this.b.get(name);
                if (method2 == null && this.b.size() == 1) {
                    Iterator<Map.Entry<String, Method>> it2 = this.b.entrySet().iterator();
                    if (it2.hasNext()) {
                        Map.Entry<String, Method> next = it2.next();
                        if (TextUtils.isEmpty(next.getKey())) {
                            method2 = next.getValue();
                        }
                    }
                }
                if (method2 != null) {
                    if (EventListenerManager.a.contains(name)) {
                        long currentTimeMillis = System.currentTimeMillis() - c;
                        if (currentTimeMillis < 300) {
                            LogUtil.d("onClick cancelled: " + currentTimeMillis);
                            return null;
                        }
                        c = System.currentTimeMillis();
                    }
                    try {
                        return method2.invoke(obj2, objArr);
                    } catch (Throwable th) {
                        throw new RuntimeException("invoke method error:" + obj2.getClass().getName() + "#" + method2.getName(), th);
                    }
                } else {
                    LogUtil.w("method not impl: " + name + "(" + obj2.getClass().getSimpleName() + ")");
                }
            }
            return null;
        }
    }

    static {
        a.add("onClick");
        a.add("onItemClick");
    }

    public static void a(a aVar, b bVar, Event event, Object obj, Method method) {
        boolean z;
        try {
            View a2 = aVar.a(bVar);
            if (a2 != null) {
                Class<?> type = event.type();
                String str = event.setter();
                if (TextUtils.isEmpty(str)) {
                    str = "set" + type.getSimpleName();
                }
                String method2 = event.method();
                Object obj2 = b.get(bVar, type);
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
                    b.put(bVar, type, obj2);
                }
                a2.getClass().getMethod(str, type).invoke(a2, obj2);
            }
        } catch (Throwable th) {
            LogUtil.e(th.getMessage(), th);
        }
    }
}
