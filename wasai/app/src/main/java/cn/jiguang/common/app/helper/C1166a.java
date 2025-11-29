package cn.jiguang.common.app.helper;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import cn.jiguang.common.app.entity.C1160a;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p121k.C1211a;
import cn.jiguang.p121k.C1212b;
import cn.jiguang.p121k.C1213c;
import cn.jiguang.p121k.C1214d;
import cn.jiguang.p125o.AbstractC1230c;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* renamed from: cn.jiguang.common.app.helper.a */
/* loaded from: classes.dex */
public class C1166a {

    /* renamed from: a */
    private static volatile C1166a f6058a;

    /* renamed from: b */
    private List<String> f6059b;

    /* renamed from: c */
    private AtomicLong f6060c = new AtomicLong(0);

    /* renamed from: d */
    private AtomicLong f6061d = new AtomicLong(0);

    /* renamed from: e */
    private HashMap<String, C1160a> f6062e = null;

    /* renamed from: cn.jiguang.common.app.helper.a$a */
    /* loaded from: classes.dex */
    class C1167a extends AbstractRunnableC1233e {

        /* renamed from: c */
        private Context f6064c;

        C1167a(Context context) {
            this.f6278b = "AppActiveAction";
            this.f6064c = context;
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            C1166a.this.m19632h(this.f6064c);
        }
    }

    /* renamed from: a */
    public static C1166a m19647a() {
        if (f6058a == null) {
            synchronized (C1166a.class) {
                if (f6058a == null) {
                    f6058a = new C1166a();
                }
            }
        }
        return f6058a;
    }

    /* renamed from: a */
    private C1211a m19646a(int i) {
        return i != 1001 ? i != 1003 ? new C1212b() : new C1213c() : new C1214d();
    }

    /* renamed from: a */
    private void m19644a(Context context, HashMap<String, C1160a> hashMap, HashMap<String, String> hashMap2) {
        int size;
        int size2;
        try {
            for (C1160a aVar : hashMap.values()) {
                C1160a aVar2 = this.f6062e.get(aVar.f6013a);
                if (aVar2 == null) {
                    aVar2 = new C1160a();
                }
                int size3 = aVar2.f6016d.size();
                boolean z = aVar.f6016d.size() > 0 && aVar.f6016d.get(0).longValue() > 0;
                if (z) {
                    long longValue = aVar.f6016d.get(0).longValue();
                    if (size3 <= 0 || longValue > aVar2.f6016d.get(size3 - 1).longValue()) {
                        aVar2.f6016d.add(Long.valueOf(longValue));
                    }
                }
                if (aVar.f6018f.size() > 0) {
                    long longValue2 = aVar.f6018f.get(0).longValue();
                    if (longValue2 > 0 && ((size2 = aVar2.f6018f.size()) == 0 || (!z && aVar2.f6018f.get(size2 - 1).longValue() != longValue2))) {
                        long currentTimeMillis = System.currentTimeMillis();
                        aVar2.f6018f.add(Long.valueOf(longValue2));
                        aVar2.f6016d.add(Long.valueOf(currentTimeMillis));
                    }
                }
                if (hashMap2 != null && hashMap2.containsKey(aVar.f6013a)) {
                    String str = hashMap2.get(aVar.f6013a);
                    if (!TextUtils.isEmpty(str) && ((size = aVar2.f6017e.size()) == 0 || !aVar2.f6017e.get(size - 1).equals(str))) {
                        aVar2.f6017e.add(str);
                    }
                }
                aVar2.f6013a = aVar.f6013a;
                aVar2.f6014b = aVar.f6014b;
                aVar2.f6015c = aVar.f6015c;
                this.f6062e.put(aVar.f6013a, aVar2);
            }
            m19634f(context);
        } catch (Throwable th) {
            C0972a.m20675e("JAppActiveHelper", "updateAppActiveData error, " + th.getMessage());
        }
    }

    /* renamed from: b */
    private boolean m19642b() {
        return System.currentTimeMillis() - this.f6060c.get() >= 108000000;
    }

    /* renamed from: c */
    private boolean m19640c() {
        return System.currentTimeMillis() - this.f6061d.get() >= 240000;
    }

    /* renamed from: d */
    private void m19638d() {
        this.f6060c.set(System.currentTimeMillis());
    }

    /* renamed from: e */
    private void m19636e() {
        this.f6061d.set(System.currentTimeMillis());
    }

