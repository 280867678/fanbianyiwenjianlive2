package com.alipay.sdk.p207g;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.g.b */
/* loaded from: classes.dex */
public final class C1914b {

    /* renamed from: a */
    public EnumC1913a f8286a;

    /* renamed from: b */
    public String[] f8287b;

    /* renamed from: c */
    private String f8288c;

    private C1914b(String str, EnumC1913a aVar) {
        this.f8288c = str;
        this.f8286a = aVar;
    }

    /* renamed from: a */
    public static List<C1914b> m16411a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        if (jSONObject == null) {
            return arrayList;
        }
        String optString = jSONObject.optString("name", "");
        String[] strArr = null;
        if (!TextUtils.isEmpty(optString)) {
            strArr = optString.split(";");
        }
        for (int i = 0; i < strArr.length; i++) {
            EnumC1913a a = EnumC1913a.m16413a(strArr[i]);
            if (a != EnumC1913a.None) {
                C1914b bVar = new C1914b(strArr[i], a);
                bVar.f8287b = m16412a(strArr[i]);
                arrayList.add(bVar);
            }
        }
        return arrayList;
    }

    /* renamed from: a */
    private static String[] m16412a(String str) {
        ArrayList arrayList = new ArrayList();
        int indexOf = str.indexOf(40);
        int lastIndexOf = str.lastIndexOf(41);
        if (indexOf == -1 || lastIndexOf == -1 || lastIndexOf <= indexOf) {
            return null;
        }
        String[] split = str.substring(indexOf + 1, lastIndexOf).split(",");
        if (split != null) {
            for (int i = 0; i < split.length; i++) {
                if (!TextUtils.isEmpty(split[i])) {
                    arrayList.add(split[i].trim().replaceAll("'", "").replaceAll("\"", ""));
                }
            }
        }
        return (String[]) arrayList.toArray(new String[0]);
    }
}
