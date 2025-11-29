package com.lzy.okgo.cookie.b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import okhttp3.m;
import okhttp3.v;

/* compiled from: MemoryCookieStore.java */
/* loaded from: classes2.dex */
public class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, List<m>> f8129a = new HashMap();

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized void a(v vVar, List<m> list) {
        List<m> list2 = this.f8129a.get(vVar.h());
        ArrayList arrayList = new ArrayList();
        for (m mVar : list) {
            for (m mVar2 : list2) {
                if (mVar.e().equals(mVar2.e())) {
                    arrayList.add(mVar2);
                }
            }
        }
        list2.removeAll(arrayList);
        list2.addAll(list);
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized void b(v vVar, m mVar) {
        List<m> list = this.f8129a.get(vVar.h());
        ArrayList arrayList = new ArrayList();
        for (m mVar2 : list) {
            if (mVar.e().equals(mVar2.e())) {
                arrayList.add(mVar2);
            }
        }
        list.removeAll(arrayList);
        list.add(mVar);
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized boolean c(v vVar) {
        return this.f8129a.remove(vVar.h()) != null;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public List<m> b(v vVar) {
        ArrayList arrayList = new ArrayList();
        List<m> list = this.f8129a.get(vVar.h());
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized List<m> a(v vVar) {
        List<m> list;
        list = this.f8129a.get(vVar.h());
        if (list == null) {
            list = new ArrayList<>();
            this.f8129a.put(vVar.h(), list);
        }
        return list;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized boolean b() {
        this.f8129a.clear();
        return true;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized List<m> a() {
        ArrayList arrayList;
        arrayList = new ArrayList();
        for (String str : this.f8129a.keySet()) {
            arrayList.addAll(this.f8129a.get(str));
        }
        return arrayList;
    }

    @Override // com.lzy.okgo.cookie.b.a
    public synchronized boolean a(v vVar, m mVar) {
        boolean z;
        List<m> list = this.f8129a.get(vVar.h());
        if (mVar != null) {
            if (list.remove(mVar)) {
                z = true;
            }
        }
        z = false;
        return z;
    }
}
