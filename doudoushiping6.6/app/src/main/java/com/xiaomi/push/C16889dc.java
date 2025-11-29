package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import java.util.HashMap;

/* renamed from: com.xiaomi.push.dc */
/* loaded from: classes2.dex */
public class C16889dc {
    /* renamed from: a */
    public static void m20867a(Context context, String str, int i, String str2) {
        C17088m.m19613a(context).m19607a(new RunnableC16890dd(context, str, i, str2));
    }

    /* renamed from: a */
    private static void m20866a(Context context, HashMap<String, String> hashMap) {
        AbstractC16897dk a = C16894dh.m20838a(context).m20840a();
        if (a != null) {
            a.mo19472a(context, hashMap);
        }
    }

    /* renamed from: b */
    private static void m20864b(Context context, HashMap<String, String> hashMap) {
        AbstractC16897dk a = C16894dh.m20838a(context).m20840a();
        if (a != null) {
            a.mo19470c(context, hashMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m20863c(Context context, String str, int i, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("awake_info", str);
                hashMap.put("event_type", String.valueOf(i));
                hashMap.put("description", str2);
                int d = C16894dh.m20838a(context).m20826d();
                if (d != 1) {
                    if (d != 2) {
                        if (d == 3) {
                            m20866a(context, hashMap);
                        }
                    }
                    m20862c(context, hashMap);
                } else {
                    m20866a(context, hashMap);
                }
                m20864b(context, hashMap);
            } catch (Exception e) {
                AbstractC16662c.m22020a(e);
            }
        }
    }

    /* renamed from: c */
    private static void m20862c(Context context, HashMap<String, String> hashMap) {
        AbstractC16897dk a = C16894dh.m20838a(context).m20840a();
        if (a != null) {
            a.mo19471b(context, hashMap);
        }
    }
}
