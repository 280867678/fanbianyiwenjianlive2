package com.google.zxing.client.result;

/* loaded from: classes2.dex */
public abstract class ParsedResult {
    /* renamed from: a */
    public static void m15140a(String str, StringBuilder sb) {
        if (str != null && !str.isEmpty()) {
            if (sb.length() > 0) {
                sb.append('\n');
            }
            sb.append(str);
        }
    }

    /* renamed from: a */
    public abstract String mo15138a();

    public final String toString() {
        return mo15138a();
    }

    /* renamed from: a */
    public static void m15139a(String[] strArr, StringBuilder sb) {
        if (strArr != null) {
            for (String str : strArr) {
                m15140a(str, sb);
            }
        }
    }
}
