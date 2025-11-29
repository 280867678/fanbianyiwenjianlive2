package com.lzy.okgo.cookie.b;

import android.content.Context;
import c.f.a.g.d;
import com.lzy.okgo.cookie.SerializableCookie;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.m;
import okhttp3.v;

/* compiled from: DBCookieStore.java */
/* loaded from: classes2.dex */
public class b implements a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, ConcurrentHashMap<String, m>> f8128a = new HashMap();

    public b(Context context) {
        d.a(context);
        for (SerializableCookie serializableCookie : d.g().e()) {
            if (!this.f8128a.containsKey(serializableCookie.host)) {
                this.f8128a.put(serializableCookie.host, new ConcurrentHashMap<>());
            }
            m cookie = serializableCookie.getCookie();
            this.f8128a.get(serializableCookie.host).put(a(cookie), cookie);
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
        if (!this.f8128a.containsKey(vVar.h())) {
            return false;
        }
        this.f8128a.remove(vVar.h());
        d.g().a("host=?", new String[]{vVar.h()});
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
        if (!this.f8128a.containsKey(vVar.h())) {
            this.f8128a.put(vVar.h(), new ConcurrentHashMap<>());
        }
        if (b(mVar)) {
            a(vVar, mVar);
        } else {
            this.f8128a.get(vVar.h()).put(a(mVar), mVar);
            d.g().c((d) new SerializableCookie(vVar.h(), mVar));
        }
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized List<m> a(v vVar) {
        ArrayList arrayList = new ArrayList();
        if (!this.f8128a.containsKey(vVar.h())) {
            return arrayList;
        }
        for (SerializableCookie serializableCookie : d.g().b("host=?", new String[]{vVar.h()})) {
            m cookie = serializableCookie.getCookie();
            if (b(cookie)) {
                a(vVar, cookie);
            } else {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized boolean b() {
        this.f8128a.clear();
        d.g().a();
        return true;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized List<m> b(v vVar) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        ConcurrentHashMap<String, m> concurrentHashMap = this.f8128a.get(vVar.h());
        if (concurrentHashMap != null) {
            arrayList.addAll(concurrentHashMap.values());
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized boolean a(v vVar, m mVar) {
        if (!this.f8128a.containsKey(vVar.h())) {
            return false;
        }
        String a2 = a(mVar);
        if (!this.f8128a.get(vVar.h()).containsKey(a2)) {
            return false;
        }
        this.f8128a.get(vVar.h()).remove(a2);
        d.g().a("host=? and name=? and domain=?", new String[]{vVar.h(), mVar.e(), mVar.a()});
        return true;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized List<m> a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f8128a.keySet()) {
            arrayList.addAll(this.f8128a.get(str).values());
        }
        return arrayList;
    }
}
