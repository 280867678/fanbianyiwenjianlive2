package com.lzy.okgo.cookie.p259a;

import android.content.Context;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.p260d.CookieManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* renamed from: com.lzy.okgo.cookie.a.b */
/* loaded from: classes2.dex */
public class DBCookieStore implements CookieStore {

    /* renamed from: a */
    private final Map<String, ConcurrentHashMap<String, Cookie>> f26131a = new HashMap();

    public DBCookieStore(Context context) {
        CookieManager.m10261a(context);
        for (SerializableCookie serializableCookie : CookieManager.m10258g().m10273d()) {
            if (!this.f26131a.containsKey(serializableCookie.host)) {
                this.f26131a.put(serializableCookie.host, new ConcurrentHashMap<>());
            }
            Cookie cookie = serializableCookie.getCookie();
            this.f26131a.get(serializableCookie.host).put(m10316a(cookie), cookie);
        }
    }

    /* renamed from: a */
    private String m10316a(Cookie mVar) {
        return mVar.m1157a() + "@" + mVar.m1141f();
    }

    /* renamed from: b */
    private static boolean m10315b(Cookie mVar) {
        return mVar.m1143d() < System.currentTimeMillis();
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized void mo10311a(HttpUrl vVar, List<Cookie> list) {
        for (Cookie mVar : list) {
            mo10310a(vVar, mVar);
        }
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized void mo10310a(HttpUrl vVar, Cookie mVar) {
        if (!this.f26131a.containsKey(vVar.m1007i())) {
            this.f26131a.put(vVar.m1007i(), new ConcurrentHashMap<>());
        }
        if (m10315b(mVar)) {
            mo10305b(vVar, mVar);
        } else {
            this.f26131a.get(vVar.m1007i()).put(m10316a(mVar), mVar);
            CookieManager.m10258g().m10280b((CookieManager) new SerializableCookie(vVar.m1007i(), mVar));
        }
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo10312a(HttpUrl vVar) {
        ArrayList arrayList = new ArrayList();
        if (!this.f26131a.containsKey(vVar.m1007i())) {
            return arrayList;
        }
        for (SerializableCookie serializableCookie : CookieManager.m10258g().m10279b("host=?", new String[]{vVar.m1007i()})) {
            Cookie cookie = serializableCookie.getCookie();
            if (m10315b(cookie)) {
                mo10305b(vVar, cookie);
            } else {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo10305b(HttpUrl vVar, Cookie mVar) {
        if (!this.f26131a.containsKey(vVar.m1007i())) {
            return false;
        }
        String a = m10316a(mVar);
        if (!this.f26131a.get(vVar.m1007i()).containsKey(a)) {
            return false;
        }
        this.f26131a.get(vVar.m1007i()).remove(a);
        CookieManager.m10258g().m10288a("host=? and name=? and domain=?", new String[]{vVar.m1007i(), mVar.m1157a(), mVar.m1141f()});
        return true;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: c */
    public synchronized boolean mo10304c(HttpUrl vVar) {
        if (!this.f26131a.containsKey(vVar.m1007i())) {
            return false;
        }
        this.f26131a.remove(vVar.m1007i());
        CookieManager.m10258g().m10288a("host=?", new String[]{vVar.m1007i()});
        return true;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo10308b() {
        this.f26131a.clear();
        CookieManager.m10258g().m10277c();
        return true;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo10314a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f26131a.keySet()) {
            arrayList.addAll(this.f26131a.get(str).values());
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public synchronized List<Cookie> mo10306b(HttpUrl vVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ConcurrentHashMap<String, Cookie> concurrentHashMap = this.f26131a.get(vVar.m1007i());
        if (concurrentHashMap != null) {
            arrayList.addAll(concurrentHashMap.values());
        }
        return arrayList;
    }
}
