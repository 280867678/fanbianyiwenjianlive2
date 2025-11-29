package com.alipay.sdk.protocol;

import android.text.TextUtils;
import com.alipay.sdk.p114g.C1475b;
import com.alipay.sdk.p115h.C1478c;
import com.alipay.sdk.util.C1493g;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.protocol.b */
/* loaded from: classes.dex */
public class C1481b {

    /* renamed from: a */
    private EnumC1480a f9963a;

    /* renamed from: b */
    private String f9964b;

    /* renamed from: c */
    private String[] f9965c;

    public C1481b(String str) {
        this.f9964b = str;
    }

    public C1481b(String str, EnumC1480a aVar) {
        this.f9964b = str;
        this.f9963a = aVar;
    }

    /* renamed from: a */
    public static void m28715a(C1481b bVar) {
        String[] c = bVar.m28710c();
        if (c.length == 3 && TextUtils.equals("tid", c[0])) {
            C1478c a = C1478c.m28744a(C1475b.m28768a().m28766b());
            if (!TextUtils.isEmpty(c[1]) && !TextUtils.isEmpty(c[2])) {
                a.m28743a(c[1], c[2]);
            }
        }
    }

    /* renamed from: a */
    public static List<C1481b> m28713a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] b = m28711b(jSONObject.optString("name", ""));
        for (int i = 0; i < b.length; i++) {
            EnumC1480a a = EnumC1480a.m28717a(b[i]);
            if (a != EnumC1480a.None) {
                C1481b bVar = new C1481b(b[i], a);
                bVar.f9965c = m28714a(b[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String[] m28714a(String str) {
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
    private static String[] m28711b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(C1493g.f10006b);
        }
        return null;
    }

    /* renamed from: a */
    public String m28716a() {
        return this.f9964b;
    }

    /* renamed from: b */
    public EnumC1480a m28712b() {
        return this.f9963a;
    }

    /* renamed from: c */
    public String[] m28710c() {
        return this.f9965c;
    }
}
