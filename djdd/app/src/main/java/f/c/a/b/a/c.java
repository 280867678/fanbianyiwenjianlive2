package f.c.a.b.a;

import com.ali.auth.third.login.LoginConstants;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: OpenNetworkConverter.java */
/* loaded from: classes.dex */
public final class c extends a {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, String> f11477a;

    static {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap(16);
        f11477a = concurrentHashMap;
        concurrentHashMap.put("x-sid", LoginConstants.SID);
        f11477a.put("x-t", LoginConstants.TIMESTAMP);
        f11477a.put("x-appkey", "appKey");
        f11477a.put("x-ttid", "ttid");
        f11477a.put("x-utdid", LoginConstants.UTDID);
        f11477a.put("x-sign", "sign");
        f11477a.put("x-pv", "pv");
        f11477a.put("x-uid", "uid");
        f11477a.put("x-features", "x-features");
        f11477a.put("x-open-biz", "open-biz");
        f11477a.put("x-mini-appkey", "mini-appkey");
        f11477a.put("x-req-appkey", "req-appkey");
        f11477a.put("x-open-biz-data", "open-biz-data");
        f11477a.put("x-act", "accessToken");
        f11477a.put("x-app-ver", "x-app-ver");
        f11477a.put("user-agent", "user-agent");
        f11477a.put("x-sgext", "x-sgext");
        f11477a.put("x-umt", "umt");
        f11477a.put("x-mini-wua", "x-mini-wua");
    }

    @Override // f.c.a.b.a.a
    protected final Map<String, String> a() {
        return f11477a;
    }
}
