package org.apache.http.impl.client;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.apache.http.client.CookieStore;
import org.apache.http.cookie.Cookie;
import org.apache.http.cookie.CookieIdentityComparator;

/* loaded from: classes3.dex */
public class BasicCookieStore implements CookieStore, Serializable {

    /* renamed from: a */
    public final TreeSet<Cookie> f43234a = new TreeSet<>(new CookieIdentityComparator());

    /* renamed from: b */
    public transient ReadWriteLock f43235b = new ReentrantReadWriteLock();

    @Override // org.apache.http.client.CookieStore
    /* renamed from: a */
    public void mo1505a(Cookie cookie) {
        if (cookie != null) {
            this.f43235b.writeLock().lock();
            try {
                this.f43234a.remove(cookie);
                if (!cookie.mo884a(new Date())) {
                    this.f43234a.add(cookie);
                }
            } finally {
                this.f43235b.writeLock().unlock();
            }
        }
    }

    @Override // org.apache.http.client.CookieStore
    public List<Cookie> getCookies() {
        this.f43235b.readLock().lock();
        try {
            return new ArrayList(this.f43234a);
        } finally {
            this.f43235b.readLock().unlock();
        }
    }

    public String toString() {
        this.f43235b.readLock().lock();
        try {
            return this.f43234a.toString();
        } finally {
            this.f43235b.readLock().unlock();
        }
    }

    @Override // org.apache.http.client.CookieStore
    /* renamed from: a */
    public boolean mo1506a(Date date) {
        boolean z = false;
        if (date == null) {
            return false;
        }
        this.f43235b.writeLock().lock();
        try {
            Iterator<Cookie> it = this.f43234a.iterator();
            while (it.hasNext()) {
                if (it.next().mo884a(date)) {
                    it.remove();
                    z = true;
                }
            }
            return z;
        } finally {
            this.f43235b.writeLock().unlock();
        }
    }
}
