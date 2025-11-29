package com.gen.p172mh.webapp_extensions.utils;

import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.gen.mh.webapp_extensions.utils.h */
/* loaded from: classes4.dex */
public class C5460h {

    /* renamed from: a */
    private static ArrayList<C5460h> f15904a = new ArrayList<>();

    /* renamed from: b */
    private ArrayList<AbstractC5461a> f15905b = new ArrayList<>();

    /* renamed from: com.gen.mh.webapp_extensions.utils.h$a */
    /* loaded from: classes4.dex */
    public interface AbstractC5461a {
        /* renamed from: a */
        void mo52033a();
    }

    static {
        f15904a.add(new C5460h());
    }

    /* renamed from: b */
    private static void m52079b(C5460h hVar) {
        if (hVar != null && !f15904a.contains(hVar)) {
            f15904a.add(hVar);
        }
    }

    /* renamed from: a */
    public static C5460h m52082a() {
        ArrayList<C5460h> arrayList = f15904a;
        return arrayList.get(arrayList.size() - 1);
    }

    /* renamed from: a */
    static void m52081a(C5460h hVar) {
        if (hVar != null && f15904a.contains(hVar)) {
            f15904a.remove(hVar);
        }
    }

    public C5460h() {
        m52079b(this);
    }

    /* renamed from: b */
    public void m52080b() {
        Iterator<AbstractC5461a> it2 = this.f15905b.iterator();
        while (it2.hasNext()) {
            it2.next().mo52033a();
        }
        this.f15905b.clear();
        m52081a(this);
    }

    public void addRelease(AbstractC5461a aVar) {
        this.f15905b.add(aVar);
    }
}
