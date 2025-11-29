package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.one.cucumber.constants.C8899c;
import com.umeng.commonsdk.p406a.C15963a;
import com.umeng.commonsdk.proguard.C16041ao;
import com.umeng.commonsdk.stateless.C16093a;
import com.umeng.commonsdk.stateless.C16101c;
import com.umeng.commonsdk.statistics.C16111a;
import com.umeng.commonsdk.statistics.C16177d;
import com.umeng.commonsdk.statistics.C16181e;
import com.umeng.commonsdk.statistics.C16184g;
import com.umeng.commonsdk.statistics.p407a.C16113b;
import com.umeng.commonsdk.statistics.p407a.C16115d;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: com.umeng.commonsdk.b */
/* loaded from: classes3.dex */
public class C15964b {

    /* renamed from: a */
    public static final int f49546a = 1;

    /* renamed from: b */
    public static final int f49547b = 2;

    /* renamed from: c */
    private static final String f49548c = "UMConfigure";

    /* renamed from: d */
    private static boolean f49549d = false;

    /* renamed from: e */
    private static final String f49550e = "setAppkey";

    /* renamed from: f */
    private static final String f49551f = "setChannel";

    /* renamed from: g */
    private static final String f49552g = "setMessageChannel";

    /* renamed from: h */
    private static final String f49553h = "setSecret";

    /* renamed from: i */
    private static final String f49554i = "setDebugMode";

    /* renamed from: j */
    private static final String f49555j = "APPKEY";

    /* renamed from: k */
    private static final String f49556k = "LOG";

    /* renamed from: l */
    private static final String f49557l = "native";

    /* renamed from: m */
    private static final String f49558m = "Cocos2d-x";

    /* renamed from: n */
    private static final String f49559n = "Cocos2d-x_lua";

    /* renamed from: o */
    private static final String f49560o = "Unity";

    /* renamed from: p */
    private static final String f49561p = "react-native";

    /* renamed from: q */
    private static final String f49562q = "phonegap";

    /* renamed from: r */
    private static final String f49563r = "weex";

    /* renamed from: s */
    private static final String f49564s = "hybrid";

    /* renamed from: a */
    private static Class<?> m24700a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: a */
    private Object m24704a(Class<?> cls) {
        if (cls != null) {
            try {
                return cls.newInstance();
            } catch (IllegalAccessException | InstantiationException unused) {
            }
        }
        return null;
    }

    /* renamed from: b */
    private static Object m24694b(Class<?> cls) {
        Constructor<?> constructor;
        if (cls == null) {
            return null;
        }
        try {
            constructor = cls.getDeclaredConstructor(new Class[0]);
        } catch (NoSuchMethodException unused) {
            constructor = null;
        }
        if (constructor == null) {
            return null;
        }
        constructor.setAccessible(true);
        try {
            return constructor.newInstance(new Object[0]);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException unused2) {
            return null;
        }
    }

    /* renamed from: a */
    private static Method m24701a(Class<?> cls, String str, Class<?>[] clsArr) {
        Method method = null;
        if (cls != null) {
            try {
                method = cls.getDeclaredMethod(str, clsArr);
            } catch (NoSuchMethodException unused) {
            }
            if (method != null) {
                method.setAccessible(true);
            }
        }
        return method;
    }

