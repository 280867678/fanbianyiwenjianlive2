package org.eclipse.jetty.server;

import javax.servlet.http.Cookie;
import org.eclipse.jetty.util.LazyList;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.server.i */
/* loaded from: classes.dex */
public class C20785i {

    /* renamed from: c */
    private static final AbstractC20904e f64638c = C20902d.m3444a(C20785i.class);

    /* renamed from: a */
    Object f64639a;

    /* renamed from: b */
    int f64640b;

    /* renamed from: d */
    private Cookie[] f64641d;

    /* renamed from: e */
    private Cookie[] f64642e;

    /* renamed from: a */
    public Cookie[] m4270a() {
        Object obj;
        Cookie[] cookieArr = this.f64641d;
        if (cookieArr != null) {
            return cookieArr;
        }
        if (this.f64642e == null || (obj = this.f64639a) == null || this.f64640b != LazyList.size(obj)) {
            m4266c();
        } else {
            this.f64641d = this.f64642e;
        }
        Cookie[] cookieArr2 = this.f64641d;
        this.f64642e = cookieArr2;
        return cookieArr2;
    }

    /* renamed from: a */
    public void m4268a(Cookie[] cookieArr) {
        this.f64641d = cookieArr;
        this.f64642e = null;
        this.f64639a = null;
        this.f64640b = 0;
    }

    /* renamed from: b */
    public void m4267b() {
        this.f64641d = null;
        this.f64640b = 0;
    }

    /* renamed from: a */
    public void m4269a(String str) {
        if (str != null) {
            String trim = str.trim();
            if (trim.length() != 0) {
                int size = LazyList.size(this.f64639a);
                int i = this.f64640b;
                if (size > i) {
                    if (!trim.equals(LazyList.get(this.f64639a, i))) {
                        while (true) {
                            int size2 = LazyList.size(this.f64639a);
                            int i2 = this.f64640b;
                            if (size2 <= i2) {
                                break;
                            }
                            this.f64639a = LazyList.remove(this.f64639a, i2);
                        }
                    } else {
                        this.f64640b++;
                        return;
                    }
                }
                this.f64641d = null;
                this.f64642e = null;
                Object obj = this.f64639a;
                int i3 = this.f64640b;
                this.f64640b = i3 + 1;
                this.f64639a = LazyList.add(obj, i3, trim);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x010c A[ADDED_TO_REGION] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    protected void m4266c() {
        /*
            Method dump skipped, instructions count: 430
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: org.eclipse.jetty.server.C20785i.m4266c():void");
    }
}
