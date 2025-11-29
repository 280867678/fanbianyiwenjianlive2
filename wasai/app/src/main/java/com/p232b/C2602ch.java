package com.p232b;

import android.content.Context;
import com.amap.api.maps.AMap;
import com.tencent.cos.xml.common.COSRequestHeaderKey;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Locale;

/* compiled from: LocNetManager.java */
/* renamed from: com.b.ch */
/* loaded from: classes.dex */
public final class C2602ch {

    /* renamed from: b */
    private static C2602ch f12824b;

    /* renamed from: a */
    C2539ao f12825a;

    /* renamed from: c */
    private Context f12826c;

    /* renamed from: d */
    private int f12827d = 0;

    /* renamed from: e */
    private int f12828e = C2607cm.f12958f;

    /* renamed from: f */
    private boolean f12829f = false;

    /* renamed from: g */
    private int f12830g = 0;

    private C2602ch(Context context) {
        this.f12825a = null;
        this.f12826c = null;
        try {
            C2644dj.m11783a().m11782a(context);
        } catch (Throwable unused) {
        }
        this.f12826c = context;
        this.f12825a = C2539ao.m12470a();
    }

    /* renamed from: a */
    public static C2602ch m12175a(Context context) {
        if (f12824b == null) {
            f12824b = new C2602ch(context);
        }
        return f12824b;
    }

    /* renamed from: a */
    public final int m12177a() {
        return this.f12827d;
    }

    /* renamed from: a */
    public final C2548at m12172a(C2603ci ciVar) throws Throwable {
        long b = C2613cu.m11989b();
        boolean z = this.f12829f || C2613cu.m11953j(this.f12826c);
        C2539ao aoVar = this.f12825a;
        C2548at a = C2539ao.m12468a(ciVar, z);
        this.f12827d = Long.valueOf(C2613cu.m11989b() - b).intValue();
        return a;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final C2603ci m12173a(Context context, byte[] bArr, String str, boolean z) {
        String str2;
        String str3;
        try {
            HashMap hashMap = new HashMap(16);
            C2603ci ciVar = new C2603ci(context, C2607cm.m12092b());
            try {
                hashMap.put(HttpConstants.Header.CONTENT_TYPE, COSRequestHeaderKey.APPLICATION_OCTET_STREAM);
                hashMap.put("Accept-Encoding", "gzip");
                hashMap.put("gzipped", "1");
                hashMap.put(HttpConstants.Header.CONNECTION, "Keep-Alive");
                hashMap.put(HttpConstants.Header.USER_AGENT, "AMAP_Location_SDK_Android 4.3.0");
                hashMap.put("KEY", C2627dd.m11852f(context));
                hashMap.put("enginever", "4.9");
                String a = C2638df.m11838a();
                String a2 = C2638df.m11837a(context, a, "key=" + C2627dd.m11852f(context));
                hashMap.put("ts", a);
                hashMap.put("scode", a2);
                hashMap.put("encr", "1");
                ciVar.f12831f = hashMap;
                String str4 = "loc";
                if (!z) {
                    str4 = "locf";
                }
                ciVar.f12838m = true;
                ciVar.f12836k = String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "4.3.0", str4, 3);
                ciVar.f12835j = z;
                ciVar.f12832g = str;
                ciVar.f12833h = C2613cu.m11991a(bArr);
                ciVar.m12444a(C2648dl.m11762a(context));
                HashMap hashMap2 = new HashMap(16);
                hashMap2.put("output", "bin");
                hashMap2.put("policy", "3103");
                switch (this.f12830g) {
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
                ciVar.f12837l = hashMap2;
                ciVar.m12445a(this.f12828e);
                ciVar.m12443b(this.f12828e);
                if ((!this.f12829f && !C2613cu.m11953j(context)) || !str.startsWith("http:")) {
                    return ciVar;
                }
                ciVar.f12832g = ciVar.mo11579c().replace("https:", "https:");
                return ciVar;
            } catch (Throwable unused) {
                return ciVar;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* renamed from: a */
    public final String m12174a(Context context, double d, double d2) {
        byte[] bArr;
        String str;
        String str2;
        try {
            HashMap hashMap = new HashMap(16);
            C2603ci ciVar = new C2603ci(context, C2607cm.m12092b());
            hashMap.clear();
            hashMap.put(HttpConstants.Header.CONTENT_TYPE, HttpConstants.ContentType.X_WWW_FORM_URLENCODED);
            hashMap.put(HttpConstants.Header.CONNECTION, "Keep-Alive");
            hashMap.put(HttpConstants.Header.USER_AGENT, "AMAP_Location_SDK_Android 4.3.0");
            HashMap hashMap2 = new HashMap(16);
            hashMap2.put("custom", "26260A1F00020002");
            hashMap2.put("key", C2627dd.m11852f(context));
            switch (this.f12830g) {
                case 0:
                    hashMap2.remove("language");
                    break;
                case 1:
                    str = "language";
                    str2 = "zh-CN";
                    hashMap2.put(str, str2);
                    break;
                case 2:
                    str = "language";
                    str2 = AMap.ENGLISH;
                    hashMap2.put(str, str2);
                    break;
                default:
                    hashMap2.remove("language");
                    break;
            }
            String a = C2638df.m11838a();
            String a2 = C2638df.m11837a(context, a, C2653do.m11717b(hashMap2));
            hashMap2.put("ts", a);
            hashMap2.put("scode", a2);
            ciVar.m12170b(("output=json&radius=1000&extensions=all&location=" + d2 + "," + d).getBytes("UTF-8"));
            ciVar.f12838m = false;
            ciVar.f12835j = true;
            ciVar.f12836k = String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s&loc_channel=%s", "4.3.0", "loc", 3);
            ciVar.f12837l = hashMap2;
            ciVar.f12831f = hashMap;
            ciVar.m12444a(C2648dl.m11762a(context));
            ciVar.m12445a(C2607cm.f12958f);
            ciVar.m12443b(C2607cm.f12958f);
            if (C2613cu.m11953j(context)) {
                ciVar.f12832g = "http://restapi.amap.com/v3/geocode/regeo".replace("http:", "https:");
                C2539ao aoVar = this.f12825a;
                bArr = C2539ao.m12469a(ciVar);
            } else {
                ciVar.f12832g = "http://restapi.amap.com/v3/geocode/regeo";
                C2539ao aoVar2 = this.f12825a;
                bArr = C2539ao.m12467b(ciVar);
            }
            return new String(bArr, "utf-8");
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public final void m12176a(long j, boolean z, int i) {
        try {
            this.f12829f = z;
            try {
                C2644dj.m11783a().m11779a(z);
            } catch (Throwable unused) {
            }
            this.f12828e = Long.valueOf(j).intValue();
            this.f12830g = i;
        } catch (Throwable th) {
            C2607cm.m12093a(th, "LocNetManager", "setOption");
        }
    }
}
