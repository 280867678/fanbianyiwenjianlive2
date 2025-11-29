package org.eclipse.jetty.server.handler;

import com.fasterxml.jackson.core.C4781d;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.eclipse.jetty.http.PathMap;
import org.eclipse.jetty.server.AbstractC20789k;
import org.eclipse.jetty.server.AbstractC20790l;
import org.eclipse.jetty.server.C20681c;
import org.eclipse.jetty.server.C20801s;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.handler.e */
/* loaded from: classes.dex */
public class C20758e extends C20766j {

    /* renamed from: a */
    private static final AbstractC20904e f64554a = C20902d.m3444a(C20758e.class);

    /* renamed from: b */
    private volatile PathMap f64555b;

    /* renamed from: c */
    private Class<? extends C20751d> f64556c = C20751d.class;

    public C20758e() {
        super(true);
    }

    /* renamed from: a */
    public void m4414a() {
        AbstractC20789k[] kVarArr;
        Map map;
        PathMap pathMap = new PathMap();
        AbstractC20789k[] p = mo4256p();
        for (int i = 0; p != null && i < p.length; i++) {
            if (p[i] instanceof C20751d) {
                kVarArr = new AbstractC20789k[]{p[i]};
            } else if (p[i] instanceof AbstractC20790l) {
                kVarArr = ((AbstractC20790l) p[i]).mo4258a(C20751d.class);
            } else {
                continue;
            }
            for (AbstractC20789k kVar : kVarArr) {
                C20751d dVar = (C20751d) kVar;
                String k = dVar.m4461k();
                if (k == null || k.indexOf(44) >= 0 || k.startsWith("*")) {
                    throw new IllegalArgumentException("Illegal context spec:" + k);
                }
                if (!k.startsWith("/")) {
                    k = C4781d.f14060a + k;
                }
                if (k.length() > 1) {
                    if (k.endsWith("/")) {
                        k = k + "*";
                    } else if (!k.endsWith("/*")) {
                        k = k + "/*";
                    }
                }
                Object obj = pathMap.get(k);
                String[] f = dVar.m4474f();
                if (f != null && f.length > 0) {
                    if (obj instanceof Map) {
                        map = (Map) obj;
                    } else {
                        HashMap hashMap = new HashMap();
                        hashMap.put("*", obj);
                        pathMap.put(k, hashMap);
                        map = hashMap;
                    }
                    for (String str : f) {
                        map.put(str, LazyList.add(map.get(str), p[i]));
                    }
                } else if (obj instanceof Map) {
                    Map map2 = (Map) obj;
                    map2.put("*", LazyList.add(map2.get("*"), p[i]));
                } else {
                    pathMap.put(k, LazyList.add(obj, p[i]));
                }
            }
            continue;
        }
        this.f64555b = pathMap;
    }

    @Override // org.eclipse.jetty.server.handler.C20766j
    /* renamed from: a */
    public void mo4369a(AbstractC20789k[] kVarArr) {
        this.f64555b = null;
        super.mo4369a(kVarArr);
        if (isStarted()) {
            m4414a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // org.eclipse.jetty.server.handler.C20766j, org.eclipse.jetty.server.handler.AbstractC20742a, org.eclipse.jetty.util.p573b.C20886b, org.eclipse.jetty.util.p573b.AbstractC20884a
    public void doStart() throws Exception {
        m4414a();
        super.doStart();
    }

    @Override // org.eclipse.jetty.server.handler.C20766j, org.eclipse.jetty.server.AbstractC20789k
    /* renamed from: a */
    public void mo3899a(String str, C20801s sVar, HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) throws IOException, ServletException {
        String a;
        C20751d I;
        AbstractC20789k[] p = mo4256p();
        if (!(p == null || p.length == 0)) {
            C20681c X = sVar.m4190X();
            if (!X.m5013G() || (I = X.m5011I()) == null) {
                PathMap pathMap = this.f64555b;
                if (pathMap == null || str == null || !str.startsWith("/")) {
                    for (AbstractC20789k kVar : p) {
                        kVar.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                        if (sVar.m4149as()) {
                            return;
                        }
                    }
                    return;
                }
                Object lazyMatches = pathMap.getLazyMatches(str);
                for (int i = 0; i < LazyList.size(lazyMatches); i++) {
                    Object value = ((Map.Entry) LazyList.get(lazyMatches, i)).getValue();
                    if (value instanceof Map) {
                        Map map = (Map) value;
                        Object obj = map.get(m4413a(httpServletRequest.mo4127j()));
                        for (int i2 = 0; i2 < LazyList.size(obj); i2++) {
                            ((AbstractC20789k) LazyList.get(obj, i2)).mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                            if (sVar.m4149as()) {
                                return;
                            }
                        }
                        Object obj2 = map.get("*." + a.substring(a.indexOf(".") + 1));
                        for (int i3 = 0; i3 < LazyList.size(obj2); i3++) {
                            ((AbstractC20789k) LazyList.get(obj2, i3)).mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                            if (sVar.m4149as()) {
                                return;
                            }
                        }
                        Object obj3 = map.get("*");
                        for (int i4 = 0; i4 < LazyList.size(obj3); i4++) {
                            ((AbstractC20789k) LazyList.get(obj3, i4)).mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                            if (sVar.m4149as()) {
                                return;
                            }
                        }
                        continue;
                    } else {
                        for (int i5 = 0; i5 < LazyList.size(value); i5++) {
                            ((AbstractC20789k) LazyList.get(value, i5)).mo3899a(str, sVar, httpServletRequest, httpServletResponse);
                            if (sVar.m4149as()) {
                                return;
                            }
                        }
                        continue;
                    }
                }
                return;
            }
            I.mo3899a(str, sVar, httpServletRequest, httpServletResponse);
        }
    }

    /* renamed from: a */
    public C20751d m4412a(String str, String str2) {
        try {
            C20751d newInstance = this.f64556c.newInstance();
            newInstance.m4478e(str);
            newInstance.m4469g(str2);
            m4371a((AbstractC20789k) newInstance);
            return newInstance;
        } catch (Exception e) {
            f64554a.mo3393c(e);
            throw new Error(e);
        }
    }

    /* renamed from: b */
    public Class m4411b() {
        return this.f64556c;
    }

    /* renamed from: c */
    public void m4410c(Class cls) {
        if (cls == null || !C20751d.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException();
        }
        this.f64556c = cls;
    }

    /* renamed from: a */
    private String m4413a(String str) {
        if (str == null) {
            return null;
        }
        return str.endsWith(".") ? str.substring(0, str.length() - 1) : str;
    }
}
