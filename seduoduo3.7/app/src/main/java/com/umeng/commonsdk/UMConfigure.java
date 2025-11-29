package com.umeng.commonsdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMLog;
import com.umeng.commonsdk.debug.UMLogCommon;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.stateless.UMSLEnvelopeBuild;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.EnvelopeManager;
import com.umeng.commonsdk.statistics.SdkVersion;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.utils.UMUtils;
import java.lang.reflect.Method;

/* loaded from: classes2.dex */
public class UMConfigure {

    /* renamed from: a */
    public static boolean f34295a;

    /* renamed from: b */
    public static UMLog f34296b = new UMLog();

    /* renamed from: c */
    public static boolean f34297c = false;

    /* renamed from: d */
    public static Object f34298d = new Object();

    /* renamed from: a */
    public static Class<?> m7134a(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }

    /* renamed from: b */
    public static void m7133b() {
        StringBuffer stringBuffer = new StringBuffer();
        if (m7134a("com.umeng.analytics.vismode.V") != null) {
            stringBuffer.append("v");
        } else if (m7134a("com.umeng.analytics.MobclickAgent") != null) {
            stringBuffer.append("a");
        }
        if (m7134a("com.umeng.visual.UMVisualAgent") != null) {
            stringBuffer.append("x");
        }
        if (m7134a("com.umeng.message.PushAgent") != null) {
            stringBuffer.append("p");
        }
        if (m7134a("com.umeng.socialize.UMShareAPI") != null) {
            stringBuffer.append("s");
        }
        if (m7134a("com.umeng.error.UMError") != null) {
            stringBuffer.append("e");
        }
        stringBuffer.append("i");
        if (!(SdkVersion.f34727a == 1 || m7134a("com.umeng.commonsdk.internal.UMOplus") == null)) {
            stringBuffer.append("o");
        }
        if (!TextUtils.isEmpty(stringBuffer)) {
            EnvelopeManager.f34736b = stringBuffer.toString();
            UMSLEnvelopeBuild.f34646b = stringBuffer.toString();
        }
    }

