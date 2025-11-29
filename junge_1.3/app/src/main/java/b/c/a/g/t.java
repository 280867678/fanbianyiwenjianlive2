package b.c.a.g;

import android.app.Application;
import android.content.Context;
import b.c.a.e.d;
import com.junge.algorithmAide.bean.HookData;
import com.junge.algorithmAide.db.DaoMaster;
import com.junge.algorithmAide.db.DaoSession;
import com.junge.algorithmAide.hook.Tools;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Member;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public class t {

    /* renamed from: a  reason: collision with root package name */
    public String f2673a;

    /* renamed from: b  reason: collision with root package name */
    public ClassLoader f2674b;

    /* renamed from: d  reason: collision with root package name */
    public ArrayList<HookData> f2676d;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2675c = false;

    /* renamed from: e  reason: collision with root package name */
    public HashMap<Integer, ClassLoader> f2677e = new HashMap<>();

    /* loaded from: classes.dex */
    public class a extends XC_MethodHook {
        public a(t tVar) {
        }

        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            try {
                String obj = methodHookParam.args[0].toString();
                if (obj.contains("algorithmAide_")) {
                    methodHookParam.args[0] = Tools.f(obj);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes.dex */
    public class b extends XC_MethodHook {
        public b() {
        }

        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Context context = (Context) methodHookParam.args[0];
            XposedBridge.log("attach调用" + context);
            t.this.a(context.getClassLoader());
            if (!t.this.f2675c) {
                DaoSession newSession = new DaoMaster(new DaoMaster.DevOpenHelper(context, b.a.a.a.a.g(b.a.a.a.a.i("algorithmAide_"), t.this.f2673a, ".db")).getWritableDatabase()).newSession();
                b.c.a.e.b.f2628f = newSession.getDynamicClassDataDao();
                d.f2641a = newSession.getMessageDigestDataDao();
                b.c.a.e.a.i = newSession.getCipherDataDao();
                t.this.f2675c = true;
            }
        }

        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        }
    }

    /* loaded from: classes.dex */
    public class c extends XC_MethodHook {
        public c() {
        }

        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
        }

        public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
            Application application = (Application) methodHookParam.thisObject;
            XposedBridge.log("onCreate调用" + application);
            t.this.a(application.getClassLoader());
        }
    }

    public t(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        this.f2673a = "";
        String str = loadPackageParam.packageName;
        this.f2673a = str;
        this.f2674b = loadPackageParam.classLoader;
        this.f2676d = f.b(str);
        a(this.f2674b);
        try {
            XposedBridge.hookAllMethods(this.f2674b.loadClass("android.app.ContextImpl"), "getDatabasePath", new a(this));
        } catch (Exception unused) {
        }
        XposedHelpers.findAndHookMethod(Application.class, "attach", new Object[]{Context.class, new b()});
        XposedHelpers.findAndHookMethod(Application.class, "onCreate", new Object[]{new c()});
    }

    public void a(ClassLoader classLoader) {
        if (!this.f2677e.containsKey(Integer.valueOf(classLoader.toString().hashCode()))) {
            this.f2677e.put(Integer.valueOf(classLoader.toString().hashCode()), classLoader);
            this.f2674b = classLoader;
            synchronized (this) {
                ArrayList arrayList = (ArrayList) this.f2676d.clone();
                for (int i = 0; i < arrayList.size(); i++) {
                    HookData hookData = (HookData) arrayList.get(i);
                    String className = hookData.getClassName();
                    String methodName = hookData.getMethodName();
                    String result = hookData.getResult();
                    String parameterSign = hookData.getParameterSign();
                    Member member = null;
                    Class<?> cls = null;
                    for (ClassLoader classLoader2 : this.f2677e.values()) {
                        try {
                            cls = classLoader2.loadClass(className);
                        } catch (ClassNotFoundException unused) {
                        }
                        if (cls != null) {
                            break;
                        }
                    }
                    boolean isConstructor = hookData.isConstructor();
                    boolean isIntercept = hookData.isIntercept();
                    if (cls != null) {
                        this.f2676d.remove(hookData);
                        if (isConstructor) {
                            member = Tools.c(cls, parameterSign);
                        } else if (!methodName.equals("")) {
                            member = Tools.d(cls, methodName, parameterSign);
                        }
                        if (member != null) {
                            XposedBridge.hookMethod(member, new l(className, methodName, result, isConstructor, isIntercept));
                        }
                    }
                }
            }
        }
    }
}
