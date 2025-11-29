package org.eclipse.jetty.security;

import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/* renamed from: org.eclipse.jetty.security.i */
/* loaded from: classes.dex */
public class C20640i<T> implements AbstractC20636e<T> {

    /* renamed from: a */
    private final String f64094a;

    /* renamed from: b */
    private final String f64095b;

    /* renamed from: c */
    private final Random f64096c = new SecureRandom();

    /* renamed from: d */
    private final Map<String, T> f64097d = new HashMap();

    public C20640i(String str, String str2) {
        this.f64094a = str;
        this.f64095b = str2 == null ? "/" : str2;
    }

    @Override // org.eclipse.jetty.security.AbstractC20636e
    /* renamed from: a */
    public T mo5254a(HttpServletRequest httpServletRequest) {
        Cookie[] C;
        for (Cookie cookie : httpServletRequest.mo3991C()) {
            if (this.f64094a.equals(cookie.getName())) {
                return this.f64097d.get(cookie.getValue());
            }
        }
        return null;
    }

    @Override // org.eclipse.jetty.security.AbstractC20636e
    /* renamed from: a */
    public void mo5255a(T t, HttpServletResponse httpServletResponse) {
        String l;
        synchronized (this.f64097d) {
            do {
                l = Long.toString(Math.abs(this.f64096c.nextLong()), ((int) (System.currentTimeMillis() % 7)) + 30);
            } while (this.f64097d.containsKey(l));
            this.f64097d.put(l, t);
        }
        Cookie cookie = new Cookie(this.f64094a, l);
        cookie.setPath(this.f64095b);
        httpServletResponse.mo3959a(cookie);
    }

    @Override // org.eclipse.jetty.security.AbstractC20636e
    /* renamed from: b */
    public void mo5253b(HttpServletRequest httpServletRequest) {
        Cookie[] C;
        for (Cookie cookie : httpServletRequest.mo3991C()) {
            if (this.f64094a.equals(cookie.getName())) {
                this.f64097d.remove(cookie.getValue());
                return;
            }
        }
    }
}
