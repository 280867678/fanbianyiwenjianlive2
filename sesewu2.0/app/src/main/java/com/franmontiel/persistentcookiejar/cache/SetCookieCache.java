package com.franmontiel.persistentcookiejar.cache;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import tencent.p332jt.Cookie;

/* loaded from: classes.dex */
public class SetCookieCache implements CookieCache {

    /* renamed from: a */
    public Set<IdentifiableCookie> f1454a = new HashSet();

    /* loaded from: classes.dex */
    public class SetCookieCacheIterator implements Iterator<Cookie> {

        /* renamed from: a */
        public Iterator<IdentifiableCookie> f1455a;

        public SetCookieCacheIterator(SetCookieCache setCookieCache) {
            this.f1455a = setCookieCache.f1454a.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f1455a.hasNext();
        }

        @Override // java.util.Iterator
        public Cookie next() {
            return this.f1455a.next().f1453a;
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f1455a.remove();
        }
    }

    @Override // com.franmontiel.persistentcookiejar.cache.CookieCache
    public void addAll(Collection<Cookie> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (Cookie oVar : collection) {
            arrayList.add(new IdentifiableCookie(oVar));
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IdentifiableCookie identifiableCookie = (IdentifiableCookie) it.next();
            this.f1454a.remove(identifiableCookie);
            this.f1454a.add(identifiableCookie);
        }
    }

    @Override // java.lang.Iterable
    public Iterator<Cookie> iterator() {
        return new SetCookieCacheIterator(this);
    }
}
