package p063c.p089d.p090a.p093l;

import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.ParseException;
import org.json.JSONException;
import p063c.p120j.p189c.C2823p;
import p475k.C8068j;

/* renamed from: c.d.a.l.v */
/* loaded from: classes.dex */
public class C1492v {
    /* renamed from: a */
    private static String m21641a(C8068j c8068j) {
        return (c8068j.m382a() < 500 || c8068j.m382a() >= 600) ? (c8068j.m382a() < 400 || c8068j.m382a() >= 500) ? (c8068j.m382a() < 300 || c8068j.m382a() >= 400) ? c8068j.m380c() : "请求被重定向到其他页面" : "服务器无法处理请求" : "服务器处理请求出错";
    }

    /* renamed from: b */
    public static String m21640b(Throwable th) {
        if (th instanceof UnknownHostException) {
            return "网络不可用";
        }
        if (th instanceof SocketTimeoutException) {
            return "请求网络超时";
        }
        if (th instanceof C8068j) {
            return m21641a((C8068j) th);
        }
        if (!(th instanceof ParseException) && !(th instanceof JSONException) && !(th instanceof C2823p)) {
            return "未知错误";
        }
        return "数据解析错误" + th.getMessage();
    }
}
