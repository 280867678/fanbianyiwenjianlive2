package com.pm.liquidlink.b;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.utils.DataHelper;
import kotlin.text.Typography;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public class b {
    private c a;
    private int b;
    private String c;
    private String d;
    private String e;

    public b() {
    }

    public b(c cVar, int i) {
        this.a = cVar;
        this.b = i;
    }

    public static b a(String str) {
        String str2;
        b bVar = new b();
        JSONObject jSONObject = new JSONObject(str);
        if (jSONObject.has(DataHelper.SP_NAME) && !jSONObject.isNull(DataHelper.SP_NAME)) {
            bVar.d(jSONObject.optString(DataHelper.SP_NAME));
        }
        int optInt = jSONObject.optInt("code", -2);
        if (optInt == 0) {
            bVar.a(c.SUCCESS);
            bVar.a(0);
            if (jSONObject.has(TtmlNode.TAG_BODY) && !jSONObject.isNull(TtmlNode.TAG_BODY)) {
                bVar.c(jSONObject.optString(TtmlNode.TAG_BODY));
            }
            if (jSONObject.has("msg") && !jSONObject.isNull("msg")) {
                str2 = jSONObject.optString("msg");
            }
            return bVar;
        }
        bVar.a(c.ERROR);
        bVar.a(-2);
        str2 = optInt + " : " + jSONObject.optString("msg");
        bVar.b(str2);
        return bVar;
    }

    public c a() {
        return this.a;
    }

    public void a(int i) {
        this.b = i;
    }

    public void a(c cVar) {
        this.a = cVar;
    }

    public int b() {
        return this.b;
    }

    public void b(String str) {
        this.d = str;
    }

    public String c() {
        return this.d;
    }

    public void c(String str) {
        this.c = str;
    }

    public String d() {
        return this.c;
    }

    public void d(String str) {
        this.e = str;
    }

    public String e() {
        return this.e;
    }

    public String toString() {
        return "{\"type\":" + this.a + ",\"code\":" + this.b + ",\"body\":\"" + this.c + Typography.quote + ",\"errMsg\":\"" + this.d + Typography.quote + ",\"config\":\"" + this.e + Typography.quote + '}';
    }
}
