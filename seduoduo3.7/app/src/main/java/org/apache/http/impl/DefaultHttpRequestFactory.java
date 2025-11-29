package org.apache.http.impl;

import org.apache.http.HttpRequest;
import org.apache.http.HttpRequestFactory;
import org.apache.http.MethodNotSupportedException;
import org.apache.http.RequestLine;
import org.apache.http.message.BasicHttpEntityEnclosingRequest;
import org.apache.http.message.BasicHttpRequest;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class DefaultHttpRequestFactory implements HttpRequestFactory {

    /* renamed from: a */
    public static final DefaultHttpRequestFactory f43059a = new DefaultHttpRequestFactory();

    /* renamed from: b */
    public static final String[] f43060b = {"GET"};

    /* renamed from: c */
    public static final String[] f43061c = {"POST", "PUT"};

    /* renamed from: d */
    public static final String[] f43062d = {"HEAD", "OPTIONS", "DELETE", "TRACE", "CONNECT"};

    /* renamed from: e */
    public static final String[] f43063e = {"PATCH"};

    /* renamed from: a */
    public static boolean m1670a(String[] strArr, String str) {
        for (String str2 : strArr) {
            if (str2.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    @Override // org.apache.http.HttpRequestFactory
    /* renamed from: a */
    public HttpRequest mo1671a(RequestLine requestLine) throws MethodNotSupportedException {
        Args.m475a(requestLine, "Request line");
        String method = requestLine.getMethod();
        if (m1670a(f43060b, method)) {
            return new BasicHttpRequest(requestLine);
        }
        if (m1670a(f43061c, method)) {
            return new BasicHttpEntityEnclosingRequest(requestLine);
        }
        if (m1670a(f43062d, method)) {
            return new BasicHttpRequest(requestLine);
        }
        if (m1670a(f43063e, method)) {
            return new BasicHttpEntityEnclosingRequest(requestLine);
        }
        throw new MethodNotSupportedException(method + " method not supported");
    }
}
