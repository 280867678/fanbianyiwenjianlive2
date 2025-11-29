package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼˉ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0097 {

    /* renamed from: com.kuaishou.weapon.p0.ʼˉ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static class C0098 implements AbstractC0124 {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ Context f67;

        public C0098(Context context) {
            this.f67 = context;
        }

        @Override // com.kuaishou.weapon.p0.AbstractC0124
        /* renamed from: ʻ  reason: contains not printable characters */
        public final void mo1553(String str) {
        }

        @Override // com.kuaishou.weapon.p0.AbstractC0124
        /* renamed from: ʼ  reason: contains not printable characters */
        public final void mo1554(String str) {
            C0097.m1551(this.f67, str);
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1551(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("result", 0) != 1) {
                return;
            }
            JSONObject jSONObject2 = new JSONObject(new C0068(context).m1462(jSONObject.getString("dataRsp")));
            String string = jSONObject2.getString("conjure");
            if (jSONObject2.getInt(NotificationCompat.CATEGORY_STATUS) != 1) {
                return;
            }
            C0085.m1530(context, string);
            C0085.m1532(context, string);
        } catch (Exception unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1552(Context context, String str, String str2, boolean z) {
        JSONObject jSONObject;
        String str3;
        try {
            String str4 = C0116.f138 + C0116.f143;
            String m1677 = C0126.m1677(context);
            if (!TextUtils.isEmpty(m1677)) {
                if (!C0116.m1615() || str2 == null) {
                    str3 = str4 + "?" + m1677;
                } else {
                    str3 = str4 + "?logId=" + str2 + "&" + m1677;
                }
                str4 = str3;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z) {
                jSONObject = new JSONObject();
                String m1464 = new C0068(context).m1464(str);
                if (!TextUtils.isEmpty(m1464)) {
                    jSONObject.put("data", m1464);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            C0129.m1680().m1681(new RunnableC0114(str4, jSONObject, new C0098(context)));
        } catch (Exception unused) {
        }
    }
}
