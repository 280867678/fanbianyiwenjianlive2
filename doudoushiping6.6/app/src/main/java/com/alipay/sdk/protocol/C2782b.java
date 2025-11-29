package com.alipay.sdk.protocol;

import android.text.TextUtils;
import com.alipay.sdk.p086g.C2775b;
import com.alipay.sdk.p087h.C2779d;
import com.alipay.sdk.util.C2794j;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.protocol.b */
/* loaded from: classes2.dex */
public class C2782b {

    /* renamed from: a */
    private EnumC2781a f5720a;

    /* renamed from: b */
    private String f5721b;

    /* renamed from: c */
    private String[] f5722c;

    public C2782b(String str) {
        this.f5721b = str;
    }

    public C2782b(String str, EnumC2781a aVar) {
        this.f5721b = str;
        this.f5720a = aVar;
    }

    /* renamed from: a */
    public static void m66603a(C2782b bVar) {
        String[] c = bVar.m66598c();
        if (c.length == 3 && TextUtils.equals("tid", c[0])) {
            C2779d a = C2779d.m66634a(C2775b.m66662a().m66660b());
            if (!TextUtils.isEmpty(c[1]) && !TextUtils.isEmpty(c[2])) {
                a.m66633a(c[1], c[2]);
            }
        }
    }

    /* renamed from: a */
    public static List<C2782b> m66601a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] b = m66599b(jSONObject.optString("name", ""));
        for (int i = 0; i < b.length; i++) {
            EnumC2781a a = EnumC2781a.m66605a(b[i]);
            if (a != EnumC2781a.None) {
                C2782b bVar = new C2782b(b[i], a);
                bVar.f5722c = m66602a(b[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String[] m66602a(String str) {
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
    private static String[] m66599b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(C2794j.f5764b);
        }
        return null;
    }

    /* renamed from: a */
    public String m66604a() {
        return this.f5721b;
    }

    /* renamed from: b */
    public EnumC2781a m66600b() {
        return this.f5720a;
    }

    /* renamed from: c */
    public String[] m66598c() {
        return this.f5722c;
    }
}
