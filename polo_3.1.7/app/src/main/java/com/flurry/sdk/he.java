package com.flurry.sdk;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class he extends jn {
    public he(jp jpVar) {
        super(jpVar);
    }

    @Override // com.flurry.sdk.jq
    public final jo a() {
        return jo.SESSION_PROPERTIES;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01fa  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0209  */
    @android.annotation.TargetApi(18)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.String>> a(com.flurry.sdk.bf r11) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.flurry.sdk.he.a(com.flurry.sdk.bf):java.util.Map");
    }

    public static Map<String, String> a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(LitePalParser.ATTR_VALUE, str);
        return hashMap;
    }
}
