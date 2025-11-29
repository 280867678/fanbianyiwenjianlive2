package org.xutils.view;

import android.app.Activity;
import android.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashSet;
import org.xutils.C21620x;
import org.xutils.ViewInjector;
import org.xutils.common.util.LogUtil;
import org.xutils.view.annotation.ContentView;
import org.xutils.view.annotation.Event;
import org.xutils.view.annotation.ViewInject;

/* loaded from: classes3.dex */
public final class ViewInjectorImpl implements ViewInjector {

    /* renamed from: a */
    private static final HashSet<Class<?>> f67102a = new HashSet<>();

    /* renamed from: b */
    private static final Object f67103b;

    /* renamed from: c */
    private static volatile ViewInjectorImpl f67104c;

    static {
        f67102a.add(Object.class);
        f67102a.add(Activity.class);
        f67102a.add(Fragment.class);
        try {
            f67102a.add(Class.forName("android.support.v4.app.Fragment"));
            f67102a.add(Class.forName("android.support.v4.app.FragmentActivity"));
        } catch (Throwable unused) {
        }
        f67103b = new Object();
    }

    private ViewInjectorImpl() {
    }

    public static void registerInstance() {
        if (f67104c == null) {
            synchronized (f67103b) {
                if (f67104c == null) {
                    f67104c = new ViewInjectorImpl();
                }
            }
        }
        C21620x.Ext.setViewInjector(f67104c);
    }

    @Override // org.xutils.ViewInjector
    public void inject(View view) {
        m852a(view, view.getClass(), new C21618a(view));
    }

    @Override // org.xutils.ViewInjector
    public void inject(Activity activity) {
        int value;
        Class<?> cls = activity.getClass();
        try {
            ContentView a = m853a(cls);
            if (a != null && (value = a.value()) > 0) {
                cls.getMethod("setContentView", Integer.TYPE).invoke(activity, Integer.valueOf(value));
            }
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
        m852a(activity, cls, new C21618a(activity));
    }

    @Override // org.xutils.ViewInjector
    public void inject(Object obj, View view) {
        m852a(obj, obj.getClass(), new C21618a(view));
    }

    @Override // org.xutils.ViewInjector
    public View inject(Object obj, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        int value;
        Class<?> cls = obj.getClass();
        View view = null;
        try {
            ContentView a = m853a(cls);
            if (a != null && (value = a.value()) > 0) {
                view = layoutInflater.inflate(value, viewGroup, false);
            }
        } catch (Throwable th) {
            LogUtil.m973e(th.getMessage(), th);
        }
        m852a(obj, cls, new C21618a(view));
        return view;
    }

    /* renamed from: a */
    private static ContentView m853a(Class<?> cls) {
        if (cls == null || f67102a.contains(cls)) {
            return null;
        }
        ContentView contentView = (ContentView) cls.getAnnotation(ContentView.class);
        return contentView == null ? m853a(cls.getSuperclass()) : contentView;
    }

    /* renamed from: a */
    private static void m852a(Object obj, Class<?> cls, C21618a aVar) {
        Event event;
        ViewInject viewInject;
        if (!(cls == null || f67102a.contains(cls))) {
            m852a(obj, cls.getSuperclass(), aVar);
            Field[] declaredFields = cls.getDeclaredFields();
            if (declaredFields != null && declaredFields.length > 0) {
                for (Field field : declaredFields) {
                    Class<?> type = field.getType();
                    if (!Modifier.isStatic(field.getModifiers()) && !Modifier.isFinal(field.getModifiers()) && !type.isPrimitive() && !type.isArray() && (viewInject = (ViewInject) field.getAnnotation(ViewInject.class)) != null) {
                        try {
                            View a = aVar.m850a(viewInject.value(), viewInject.parentId());
                            if (a == null) {
                                throw new RuntimeException("Invalid @ViewInject for " + cls.getSimpleName() + "." + field.getName());
                                break;
                            }
                            field.setAccessible(true);
                            field.set(obj, a);
                        } catch (Throwable th) {
                            LogUtil.m973e(th.getMessage(), th);
                        }
                    }
                }
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            if (declaredMethods != null && declaredMethods.length > 0) {
                for (Method method : declaredMethods) {
                    if (!Modifier.isStatic(method.getModifiers()) && Modifier.isPrivate(method.getModifiers()) && (event = (Event) method.getAnnotation(Event.class)) != null) {
                        try {
                            int[] value = event.value();
                            int[] parentId = event.parentId();
                            int length = parentId == null ? 0 : parentId.length;
                            int i = 0;
                            while (i < value.length) {
                                int i2 = value[i];
                                if (i2 > 0) {
                                    C21619b bVar = new C21619b();
                                    bVar.f67107a = i2;
                                    bVar.f67108b = length > i ? parentId[i] : 0;
                                    method.setAccessible(true);
                                    EventListenerManager.m854a(aVar, bVar, event, obj, method);
                                }
                                i++;
                            }
                        } catch (Throwable th2) {
                            LogUtil.m973e(th2.getMessage(), th2);
                        }
                    }
                }
            }
        }
    }
}
