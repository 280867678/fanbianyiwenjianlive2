package com.google.android.gms.common.util;

import com.alipay.sdk.util.C1493g;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.HashMap;

@KeepForSdk
/* renamed from: com.google.android.gms.common.util.s */
/* loaded from: classes.dex */
public class C2969s {
    @KeepForSdk
    /* renamed from: a */
    public static void m18412a(StringBuilder sb, HashMap<String, String> hashMap) {
        sb.append("{");
        boolean z = true;
        for (String str : hashMap.keySet()) {
            if (!z) {
                sb.append(",");
            } else {
                z = false;
            }
            String str2 = hashMap.get(str);
            sb.append("\"");
            sb.append(str);
            sb.append("\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append("\"");
                sb.append(str2);
                sb.append("\"");
            }
        }
        sb.append(C1493g.f10008d);
    }
}
