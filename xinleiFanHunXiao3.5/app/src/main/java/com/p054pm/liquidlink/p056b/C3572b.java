package com.p054pm.liquidlink.p056b;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.utils.DataHelper;
import kotlin.text.Typography;
import org.json.JSONObject;

/* renamed from: com.pm.liquidlink.b.b */
/* loaded from: classes8.dex */
public class C3572b {

    /* renamed from: a */
    private EnumC3573c f1480a;

    /* renamed from: b */
    private int f1481b;

    /* renamed from: c */
    private String f1482c;

    /* renamed from: d */
    private String f1483d;

    /* renamed from: e */
    private String f1484e;

    public C3572b() {
    }

    public C3572b(EnumC3573c cVar, int i) {
        this.f1480a = cVar;
        this.f1481b = i;
    }

    /* renamed from: a */
    public static C3572b m1274a(String str) {
        String str2;
        C3572b bVar = new C3572b();
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has(DataHelper.SP_NAME) && !jSONObject.isNull(DataHelper.SP_NAME)) {
            bVar.m1268d(jSONObject.optString(DataHelper.SP_NAME));
        }
        int optInt = jSONObject.optInt("code", -2);
        if (optInt == 0) {
            bVar.m1275a(EnumC3573c.SUCCESS);
            bVar.m1276a(0);
            if (jSONObject.has(TtmlNode.TAG_BODY) && !jSONObject.isNull(TtmlNode.TAG_BODY)) {
                bVar.m1270c(jSONObject.optString(TtmlNode.TAG_BODY));
            }
            if (jSONObject.has("msg") && !jSONObject.isNull("msg")) {
                str2 = jSONObject.optString("msg");
            }
            return bVar;
        }
        bVar.m1275a(EnumC3573c.ERROR);
        bVar.m1276a(-2);
        str2 = optInt + " : " + jSONObject.optString("msg");
        bVar.m1272b(str2);
        return bVar;
    }

    /* renamed from: a */
    public EnumC3573c m1277a() {
        return this.f1480a;
    }

    /* renamed from: a */
    public void m1276a(int i) {
        this.f1481b = i;
    }

    /* renamed from: a */
    public void m1275a(EnumC3573c cVar) {
        this.f1480a = cVar;
    }

    /* renamed from: b */
    public int m1273b() {
        return this.f1481b;
    }

    /* renamed from: b */
    public void m1272b(String str) {
        this.f1483d = str;
    }

    /* renamed from: c */
    public String m1271c() {
        return this.f1483d;
    }

    /* renamed from: c */
    public void m1270c(String str) {
        this.f1482c = str;
    }

    /* renamed from: d */
    public String m1269d() {
        return this.f1482c;
    }

    /* renamed from: d */
    public void m1268d(String str) {
        this.f1484e = str;
    }

    /* renamed from: e */
    public String m1267e() {
        return this.f1484e;
    }

    public String toString() {
        return "{\"type\":" + this.f1480a + ",\"code\":" + this.f1481b + ",\"body\":\"" + this.f1482c + Typography.quote + ",\"errMsg\":\"" + this.f1483d + Typography.quote + ",\"config\":\"" + this.f1484e + Typography.quote + '}';
    }
}
