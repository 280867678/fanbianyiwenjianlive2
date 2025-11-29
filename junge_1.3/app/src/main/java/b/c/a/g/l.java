package b.c.a.g;

import b.c.a.e.b;
import com.junge.algorithmAide.hook.Tools;
import de.robv.android.xposed.XC_MethodHook;
import java.lang.reflect.Constructor;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.HashMap;

/* loaded from: classes.dex */
public class l extends XC_MethodHook {

    /* renamed from: b  reason: collision with root package name */
    public HashMap<Integer, b> f2655b;

    /* renamed from: c  reason: collision with root package name */
    public String f2656c;

    /* renamed from: d  reason: collision with root package name */
    public String f2657d;

    /* renamed from: e  reason: collision with root package name */
    public String f2658e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f2659f;

    /* renamed from: g  reason: collision with root package name */
    public boolean f2660g;

    public l(String str, String str2, String str3) {
        this.f2655b = new HashMap<>();
        this.f2659f = false;
        this.f2660g = false;
        this.f2656c = str;
        this.f2657d = str2;
        this.f2658e = str3;
    }

    public l(String str, String str2, String str3, boolean z) {
        this.f2655b = new HashMap<>();
        this.f2659f = false;
        this.f2660g = false;
        this.f2656c = str;
        this.f2657d = str2;
        this.f2658e = str3;
        this.f2659f = z;
    }

    public l(String str, String str2, String str3, boolean z, boolean z2) {
        this.f2655b = new HashMap<>();
        this.f2659f = false;
        this.f2660g = false;
        this.f2656c = str;
        this.f2657d = str2;
        this.f2658e = str3;
        this.f2659f = z;
        this.f2660g = z2;
    }

    public String a(Member member) {
        String str = "(";
        try {
            Class<?>[] parameterTypes = this.f2659f ? ((Constructor) member).getParameterTypes() : ((Method) member).getParameterTypes();
            int length = parameterTypes.length;
            int i = 0;
            for (Class<?> cls : parameterTypes) {
                String name = cls.getName();
                str = str + name.substring(name.lastIndexOf(".") + 1);
                if (i < length - 1) {
                    str = str + ",";
                }
                i++;
            }
            return str + ")";
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }

    public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            int identityHashCode = System.identityHashCode(methodHookParam.thisObject);
            b bVar = this.f2655b.get(Integer.valueOf(identityHashCode));
            Object result = methodHookParam.getResult();
            if (result != null) {
                Class<?> cls = result.getClass();
                Object obj = null;
                String str = this.f2658e;
                if (str != null && !str.equals("")) {
                    obj = Tools.a(this.f2658e, cls);
                }
                if (obj != null) {
                    result = obj;
                }
            }
            methodHookParam.setResult(result);
            bVar.c(result);
            bVar.a();
            this.f2655b.remove(Integer.valueOf(identityHashCode));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        try {
            int identityHashCode = System.identityHashCode(methodHookParam.thisObject);
            b bVar = new b();
            String a2 = a(methodHookParam.method);
            bVar.f2629a = this.f2656c;
            bVar.b(methodHookParam.args);
            bVar.f2631c = Tools.e();
            this.f2655b.put(Integer.valueOf(identityHashCode), bVar);
            if (this.f2659f || !this.f2660g) {
                bVar.f2630b = this.f2657d + a2;
            } else {
                bVar.f2630b = "已拦截-" + this.f2657d + a2;
                afterHookedMethod(methodHookParam);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
