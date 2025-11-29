package com.lzy.okgo.cookie.p283a;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* renamed from: com.lzy.okgo.cookie.a.c */
/* loaded from: classes2.dex */
public class MemoryCookieStore implements CookieStore {

    /* renamed from: a */
    private final Map<String, List<Cookie>> f28316a = new HashMap();

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized void mo12724a(HttpUrl vVar, List<Cookie> list) {
        List<Cookie> list2 = this.f28316a.get(vVar.m1007i());
        ArrayList arrayList = new ArrayList();
        for (Cookie mVar : list) {
            for (Cookie mVar2 : list2) {
                if (mVar.m1157a().equals(mVar2.m1157a())) {
                    arrayList.add(mVar2);
                }
            }
        }
        list2.removeAll(arrayList);
        list2.addAll(list);
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized void mo12723a(HttpUrl vVar, Cookie mVar) {
        List<Cookie> list = this.f28316a.get(vVar.m1007i());
        ArrayList arrayList = new ArrayList();
        for (Cookie mVar2 : list) {
            if (mVar.m1157a().equals(mVar2.m1157a())) {
                arrayList.add(mVar2);
            }
        }
        list.removeAll(arrayList);
        list.add(mVar);
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo12725a(HttpUrl vVar) {
        List<Cookie> list;
        list = this.f28316a.get(vVar.m1007i());
        if (list == null) {
            list = new ArrayList<>();
            this.f28316a.put(vVar.m1007i(), list);
        }
        return list;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo12727a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f28316a.keySet()) {
            arrayList.addAll(this.f28316a.get(str));
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public List<Cookie> mo12719b(HttpUrl vVar) {
        ArrayList arrayList = new ArrayList();
        List<Cookie> list = this.f28316a.get(vVar.m1007i());
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo12718b(HttpUrl vVar, Cookie mVar) {
        boolean z;
        List<Cookie> list = this.f28316a.get(vVar.m1007i());
        if (mVar != null) {
            if (list.remove(mVar)) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: c */
    public synchronized boolean mo12717c(HttpUrl vVar) {
        return this.f28316a.remove(vVar.m1007i()) != null;
    }

    @Override // com.lzy.okgo.cookie.p283a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo12721b() {
        this.f28316a.clear();
        return true;
    }
}
