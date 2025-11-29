package p063c.p089d.p090a.p093l;

import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.ParseException;
import org.json.JSONException;
import p063c.p118i.p187c.C2799p;
import p469k.C7702j;

/* renamed from: c.d.a.l.u */
/* loaded from: classes.dex */
public class C1476u {
    /* renamed from: a */
    private static String m20628a(C7702j c7702j) {
        return (c7702j.m350a() < 500 || c7702j.m350a() >= 600) ? (c7702j.m350a() < 400 || c7702j.m350a() >= 500) ? (c7702j.m350a() < 300 || c7702j.m350a() >= 400) ? c7702j.m348c() : "请求被重定向到其他页面" : "服务器无法处理请求" : "服务器处理请求出错";
    }

    /* renamed from: b */
    public static String m20627b(Throwable th) {
        if (th instanceof UnknownHostException) {
            return "网络不可用";
        }
        if (th instanceof SocketTimeoutException) {
            return "请求网络超时";
        }
        if (th instanceof C7702j) {
            return m20628a((C7702j) th);
        }
        if (!(th instanceof ParseException) && !(th instanceof JSONException) && !(th instanceof C2799p)) {
            return "未知错误";
        }
        return "数据解析错误" + th.getMessage();
    }
}
