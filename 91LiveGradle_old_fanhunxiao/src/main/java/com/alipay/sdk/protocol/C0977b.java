package com.alipay.sdk.protocol;

import android.text.TextUtils;
import com.alipay.sdk.sys.C0980b;
import com.alipay.sdk.tid.C0982b;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.protocol.b */
public class C0977b {

    /* renamed from: a */
    private EnumC0976a f1024a;

    /* renamed from: c */
    private String[] f1025c;

    public C0977b(String str, EnumC0976a aVar) {
        this.f1024a = aVar;
    }

    /* renamed from: a */
    public static void m1253a(C0977b bVar) {
        String[] c = bVar.mo12710c();
        if (c.length == 3 && TextUtils.equals("tid", c[0])) {
            C0982b a = C0982b.m1285a(C0980b.m1275a().mo12715b());
            if (!TextUtils.isEmpty(c[1]) && !TextUtils.isEmpty(c[2])) {
                a.mo12724a(c[1], c[2]);
            }
        }
    }

    /* renamed from: a */
    public static List<C0977b> m1252a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] b = m1255b(jSONObject.optString("name", ""));
        for (int i = 0; i < b.length; i++) {
            EnumC0976a a = EnumC0976a.m1251a(b[i]);
            if (a != EnumC0976a.None) {
                C0977b bVar = new C0977b(b[i], a);
                bVar.f1025c = m1254a(b[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String[] m1254a(String str) {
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
    private static String[] m1255b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(";");
        }
        return null;
    }

    /* renamed from: b */
    public EnumC0976a mo12709b() {
        return this.f1024a;
    }

    /* renamed from: c */
    public String[] mo12710c() {
        return this.f1025c;
    }
}
