package com.alipay.sdk.protocol;

import android.text.TextUtils;
import com.alipay.sdk.p121g.C1687b;
import com.alipay.sdk.p122h.C1690c;
import com.alipay.sdk.util.C1705g;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.protocol.b */
/* loaded from: classes.dex */
public class C1693b {

    /* renamed from: a */
    private EnumC1692a f11493a;

    /* renamed from: b */
    private String f11494b;

    /* renamed from: c */
    private String[] f11495c;

    public C1693b(String str) {
        this.f11494b = str;
    }

    public C1693b(String str, EnumC1692a aVar) {
        this.f11494b = str;
        this.f11493a = aVar;
    }

    /* renamed from: a */
    public static void m32559a(C1693b bVar) {
        String[] c = bVar.m32554c();
        if (c.length == 3 && TextUtils.equals("tid", c[0])) {
            C1690c a = C1690c.m32588a(C1687b.m32612a().m32610b());
            if (!TextUtils.isEmpty(c[1]) && !TextUtils.isEmpty(c[2])) {
                a.m32587a(c[1], c[2]);
            }
        }
    }

    /* renamed from: a */
    public static List<C1693b> m32557a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String[] b = m32555b(jSONObject.optString("name", ""));
        for (int i = 0; i < b.length; i++) {
            EnumC1692a a = EnumC1692a.m32561a(b[i]);
            if (a != EnumC1692a.None) {
                C1693b bVar = new C1693b(b[i], a);
                bVar.f11495c = m32558a(b[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String[] m32558a(String str) {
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
    private static String[] m32555b(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(C1705g.f11536b);
        }
        return null;
    }

    /* renamed from: a */
    public String m32560a() {
        return this.f11494b;
    }

    /* renamed from: b */
    public EnumC1692a m32556b() {
        return this.f11493a;
    }

    /* renamed from: c */
    public String[] m32554c() {
        return this.f11495c;
    }
}
