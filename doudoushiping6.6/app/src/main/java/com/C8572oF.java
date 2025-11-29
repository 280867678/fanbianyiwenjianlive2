package com;

import android.text.TextUtils;
import arm.sa;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: ۖۖۢۖۖۢۢۖۖۖۢۖۢۢۢۖۖۖۖۢۖۢۢۖۖۖۖۖۢۖ */
/* renamed from: com.oF */
/* loaded from: classes6.dex */
public final class C8572oF {

    /* renamed from: b */
    public static final String f27651b;

    /* renamed from: c */
    public static final Map<String, List<sa>> f27652c;

    /* renamed from: a */
    public Map<String, List<sa>> f27653a = f27652c;

    static {
        String property = System.getProperty("http.agent");
        if (!TextUtils.isEmpty(property)) {
            int length = property.length();
            StringBuilder sb = new StringBuilder(property.length());
            for (int i = 0; i < length; i++) {
                char charAt = property.charAt(i);
                if ((charAt <= 31 && charAt != '\t') || charAt >= 127) {
                    charAt = '?';
                }
                sb.append(charAt);
            }
            property = sb.toString();
        }
        f27651b = property;
        HashMap hashMap = new HashMap(2);
        if (!TextUtils.isEmpty(f27651b)) {
            hashMap.put("User-Agent", Collections.singletonList(new C8573oG(f27651b)));
        }
        f27652c = Collections.unmodifiableMap(hashMap);
    }
}
