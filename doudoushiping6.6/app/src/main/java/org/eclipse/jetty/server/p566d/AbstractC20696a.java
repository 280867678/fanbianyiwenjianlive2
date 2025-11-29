package org.eclipse.jetty.server.p566d;

import com.tomatolive.library.utils.ConstantUtils;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSessionActivationListener;
import javax.servlet.http.HttpSessionBindingEvent;
import javax.servlet.http.HttpSessionBindingListener;
import javax.servlet.http.HttpSessionContext;
import javax.servlet.http.HttpSessionEvent;
import org.eclipse.jetty.server.p566d.AbstractC20699c;
import org.eclipse.jetty.util.p574c.AbstractC20904e;

/* renamed from: org.eclipse.jetty.server.d.a */
/* loaded from: classes.dex */
public abstract class AbstractC20696a implements AbstractC20699c.AbstractC20702a {

    /* renamed from: a */
    static final AbstractC20904e f64316a = C20716i.f64448a;

    /* renamed from: b */
    private final AbstractC20699c f64317b;

    /* renamed from: c */
    private final String f64318c;

    /* renamed from: d */
    private final String f64319d;

    /* renamed from: e */
    private final Map<String, Object> f64320e;

    /* renamed from: f */
    private boolean f64321f;

    /* renamed from: g */
    private final long f64322g;

    /* renamed from: h */
    private long f64323h;

    /* renamed from: i */
    private long f64324i;

    /* renamed from: j */
    private long f64325j;

    /* renamed from: k */
    private boolean f64326k;

    /* renamed from: l */
    private boolean f64327l;

    /* renamed from: m */
    private long f64328m;

    /* renamed from: n */
    private boolean f64329n;

    /* renamed from: o */
    private int f64330o;

