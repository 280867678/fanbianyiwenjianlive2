package org.apache.http.impl;

import org.apache.http.ConnectionReuseStrategy;
import org.apache.http.HttpResponse;
import org.apache.http.protocol.HttpContext;

/* loaded from: classes3.dex */
public class NoConnectionReuseStrategy implements ConnectionReuseStrategy {

    /* renamed from: a */
    public static final NoConnectionReuseStrategy f43072a = new NoConnectionReuseStrategy();

    @Override // org.apache.http.ConnectionReuseStrategy
    /* renamed from: a */
    public boolean mo1496a(HttpResponse httpResponse, HttpContext httpContext) {
        return false;
    }
}
