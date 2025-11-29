package com.amap.api.p213a.p214a;

import android.content.Context;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Locale;

/* renamed from: com.amap.api.a.a.kx */
/* loaded from: classes.dex */
public final class LocNetManager {

    /* renamed from: b */
    private static LocNetManager f10542b;

    /* renamed from: a */
    BaseNetManager f10543a;

    /* renamed from: c */
    private Context f10544c;

    /* renamed from: d */
    private int f10545d = 0;

    /* renamed from: e */
    private int f10546e = C2184lb.f10668f;

    /* renamed from: f */
    private boolean f10547f = false;

    /* renamed from: g */
    private int f10548g = 0;

    private LocNetManager(Context context) {
        this.f10543a = null;
        this.f10544c = null;
        try {
            HttpsDecisionUtil.m14963a().m14962a(context);
        } catch (Throwable unused) {
        }
        this.f10544c = context;
        this.f10543a = BaseNetManager.m14428a();
    }

    /* renamed from: a */
    public static LocNetManager m14155a(Context context) {
        if (f10542b == null) {
            f10542b = new LocNetManager(context);
        }
        return f10542b;
    }

    /* renamed from: a */
    public final ResponseEntity m14153a(LocationRequest kyVar) throws Throwable {
        long b = C2187le.m14097b();
        ResponseEntity a = this.f10543a.m14426a(kyVar, this.f10547f || C2187le.m14082e(this.f10544c));
        this.f10545d = Long.valueOf(C2187le.m14097b() - b).intValue();
        return a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final LocationRequest m14154a(Context context, byte[] bArr, String str) {
        String str2;
        String str3;
        try {
            HashMap hashMap = new HashMap(16);
            LocationRequest kyVar = new LocationRequest(context, C2184lb.m14129b());
            try {
                hashMap.put(HttpConstants.Header.CONTENT_TYPE, COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
                hashMap.put("Accept-Encoding", "gzip");
                hashMap.put("gzipped", "1");
                hashMap.put(HttpConstants.Header.CONNECTION, "Keep-Alive");
                hashMap.put(HttpConstants.Header.USER_AGENT, "AMAP_Location_SDK_Android 4.3.0");
                hashMap.put("KEY", AppInfo.m15053f(context));
                hashMap.put("enginever", "4.9");
                String a = ClientInfo.m15026a();
                String a2 = ClientInfo.m15022a(context, a, "key=" + AppInfo.m15053f(context));
                hashMap.put("ts", a);
                hashMap.put("scode", a2);
                hashMap.put("encr", "1");
                kyVar.m14148b(hashMap);
                kyVar.m14141k();
                kyVar.m14151a(String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "4.3.0", "loc", 3));
                kyVar.m14152a();
                kyVar.m14149b(str);
                kyVar.m14147b(C2187le.m14099a(bArr));
                kyVar.setProxy(ProxyUtil.m14924a(context));
                HashMap hashMap2 = new HashMap(16);
                hashMap2.put("output", "bin");
                hashMap2.put("policy", "3103");
                switch (this.f10548g) {
                    case 0:
                        hashMap2.remove("custom");
                        break;
                    case 1:
                        str2 = "custom";
                        str3 = "language:cn";
                        hashMap2.put(str2, str3);
                        break;
                    case 2:
                        str2 = "custom";
                        str3 = "language:en";
                        hashMap2.put(str2, str3);
                        break;
                    default:
                        hashMap2.remove("custom");
                        break;
                }
                kyVar.m14150a(hashMap2);
                kyVar.setConnectionTimeout(this.f10546e);
                kyVar.setSoTimeout(this.f10546e);
                if ((!this.f10547f && !C2187le.m14082e(context)) || !str.startsWith("http:")) {
                    return kyVar;
                }
                kyVar.m14149b(kyVar.getURL().replace("https:", "https:"));
                return kyVar;
            } catch (Throwable unused) {
                return kyVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public final void m14156a(long j, boolean z) {
        try {
            this.f10547f = z;
            try {
                HttpsDecisionUtil.m14963a().m14959a(z);
            } catch (Throwable unused) {
            }
            this.f10546e = Long.valueOf(j).intValue();
            this.f10548g = 0;
        } catch (Throwable th) {
            C2184lb.m14130a(th, "LocNetManager", "setOption");
        }
    }
}
