package com.lzy.okgo.cookie.p283a;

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
    private static final String f28317a = "okgo_cookie";

    /* renamed from: b */
    private static final String f28318b = "cookie_";

    /* renamed from: c */
    private final Map<String, ConcurrentHashMap<String, Cookie>> f28319c = new HashMap();

    /* renamed from: d */
    private final SharedPreferences f28320d;

    public SPCookieStore(Context context) {
        String[] split;
        Cookie decodeCookie;
        this.f28320d = context.getSharedPreferences(f28317a, 0);
        for (Map.Entry<String, ?> entry : this.f28320d.getAll().entrySet()) {
            if (entry.getValue() != null && !entry.getKey().startsWith(f28318b)) {
                for (String str : TextUtils.split((String) entry.getValue(), ",")) {
                    String string = this.f28320d.getString(f28318b + str, null);
                    if (!(string == null || (decodeCookie = SerializableCookie.decodeCookie(string)) == null)) {
                        if (!this.f28319c.containsKey(entry.getKey())) {
                            this.f28319c.put(entry.getKey(), new ConcurrentHashMap<>());
                        }
                        this.f28319c.get(entry.getKey()).put(str, decodeCookie);
                    }
                }
            }
        }
    }

    /* renamed from: a */
    private String m12726a(Cookie mVar) {
        return mVar.m1157a() + "@" + mVar.m1141f();
    }

    /* renamed from: b */
    private static boolean m12720b(Cookie mVar) {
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
        if (!this.f28319c.containsKey(vVar.m1007i())) {
            this.f28319c.put(vVar.m1007i(), new ConcurrentHashMap<>());
        }
        if (m12720b(mVar)) {
            mo12718b(vVar, mVar);
        } else {
            m12722a(vVar, mVar, m12726a(mVar));
        }
    }

    /* renamed from: a */
    private void m12722a(HttpUrl vVar, Cookie mVar, String str) {
        this.f28319c.get(vVar.m1007i()).put(str, mVar);
        SharedPreferences.Editor edit = this.f28320d.edit();
        edit.putString(vVar.m1007i(), TextUtils.join(",", this.f28319c.get(vVar.m1007i()).keySet()));
        edit.putString(f28318b + str, SerializableCookie.encodeCookie(vVar.m1007i(), mVar));
        edit.apply();
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo12725a(HttpUrl vVar) {
        ArrayList arrayList = new ArrayList();
        if (!this.f28319c.containsKey(vVar.m1007i())) {
            return arrayList;
        }
        for (Cookie mVar : this.f28319c.get(vVar.m1007i()).values()) {
            if (m12720b(mVar)) {
                mo12718b(vVar, mVar);
            } else {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo12718b(HttpUrl vVar, Cookie mVar) {
        if (!this.f28319c.containsKey(vVar.m1007i())) {
            return false;
        }
        String a = m12726a(mVar);
        if (!this.f28319c.get(vVar.m1007i()).containsKey(a)) {
            return false;
        }
        this.f28319c.get(vVar.m1007i()).remove(a);
        SharedPreferences.Editor edit = this.f28320d.edit();
        SharedPreferences sharedPreferences = this.f28320d;
        if (sharedPreferences.contains(f28318b + a)) {
            edit.remove(f28318b + a);
        }
        edit.putString(vVar.m1007i(), TextUtils.join(",", this.f28319c.get(vVar.m1007i()).keySet()));
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: c */
    public synchronized boolean mo12717c(HttpUrl vVar) {
        if (!this.f28319c.containsKey(vVar.m1007i())) {
            return false;
        }
        Set<String> keySet = this.f28319c.remove(vVar.m1007i()).keySet();
        SharedPreferences.Editor edit = this.f28320d.edit();
        for (String str : keySet) {
            SharedPreferences sharedPreferences = this.f28320d;
            if (sharedPreferences.contains(f28318b + str)) {
                edit.remove(f28318b + str);
            }
        }
        edit.remove(vVar.m1007i());
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo12721b() {
        this.f28319c.clear();
        SharedPreferences.Editor edit = this.f28320d.edit();
        edit.clear();
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo12727a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f28319c.keySet()) {
            arrayList.addAll(this.f28319c.get(str).values());
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public synchronized List<Cookie> mo12719b(HttpUrl vVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ConcurrentHashMap<String, Cookie> concurrentHashMap = this.f28319c.get(vVar.m1007i());
        if (concurrentHashMap != null) {
            arrayList.addAll(concurrentHashMap.values());
        }
        return arrayList;
    }
}
