package com.alipay.apmobilesecuritysdk.p098d;

import android.content.Context;
import com.alipay.apmobilesecuritysdk.p097c.C1582b;
import com.alipay.p101b.p102a.p103a.p106b.C1609b;
import com.alipay.p101b.p102a.p103a.p106b.C1611d;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alipay.apmobilesecuritysdk.d.d */
/* loaded from: classes.dex */
public final class C1587d {
    /* renamed from: a */
    public static synchronized Map<String, String> m33040a() {
        HashMap hashMap;
        synchronized (C1587d.class) {
            hashMap = new HashMap();
            try {
                new C1582b();
                hashMap.put("AE16", "");
            } catch (Throwable unused) {
            }
        }
        return hashMap;
    }

    /* renamed from: a */
    public static synchronized Map<String, String> m33039a(Context context) {
        HashMap hashMap;
        synchronized (C1587d.class) {
            C1611d.m32891a();
            C1609b.m32936a();
            hashMap = new HashMap();
            hashMap.put("AE1", C1611d.m32888b());
            StringBuilder sb = new StringBuilder();
            sb.append(C1611d.m32887c() ? "1" : "0");
            hashMap.put("AE2", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(C1611d.m32890a(context) ? "1" : "0");
            hashMap.put("AE3", sb2.toString());
            hashMap.put("AE4", C1611d.m32886d());
            hashMap.put("AE5", C1611d.m32885e());
            hashMap.put("AE6", C1611d.m32884f());
            hashMap.put("AE7", C1611d.m32883g());
            hashMap.put("AE8", C1611d.m32882h());
            hashMap.put("AE9", C1611d.m32881i());
            hashMap.put("AE10", C1611d.m32880j());
            hashMap.put("AE11", C1611d.m32879k());
            hashMap.put("AE12", C1611d.m32878l());
            hashMap.put("AE13", C1611d.m32877m());
            hashMap.put("AE14", C1611d.m32876n());
            hashMap.put("AE15", C1611d.m32875o());
            hashMap.put("AE21", C1609b.m32923g());
        }
        return hashMap;
    }
}
