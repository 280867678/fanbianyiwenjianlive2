package com.example.websocket.com.neovisionaries.p012ws.client;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* renamed from: com.example.websocket.com.neovisionaries.ws.client.SNIHelper */
/* loaded from: classes.dex */
public class SNIHelper {
    public static Constructor<?> sSNIHostNameConstructor;
    public static Method sSetServerNamesMethod;

    static {
        try {
            initialize();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Object createSNIHostName(String str) {
        return Misc.newInstance(sSNIHostNameConstructor, str);
    }

    public static List<Object> createSNIHostNames(String[] strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(createSNIHostName(str));
        }
        return arrayList;
    }

    public static void initialize() throws Exception {
        sSNIHostNameConstructor = Misc.getConstructor("javax.net.ssl.SNIHostName", new Class[]{String.class});
        sSetServerNamesMethod = Misc.getMethod("javax.net.ssl.SSLParameters", "setServerNames", new Class[]{List.class});
    }

    public static void setServerNames(SSLParameters sSLParameters, String[] strArr) {
        Misc.invoke(sSetServerNamesMethod, sSLParameters, createSNIHostNames(strArr));
    }

    public static void setServerNames(Socket socket, String[] strArr) {
        SSLParameters sSLParameters;
        if ((socket instanceof SSLSocket) && strArr != null && (sSLParameters = ((SSLSocket) socket).getSSLParameters()) != null) {
            setServerNames(sSLParameters, strArr);
        }
    }
}