    /* renamed from: a */
    private static void m24698a(Method method, Object obj, Object[] objArr) {
        if (method != null && obj != null) {
            try {
                method.invoke(obj, objArr);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m24697a(Method method, Object[] objArr) {
        if (method != null) {
            try {
                method.invoke(null, objArr);
            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m24703a(Class<?> cls, String str, String str2) {
        if (cls != null) {
            try {
                cls.getField(str).set(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m24702a(Class<?> cls, String str, boolean z) {
        if (cls != null) {
            try {
                cls.getField(str).set(str, Boolean.valueOf(z));
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    private static void m24709a() {
        StringBuffer stringBuffer = new StringBuffer();
        if (m24700a("com.umeng.analytics.vismode.V") != null) {
            stringBuffer.append("v");
        } else if (m24700a("com.umeng.analytics.MobclickAgent") != null) {
            stringBuffer.append("a");
        }
        if (m24700a("com.umeng.visual.UMVisualAgent") != null) {
            stringBuffer.append("x");
        }
        if (m24700a("com.umeng.message.PushAgent") != null) {
            stringBuffer.append("p");
        }
        if (m24700a("com.umeng.socialize.UMShareAPI") != null) {
            stringBuffer.append(C16041ao.f49863ap);
        }
        if (m24700a("com.umeng.error.UMError") != null) {
            stringBuffer.append(C8899c.C8901b.f28960e);
        }
        stringBuffer.append("i");
        if (!(C16184g.f50387b == 1 || m24700a("com.umeng.commonsdk.internal.UMOplus") == null)) {
            stringBuffer.append("o");
        }
        if (!TextUtils.isEmpty(stringBuffer)) {
            C16181e.f50358a = stringBuffer.toString();
            C16093a.f50028b = stringBuffer.toString();
        }
    }

    /* renamed from: a */
    public static void m24706a(Context context, int i, String str) {
        m24705a(context, null, null, i, str);
    }

    /* renamed from: a */
    public static void m24705a(Context context, String str, String str2, int i, String str3) {
        Method declaredMethod;
        Method declaredMethod2;
        Method declaredMethod3;
        Method declaredMethod4;
        Method declaredMethod5;
        Method declaredMethod6;
        Object invoke;
        Method declaredMethod7;
        Method declaredMethod8;
        Object invoke2;
        Method declaredMethod9;
        try {
            try {
                if (f49549d) {
                    Log.i(f49548c, "common version is 1.4.1");
                    Log.i(f49548c, "common type is " + C16184g.f50387b);
                }
                if (context != null) {
                    Context applicationContext = context.getApplicationContext();
                    String w = TextUtils.isEmpty(str) ? C15963a.m24713w(applicationContext) : str;
                    String x = TextUtils.isEmpty(str2) ? C15963a.m24712x(applicationContext) : str2;
                    if (TextUtils.isEmpty(x)) {
                        x = "Unknown";
                    }
                    C15963a.m24738c(applicationContext, x);
                    if (f49549d) {
                        Log.i(f49548c, "channel is " + x);
                    }
                    m24709a();
                    try {
                        Class<?> cls = Class.forName("com.umeng.message.PushAgent");
                        if (!(cls == null || (declaredMethod8 = cls.getDeclaredMethod("getInstance", Context.class)) == null || (invoke2 = declaredMethod8.invoke(cls, applicationContext)) == null || (declaredMethod9 = cls.getDeclaredMethod(f49550e, String.class)) == null)) {
                            declaredMethod9.setAccessible(true);
                            declaredMethod9.invoke(invoke2, w);
                            if (f49549d) {
                                Log.i(f49548c, "---->>>> init Push app key is OK ~~");
                            }
                        }
                    } catch (Exception unused) {
                    }
                    try {
                        Class<?> cls2 = Class.forName("com.umeng.message.PushAgent");
                        if (!(cls2 == null || (declaredMethod6 = cls2.getDeclaredMethod("getInstance", Context.class)) == null || (invoke = declaredMethod6.invoke(cls2, applicationContext)) == null || (declaredMethod7 = cls2.getDeclaredMethod(f49552g, String.class)) == null)) {
                            declaredMethod7.setAccessible(true);
                            declaredMethod7.invoke(invoke, x);
                            if (f49549d) {
                                Log.i(f49548c, "---->>>> init Push channel is OK ~~");
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    try {
                        Class<?> a = m24700a("com.umeng.socialize.UMShareAPI");
                        m24703a(a, f49555j, w);
                        if (!(a == null || (declaredMethod5 = a.getDeclaredMethod("init", Context.class, String.class)) == null)) {
                            declaredMethod5.setAccessible(true);
                            declaredMethod5.invoke(a, applicationContext, w);
                            if (f49549d) {
                                Log.i(f49548c, "---->>>> init share appkey is OK ~~");
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                    if (!TextUtils.isEmpty(w)) {
                        C15963a.m24745b(applicationContext, w);
                        String a2 = C15963a.m24755a(applicationContext);
                        if (!TextUtils.isEmpty(w) && !w.equals(a2)) {
                            if (!TextUtils.isEmpty(a2) && f49549d) {
                                Log.i(f49548c, "appkey is change !!!");
                            }
                            C15963a.m24754a(applicationContext, w);
                        }
                        if (f49549d) {
                            Log.i(f49548c, "current appkey is " + w + ", last appkey is " + a2);
                        }
                        C16111a.m24048a(i);
                        if (TextUtils.isEmpty(str3)) {
                            boolean z = f49549d;
                        } else {
                            if (f49549d) {
                                Log.i(f49548c, "push secret is " + str3);
                            }
                            try {
                                Class<?> cls3 = Class.forName("com.umeng.message.PushAgent");
                                if (!(cls3 == null || (declaredMethod3 = cls3.getDeclaredMethod("getInstance", Context.class)) == null)) {
                                    declaredMethod3.setAccessible(true);
                                    Object invoke3 = declaredMethod3.invoke(cls3, applicationContext);
                                    if (!(invoke3 == null || (declaredMethod4 = cls3.getDeclaredMethod(f49553h, String.class)) == null)) {
                                        declaredMethod4.setAccessible(true);
                                        declaredMethod4.invoke(invoke3, str3);
                                        if (f49549d) {
                                            Log.i(f49548c, "---->>>> init push secret is OK ~~");
                                        }
                                    }
                                }
                            } catch (Throwable unused4) {
                            }
                        }
                        try {
                            Class<?> cls4 = Class.forName("com.umeng.error.UMError");
                            if (!(cls4 == null || (declaredMethod2 = cls4.getDeclaredMethod("init", Context.class)) == null)) {
                                declaredMethod2.setAccessible(true);
                                declaredMethod2.invoke(cls4, applicationContext);
                                if (f49549d) {
                                    Log.i(f49548c, "---->>>> init um e is ok ~~");
                                }
                            }
                        } catch (Throwable unused5) {
                        }
                        if (C16184g.f50387b != 1) {
                            try {
                                Class<?> cls5 = Class.forName("com.umeng.commonsdk.c");
                                if (!(cls5 == null || (declaredMethod = cls5.getDeclaredMethod("init", Context.class)) == null)) {
                                    declaredMethod.setAccessible(true);
                                    declaredMethod.invoke(cls5, applicationContext);
                                }
                            } catch (Throwable unused6) {
                            }
                        } else {
                            C15968d.m24688a(applicationContext);
                        }
                        try {
                            Method method = Class.forName("com.umeng.visual.UMVisualAgent").getMethod("init", Context.class, String.class);
                            if (!TextUtils.isEmpty(w)) {
                                method.invoke(null, context, w);
                            } else if (C16111a.f50125f) {
                                C16115d.m23949e("initDebugSDK appkey  is null");
                            }
                        } catch (ClassNotFoundException unused7) {
                            Class.forName("com.umeng.analytics.vismode.event.VisualHelper").getMethod("init", Context.class).invoke(null, context);
                        } catch (Throwable unused8) {
                        }
                    } else if (f49549d) {
                        Log.e(f49548c, "appkey is null !!!");
                    }
                } else if (f49549d) {
                    Log.e(f49548c, "context is null !!!");
                }
            } catch (Exception e) {
                if (f49549d) {
                    Log.e(f49548c, "init e is " + e);
                }
            }
        } catch (Throwable th) {
            if (f49549d) {
                Log.e(f49548c, "init e is " + th);
            }
        }
    }

    /* renamed from: a */
    public static void m24696a(boolean z) {
        try {
            f49549d = z;
            C16115d.f50140a = z;
            Class<?> a = m24700a("com.umeng.message.PushAgent");
            m24698a(m24701a(a, f49554i, new Class[]{Boolean.TYPE}), m24694b(a), new Object[]{Boolean.valueOf(z)});
            m24702a(m24700a("com.umeng.socialize.Config"), "DEBUG", z);
        } catch (Exception e) {
            if (f49549d) {
                Log.e(f49548c, "set log enabled e is " + e);
            }
        } catch (Throwable th) {
            if (f49549d) {
                Log.e(f49548c, "set log enabled e is " + th);
            }
        }
    }

    /* renamed from: b */
    public static void m24693b(boolean z) {
        C16181e.m23735a(z);
        C16093a.m24159a(z);
    }

    /* renamed from: a */
    public static String m24707a(Context context) {
        if (context != null) {
            return C15963a.m24715u(context.getApplicationContext());
        }
        return null;
    }

    /* renamed from: a */
    private static void m24708a(long j) {
        C16177d.f50319c = ((int) j) * 1000;
    }

    /* renamed from: c */
    private static void m24692c(boolean z) {
        C16111a.f50123d = z;
    }

    /* renamed from: a */
    private static void m24699a(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (str.equals(f49557l)) {
                C16101c.f50076a = f49557l;
                C16177d.f50317a = f49557l;
            } else if (str.equals(f49558m)) {
                C16101c.f50076a = f49558m;
                C16177d.f50317a = f49558m;
            } else if (str.equals(f49559n)) {
                C16101c.f50076a = f49559n;
                C16177d.f50317a = f49559n;
            } else if (str.equals(f49560o)) {
                C16101c.f50076a = f49560o;
                C16177d.f50317a = f49560o;
            } else if (str.equals(f49561p)) {
                C16101c.f50076a = f49561p;
                C16177d.f50317a = f49561p;
            } else if (str.equals(f49562q)) {
                C16101c.f50076a = f49562q;
                C16177d.f50317a = f49562q;
            } else if (str.equals(f49563r)) {
                C16101c.f50076a = f49563r;
                C16177d.f50317a = f49563r;
            } else if (str.equals(f49564s)) {
                C16101c.f50076a = f49564s;
                C16177d.f50317a = f49564s;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            C16101c.f50077b = str2;
            C16177d.f50318b = str2;
        }
    }

    /* renamed from: b */
    public static String[] m24695b(Context context) {
        String[] strArr = new String[2];
        if (context != null) {
            try {
                strArr[0] = C16113b.m24036A(context);
                strArr[1] = C16113b.m23993s(context);
            } catch (Exception unused) {
            }
        }
        return strArr;
    }
}
