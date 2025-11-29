package com.alipay.sdk.app.p200a;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.hms.framework.common.ContainerUtils;

/* renamed from: com.alipay.sdk.app.a.a */
/* loaded from: classes.dex */
public final class C1869a {

    /* renamed from: a */
    private static C1871c f8189a;

    /* renamed from: a */
    public static void m16489a(Context context) {
        if (f8189a == null) {
            f8189a = new C1871c(context);
        }
    }

    /* renamed from: a */
    public static synchronized void m16488a(Context context, String str) {
        String str2;
        String str3;
        String str4;
        synchronized (C1869a.class) {
            if (f8189a != null) {
                C1871c cVar = f8189a;
                if (TextUtils.isEmpty(cVar.f8200i)) {
                    str2 = "";
                } else {
                    String[] split = str.split(ContainerUtils.FIELD_DELIMITER);
                    if (split != null) {
                        str4 = null;
                        str3 = null;
                        for (String str5 : split) {
                            String[] split2 = str5.split(ContainerUtils.KEY_VALUE_DELIMITER);
                            if (split2 != null && split2.length == 2) {
                                if (split2[0].equalsIgnoreCase("partner")) {
                                    split2[1].replace("\"", "");
                                } else if (split2[0].equalsIgnoreCase("out_trade_no")) {
                                    str4 = split2[1].replace("\"", "");
                                } else if (split2[0].equalsIgnoreCase("trade_no")) {
                                    str3 = split2[1].replace("\"", "");
                                }
                            }
                        }
                    } else {
                        str4 = null;
                        str3 = null;
                    }
                    String a = C1871c.m16483a(str3);
                    String a2 = C1871c.m16483a(str4);
                    cVar.f8193b = String.format("%s,%s,-,%s,-,-,-", a, a2, C1871c.m16483a(a2));
                    str2 = String.format("[(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s),(%s)]", cVar.f8192a, cVar.f8193b, cVar.f8194c, cVar.f8195d, cVar.f8196e, cVar.f8197f, cVar.f8198g, cVar.f8199h, cVar.f8200i, cVar.f8201j);
                }
                new Thread(new RunnableC1870b(context, str2)).start();
                f8189a = null;
            }
        }
    }

    /* renamed from: a */
    public static void m16485a(String str, Throwable th) {
        if (f8189a != null && th.getClass() != null) {
            f8189a.m16480a(str, th.getClass().getSimpleName(), th);
        }
    }

    /* renamed from: a */
    public static void m16486a(String str, String str2, Throwable th) {
        C1871c cVar = f8189a;
        if (cVar != null) {
            cVar.m16480a(str, str2, th);
        }
    }

    /* renamed from: a */
    public static void m16487a(String str, String str2, String str3) {
        C1871c cVar = f8189a;
        if (cVar != null) {
            cVar.m16482a(str, str2, str3);
        }
    }
}
