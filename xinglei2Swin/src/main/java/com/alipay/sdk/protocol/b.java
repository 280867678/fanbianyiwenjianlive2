package com.alipay.sdk.protocol;

import android.text.TextUtils;
import com.alipay.sdk.util.i;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

public class b {
    private a a;
    private String b;
    private String[] c;

    public b(String str) {
        this.b = str;
    }

    public b(String str, a aVar) {
        this.b = str;
        this.a = aVar;
    }

    public static void a(b bVar) {
        bVar = bVar.c();
        if (bVar.length == 3) {
            if (TextUtils.equals("tid", bVar[0])) {
                com.alipay.sdk.tid.b a = com.alipay.sdk.tid.b.a(com.alipay.sdk.sys.b.a().b());
                if (!TextUtils.isEmpty(bVar[1])) {
                    if (!TextUtils.isEmpty(bVar[2])) {
                        a.a(bVar[1], bVar[2]);
                    }
                }
            }
        }
    }

    public static List<b> a(JSONObject jSONObject) {
        List<b> arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        jSONObject = b(jSONObject.optString("name", ""));
        for (int i = 0; i < jSONObject.length; i++) {
            a a = a.a(jSONObject[i]);
            if (a != a.None) {
                b bVar = new b(jSONObject[i], a);
                bVar.c = a(jSONObject[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    private static String[] a(String str) {
        List arrayList = new ArrayList();
        int indexOf = str.indexOf(40);
        int lastIndexOf = str.lastIndexOf(41);
        if (!(indexOf == -1 || lastIndexOf == -1)) {
            if (lastIndexOf > indexOf) {
                for (String trim : str.substring(indexOf + 1, lastIndexOf).split("' *, *'", -1)) {
                    String str2 = "";
                    arrayList.add(trim.trim().replaceAll("'", str2).replaceAll("\"", str2));
                }
                return (String[]) arrayList.toArray(new String[0]);
            }
        }
        return null;
    }

    private static String[] b(String str) {
        return !TextUtils.isEmpty(str) ? str.split(i.b) : null;
    }

    public String a() {
        return this.b;
    }

    public a b() {
        return this.a;
    }

    public String[] c() {
        return this.c;
    }
}
