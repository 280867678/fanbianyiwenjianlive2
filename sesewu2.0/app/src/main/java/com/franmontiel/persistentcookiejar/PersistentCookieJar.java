package com.franmontiel.persistentcookiejar;

import com.franmontiel.persistentcookiejar.cache.CookieCache;
import com.franmontiel.persistentcookiejar.cache.SetCookieCache;
import com.franmontiel.persistentcookiejar.persistence.CookiePersistor;
import com.franmontiel.persistentcookiejar.persistence.SharedPrefsCookiePersistor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tencent.p332jt.Cookie;
import tencent.p332jt.HttpUrl;

/* loaded from: classes.dex */
public class PersistentCookieJar implements ClearableCookieJar {

    /* renamed from: b */
    public CookieCache f1451b;

    /* renamed from: c */
    public CookiePersistor f1452c;

    public PersistentCookieJar(CookieCache cookieCache, CookiePersistor cookiePersistor) {
        this.f1451b = cookieCache;
        this.f1452c = cookiePersistor;
        ((SetCookieCache) cookieCache).addAll(((SharedPrefsCookiePersistor) cookiePersistor).m12026c());
    }

    @Override // tencent.p332jt.CookieJar
    /* renamed from: a */
    public synchronized List<Cookie> mo7616a(HttpUrl wVar) {
        ArrayList arrayList;
        ArrayList arrayList2 = new ArrayList();
        arrayList = new ArrayList();
        Iterator<Cookie> it = this.f1451b.iterator();
        while (it.hasNext()) {
            Cookie next = it.next();
            if (next.f12255c < System.currentTimeMillis()) {
                arrayList2.add(next);
                it.remove();
            } else if (next.m7619c(wVar)) {
                arrayList.add(next);
            }
        }
        this.f1452c.removeAll(arrayList2);
        return arrayList;
    }

    @Override // tencent.p332jt.CookieJar
    /* renamed from: b */
    public synchronized void mo7615b(HttpUrl wVar, List<Cookie> list) {
        this.f1451b.addAll(list);
        CookiePersistor cookiePersistor = this.f1452c;
        ArrayList arrayList = new ArrayList();
        for (Cookie oVar : list) {
            if (oVar.f12260h) {
                arrayList.add(oVar);
            }
        }
        cookiePersistor.mo12028a(arrayList);
    }
}
