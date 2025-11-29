package com;

import arm.gk;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* compiled from: ۢۢۢۖۢۢۢۖۢۢۢۢۖۢۖۖۢۢۢۖۖۢۖۖۖۖۖۖۖۖ */
/* renamed from: com.iq */
/* loaded from: classes6.dex */
public final class C7697iq extends C7631hx {

    /* renamed from: c */
    public final Method f25628c;

    /* renamed from: d */
    public final Method f25629d;

    public C7697iq(Method method, Method method2) {
        this.f25628c = method;
        this.f25629d = method2;
    }

    /* renamed from: a */
    public static C7697iq m44064a() {
        try {
            return new C7697iq(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", new Class[0]));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    @Override // com.C7631hx
    /* renamed from: a */
    public void mo43709a(SSLSocket sSLSocket, String str, List<gk> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            List<String> a = C7631hx.m44270a(list);
            Method method = this.f25628c;
            Object[] objArr = new Object[1];
            ArrayList arrayList = (ArrayList) a;
            objArr[0] = arrayList.toArray(new String[arrayList.size()]);
            method.invoke(sSLParameters, objArr);
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }

    @Override // com.C7631hx
    /* renamed from: b */
    public String mo43708b(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f25629d.invoke(sSLSocket, new Object[0]);
            if (str == null) {
                return null;
            }
            if (str.equals("")) {
                return null;
            }
            return str;
        } catch (IllegalAccessException | InvocationTargetException unused) {
            throw new AssertionError();
        }
    }
}