    /* renamed from: a */
    public static void m7135a(Class<?> cls, String str, String str2) {
        if (cls != null) {
            try {
                cls.getField(str).set(str, str2);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: a */
    public static void m7136a(Context context, String str, String str2, int i, String str3) {
        Method declaredMethod;
        Method declaredMethod2;
        Method declaredMethod3;
        Method declaredMethod4;
        Object invoke;
        Class<?> cls;
        Method declaredMethod5;
        Method declaredMethod6;
        try {
            try {
                if (f34295a) {
                    Log.i("UMConfigure", "common version is 2.1.0");
                    Log.i("UMConfigure", "common type is " + SdkVersion.f34727a);
                }
                if (context != null) {
                    Context applicationContext = context.getApplicationContext();
                    if (UMUtils.m6316i(applicationContext)) {
                        FieldManager.m7131a().m7130a(applicationContext);
                    }
                    if (f34295a) {
                        String d = UMUtils.m6323d(applicationContext);
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(d) && !str.equals(d)) {
                            UMLog.m7116a("请注意：您init接口中设置的AppKey是@，manifest中设置的AppKey是#，init接口设置的AppKey会覆盖manifest中设置的AppKey", 3, "", new String[]{"@", "#"}, new String[]{str, d});
                        }
                    }
                    if (TextUtils.isEmpty(str)) {
                        str = UMUtils.m6323d(applicationContext);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        str2 = UMUtils.m6319f(applicationContext);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        str2 = "Unknown";
                    }
                    UMUtils.m6322d(applicationContext, str2);
                    if (f34295a) {
                        Log.i("UMConfigure", "channel is " + str2);
                    }
                    if (UMUtils.m6316i(applicationContext)) {
                        m7133b();
                    }
                    try {
                        Class<?> cls2 = Class.forName("com.umeng.analytics.MobclickAgent");
                        if (cls2 != null) {
                            Method declaredMethod7 = cls2.getDeclaredMethod("init", Context.class);
                            if (declaredMethod7 != null) {
                                declaredMethod7.setAccessible(true);
                                declaredMethod7.invoke(cls2, applicationContext);
                                if (f34295a) {
                                    UMLog.m7111b("统计SDK初始化成功", 2, "");
                                }
                            }
                            if (!(Class.forName("com.umeng.analytics.game.UMGameAgent") == null || (declaredMethod6 = cls2.getDeclaredMethod("setGameScenarioType", Context.class)) == null)) {
                                declaredMethod6.setAccessible(true);
                                declaredMethod6.invoke(cls2, applicationContext);
                            }
                        }
                        if (!(EnvelopeManager.f34736b.indexOf("e") < 0 || (cls = Class.forName("com.umeng.analytics.MobclickAgent")) == null || (declaredMethod5 = cls.getDeclaredMethod("disableExceptionCatch", new Class[0])) == null)) {
                            declaredMethod5.setAccessible(true);
                            declaredMethod5.invoke(cls, new Object[0]);
                        }
                    } catch (Throwable unused) {
                    }
                    try {
                        Class<?> cls3 = Class.forName("com.umeng.message.MessageSharedPrefs");
                        if (!(cls3 == null || (declaredMethod4 = cls3.getDeclaredMethod("getInstance", Context.class)) == null || (invoke = declaredMethod4.invoke(cls3, applicationContext)) == null)) {
                            Method declaredMethod8 = cls3.getDeclaredMethod("setMessageAppKey", String.class);
                            if (declaredMethod8 != null) {
                                declaredMethod8.setAccessible(true);
                                declaredMethod8.invoke(invoke, str);
                                if (f34295a) {
                                    UMLog uMLog = f34296b;
                                    UMLog.m7111b("PUSH AppKey设置成功", 2, "");
                                }
                            }
                            Method declaredMethod9 = cls3.getDeclaredMethod("setMessageChannel", String.class);
                            if (declaredMethod9 != null) {
                                declaredMethod9.setAccessible(true);
                                declaredMethod9.invoke(invoke, str2);
                                if (f34295a) {
                                    UMLog uMLog2 = f34296b;
                                    UMLog.m7111b("PUSH Channel设置成功", 2, "");
                                }
                            }
                            if (TextUtils.isEmpty(str3)) {
                                boolean z = f34295a;
                            } else {
                                if (f34295a) {
                                    Log.i("UMConfigure", "push secret is " + str3);
                                }
                                Method declaredMethod10 = cls3.getDeclaredMethod("setMessageAppSecret", String.class);
                                if (declaredMethod10 != null) {
                                    declaredMethod10.setAccessible(true);
                                    declaredMethod10.invoke(invoke, str3);
                                    if (f34295a) {
                                        UMLog uMLog3 = f34296b;
                                        UMLog.m7111b("PUSH Secret设置成功", 2, "");
                                    }
                                }
                            }
                        }
                    } catch (Exception unused2) {
                    }
                    try {
                        Class<?> a = m7134a("com.umeng.socialize.UMShareAPI");
                        m7135a(a, "APPKEY", str);
                        if (!(a == null || (declaredMethod3 = a.getDeclaredMethod("init", Context.class, String.class)) == null)) {
                            declaredMethod3.setAccessible(true);
                            declaredMethod3.invoke(a, applicationContext, str);
                            if (f34295a) {
                                UMLog.m7111b("Share AppKey设置成功", 2, "");
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                    if (!TextUtils.isEmpty(str)) {
                        UMUtils.m6324c(applicationContext, str);
                        String h = UMUtils.m6317h(applicationContext);
                        if (!TextUtils.isEmpty(str) && !str.equals(h)) {
                            if (!TextUtils.isEmpty(h) && f34295a) {
                                UMLog.m7111b("AppKey改变!!!", 2, "");
                            }
                            UMUtils.m6320e(applicationContext, str);
                        }
                        if (f34295a) {
                            Log.i("UMConfigure", "current appkey is " + str + ", last appkey is " + h);
                        }
                        AnalyticsConstants.m6711a(i);
                        try {
                            Class<?> cls4 = Class.forName("com.umeng.error.UMError");
                            if (!(cls4 == null || (declaredMethod2 = cls4.getDeclaredMethod("init", Context.class)) == null)) {
                                declaredMethod2.setAccessible(true);
                                declaredMethod2.invoke(cls4, applicationContext);
                                if (f34295a) {
                                    UMLog.m7111b("错误分析SDK初始化成功", 2, "");
                                }
                            }
                        } catch (Throwable unused4) {
                        }
                        if (UMUtils.m6316i(applicationContext)) {
                            if (SdkVersion.f34727a != 1) {
                                try {
                                    Class<?> cls5 = Class.forName("com.umeng.commonsdk.UMConfigureImpl");
                                    if (!(cls5 == null || (declaredMethod = cls5.getDeclaredMethod("init", Context.class)) == null)) {
                                        declaredMethod.setAccessible(true);
                                        declaredMethod.invoke(cls5, applicationContext);
                                    }
                                } catch (Throwable unused5) {
                                }
                            } else {
                                UMConfigureInternation.m7132a(applicationContext);
                            }
                        }
                        try {
                            Method method = Class.forName("com.umeng.visual.UMVisualAgent").getMethod("init", Context.class, String.class);
                            if (!TextUtils.isEmpty(str)) {
                                method.invoke(null, context, str);
                            } else if (AnalyticsConstants.f34725d) {
                                MLog.m6627b("initDebugSDK appkey  is null");
                            }
                        } catch (ClassNotFoundException unused6) {
                            Class.forName("com.umeng.analytics.vismode.event.VisualHelper").getMethod("init", Context.class).invoke(null, context);
                        } catch (Throwable unused7) {
                        }
                        UMGlobalContext.C5044a aVar = new UMGlobalContext.C5044a();
                        aVar.f34634a = applicationContext;
                        aVar.f34635b = i;
                        aVar.f34636c = str3;
                        aVar.f34637d = str;
                        aVar.f34638e = str2;
                        aVar.f34639f = EnvelopeManager.f34736b;
                        aVar.f34640g = false;
                        aVar.f34641h = UMFrUtils.m7088b(applicationContext);
                        aVar.f34642i = UMUtils.m6327b(applicationContext);
                        aVar.f34643j = UMUtils.m6316i(applicationContext);
                        UMGlobalContext.m6795a(aVar);
                        synchronized (f34298d) {
                            f34297c = true;
                        }
                    } else if (f34295a) {
                        UMLog.m7117a(UMLogCommon.f34412c, 0, "\\|");
                    }
                } else if (f34295a) {
                    Log.e("UMConfigure", "context is null !!!");
                }
            } catch (Exception e) {
                if (f34295a) {
                    Log.e("UMConfigure", "init e is " + e);
                }
            }
        } catch (Throwable th) {
            if (f34295a) {
                Log.e("UMConfigure", "init e is " + th);
            }
        }
    }

    /* renamed from: a */
    public static boolean m7137a() {
        return f34295a;
    }
}