    /* renamed from: e */
    private void m19635e(Context context) {
        HashMap<String, C1160a> hashMap = this.f6062e;
        if (hashMap == null || hashMap.size() <= 0) {
            try {
                this.f6062e = new LinkedHashMap();
                String c = C1295c.m18807c(context, "atv.cache");
                if (!TextUtils.isEmpty(c)) {
                    JSONObject jSONObject = new JSONObject(c);
                    Iterator<String> keys = jSONObject.keys();
                    while (keys.hasNext()) {
                        C1160a a = C1160a.m19668a(jSONObject.getJSONObject(keys.next()).toString());
                        this.f6062e.put(a.f6013a, a);
                    }
                }
                C0972a.m20678b("JAppActiveHelper", "read app active from cache file, file size: " + this.f6062e.size());
            } catch (Throwable th) {
                C0972a.m20678b("JAppActiveHelper", "read app active data from cache file failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: f */
    private void m19634f(Context context) {
        HashMap<String, C1160a> hashMap = this.f6062e;
        if (hashMap != null && !hashMap.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry<String, C1160a> entry : this.f6062e.entrySet()) {
                    C1160a value = entry.getValue();
                    String key = entry.getKey();
                    if (value != null) {
                        jSONObject.put(key, value.m19670a(128));
                    }
                }
                C1295c.m18806d(context, "atv.cache");
                C1295c.m18814a(context, "atv.cache", jSONObject.toString());
            } catch (Throwable th) {
                C0972a.m20678b("JAppActiveHelper", "app active date cache to file failed, " + th.getMessage());
            }
        }
    }

    /* renamed from: g */
    private boolean m19633g(Context context) {
        return Build.VERSION.SDK_INT < 24 || C1232d.m19125a(context, "android.permission.READ_EXTERNAL_STORAGE") || C1232d.m19125a(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h */
    public void m19632h(Context context) {
        int size;
        try {
            if (!m19640c()) {
                C0972a.m20678b("JAppActiveHelper", "not app active business time");
                return;
            }
            m19636e();
            m19635e(context);
            long currentTimeMillis = System.currentTimeMillis();
            HashMap<String, C1160a> a = m19646a(1001).mo19271a(context, null);
            if (a.size() > 0) {
                C0972a.m20678b("JAppActiveHelper", "collect active by usage state manager, size: " + a.size());
                m19644a(context, a, null);
            } else if (!m19633g(context)) {
                C0972a.m20678b("JAppActiveHelper", "no file read permission and os version " + Build.VERSION.SDK_INT);
            } else {
                List<String> d = m19637d(context);
                HashMap<String, C1160a> a2 = m19646a(1003).mo19271a(context, d);
                HashMap<String, C1160a> a3 = m19646a(1002).mo19271a(context, d);
                for (C1160a aVar : a2.values()) {
                    if (!TextUtils.isEmpty(aVar.f6013a)) {
                        C1160a aVar2 = a3.get(aVar.f6013a);
                        if (aVar2 == null) {
                            aVar2 = new C1160a();
                        }
                        if (aVar.f6018f.size() > 0) {
                            aVar2.f6018f = aVar.f6018f;
                        }
                        if (aVar.f6016d.size() > 0) {
                            long longValue = aVar.f6016d.get(0).longValue();
                            if (longValue > 0 && ((size = aVar2.f6016d.size()) == 0 || aVar2.f6016d.get(size - 1).longValue() < longValue)) {
                                aVar2.f6016d.add(Long.valueOf(longValue));
                            }
                        }
                        aVar2.f6013a = aVar.f6013a;
                        a3.put(aVar.f6013a, aVar2);
                    }
                }
                if (a3.size() > 0) {
                    m19644a(context, a3, m19631i(context));
                }
                if (AbstractC1230c.C1231a.f6270a) {
                    C0972a.m20678b("JAppActiveHelper", "collect app active done, cost_time: " + (System.currentTimeMillis() - currentTimeMillis));
                }
            }
        } catch (Throwable th) {
            C0972a.m20675e("JAppActiveHelper", "collect app active failed: " + th.getMessage());
        }
    }

    /* renamed from: i */
    private HashMap<String, String> m19631i(Context context) {
        HashMap<String, String> hashMap = new HashMap<>();
        if (Build.VERSION.SDK_INT < 21 && context != null) {
            try {
                ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
                String packageName = activityManager.getRunningTasks(1).get(0).baseActivity.getPackageName();
                String className = activityManager.getRunningTasks(1).get(0).topActivity.getClassName();
                if (!TextUtils.isEmpty(packageName) && !TextUtils.isEmpty(className)) {
                    hashMap.put(packageName, className);
                }
            } catch (Throwable th) {
                C0972a.m20678b("JAppActiveHelper", "get running app top activity failed." + th.getMessage());
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public void m19645a(Context context) {
        C0972a.m20678b("JAppActiveHelper", "start app active collect business");
        C1232d.m19109b(new C1167a(context));
    }

    /* renamed from: b */
    public HashMap<String, C1160a> m19641b(Context context) {
        HashMap<String, C1160a> hashMap = this.f6062e;
        if (hashMap == null || hashMap.isEmpty()) {
            m19635e(context);
        }
        return this.f6062e;
    }

    /* renamed from: c */
    public void m19639c(Context context) {
        HashMap<String, C1160a> hashMap = this.f6062e;
        if (hashMap != null) {
            hashMap.clear();
        }
        C1295c.m18806d(context, "atv.cache");
        C0972a.m20678b("JAppActiveHelper", "after app list report, reset old app active data");
    }

    /* renamed from: d */
    public synchronized List<String> m19637d(Context context) {
        if (this.f6059b == null) {
            this.f6059b = new ArrayList();
        }
        if (this.f6059b.size() <= 0 || m19642b()) {
            ArrayList arrayList = new ArrayList();
            if (C1168b.m19625a(context, false, false, arrayList) instanceof List) {
                m19638d();
                this.f6059b.clear();
                this.f6059b.addAll(arrayList);
            }
            return this.f6059b;
        }
        return this.f6059b;
    }
}
