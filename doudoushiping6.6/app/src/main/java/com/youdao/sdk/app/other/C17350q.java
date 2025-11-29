package com.youdao.sdk.app.other;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

/* renamed from: com.youdao.sdk.app.other.q */
/* loaded from: classes5.dex */
public class C17350q {
    /* renamed from: a */
    public static List<NameValuePair> m18660a(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        if (!(map == null || map.size() == 0)) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (!(key == null || value == null)) {
                    arrayList.add(new BasicNameValuePair(key, value));
                }
            }
        }
        return arrayList;
    }
}
