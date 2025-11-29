package com.lzy.okgo.cookie.p259a;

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
    private final Map<String, List<Cookie>> f26132a = new HashMap();

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized void mo10311a(HttpUrl vVar, List<Cookie> list) {
        List<Cookie> list2 = this.f26132a.get(vVar.m1007i());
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

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized void mo10310a(HttpUrl vVar, Cookie mVar) {
        List<Cookie> list = this.f26132a.get(vVar.m1007i());
        ArrayList arrayList = new ArrayList();
        for (Cookie mVar2 : list) {
            if (mVar.m1157a().equals(mVar2.m1157a())) {
                arrayList.add(mVar2);
            }
        }
        list.removeAll(arrayList);
        list.add(mVar);
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo10312a(HttpUrl vVar) {
        List<Cookie> list;
        list = this.f26132a.get(vVar.m1007i());
        if (list == null) {
            list = new ArrayList<>();
            this.f26132a.put(vVar.m1007i(), list);
        }
        return list;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: a */
    public synchronized List<Cookie> mo10314a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f26132a.keySet()) {
            arrayList.addAll(this.f26132a.get(str));
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public List<Cookie> mo10306b(HttpUrl vVar) {
        ArrayList arrayList = new ArrayList();
        List<Cookie> list = this.f26132a.get(vVar.m1007i());
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo10305b(HttpUrl vVar, Cookie mVar) {
        boolean z;
        List<Cookie> list = this.f26132a.get(vVar.m1007i());
        if (mVar != null) {
            if (list.remove(mVar)) {
                z = true;
            }
        }
        z = false;
        return z;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: c */
    public synchronized boolean mo10304c(HttpUrl vVar) {
        return this.f26132a.remove(vVar.m1007i()) != null;
    }

    @Override // com.lzy.okgo.cookie.p259a.CookieStore
    /* renamed from: b */
    public synchronized boolean mo10308b() {
        this.f26132a.clear();
        return true;
    }
}
