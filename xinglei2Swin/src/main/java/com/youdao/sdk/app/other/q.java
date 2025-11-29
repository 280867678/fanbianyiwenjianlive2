package com.youdao.sdk.app.other;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

public class q {
    public static List<NameValuePair> a(Map<String, String> map) {
        List<NameValuePair> arrayList = new ArrayList();
        if (map != null) {
            if (map.size() != 0) {
                map = map.entrySet().iterator();
                while (map.hasNext()) {
                    Entry entry = (Entry) map.next();
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    if (!(str == null || str2 == null)) {
                        arrayList.add(new BasicNameValuePair(str, str2));
                    }
                }
            }
        }
        return arrayList;
    }
}
