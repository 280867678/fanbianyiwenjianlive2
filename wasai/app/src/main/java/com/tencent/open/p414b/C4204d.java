package com.tencent.open.p414b;

import android.os.SystemClock;
import com.tencent.open.utils.C4244k;

/* compiled from: ProGuard */
/* renamed from: com.tencent.open.b.d */
/* loaded from: classes.dex */
public class C4204d {

    /* renamed from: a */
    protected static C4204d f18917a;

    protected C4204d() {
    }

    /* renamed from: a */
    public static synchronized C4204d m5562a() {
        C4204d dVar;
        synchronized (C4204d.class) {
            if (f18917a == null) {
                f18917a = new C4204d();
            }
            dVar = f18917a;
        }
        return dVar;
    }

    /* renamed from: a */
    public void m5560a(String str, String str2, String str3, String str4, String str5, String str6) {
        C4207g.m5551a().m5549a(C4244k.m5459a(str, str3, str4, str5, str2, str6), str2, true);
    }

    /* renamed from: a */
    public void m5559a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        C4207g.m5551a().m5549a(C4244k.m5457a(str, str4, str5, str3, str2, str6, "", str7, str8, "", "", ""), str2, false);
    }

    /* renamed from: a */
    public void m5558a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10) {
        C4207g.m5551a().m5549a(C4244k.m5457a(str, str4, str5, str3, str2, str6, str7, "", "", str8, str9, str10), str2, false);
    }

    /* renamed from: a */
    public void m5561a(int i, String str, String str2, String str3, String str4, Long l, int i2, int i3, String str5) {
        long elapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
        if (l.longValue() == 0 || elapsedRealtime < 0) {
            elapsedRealtime = 0;
        }
        StringBuffer stringBuffer = new StringBuffer("https://huatuocode.huatuo.qq.com");
        stringBuffer.append("?domain=mobile.opensdk.com&cgi=opensdk&type=");
        stringBuffer.append(i);
        stringBuffer.append("&code=");
        stringBuffer.append(i2);
        stringBuffer.append("&time=");
        stringBuffer.append(elapsedRealtime);
        stringBuffer.append("&rate=");
        stringBuffer.append(i3);
        stringBuffer.append("&uin=");
        stringBuffer.append(str2);
        stringBuffer.append("&data=");
        C4207g.m5551a().m5544a(stringBuffer.toString(), "GET", C4244k.m5458a(String.valueOf(i), String.valueOf(i2), String.valueOf(elapsedRealtime), String.valueOf(i3), str, str2, str3, str4, str5), true);
    }
}
