package com.lzy.okgo.cookie.p259a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.lzy.okgo.cookie.SerializableCookie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* renamed from: com.lzy.okgo.cookie.a.d */
/* loaded from: classes2.dex */
public class SPCookieStore implements CookieStore {

    /* renamed from: a */
    private static final String f26133a = "okgo_cookie";

    /* renamed from: b */
    private static final String f26134b = "cookie_";

    /* renamed from: c */
    private final Map<String, ConcurrentHashMap<String, Cookie>> f26135c = new HashMap();

    /* renamed from: d */
    private final SharedPreferences f26136d;

    public SPCookieStore(Context context) {
        String[] split;
        Cookie decodeCookie;
        this.f26136d = context.getSharedPreferences(f26133a, 0);
        for (Map.Entry<String, ?> entry : this.f26136d.getAll().entrySet()) {
            if (entry.getValue() != null && !entry.getKey().startsWith(f26134b)) {
                for (String str : TextUtils.split((String) entry.getValue(), ",")) {
                    String string = this.f26136d.getString(f26134b + str, null);
                    if (!(string == null || (decodeCookie = SerializableCookie.decodeCookie(string)) == null)) {
                        if (!this.f26135c.containsKey(entry.getKey())) {
                            this.f26135c.put(entry.getKey(), new ConcurrentHashMap<>());
                        }
                        this.f26135c.get(entry.getKey()).put(str, decodeCookie);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private String m10313a(Cookie mVar) {
        return mVar.m1157a() + "@" + mVar.m1141f();
    }

    /* renamed from: b */
    private static boolean m10307b(Cookie mVar) {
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
        if (!this.f26135c.containsKey(vVar.m1007i())) {
            this.f26135c.put(vVar.m1007i(), new ConcurrentHashMap<>());
        }
        if (m10307b(mVar)) {
            mo10305b(vVar, mVar);
        } else {
            m10309a(vVar, mVar, m10313a(mVar));
        }
    }

    /* renamed from: a */
    private void m10309a(HttpUrl vVar, Cookie mVar, String str) {
        this.f26135c.get(vVar.m1007i()).put(str, mVar);
        SharedPreferences.Editor edit = this.f26136d.edit();
        edit.putString(vVar.m1007i(), TextUtils.join(",", this.f26135c.get(vVar.m1007i()).keySet()));
        edit.putString(f26134b + str, SerializableCookie.encodeCookie(vVar.m1007i(), mVar));
        edit.apply();
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo10312a(HttpUrl vVar) {
        ArrayList arrayList = new ArrayList();
        if (!this.f26135c.containsKey(vVar.m1007i())) {
            return arrayList;
        }
        for (Cookie mVar : this.f26135c.get(vVar.m1007i()).values()) {
            if (m10307b(mVar)) {
                mo10305b(vVar, mVar);
            } else {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo10305b(HttpUrl vVar, Cookie mVar) {
        if (!this.f26135c.containsKey(vVar.m1007i())) {
            return false;
        }
        String a = m10313a(mVar);
        if (!this.f26135c.get(vVar.m1007i()).containsKey(a)) {
            return false;
        }
        this.f26135c.get(vVar.m1007i()).remove(a);
        SharedPreferences.Editor edit = this.f26136d.edit();
        SharedPreferences sharedPreferences = this.f26136d;
        if (sharedPreferences.contains(f26134b + a)) {
            edit.remove(f26134b + a);
        }
        edit.putString(vVar.m1007i(), TextUtils.join(",", this.f26135c.get(vVar.m1007i()).keySet()));
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: c */
    public synchronized boolean mo10304c(HttpUrl vVar) {
        if (!this.f26135c.containsKey(vVar.m1007i())) {
            return false;
        }
        Set<String> keySet = this.f26135c.remove(vVar.m1007i()).keySet();
        SharedPreferences.Editor edit = this.f26136d.edit();
        for (String str : keySet) {
            SharedPreferences sharedPreferences = this.f26136d;
            if (sharedPreferences.contains(f26134b + str)) {
                edit.remove(f26134b + str);
            }
        }
        edit.remove(vVar.m1007i());
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo10308b() {
        this.f26135c.clear();
        SharedPreferences.Editor edit = this.f26136d.edit();
        edit.clear();
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo10314a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f26135c.keySet()) {
            arrayList.addAll(this.f26135c.get(str).values());
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public synchronized List<Cookie> mo10306b(HttpUrl vVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ConcurrentHashMap<String, Cookie> concurrentHashMap = this.f26135c.get(vVar.m1007i());
        if (concurrentHashMap != null) {
            arrayList.addAll(concurrentHashMap.values());
        }
        return arrayList;
    }
}
