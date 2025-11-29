package com.amap.api.p213a.p214a;

import android.content.Context;

/* renamed from: com.amap.api.a.a.ji */
/* loaded from: classes.dex */
public class OfflineLocEntity {

    /* renamed from: a */
    private Context f10333a;

    /* renamed from: b */
    private SDKInfo f10334b;

    /* renamed from: c */
    private String f10335c;

    public OfflineLocEntity(Context context, SDKInfo glVar, String str) {
        this.f10333a = context.getApplicationContext();
        this.f10334b = glVar;
        this.f10335c = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public byte[] m14369a() {
        return C2109gm.m14882a(m14368a(this.f10333a, this.f10334b, this.f10335c));
    }

    /* renamed from: a */
    private static String m14368a(Context context, SDKInfo glVar, String str) {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("\"sdkversion\":\"");
            sb.append(glVar.m14907c());
            sb.append("\",\"product\":\"");
            sb.append(glVar.m14913a());
            sb.append("\",\"nt\":\"");
            sb.append(DeviceInfo.m14998e(context));
            sb.append("\",\"details\":");
            sb.append(str);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return sb.toString();
    }
}
