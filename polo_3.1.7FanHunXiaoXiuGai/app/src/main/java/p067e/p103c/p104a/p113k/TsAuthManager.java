package p067e.p103c.p104a.p113k;

import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;

/* renamed from: e.c.a.k.d0 */
/* loaded from: classes.dex */
public class TsAuthManager {

    /* renamed from: e */
    public static volatile TsAuthManager f13012e;

    /* renamed from: a */
    public String f13013a;

    /* renamed from: b */
    public long f13014b;

    /* renamed from: d */
    public boolean f13016d = true;

    /* renamed from: c */
    public long f13015c = 10800;

    /* renamed from: b */
    public static TsAuthManager m9509b() {
        if (f13012e == null) {
            synchronized (TsAuthManager.class) {
                if (f13012e == null) {
                    f13012e = new TsAuthManager();
                }
            }
        }
        return f13012e;
    }

    /* renamed from: a */
    public boolean m9511a() {
        return this.f13016d;
    }

    /* renamed from: a */
    public String m9510a(String str) {
        try {
            URL url = new URL(str);
            long longValue = new BigDecimal(this.f13014b).add(new BigDecimal(this.f13015c)).longValue();
            StringBuffer stringBuffer = new StringBuffer(url.getPath());
            stringBuffer.append("-");
            stringBuffer.append(longValue);
            stringBuffer.append("-0-0-");
            stringBuffer.append(this.f13013a);
            String a = Utils.m9502a(stringBuffer.toString());
            stringBuffer.setLength(0);
            stringBuffer.append(url.getProtocol());
            stringBuffer.append("://");
            stringBuffer.append(url.getHost());
            stringBuffer.append(url.getPath());
            stringBuffer.append("?auth_key=");
            stringBuffer.append(longValue);
            stringBuffer.append("-0-0-");
            stringBuffer.append(a);
            return stringBuffer.toString();
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return str;
        }
    }
}
