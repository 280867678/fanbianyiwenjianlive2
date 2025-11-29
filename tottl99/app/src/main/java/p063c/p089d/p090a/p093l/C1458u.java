package p063c.p089d.p090a.p093l;

import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.text.ParseException;
import org.json.JSONException;
import p063c.p118i.p187c.C2781p;
import p472k.C7675j;

/* renamed from: c.d.a.l.u */
/* loaded from: classes.dex */
public class C1458u {
    /* renamed from: a */
    private static String m7417a(C7675j c7675j) {
        return (c7675j.mo26301a() < 500 || c7675j.mo26301a() >= 600) ? (c7675j.mo26301a() < 400 || c7675j.mo26301a() >= 500) ? (c7675j.mo26301a() < 300 || c7675j.mo26301a() >= 400) ? c7675j.mo26302c() : "请求被重定向到其他页面" : "服务器无法处理请求" : "服务器处理请求出错";
    }

    /* renamed from: b */
    public static String m7418b(Throwable th) {
        if (th instanceof UnknownHostException) {
            return "网络不可用";
        }
        if (th instanceof SocketTimeoutException) {
            return "请求网络超时";
        }
        if (th instanceof C7675j) {
            return m7417a((C7675j) th);
        }
        if (!(th instanceof ParseException) && !(th instanceof JSONException) && !(th instanceof C2781p)) {
            return "未知错误";
        }
        return "数据解析错误" + th.getMessage();
    }
}
