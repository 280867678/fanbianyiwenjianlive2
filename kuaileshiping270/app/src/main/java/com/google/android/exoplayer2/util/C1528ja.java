package com.google.android.exoplayer2.util;

import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.ja */
/* loaded from: classes6.dex */
public final class C1528ja {
    public static Map<String, List<String>> OooO00o(String str) {
        String[] split;
        C1779qa.OooO0OO(3, "InstallParser", "Parsing referrer map");
        if (str == null) {
            return Collections.emptyMap();
        }
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("&")) {
            String[] split2 = str2.split(FlacStreamMetadata.SEPARATOR);
            if (split2.length != 2) {
                C1779qa.OooO0OO(5, "InstallParser", "Invalid referrer Element: " + str2 + " in referrer tag " + str);
            } else {
                String decode = URLDecoder.decode(split2[0]);
                String decode2 = URLDecoder.decode(split2[1]);
                if (hashMap.get(decode) == null) {
                    hashMap.put(decode, new ArrayList());
                }
                ((List) hashMap.get(decode)).add(decode2);
            }
        }
        for (Map.Entry entry : hashMap.entrySet()) {
            C1779qa.OooO0OO(3, "InstallParser", "entry: " + ((String) entry.getKey()) + FlacStreamMetadata.SEPARATOR + entry.getValue());
        }
        StringBuilder sb = new StringBuilder();
        if (hashMap.get("utm_source") == null) {
            sb.append("Campaign Source is missing.\n");
        }
        if (hashMap.get("utm_medium") == null) {
            sb.append("Campaign Medium is missing.\n");
        }
        if (hashMap.get("utm_campaign") == null) {
            sb.append("Campaign Name is missing.\n");
        }
        if (sb.length() > 0) {
            C1779qa.OooO0OO(5, "InstallParser", "Detected missing referrer keys : " + sb.toString());
        }
        return hashMap;
    }
}
