package org.apache.http.protocol;

import java.util.LinkedHashMap;
import java.util.Map;
import org.apache.http.util.Args;

/* loaded from: classes3.dex */
public class UriPatternMatcher<T> {

    /* renamed from: a */
    public final Map<String, T> f44201a = new LinkedHashMap();

    /* renamed from: a */
    public synchronized T m485a(String str) {
        T t;
        Args.m475a(str, "Request path");
        t = this.f44201a.get(str);
        if (t == null) {
            String str2 = null;
            for (String str3 : this.f44201a.keySet()) {
                if (m484a(str3, str) && (str2 == null || str2.length() < str3.length() || (str2.length() == str3.length() && str3.endsWith("*")))) {
                    t = this.f44201a.get(str3);
                    str2 = str3;
                }
            }
        }
        return t;
    }

    public String toString() {
        return this.f44201a.toString();
    }

    /* renamed from: a */
    public boolean m484a(String str, String str2) {
        if (str.equals("*")) {
            return true;
        }
        if (!str.endsWith("*") || !str2.startsWith(str.substring(0, str.length() - 1))) {
            return str.startsWith("*") && str2.endsWith(str.substring(1, str.length()));
        }
        return true;
    }
}
