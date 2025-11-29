package defpackage;

import cn.jiguang.net.HttpUtils;

/* compiled from: DomainServer.java */
/* renamed from: xk  reason: default package */
/* loaded from: classes.dex */
public class xk {
    private static xk a;

    public static xk l() {
        if (a == null) {
            a = new xk();
        }
        return a;
    }

    public synchronized String a(String str) {
        String a2 = vk.a(str);
        if (!a2.endsWith(HttpUtils.PATHS_SEPARATOR)) {
            a2 = a2 + HttpUtils.PATHS_SEPARATOR;
        }
        if (!"ttViewPicture".equals(str) && !"ttViewVideo".equals(str)) {
            return a2;
        }
        return b(a2);
    }

    public synchronized String b(String str) {
        if (!str.endsWith(HttpUtils.PATHS_SEPARATOR)) {
            return str;
        }
        return b(str.substring(0, str.length() - 1));
    }

    public synchronized String c() {
        return a("liveUpload");
    }

    public synchronized String d() {
        return a("p2pDomain");
    }

    public synchronized String e() {
        return a("reportServer");
    }

    public synchronized String f() {
        String a2;
        a2 = vk.a();
        if (!a2.endsWith(HttpUtils.PATHS_SEPARATOR)) {
            a2 = a2 + HttpUtils.PATHS_SEPARATOR;
        }
        return a2;
    }

    public synchronized String g() {
        return a("share");
    }

    public synchronized String h() {
        return a("ttUpload");
    }

    public synchronized String i() {
        return a("ttViewPicture");
    }

    public synchronized String j() {
        return a("ttViewVideo");
    }

    public synchronized String k() {
        return a("website");
    }

    public synchronized String b() {
        return a("liveServer");
    }

    public synchronized String a() {
        return a("livePicture");
    }
}
