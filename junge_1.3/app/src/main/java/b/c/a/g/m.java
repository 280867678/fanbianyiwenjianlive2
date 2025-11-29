package b.c.a.g;

import android.util.Log;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;

/* loaded from: classes.dex */
public class m extends c.a.a.a {

    /* renamed from: b  reason: collision with root package name */
    public Class f2661b = null;

    /* renamed from: c  reason: collision with root package name */
    public Class f2662c = null;

    /* renamed from: d  reason: collision with root package name */
    public Class f2663d = null;

    /* renamed from: e  reason: collision with root package name */
    public HashMap<String, Boolean> f2664e = new HashMap<>();

    /* loaded from: classes.dex */
    public class a extends XC_MethodHook {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ ClassLoader f2665b;

        public a(ClassLoader classLoader) {
            this.f2665b = classLoader;
        }

        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            if (m.this.f2661b == null) {
                for (StackTraceElement stackTraceElement : new Throwable().getStackTrace()) {
                    try {
                        String className = stackTraceElement.getClassName();
                        if (!m.this.f2664e.containsKey(className) || !m.this.f2664e.get(className).booleanValue()) {
                            m.this.f2664e.put(className, Boolean.TRUE);
                            Class<?> loadClass = this.f2665b.loadClass(className);
                            Field[] declaredFields = loadClass.getDeclaredFields();
                            if (!loadClass.getSuperclass().getName().equals("java.lang.Object")) {
                                int i = 0;
                                int i2 = 0;
                                int i3 = 0;
                                int i4 = 0;
                                int i5 = 0;
                                for (Field field : declaredFields) {
                                    String name = field.getType().getName();
                                    boolean isStatic = Modifier.isStatic(field.getModifiers());
                                    boolean isFinal = Modifier.isFinal(field.getModifiers());
                                    if (name.equals("java.util.List") && !isStatic && isFinal) {
                                        i2++;
                                    }
                                    if (name.equals("java.net.Socket") && !isStatic && !isFinal) {
                                        i3++;
                                    }
                                    if (name.equals("boolean") && !isStatic && !isFinal) {
                                        i4++;
                                    }
                                    if (name.equals("long") && !isStatic && !isFinal) {
                                        i5++;
                                    }
                                    if (name.equals("int") && !isStatic && !isFinal) {
                                        i++;
                                    }
                                }
                                if (i == 4 && i2 == 1 && i3 == 2 && i4 == 1 && i5 == 1) {
                                    m mVar = m.this;
                                    mVar.f2662c = loadClass;
                                    mVar.e();
                                    break;
                                }
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            m.super.beforeHookedMethod(methodHookParam);
        }
    }

    public void d() {
        Method[] declaredMethods;
        StringBuilder i = b.a.a.a.a.i("找到CertificatePinner类");
        i.append(this.f2661b.getName());
        Log.d("JustTrustMePlush", i.toString());
        Method method = null;
        for (Method method2 : this.f2661b.getDeclaredMethods()) {
            if (method2.getReturnType().getName().equals("void")) {
                Class<?>[] parameterTypes = method2.getParameterTypes();
                if (parameterTypes.length == 2 && parameterTypes[0].getName().equals("java.lang.String") && parameterTypes[1].getName().equals("java.util.List")) {
                    method = method2;
                }
            }
        }
        if (method != null) {
            XposedBridge.hookMethod(method, new p(this));
        }
    }

    public void e() {
        StringBuilder i = b.a.a.a.a.i("找到RealConnection类");
        i.append(this.f2662c.getName());
        Log.d("JustTrustMePlush", i.toString());
        Constructor<?>[] declaredConstructors = this.f2662c.getDeclaredConstructors();
        if (declaredConstructors.length == 1) {
            Class<?>[] parameterTypes = declaredConstructors[0].getParameterTypes();
            if (parameterTypes.length == 2) {
                Class<?> cls = parameterTypes[1];
                StringBuilder i2 = b.a.a.a.a.i("找到Route类");
                i2.append(cls.getName());
                Log.d("JustTrustMePlush", i2.toString());
                Constructor<?>[] declaredConstructors2 = cls.getDeclaredConstructors();
                if (declaredConstructors2.length == 1) {
                    Class<?>[] parameterTypes2 = declaredConstructors2[0].getParameterTypes();
                    if (parameterTypes2.length == 3) {
                        Class<?> cls2 = parameterTypes2[0];
                        StringBuilder i3 = b.a.a.a.a.i("找到Address类");
                        i3.append(cls2.getName());
                        Log.d("JustTrustMePlush", i3.toString());
                        Constructor<?>[] declaredConstructors3 = cls2.getDeclaredConstructors();
                        if (declaredConstructors3.length == 1) {
                            Class<?>[] parameterTypes3 = declaredConstructors3[0].getParameterTypes();
                            if (parameterTypes3.length == 12) {
                                this.f2661b = parameterTypes3[6];
                                d();
                            }
                            XposedBridge.hookAllConstructors(cls2, new n(this));
                        }
                    }
                }
            }
        }
        d();
    }

    @Override // c.a.a.a
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        ClassLoader classLoader = loadPackageParam.classLoader;
        try {
            XposedBridge.hookAllMethods(classLoader.loadClass("com.android.org.conscrypt.OpenSSLSocketFactoryImpl"), "createSocket", new a(classLoader));
        } catch (Exception unused) {
        }
        super.handleLoadPackage(loadPackageParam);
        a(classLoader);
        b(classLoader);
        c(classLoader);
    }
}
