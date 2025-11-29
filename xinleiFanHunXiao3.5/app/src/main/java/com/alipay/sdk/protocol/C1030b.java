package com.alipay.sdk.protocol;

import android.text.TextUtils;
import com.alipay.sdk.sys.C1033b;
import com.alipay.sdk.tid.C1035b;
import com.alipay.sdk.util.C1047i;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.protocol.b */
/* loaded from: classes.dex */
public class C1030b {

    /* renamed from: a */
    private EnumC1029a f561a;

    /* renamed from: b */
    private String f562b;

    /* renamed from: c */
    private String[] f563c;

    public C1030b(String str) {
        this.f562b = str;
    }

    public C1030b(String str, EnumC1029a aVar) {
        this.f562b = str;
        this.f561a = aVar;
    }

    /* renamed from: a */
    public static void m2110a(C1030b bVar) {
        String[] c = bVar.m2105c();
        if (c.length == 3 && TextUtils.equals("tid", c[0])) {
            C1035b a = C1035b.m2073a(C1033b.m2087a().m2085b());
            if (!TextUtils.isEmpty(c[1]) && !TextUtils.isEmpty(c[2])) {
                a.m2072a(c[1], c[2]);
            }
        }
    }

    /* renamed from: a */
    public static List<C1030b> m2108a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] b = m2106b(jSONObject.optString("name", ""));
        for (int i = 0; i < b.length; i++) {
            EnumC1029a a = EnumC1029a.m2112a(b[i]);
            if (a != EnumC1029a.None) {
                C1030b bVar = new C1030b(b[i], a);
                bVar.f563c = m2109a(b[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String[] m2109a(String str) {
        ArrayList arrayList = new ArrayList();
        int indexOf = str.indexOf(40);
        int lastIndexOf = str.lastIndexOf(41);
        if (indexOf == -1 || lastIndexOf == -1 || lastIndexOf <= indexOf) {
            return null;
        }
        for (String str2 : str.substring(indexOf + 1, lastIndexOf).split("' *, *'", -1)) {
            arrayList.add(str2.trim().replaceAll("'", "").replaceAll("\"", ""));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    /* renamed from: b */
    private static String[] m2106b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(C1047i.f649b);
        }
        return null;
    }

    /* renamed from: a */
    public String m2111a() {
        return this.f562b;
    }

    /* renamed from: b */
    public EnumC1029a m2107b() {
        return this.f561a;
    }

    /* renamed from: c */
    public String[] m2105c() {
        return this.f563c;
    }
}
