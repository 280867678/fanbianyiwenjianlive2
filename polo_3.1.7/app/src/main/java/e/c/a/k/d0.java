package e.c.a.k;

import java.math.BigDecimal;
import java.net.MalformedURLException;
import java.net.URL;

/* compiled from: TsAuthManager.java */
/* loaded from: classes.dex */
public class d0 {

    /* renamed from: e  reason: collision with root package name */
    public static volatile d0 f8572e;

    /* renamed from: a  reason: collision with root package name */
    public String f8573a;

    /* renamed from: b  reason: collision with root package name */
    public long f8574b;

    /* renamed from: d  reason: collision with root package name */
    public boolean f8576d = true;

    /* renamed from: c  reason: collision with root package name */
    public long f8575c = 10800;

    public static d0 b() {
        if (f8572e == null) {
            synchronized (d0.class) {
                if (f8572e == null) {
                    f8572e = new d0();
                }
            }
        }
        return f8572e;
    }

    public boolean a() {
        return this.f8576d;
    }

    public String a(String str) {
        try {
            URL url = new URL(str);
            long longValue = new BigDecimal(this.f8574b).add(new BigDecimal(this.f8575c)).longValue();
            StringBuffer stringBuffer = new StringBuffer(url.getPath());
            stringBuffer.append("-");
            stringBuffer.append(longValue);
            stringBuffer.append("-0-0-");
            stringBuffer.append(this.f8573a);
            String a2 = f0.a(stringBuffer.toString());
            stringBuffer.setLength(0);
            stringBuffer.append(url.getProtocol());
            stringBuffer.append("://");
            stringBuffer.append(url.getHost());
            stringBuffer.append(url.getPath());
            stringBuffer.append("?auth_key=");
            stringBuffer.append(longValue);
            stringBuffer.append("-0-0-");
            stringBuffer.append(a2);
            return stringBuffer.toString();
        } catch (MalformedURLException e2) {
            e2.printStackTrace();
            return str;
        }
    }
}
