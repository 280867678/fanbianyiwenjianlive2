package com.p054pm.liquidlink.p056b;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.utils.DataHelper;
import kotlin.text.Typography;
import org.json.JSONObject;

/* renamed from: com.pm.liquidlink.b.b */
/* loaded from: classes7.dex */
public class C3584b {

    /* renamed from: a */
    private EnumC3585c f1481a;

    /* renamed from: b */
    private int f1482b;

    /* renamed from: c */
    private String f1483c;

    /* renamed from: d */
    private String f1484d;

    /* renamed from: e */
    private String f1485e;

    public C3584b() {
    }

    public C3584b(EnumC3585c cVar, int i) {
        this.f1481a = cVar;
        this.f1482b = i;
    }

    /* renamed from: a */
    public static C3584b m1401a(String str) {
        String str2;
        C3584b bVar = new C3584b();
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has(DataHelper.SP_NAME) && !jSONObject.isNull(DataHelper.SP_NAME)) {
            bVar.m1395d(jSONObject.optString(DataHelper.SP_NAME));
        }
        int optInt = jSONObject.optInt("code", -2);
        if (optInt == 0) {
            bVar.m1402a(EnumC3585c.SUCCESS);
            bVar.m1403a(0);
            if (jSONObject.has(TtmlNode.TAG_BODY) && !jSONObject.isNull(TtmlNode.TAG_BODY)) {
                bVar.m1397c(jSONObject.optString(TtmlNode.TAG_BODY));
            }
            if (jSONObject.has("msg") && !jSONObject.isNull("msg")) {
                str2 = jSONObject.optString("msg");
            }
            return bVar;
        }
        bVar.m1402a(EnumC3585c.ERROR);
        bVar.m1403a(-2);
        str2 = optInt + " : " + jSONObject.optString("msg");
        bVar.m1399b(str2);
        return bVar;
    }

    /* renamed from: a */
    public EnumC3585c m1404a() {
        return this.f1481a;
    }

    /* renamed from: a */
    public void m1403a(int i) {
        this.f1482b = i;
    }

    /* renamed from: a */
    public void m1402a(EnumC3585c cVar) {
        this.f1481a = cVar;
    }

    /* renamed from: b */
    public int m1400b() {
        return this.f1482b;
    }

    /* renamed from: b */
    public void m1399b(String str) {
        this.f1484d = str;
    }

    /* renamed from: c */
    public String m1398c() {
        return this.f1484d;
    }

    /* renamed from: c */
    public void m1397c(String str) {
        this.f1483c = str;
    }

    /* renamed from: d */
    public String m1396d() {
        return this.f1483c;
    }

    /* renamed from: d */
    public void m1395d(String str) {
        this.f1485e = str;
    }

    /* renamed from: e */
    public String m1394e() {
        return this.f1485e;
    }

    public String toString() {
        return "{\"type\":" + this.f1481a + ",\"code\":" + this.f1482b + ",\"body\":\"" + this.f1483c + Typography.quote + ",\"errMsg\":\"" + this.f1484d + Typography.quote + ",\"config\":\"" + this.f1485e + Typography.quote + '}';
    }
}