    @Override // org.eclipse.jetty.server.p566d.AbstractC20699c.AbstractC20702a
    /* renamed from: l */
    public AbstractC20696a mo4817l() {
        return this;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC20696a(AbstractC20699c cVar, HttpServletRequest httpServletRequest) {
        this.f64320e = new HashMap();
        this.f64317b = cVar;
        this.f64329n = true;
        this.f64322g = System.currentTimeMillis();
        this.f64318c = this.f64317b.f64359r.mo3940a(httpServletRequest, this.f64322g);
        this.f64319d = this.f64317b.f64359r.mo3941a(this.f64318c, httpServletRequest);
        long j = this.f64322g;
        this.f64324i = j;
        this.f64325j = j;
        this.f64330o = 1;
        this.f64328m = this.f64317b.f64356o > 0 ? this.f64317b.f64356o * 1000 : -1L;
        if (f64316a.mo3403b()) {
            AbstractC20904e eVar = f64316a;
            eVar.mo3394c("new session & id " + this.f64319d + ConstantUtils.PLACEHOLDER_STR_ONE + this.f64318c, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC20696a(AbstractC20699c cVar, long j, long j2, String str) {
        this.f64320e = new HashMap();
        this.f64317b = cVar;
        this.f64322g = j;
        this.f64318c = str;
        this.f64319d = this.f64317b.f64359r.mo3941a(this.f64318c, (HttpServletRequest) null);
        this.f64324i = j2;
        this.f64325j = j2;
        this.f64330o = 1;
        this.f64328m = this.f64317b.f64356o > 0 ? this.f64317b.f64356o * 1000 : -1L;
        if (f64316a.mo3403b()) {
            AbstractC20904e eVar = f64316a;
            eVar.mo3394c("new session " + this.f64319d + ConstantUtils.PLACEHOLDER_STR_ONE + this.f64318c, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: k */
    public void mo4787k() throws IllegalStateException {
        if (this.f64326k) {
            throw new IllegalStateException();
        }
    }

    /* renamed from: m */
    public long m4911m() {
        long j;
        synchronized (this) {
            j = this.f64324i;
        }
        return j;
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: a */
    public Object mo4931a(String str) {
        Object obj;
        synchronized (this) {
            mo4787k();
            obj = this.f64320e.get(str);
        }
        return obj;
    }

    /* renamed from: n */
    public int m4910n() {
        int size;
        synchronized (this) {
            mo4787k();
            size = this.f64320e.size();
        }
        return size;
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: g */
    public Enumeration<String> mo4915g() {
        Enumeration<String> enumeration;
        synchronized (this) {
            mo4787k();
            enumeration = Collections.enumeration(this.f64320e == null ? Collections.EMPTY_LIST : new ArrayList(this.f64320e.keySet()));
        }
        return enumeration;
    }

    /* renamed from: o */
    public Set<String> m4909o() {
        HashSet hashSet;
        synchronized (this) {
            hashSet = new HashSet(this.f64320e.keySet());
        }
        return hashSet;
    }

    /* renamed from: p */
    public long m4908p() {
        return this.f64323h;
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: a */
    public long mo4933a() throws IllegalStateException {
        return this.f64322g;
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: b */
    public String mo4928b() throws IllegalStateException {
        return this.f64317b.f64346F ? this.f64319d : this.f64318c;
    }

    /* renamed from: q */
    public String m4907q() {
        return this.f64319d;
    }

    /* renamed from: r */
    public String m4906r() {
        return this.f64318c;
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: c */
    public long mo4924c() throws IllegalStateException {
        mo4787k();
        return this.f64325j;
    }

    /* renamed from: a */
    public void m4932a(long j) {
        this.f64325j = j;
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: e */
    public int mo4919e() {
        mo4787k();
        return (int) (this.f64328m / 1000);
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: d */
    public ServletContext mo4922d() {
        return this.f64317b.f64365x;
    }

    @Override // javax.servlet.http.HttpSession
    @Deprecated
    /* renamed from: f */
    public HttpSessionContext mo4916f() throws IllegalStateException {
        mo4787k();
        return AbstractC20699c.f64340n;
    }

    @Override // javax.servlet.http.HttpSession
    @Deprecated
    /* renamed from: b */
    public Object mo4926b(String str) throws IllegalStateException {
        return mo4931a(str);
    }

    @Override // javax.servlet.http.HttpSession
    @Deprecated
    /* renamed from: h */
    public String[] mo4914h() throws IllegalStateException {
        synchronized (this) {
            mo4787k();
            if (this.f64320e == null) {
                return new String[0];
            }
            return (String[]) this.f64320e.keySet().toArray(new String[this.f64320e.size()]);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: s */
    public Map<String, Object> m4905s() {
        return this.f64320e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void m4930a(Map<String, Object> map) {
        this.f64320e.putAll(map);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public boolean mo4715b(long j) {
        synchronized (this) {
            if (this.f64326k) {
                return false;
            }
            this.f64329n = false;
            this.f64325j = this.f64324i;
            this.f64324i = j;
            if (this.f64328m <= 0 || this.f64325j <= 0 || this.f64325j + this.f64328m >= j) {
                this.f64330o++;
                return true;
            }
            mo4913i();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: t */
    public void mo4704t() {
        synchronized (this) {
            this.f64330o--;
            if (this.f64327l && this.f64330o <= 0) {
                mo4786v();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: u */
    public void mo4703u() throws IllegalStateException {
        boolean z = true;
        this.f64317b.mo4738b(this, true);
        synchronized (this) {
            if (!this.f64326k) {
                if (this.f64330o > 0) {
                    this.f64327l = true;
                }
            }
            z = false;
        }
        if (z) {
            mo4786v();
        }
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: i */
    public void mo4913i() throws IllegalStateException {
        this.f64317b.mo4738b(this, true);
        mo4786v();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: v */
    public void mo4786v() throws IllegalStateException {
        try {
            f64316a.mo3394c("invalidate {}", this.f64318c);
            if (m4902y()) {
                m4904w();
            }
            synchronized (this) {
                this.f64326k = true;
            }
        } catch (Throwable th) {
            synchronized (this) {
                this.f64326k = true;
                throw th;
            }
        }
    }

    /* renamed from: w */
    public void m4904w() {
        ArrayList arrayList;
        Object c;
        while (true) {
            Map<String, Object> map = this.f64320e;
            if (map == null || map.size() <= 0) {
                break;
            }
            synchronized (this) {
                arrayList = new ArrayList(this.f64320e.keySet());
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                String str = (String) it2.next();
                synchronized (this) {
                    c = m4923c(str, null);
                }
                m4917e(str, c);
                this.f64317b.m4876a(this, str, c, null);
            }
        }
        Map<String, Object> map2 = this.f64320e;
        if (map2 != null) {
            map2.clear();
        }
    }

    /* renamed from: x */
    public boolean m4903x() {
        return this.f64321f;
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: j */
    public boolean mo4912j() throws IllegalStateException {
        mo4787k();
        return this.f64329n;
    }

    @Override // javax.servlet.http.HttpSession
    @Deprecated
    /* renamed from: b */
    public void mo4925b(String str, Object obj) throws IllegalStateException {
        mo4717a(str, obj);
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: c */
    public void mo4712c(String str) {
        mo4717a(str, null);
    }

    @Override // javax.servlet.http.HttpSession
    @Deprecated
    /* renamed from: d */
    public void mo4921d(String str) throws IllegalStateException {
        mo4712c(str);
    }

    /* renamed from: c */
    protected Object m4923c(String str, Object obj) {
        return obj == null ? this.f64320e.remove(str) : this.f64320e.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: e */
    public Object m4918e(String str) {
        return this.f64320e.get(str);
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: a */
    public void mo4717a(String str, Object obj) {
        Object c;
        synchronized (this) {
            mo4787k();
            c = m4923c(str, obj);
        }
        if (obj == null || !obj.equals(c)) {
            if (c != null) {
                m4917e(str, c);
            }
            if (obj != null) {
                m4920d(str, obj);
            }
            this.f64317b.m4876a(this, str, c, obj);
        }
    }

    /* renamed from: a */
    public void m4929a(boolean z) {
        this.f64321f = z;
    }

    @Override // javax.servlet.http.HttpSession
    /* renamed from: a */
    public void mo4790a(int i) {
        this.f64328m = i * 1000;
    }

    public String toString() {
        return getClass().getName() + C16737c.f52579I + mo4928b() + "@" + hashCode();
    }

    /* renamed from: d */
    public void m4920d(String str, Object obj) {
        if (obj != null && (obj instanceof HttpSessionBindingListener)) {
            ((HttpSessionBindingListener) obj).valueBound(new HttpSessionBindingEvent(this, str));
        }
    }

    /* renamed from: y */
    public boolean m4902y() {
        return !this.f64326k;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: z */
    public void mo4702z() {
        synchronized (this) {
            this.f64323h = this.f64324i;
        }
    }

    /* renamed from: A */
    public int m4936A() {
        int i;
        synchronized (this) {
            i = this.f64330o;
        }
        return i;
    }

    /* renamed from: b */
    public void m4927b(int i) {
        synchronized (this) {
            this.f64330o = i;
        }
    }

    /* renamed from: e */
    public void m4917e(String str, Object obj) {
        if (obj != null && (obj instanceof HttpSessionBindingListener)) {
            ((HttpSessionBindingListener) obj).valueUnbound(new HttpSessionBindingEvent(this, str));
        }
    }

    /* renamed from: B */
    public void m4935B() {
        synchronized (this) {
            HttpSessionEvent httpSessionEvent = new HttpSessionEvent(this);
            for (Object obj : this.f64320e.values()) {
                if (obj instanceof HttpSessionActivationListener) {
                    ((HttpSessionActivationListener) obj).sessionWillPassivate(httpSessionEvent);
                }
            }
        }
    }

    /* renamed from: C */
    public void m4934C() {
        synchronized (this) {
            HttpSessionEvent httpSessionEvent = new HttpSessionEvent(this);
            for (Object obj : this.f64320e.values()) {
                if (obj instanceof HttpSessionActivationListener) {
                    ((HttpSessionActivationListener) obj).sessionDidActivate(httpSessionEvent);
                }
            }
        }
    }
}
