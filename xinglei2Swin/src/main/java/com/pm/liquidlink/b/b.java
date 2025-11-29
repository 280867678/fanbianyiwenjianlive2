package com.pm.liquidlink.b;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.jess.arms.utils.DataHelper;
import kotlin.text.Typography;
import org.json.JSONObject;

public class b {
    private c a;
    private int b;
    private String c;
    private String d;
    private String e;

    public b(c cVar, int i) {
        this.a = cVar;
        this.b = i;
    }

    public static b a(String str) {
        b bVar = new b();
        JSONObject jSONObject = new JSONObject(str);
        str = DataHelper.SP_NAME;
        if (jSONObject.has(str) && !jSONObject.isNull(str)) {
            bVar.d(jSONObject.optString(str));
        }
        int optInt = jSONObject.optInt("code", -2);
        String str2 = "msg";
        if (optInt == 0) {
            bVar.a(c.a);
            bVar.a(0);
            str = TtmlNode.TAG_BODY;
            if (jSONObject.has(str) && !jSONObject.isNull(str)) {
                bVar.c(jSONObject.optString(str));
            }
            if (jSONObject.has(str2) && !jSONObject.isNull(str2)) {
                str = jSONObject.optString(str2);
            }
            return bVar;
        }
        bVar.a(c.ERROR);
        bVar.a(-2);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(optInt);
        stringBuilder.append(" : ");
        stringBuilder.append(jSONObject.optString(str2));
        str = stringBuilder.toString();
        bVar.b(str);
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
        StringBuilder stringBuilder = new StringBuilder("{");
        stringBuilder.append("\"type\":");
        stringBuilder.append(this.a);
        stringBuilder.append(",\"code\":");
        stringBuilder.append(this.b);
        stringBuilder.append(",\"body\":\"");
        stringBuilder.append(this.c);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"errMsg\":\"");
        stringBuilder.append(this.d);
        stringBuilder.append(Typography.quote);
        stringBuilder.append(",\"config\":\"");
        stringBuilder.append(this.e);
        stringBuilder.append(Typography.quote);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
