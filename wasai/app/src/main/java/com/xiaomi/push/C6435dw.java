package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.open.SocialConstants;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.dw */
/* loaded from: classes2.dex */
public class C6435dw {
    /* renamed from: a */
    public static void m2106a(Context context, String str, int i, String str2) {
        C6302ai.m2687a(context).m2678a(new RunnableC6436dx(context, str, i, str2));
    }

    /* renamed from: a */
    private static void m2105a(Context context, HashMap<String, String> hashMap) {
        AbstractC6444ee a = C6440ea.m2075a(context).m2078a();
        if (a != null) {
            a.mo618a(context, hashMap);
        }
    }

    /* renamed from: b */
    private static void m2103b(Context context, HashMap<String, String> hashMap) {
        AbstractC6444ee a = C6440ea.m2075a(context).m2078a();
        if (a != null) {
            a.mo616c(context, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m2102c(Context context, String str, int i, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("awake_info", str);
                hashMap.put("event_type", String.valueOf(i));
                hashMap.put(SocialConstants.PARAM_COMMENT, str2);
                switch (C6440ea.m2075a(context).m2079a()) {
                    case 1:
                        m2105a(context, hashMap);
                        break;
                    case 3:
                        m2105a(context, hashMap);
                    case 2:
                        m2101c(context, hashMap);
                        break;
                }
                m2103b(context, hashMap);
            } catch (Exception e) {
                AbstractC6188c.m3170a(e);
            }
        }
    }

    /* renamed from: c */
    private static void m2101c(Context context, HashMap<String, String> hashMap) {
        AbstractC6444ee a = C6440ea.m2075a(context).m2078a();
        if (a != null) {
            a.mo617b(context, hashMap);
        }
    }
}
