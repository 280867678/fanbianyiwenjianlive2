package cn.jiguang.p109bo;

import android.text.TextUtils;
import cn.jiguang.api.JAction;
import cn.jiguang.api.JActionExtra;
import cn.jiguang.api.JCoreManager;
import java.util.HashMap;

/* renamed from: cn.jiguang.bo.a */
/* loaded from: classes.dex */
public class C1134a {

    /* renamed from: d */
    private static volatile C1134a f5965d;

    /* renamed from: a */
    public static HashMap<String, C1140g> f5962a = new HashMap<>();

    /* renamed from: b */
    public static HashMap<String, JAction> f5963b = new HashMap<>();

    /* renamed from: c */
    public static HashMap<String, JActionExtra> f5964c = new HashMap<>();

    /* renamed from: e */
    private static final Object f5966e = new Object();

    private C1134a() {
    }

    /* renamed from: a */
    public static C1134a m19801a() {
        if (f5965d == null) {
            synchronized (f5966e) {
                if (f5965d == null) {
                    f5965d = new C1134a();
                }
            }
        }
        return f5965d;
    }

    /* renamed from: a */
    public JAction m19800a(String str) {
        if (f5963b.containsKey(str)) {
            return f5963b.get(str);
        }
        return null;
    }

    /* renamed from: a */
    public void m19799a(String str, String str2) {
        C1137d.m19785a("DispacthManager", "addAction type:" + str + ",action:" + str2);
        if (!TextUtils.isEmpty(str2)) {
            if (!f5962a.containsKey(str)) {
                C1140g gVar = new C1140g();
                JCoreManager.addDispatchAction(str, C1140g.class.getCanonicalName());
                f5962a.put(str, gVar);
            }
            if (!f5963b.containsKey(str)) {
                try {
                    Object newInstance = Class.forName(str2).newInstance();
                    if (newInstance instanceof JAction) {
                        f5963b.put(str, (JAction) newInstance);
                    }
                } catch (Throwable th) {
                    C1137d.m19782d("DispacthManager", "#unexcepted - instance " + str2 + " class failed:" + th);
                }
            }
        }
    }

    /* renamed from: b */
    public JActionExtra m19798b(String str) {
        if (f5964c.containsKey(str)) {
            return f5964c.get(str);
        }
        return null;
    }

    /* renamed from: b */
    public void m19797b(String str, String str2) {
        C1137d.m19785a("DispacthManager", "addActionExtra type:" + str + ",action:" + str2);
        if (!TextUtils.isEmpty(str2)) {
            if (!f5962a.containsKey(str)) {
                C1140g gVar = new C1140g();
                JCoreManager.addDispatchAction(str, C1140g.class.getCanonicalName());
                f5962a.put(str, gVar);
            }
            if (!f5964c.containsKey(str)) {
                try {
                    Object newInstance = Class.forName(str2).newInstance();
                    if (newInstance instanceof JActionExtra) {
                        f5964c.put(str, (JActionExtra) newInstance);
                    }
                } catch (Throwable th) {
                    C1137d.m19782d("DispacthManager", "#unexcepted - instance " + str2 + " class failed:" + th);
                }
            }
        }
    }
}
