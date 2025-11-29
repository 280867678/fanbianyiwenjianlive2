package com.trend.lazyinject.lib.p379di;

import com.trend.lazyinject.annotation.DebugLog;
import com.trend.lazyinject.annotation.Inject;
import com.trend.lazyinject.annotation.InjectComponent;
import com.trend.lazyinject.annotation.Provide;
import com.trend.lazyinject.lib.cache.ProviderCache;
import com.trend.lazyinject.lib.component.ComponentBuilder;
import com.trend.lazyinject.lib.component.ComponentManager;
import com.trend.lazyinject.lib.log.LOG;
import com.trend.lazyinject.lib.provider.DefaultProvider;
import com.trend.lazyinject.lib.provider.IProvider;
import com.trend.lazyinject.lib.provider.ProviderWithInjectPars;
import com.trend.lazyinject.lib.provider.StringArgsProvider;
import com.trend.lazyinject.lib.utils.ValidateUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.trend.lazyinject.lib.di.DIImpl */
/* loaded from: classes2.dex */
public class DIImpl {

    /* renamed from: a */
    public static Map<Class, ComponentContainer> f33973a = new ConcurrentHashMap();

    /* renamed from: b */
    public static Map<Class, ProviderCache> f33974b = new ConcurrentHashMap();

    /* renamed from: c */
    public static Map<Field, IProvider> f33975c = new ConcurrentHashMap();

    /* renamed from: a */
    public static boolean m7425a(Method method) {
        Class<?> declaringClass = method.getDeclaringClass();
        if (declaringClass == null) {
            return true;
        }
        return declaringClass.equals(Object.class);
    }

    /* renamed from: b */
    public static ComponentContainer m7424b(Class cls) {
        int i;
        Method[] methodArr;
        Type genericReturnType;
        IProvider iProvider;
        int i2;
        Method[] methodArr2;
        InjectComponent injectComponent;
        Inject inject;
        ProviderWithInjectPars.ProviderInfo providerInfo;
        int i3;
        ComponentContainer componentContainer = f33973a.get(cls);
        if (componentContainer != null) {
            return componentContainer;
        }
        synchronized (cls) {
            ComponentContainer componentContainer2 = f33973a.get(cls);
            if (componentContainer2 != null) {
                return componentContainer2;
            }
            ComponentContainer componentContainer3 = new ComponentContainer();
            componentContainer3.m7432a(cls);
            Method[] methods = cls.getMethods();
            int length = methods.length;
            int i4 = 0;
            while (i4 < length) {
                Method method = methods[i4];
                componentContainer3.m7430a(method);
                Provide provide = (Provide) method.getAnnotation(Provide.class);
                if (provide != null && (genericReturnType = method.getGenericReturnType()) != null && !genericReturnType.equals(Void.TYPE) && !m7425a(method)) {
                    Type[] genericParameterTypes = method.getGenericParameterTypes();
                    Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                    if (ValidateUtil.m7392a(genericParameterTypes)) {
                        iProvider = new DefaultProvider(cls, method);
                        methodArr = methods;
                        i = length;
                    } else {
                        ProviderWithInjectPars.ProviderInfo[] providerInfoArr = new ProviderWithInjectPars.ProviderInfo[genericParameterTypes.length];
                        int i5 = 0;
                        boolean z = false;
                        while (i5 < genericParameterTypes.length) {
                            Type type = genericParameterTypes[i5];
                            Annotation[] annotationArr = parameterAnnotations[i5];
                            Inject inject2 = null;
                            if (!ValidateUtil.m7392a(annotationArr)) {
                                int length2 = annotationArr.length;
                                methodArr2 = methods;
                                InjectComponent injectComponent2 = null;
                                int i6 = 0;
                                while (i6 < length2) {
                                    length = length;
                                    Annotation annotation = annotationArr[i6];
                                    if (annotation != null) {
                                        i3 = length2;
                                        if (annotation instanceof Inject) {
                                            inject2 = (Inject) annotation;
                                            i6++;
                                            length2 = i3;
                                        }
                                    } else {
                                        i3 = length2;
                                    }
                                    if (annotation != null && (annotation instanceof InjectComponent)) {
                                        injectComponent2 = (InjectComponent) annotation;
                                    }
                                    i6++;
                                    length2 = i3;
                                }
                                i2 = length;
                                inject = inject2;
                                injectComponent = injectComponent2;
                            } else {
                                methodArr2 = methods;
                                i2 = length;
                                inject = null;
                                injectComponent = null;
                            }
                            if (inject != null) {
                                providerInfo = new ProviderWithInjectPars.ProviderInfo(type, inject);
                            } else if (injectComponent != null) {
                                providerInfo = new ProviderWithInjectPars.ProviderInfo(type, injectComponent);
                            } else if (String.class.equals(type)) {
                                providerInfo = new ProviderWithInjectPars.ProviderInfo();
                                providerInfoArr[i5] = providerInfo;
                                i5++;
                                methods = methodArr2;
                                length = i2;
                            } else {
                                providerInfo = new ProviderWithInjectPars.ProviderInfo(type, new ProviderWithInjectPars.FakeInject(cls));
                            }
                            z = true;
                            providerInfoArr[i5] = providerInfo;
                            i5++;
                            methods = methodArr2;
                            length = i2;
                        }
                        methodArr = methods;
                        i = length;
                        iProvider = z ? new ProviderWithInjectPars(cls, method, providerInfoArr) : new StringArgsProvider(cls, method, genericParameterTypes.length);
                    }
                    iProvider.mo7404a(provide.singleton());
                    componentContainer3.m7429a(genericReturnType, iProvider);
                    i4++;
                    methods = methodArr;
                    length = i;
                }
                methodArr = methods;
                i = length;
                i4++;
                methods = methodArr;
                length = i;
            }
            f33973a.put(cls, componentContainer3);
            return componentContainer3;
        }
    }

    /* renamed from: a */
    public static ComponentContainer m7427a(Class cls) {
        Class b = ComponentBuilder.m7437b(cls);
        if (b == null) {
            return null;
        }
        ComponentContainer componentContainer = f33973a.get(b);
        return componentContainer == null ? m7424b(b) : componentContainer;
    }

    @DebugLog
    /* renamed from: a */
    public static Object m7426a(Class cls, String str, Object... objArr) {
        Method a;
        Object a2;
        ComponentContainer a3 = m7427a(cls);
        if (a3 == null || (a = a3.m7431a(str)) == null || (a2 = ComponentManager.m7435a(cls)) == null) {
            return null;
        }
        try {
            return a.invoke(a2, objArr);
        } catch (Throwable th) {
            LOG.m7409a("ComponentManager", "Component invoke :" + str + " error!", th);
            return null;
        }
    }

    @DebugLog
    /* renamed from: b */
    public static Object m7423b(Class cls, String str, Object... objArr) {
        IProvider b;
        Object a;
        ComponentContainer a2 = m7427a(cls);
        if (a2 == null || (b = a2.m7428b(str)) == null || (a = ComponentManager.m7435a(cls)) == null) {
            return null;
        }
        try {
            return b.mo7405a(a, objArr);
        } catch (Throwable th) {
            LOG.m7409a("ComponentManager", "Component providerValue :" + str + " get error!", th);
            return null;
        }
    }
}
