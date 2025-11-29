package org.eclipse.jetty.server.p566d;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/* renamed from: org.eclipse.jetty.server.d.d */
/* loaded from: classes.dex */
public class C20703d extends AbstractC20698b {

    /* renamed from: e */
    private final Map<String, Set<WeakReference<HttpSession>>> f64369e = new HashMap();

    public C20703d() {
    }

    public C20703d(Random random) {
        super(random);
    }

    /* renamed from: e */
    public Collection<String> m4816e() {
        return Collections.unmodifiableCollection(this.f64369e.keySet());
    }

    /* renamed from: e */
    public Collection<HttpSession> m4815e(String str) {
        ArrayList arrayList = new ArrayList();
        Set<WeakReference<HttpSession>> set = this.f64369e.get(str);
        if (set != null) {
            for (WeakReference<HttpSession> weakReference : set) {
                HttpSession httpSession = weakReference.get();
                if (httpSession != null) {
                    arrayList.add(httpSession);
                }
            }
        }
        return arrayList;
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: a */
    public String mo3941a(String str, HttpServletRequest httpServletRequest) {
        String str2 = httpServletRequest == null ? null : (String) httpServletRequest.mo3907a("org.eclipse.jetty.ajp.JVMRoute");
        if (str2 != null) {
            return str + '.' + str2;
        } else if (this.f64335c == null) {
            return str;
        } else {
            return str + '.' + this.f64335c;
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: c */
    public String mo3936c(String str) {
        int lastIndexOf = str.lastIndexOf(46);
        return lastIndexOf > 0 ? str.substring(0, lastIndexOf) : str;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p566d.AbstractC20698b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        super.doStart();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.p566d.AbstractC20698b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStop() throws Exception {
        this.f64369e.clear();
        super.doStop();
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: a */
    public boolean mo3942a(String str) {
        boolean containsKey;
        synchronized (this) {
            containsKey = this.f64369e.containsKey(str);
        }
        return containsKey;
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: a */
    public void mo3939a(HttpSession httpSession) {
        String c = mo3936c(httpSession.mo4928b());
        WeakReference<HttpSession> weakReference = new WeakReference<>(httpSession);
        synchronized (this) {
            Set<WeakReference<HttpSession>> set = this.f64369e.get(c);
            if (set == null) {
                set = new HashSet<>();
                this.f64369e.put(c, set);
            }
            set.add(weakReference);
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: b */
    public void mo3937b(HttpSession httpSession) {
        String c = mo3936c(httpSession.mo4928b());
        synchronized (this) {
            Set<WeakReference<HttpSession>> set = this.f64369e.get(c);
            if (set != null) {
                Iterator<WeakReference<HttpSession>> it2 = set.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    HttpSession httpSession2 = it2.next().get();
                    if (httpSession2 == null) {
                        it2.remove();
                    } else if (httpSession2 == httpSession) {
                        it2.remove();
                        break;
                    }
                }
                if (set.isEmpty()) {
                    this.f64369e.remove(c);
                }
            }
        }
    }

    @Override // org.eclipse.jetty.server.AbstractC20814z
    /* renamed from: b */
    public void mo3938b(String str) {
        Set<WeakReference<HttpSession>> remove;
        synchronized (this) {
            remove = this.f64369e.remove(str);
        }
        if (remove != null) {
            for (WeakReference<HttpSession> weakReference : remove) {
                AbstractC20696a aVar = (AbstractC20696a) weakReference.get();
                if (aVar != null && aVar.m4902y()) {
                    aVar.mo4913i();
                }
            }
            remove.clear();
        }
    }
}
