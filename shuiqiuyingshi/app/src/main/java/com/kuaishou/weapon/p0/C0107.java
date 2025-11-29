package com.kuaishou.weapon.p0;

import android.content.Context;
import android.text.TextUtils;
import org.json.JSONObject;

/* renamed from: com.kuaishou.weapon.p0.ʼᐧ  reason: contains not printable characters */
/* loaded from: classes6.dex */
public class C0107 {

    /* renamed from: com.kuaishou.weapon.p0.ʼᐧ$ʻ  reason: contains not printable characters */
    /* loaded from: classes6.dex */
    public static class C0108 implements AbstractC0124 {

        /* renamed from: ʻ  reason: contains not printable characters */
        public final /* synthetic */ boolean f118;

        /* renamed from: ʼ  reason: contains not printable characters */
        public final /* synthetic */ String f119;

        public C0108(boolean z, String str) {
            this.f118 = z;
            this.f119 = str;
        }

        @Override // com.kuaishou.weapon.p0.AbstractC0124
        /* renamed from: ʻ */
        public final void mo1553(String str) {
            if (this.f118) {
                TextUtils.isEmpty(this.f119);
            }
        }

        @Override // com.kuaishou.weapon.p0.AbstractC0124
        /* renamed from: ʼ */
        public final void mo1554(String str) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1596(Context context, String str) {
        try {
            m1597(context, str, null, false, true);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: ʻ  reason: contains not printable characters */
    public static void m1597(Context context, String str, String str2, boolean z, boolean z2) {
        JSONObject jSONObject;
        StringBuilder sb;
        try {
            String str3 = C0116.f138 + C0116.f142;
            String m1677 = C0126.m1677(context);
            if (!TextUtils.isEmpty(m1677)) {
                if (!C0116.m1615() || str2 == null) {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append("?");
                } else {
                    sb = new StringBuilder();
                    sb.append(str3);
                    sb.append("?logId=");
                    sb.append(str2);
                    sb.append("&");
                }
                sb.append(m1677);
                str3 = sb.toString();
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (z2) {
                jSONObject = new JSONObject();
                String m1464 = new C0068(context).m1464(str);
                if (!TextUtils.isEmpty(m1464)) {
                    jSONObject.put("data", m1464);
                }
            } else {
                jSONObject = new JSONObject(str);
            }
            C0117.m1616().mo1626(new C0119(str3, jSONObject), new C0108(z, str2));
        } catch (Throwable unused) {
        }
    }
}
