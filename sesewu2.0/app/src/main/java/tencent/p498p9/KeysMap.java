package tencent.p498p9;

import java.util.HashMap;
import java.util.Map;
import tencent.p374l9.Logger;

/* renamed from: tencent.p9.b */
/* loaded from: classes.dex */
public class KeysMap {

    /* renamed from: a */
    public final Map<String, String> f17151a = new HashMap();

    /* renamed from: b */
    public final int f17152b;

    /* renamed from: c */
    public final int f17153c;

    public KeysMap(int i, int i2) {
        this.f17152b = i;
        this.f17153c = i2;
    }

    /* renamed from: a */
    public synchronized void m4937a(Map<String, String> map) {
        String str;
        int i = 0;
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            if (key != null) {
                int i2 = this.f17153c;
                String trim = key.trim();
                if (trim.length() > i2) {
                    trim = trim.substring(0, i2);
                }
                if (this.f17151a.size() >= this.f17152b && !this.f17151a.containsKey(trim)) {
                    i++;
                }
                String value = entry.getValue();
                Map<String, String> map2 = this.f17151a;
                if (value == null) {
                    str = "";
                } else {
                    int i3 = this.f17153c;
                    str = value.trim();
                    if (str.length() > i3) {
                        str = str.substring(0, i3);
                    }
                }
                map2.put(trim, str);
            } else {
                throw new IllegalArgumentException("Custom attribute key must not be null.");
            }
        }
        if (i > 0) {
            Logger.f13258a.m7183f("Ignored " + i + " entries when adding custom keys. Maximum allowable: " + this.f17152b);
        }
    }
}
