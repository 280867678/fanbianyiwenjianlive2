package com.squareup.okhttp.internal.p331a;

import com.squareup.okhttp.C11952s;
import com.squareup.okhttp.Protocol;
import java.net.Proxy;
import java.net.URL;
import org.eclipse.jetty.http.C20559q;

/* renamed from: com.squareup.okhttp.internal.a.j */
/* loaded from: classes5.dex */
public final class C11855j {
    private C11855j() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static String m32538a(C11952s sVar, Proxy.Type type, Protocol protocol) {
        StringBuilder sb = new StringBuilder();
        sb.append(sVar.m31980d());
        sb.append(' ');
        if (m32539a(sVar, type)) {
            sb.append(sVar.m31988a());
        } else {
            sb.append(m32537a(sVar.m31988a()));
        }
        sb.append(' ');
        sb.append(m32540a(protocol));
        return sb.toString();
    }

    /* renamed from: a */
    private static boolean m32539a(C11952s sVar, Proxy.Type type) {
        return !sVar.m31971j() && type == Proxy.Type.HTTP;
    }

    /* renamed from: a */
    public static String m32537a(URL url) {
        String file = url.getFile();
        if (file == null) {
            return "/";
        }
        if (file.startsWith("/")) {
            return file;
        }
        return "/" + file;
    }

    /* renamed from: a */
    public static String m32540a(Protocol protocol) {
        return protocol == Protocol.HTTP_1_0 ? C20559q.f63753b : C20559q.f63754c;
    }
}
