package com.lzy.okgo.cookie.p283a;

import android.content.Context;
import com.lzy.okgo.cookie.SerializableCookie;
import com.lzy.okgo.p284d.CookieManager;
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
    private final Map<String, ConcurrentHashMap<String, Cookie>> f28315a = new HashMap();

    public DBCookieStore(Context context) {
        CookieManager.m12674a(context);
        for (SerializableCookie serializableCookie : CookieManager.m12671g().m12686d()) {
            if (!this.f28315a.containsKey(serializableCookie.host)) {
                this.f28315a.put(serializableCookie.host, new ConcurrentHashMap<>());
            }
            Cookie cookie = serializableCookie.getCookie();
            this.f28315a.get(serializableCookie.host).put(m12729a(cookie), cookie);
        }
    }

    /* renamed from: a */
    private String m12729a(Cookie mVar) {
        return mVar.m1157a() + "@" + mVar.m1141f();
    }

    /* renamed from: b */
    private static boolean m12728b(Cookie mVar) {
        return mVar.m1143d() < System.currentTimeMillis();
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized void mo12724a(HttpUrl vVar, List<Cookie> list) {
        for (Cookie mVar : list) {
            mo12723a(vVar, mVar);
        }
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized void mo12723a(HttpUrl vVar, Cookie mVar) {
        if (!this.f28315a.containsKey(vVar.m1007i())) {
            this.f28315a.put(vVar.m1007i(), new ConcurrentHashMap<>());
        }
        if (m12728b(mVar)) {
            mo12718b(vVar, mVar);
        } else {
            this.f28315a.get(vVar.m1007i()).put(m12729a(mVar), mVar);
            CookieManager.m12671g().m12693b((CookieManager) new SerializableCookie(vVar.m1007i(), mVar));
        }
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo12725a(HttpUrl vVar) {
        ArrayList arrayList = new ArrayList();
        if (!this.f28315a.containsKey(vVar.m1007i())) {
            return arrayList;
        }
        for (SerializableCookie serializableCookie : CookieManager.m12671g().m12692b("host=?", new String[]{vVar.m1007i()})) {
            Cookie cookie = serializableCookie.getCookie();
            if (m12728b(cookie)) {
                mo12718b(vVar, cookie);
            } else {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo12718b(HttpUrl vVar, Cookie mVar) {
        if (!this.f28315a.containsKey(vVar.m1007i())) {
            return false;
        }
        String a = m12729a(mVar);
        if (!this.f28315a.get(vVar.m1007i()).containsKey(a)) {
            return false;
        }
        this.f28315a.get(vVar.m1007i()).remove(a);
        CookieManager.m12671g().m12701a("host=? and name=? and domain=?", new String[]{vVar.m1007i(), mVar.m1157a(), mVar.m1141f()});
        return true;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: c */
    public synchronized boolean mo12717c(HttpUrl vVar) {
        if (!this.f28315a.containsKey(vVar.m1007i())) {
            return false;
        }
        this.f28315a.remove(vVar.m1007i());
        CookieManager.m12671g().m12701a("host=?", new String[]{vVar.m1007i()});
        return true;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo12721b() {
        this.f28315a.clear();
        CookieManager.m12671g().m12690c();
        return true;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo12727a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f28315a.keySet()) {
            arrayList.addAll(this.f28315a.get(str).values());
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public synchronized List<Cookie> mo12719b(HttpUrl vVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ConcurrentHashMap<String, Cookie> concurrentHashMap = this.f28315a.get(vVar.m1007i());
        if (concurrentHashMap != null) {
            arrayList.addAll(concurrentHashMap.values());
        }
        return arrayList;
    }
}
