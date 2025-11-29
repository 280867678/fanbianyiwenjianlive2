package com.lzy.okgo.cookie.b;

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
import okhttp3.m;
import okhttp3.v;

/* compiled from: SPCookieStore.java */
/* loaded from: classes2.dex */
public class d implements a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f8130c = "okgo_cookie";

    /* renamed from: d  reason: collision with root package name */
    private static final String f8131d = "cookie_";

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, ConcurrentHashMap<String, m>> f8132a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private final SharedPreferences f8133b;

    public d(Context context) {
        String[] split;
        m decodeCookie;
        this.f8133b = context.getSharedPreferences(f8130c, 0);
        for (Map.Entry<String, ?> entry : this.f8133b.getAll().entrySet()) {
            if (entry.getValue() != null && !entry.getKey().startsWith(f8131d)) {
                for (String str : TextUtils.split((String) entry.getValue(), ",")) {
                    String string = this.f8133b.getString(f8131d + str, null);
                    if (!(string == null || (decodeCookie = SerializableCookie.decodeCookie(string)) == null)) {
                        if (!this.f8132a.containsKey(entry.getKey())) {
                            this.f8132a.put(entry.getKey(), new ConcurrentHashMap<>());
                        }
                        this.f8132a.get(entry.getKey()).put(str, decodeCookie);
                    }
                }
            }
        }
    }

    private String a(m mVar) {
        return mVar.e() + "@" + mVar.a();
    }

    private static boolean b(m mVar) {
        return mVar.b() < System.currentTimeMillis();
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized boolean c(v vVar) {
        if (!this.f8132a.containsKey(vVar.h())) {
            return false;
        }
        Set<String> keySet = this.f8132a.remove(vVar.h()).keySet();
        SharedPreferences.Editor edit = this.f8133b.edit();
        for (String str : keySet) {
            SharedPreferences sharedPreferences = this.f8133b;
            if (sharedPreferences.contains(f8131d + str)) {
                edit.remove(f8131d + str);
            }
        }
        edit.remove(vVar.h());
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized void a(v vVar, List<m> list) {
        for (m mVar : list) {
            b(vVar, mVar);
        }
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized void b(v vVar, m mVar) {
        if (!this.f8132a.containsKey(vVar.h())) {
            this.f8132a.put(vVar.h(), new ConcurrentHashMap<>());
        }
        if (b(mVar)) {
            a(vVar, mVar);
        } else {
            a(vVar, mVar, a(mVar));
        }
    }

    private void a(v vVar, m mVar, String str) {
        this.f8132a.get(vVar.h()).put(str, mVar);
        SharedPreferences.Editor edit = this.f8133b.edit();
        edit.putString(vVar.h(), TextUtils.join(",", this.f8132a.get(vVar.h()).keySet()));
        edit.putString(f8131d + str, SerializableCookie.encodeCookie(vVar.h(), mVar));
        edit.apply();
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized boolean b() {
        this.f8132a.clear();
        SharedPreferences.Editor edit = this.f8133b.edit();
        edit.clear();
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized List<m> a(v vVar) {
        ArrayList arrayList = new ArrayList();
        if (!this.f8132a.containsKey(vVar.h())) {
            return arrayList;
        }
        for (m mVar : this.f8132a.get(vVar.h()).values()) {
            if (b(mVar)) {
                a(vVar, mVar);
            } else {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized List<m> b(v vVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ConcurrentHashMap<String, m> concurrentHashMap = this.f8132a.get(vVar.h());
        if (concurrentHashMap != null) {
            arrayList.addAll(concurrentHashMap.values());
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized boolean a(v vVar, m mVar) {
        if (!this.f8132a.containsKey(vVar.h())) {
            return false;
        }
        String a2 = a(mVar);
        if (!this.f8132a.get(vVar.h()).containsKey(a2)) {
            return false;
        }
        this.f8132a.get(vVar.h()).remove(a2);
        SharedPreferences.Editor edit = this.f8133b.edit();
        SharedPreferences sharedPreferences = this.f8133b;
        if (sharedPreferences.contains(f8131d + a2)) {
            edit.remove(f8131d + a2);
        }
        edit.putString(vVar.h(), TextUtils.join(",", this.f8132a.get(vVar.h()).keySet()));
        edit.apply();
        return true;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized List<m> a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f8132a.keySet()) {
            arrayList.addAll(this.f8132a.get(str).values());
        }
        return arrayList;
    }
}
