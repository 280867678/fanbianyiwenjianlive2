package cn.jiguang.p114dy;

import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p091ax.C0993a;
import cn.jiguang.p091ax.C0994b;
import cn.jiguang.p091ax.C0995c;
import cn.jiguang.p092ay.C0997a;
import cn.jiguang.p092ay.C0999c;
import cn.jiguang.p093az.C1001b;
import cn.jiguang.p095ba.C1022g;
import cn.jiguang.p095ba.C1024i;
import java.io.File;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: cn.jiguang.dy.b */
/* loaded from: classes.dex */
public class C1173b {

    /* renamed from: a */
    private static volatile C1173b f6082a;

    /* renamed from: b */
    private static Map<Integer, String> f6083b = new ConcurrentHashMap();

    /* renamed from: cn.jiguang.dy.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC1174a {
        /* renamed from: a */
        boolean m19564a(File file);
    }

    private C1173b() {
    }

    /* renamed from: a */
    public static C1173b m19574a() {
        if (f6082a == null) {
            synchronized (C1173b.class) {
                if (f6082a == null) {
                    f6082a = new C1173b();
                }
            }
        }
        return f6082a;
    }

    /* renamed from: a */
    public static Object m19572a(Context context, int i, int i2, Object obj) {
        int i3;
        Throwable th;
        int a;
        String str;
        int i4;
        String str2;
        Throwable th2;
        try {
            a = C0995c.m20580a().m20579a(context, i);
        } catch (Throwable th3) {
            th = th3;
            i3 = -1;
        }
        try {
            C1001b.m20547b("JDB", "context:" + context + ",pluginId:" + i + ",type:" + i2 + ",o:" + obj);
            String a2 = C1024i.m20430a("K9Ow/j0uADRPpP0ZrnpQ3A==");
            switch (i2) {
                case 0:
                case 1:
                    Map<String, String> b = m19566b(context, i);
                    if (b != null && !b.isEmpty()) {
                        String str3 = b.get("p");
                        String str4 = b.get("o");
                        String str5 = b.get("l");
                        if (i2 == 0) {
                            str = str3;
                            i4 = 0;
                            C1175c.m19563a().m19561a(context, i, a, C0997a.f5460e, 0, null);
                        } else {
                            str = str3;
                            i4 = 0;
                        }
                        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
                            String a3 = C1024i.m20430a("Vd1zcNfZVmpqw+2NKX98sOf8ivTVMeqdIaqCpaA/CRg=");
                            Object invoke = Context.class.getMethod(C1024i.m20430a("STVo4dDOk4G2wtqJZNmnGg=="), new Class[i4]).invoke(context, new Object[i4]);
                            if (i2 == 0) {
                                Class<?> cls = Class.forName(C1024i.m20430a("Zaqi7qnhpEu8dzobKmLDqlzxa1KuKDP47tarZAn48u8="));
                                Class<?>[] clsArr = new Class[4];
                                clsArr[i4] = String.class;
                                clsArr[1] = String.class;
                                clsArr[2] = String.class;
                                clsArr[3] = Class.forName(a3);
                                Constructor<?> constructor = cls.getConstructor(clsArr);
                                Object[] objArr = new Object[4];
                                objArr[i4] = str;
                                objArr[1] = str4;
                                objArr[2] = str5;
                                objArr[3] = invoke;
                                Object newInstance = constructor.newInstance(objArr);
                                if (newInstance == null) {
                                    C1175c.m19563a().m19561a(context, i, a, C0997a.f5460e, 2, "create DexClassLoader failed");
                                }
                                return newInstance;
                            }
                            String a4 = C0993a.m20592a(i, 3);
                            C1001b.m20547b("JDB", "diy c l:" + a4);
                            Class<?> cls2 = obj.getClass();
                            Class<?>[] clsArr2 = new Class[1];
                            clsArr2[i4] = String.class;
                            Method method = cls2.getMethod(a2, clsArr2);
                            Object[] objArr2 = new Object[1];
                            objArr2[i4] = a4;
                            Class<?>[] clsArr3 = new Class[4];
                            clsArr3[i4] = String.class;
                            clsArr3[1] = String.class;
                            clsArr3[2] = String.class;
                            clsArr3[3] = Class.forName(a3);
                            Constructor constructor2 = ((Class) method.invoke(obj, objArr2)).getConstructor(clsArr3);
                            Object[] objArr3 = new Object[4];
                            objArr3[i4] = str;
                            objArr3[1] = str4;
                            objArr3[2] = str5;
                            objArr3[3] = invoke;
                            Object newInstance2 = constructor2.newInstance(objArr3);
                            try {
                                if (!TextUtils.isEmpty(str)) {
                                    if (f6083b.containsKey(Integer.valueOf(i))) {
                                        f6083b.remove(Integer.valueOf(i));
                                    }
                                    File file = new File(str);
                                    if (file.exists()) {
                                        file.delete();
                                        C1001b.m20547b("JDB", "d d file success:" + file.getAbsolutePath());
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                            C1175c.m19563a().m19561a(context, i, a, C0997a.f5460e, 1, null);
                            return newInstance2;
                        }
                        C1175c.m19563a().m19561a(context, i, a, C0997a.f5460e, 2, "parameter empty");
                        return null;
                    }
                    return null;
                case 2:
                    String a5 = C0993a.m20592a(i, 0);
                    String a6 = C0993a.m20592a(i, 1);
                    String a7 = C0993a.m20592a(i, 2);
                    C1001b.m20547b("JDB", "impClass:" + a5 + ",forClass:" + a6 + ",forField:" + a7);
                    try {
                        Object newInstance3 = ((Class) obj.getClass().getMethod(a2, String.class).invoke(obj, a5)).newInstance();
                        Class<?> cls3 = Class.forName(a6);
                        Field declaredField = cls3.getDeclaredField(a7);
                        declaredField.setAccessible(true);
                        declaredField.set(cls3, newInstance3);
                        str2 = a6;
                        try {
                            C1175c.m19563a().m19561a(context, i, a, C0997a.f5456a, 1, null);
                            return null;
                        } catch (Throwable th4) {
                            th2 = th4;
                            C1001b.m20544e("JDB", "d e:" + th2);
                            C1175c a8 = C1175c.m19563a();
                            C0997a aVar = C0997a.f5456a;
                            a8.m19561a(context, i, a, aVar, 2, "15 load impClass:" + a5 + ",forClass:" + str2 + ",forField:" + a7 + ", error :" + th2.getMessage());
                            return null;
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        str2 = a6;
                    }
                default:
                    return null;
            }
        } catch (Throwable th6) {
            th = th6;
            i3 = a;
            C1001b.m20544e("JDB", "d failed");
            C1175c a9 = C1175c.m19563a();
            C0997a aVar2 = C0997a.f5456a;
            a9.m19561a(context, i, i3, aVar2, 2, "16 load failed , error :" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public static String m19569a(Context context, C0999c cVar) {
        String absolutePath = C0994b.m20581c(context, cVar.f5497s, cVar.f5491m, cVar.f5493o).getAbsolutePath();
        C1001b.m20547b("JDB", "o:" + absolutePath);
        return absolutePath;
    }

    /* renamed from: a */
    public static String m19567a(Context context, C0999c cVar, boolean z) {
        String str;
        File a = C0993a.m20588a(context, cVar, true);
        if (a != null) {
            str = a.getAbsolutePath();
            C1001b.m20547b("JDB", "p:" + str);
            if (z) {
                C1175c.m19563a().m19561a(context, cVar.f5491m, cVar.f5493o, C0997a.f5458c, 1, null);
            }
        } else {
            if (z) {
                C1175c.m19563a().m19561a(context, cVar.f5491m, cVar.f5493o, C0997a.f5458c, 2, "Plugin file validate check failed");
            }
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                if (f6083b.get(Integer.valueOf(cVar.f5491m)) != null) {
                    String str2 = f6083b.get(Integer.valueOf(cVar.f5491m));
                    if (new File(str2).exists()) {
                        return str2;
                    }
                }
            } catch (Throwable unused) {
            }
            C1175c.m19563a().m19561a(context, cVar.f5491m, cVar.f5493o, C0997a.f5459d, 0, null);
            File a2 = C0994b.m20586a(context, new File(str), cVar.f5491m, cVar.f5493o);
            if (a2 == null || !a2.exists()) {
                C1001b.m20547b("JDB", "d failed,clear p");
                C0993a.m20589a(context, cVar);
                str = "";
            } else {
                String absolutePath = a2.getAbsolutePath();
                try {
                    f6083b.put(Integer.valueOf(cVar.f5491m), absolutePath);
                    if (z) {
                        C1175c.m19563a().m19561a(context, cVar.f5491m, cVar.f5493o, C0997a.f5459d, 1, null);
                    }
                } catch (Throwable th) {
                    if (z) {
                        C1175c a3 = C1175c.m19563a();
                        int i = cVar.f5491m;
                        int i2 = cVar.f5493o;
                        C0997a aVar = C0997a.f5459d;
                        a3.m19561a(context, i, i2, aVar, 2, "11 add pluginCache error:" + th.getMessage());
                    }
                }
                str = absolutePath;
            }
        }
        C1001b.m20547b("JDB", "end p:" + str);
        return str;
    }

    /* renamed from: a */
    private static boolean m19568a(Context context, C0999c cVar, int i) {
        String a = C0993a.m20592a(i, 4);
        if (TextUtils.isEmpty(a)) {
            return false;
        }
        try {
            int parseInt = Integer.parseInt(a);
            C1001b.m20547b("JDB", "p c vc:" + parseInt + ",p vc:" + cVar.f5493o);
            if (parseInt < cVar.f5493o) {
                return true;
            }
            C0993a.m20589a(context, cVar);
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* renamed from: b */
    public static String m19565b(Context context, C0999c cVar) {
        String absolutePath = C0994b.m20582b(context, cVar.f5497s, cVar.f5491m, cVar.f5493o).getAbsolutePath();
        C1001b.m20547b("JDB", "l:" + absolutePath);
        return absolutePath;
    }

    /* renamed from: b */
    public static Map<String, String> m19566b(Context context, int i) {
        C1175c a;
        C0997a aVar;
        int i2;
        String str;
        int a2 = C0995c.m20580a().m20579a(context, i);
        C1175c.m19563a().m19561a(context, i, a2, C0997a.f5457b, 0, null);
        C0999c b = C0993a.m20587b(context, i);
        if (b == null) {
            a = C1175c.m19563a();
            aVar = C0997a.f5457b;
            i2 = 2;
            str = "pluginInfo is null";
        } else {
            a2 = b.f5493o;
            C1175c.m19563a().m19561a(context, i, a2, C0997a.f5457b, 1, null);
            C1175c.m19563a().m19561a(context, i, a2, C0997a.f5458c, 0, null);
            if (!m19568a(context, b, i)) {
                a = C1175c.m19563a();
                aVar = C0997a.f5458c;
                i2 = 2;
                str = "checkLocalVcode failed";
            } else {
                String a3 = m19567a(context, b, true);
                if (TextUtils.isEmpty(a3)) {
                    return null;
                }
                String a4 = m19569a(context, b);
                String b2 = m19565b(context, b);
                HashMap hashMap = new HashMap();
                hashMap.put("p", a3);
                hashMap.put("o", a4);
                hashMap.put("l", b2);
                return hashMap;
            }
        }
        a.m19561a(context, i, a2, aVar, i2, str);
        return null;
    }

    /* renamed from: a */
    public void m19571a(Context context, int i, String str) {
        C1001b.m20547b("JDB", "up :" + i);
        m19570a(context, i, str, (AbstractC1174a) null);
    }

    /* renamed from: a */
    public void m19570a(Context context, int i, String str, AbstractC1174a aVar) {
        if (C1022g.m20437b(context)) {
            C0995c.m20580a().m20575a(context, i, str, aVar);
            if (i == 1) {
                C1175c.m19563a().m19562a(context);
            }
        }
    }

    /* renamed from: a */
    public boolean m19573a(Context context, int i) {
        try {
            int a = C0995c.m20580a().m20579a(context, i);
            C1175c.m19563a().m19561a(context, i, a, C0997a.f5456a, 0, null);
            if (context == null) {
                C1001b.m20542g("JDB", "context is null");
                C1175c.m19563a().m19561a(context, i, a, C0997a.f5456a, 2, "1 context is null");
                return false;
            }
            Object a2 = m19572a(context, i, 0, (Object) null);
            if (a2 == null) {
                C1175c.m19563a().m19561a(context, i, a, C0997a.f5456a, 2, "baseCL failed");
                return false;
            }
            Object a3 = m19572a(context, i, 1, a2);
            if (a3 == null) {
                C1175c.m19563a().m19561a(context, i, a, C0997a.f5456a, 2, "diyCL failed");
                return false;
            }
            m19572a(context, i, 2, a3);
            return true;
        } catch (Throwable th) {
            C1001b.m20548a("JDB", "lP:" + th.getMessage(), th);
            return false;
        }
    }
}
