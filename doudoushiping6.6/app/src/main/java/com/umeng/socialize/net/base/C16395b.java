package com.umeng.socialize.net.base;

import android.text.TextUtils;
import com.umeng.socialize.bean.C16300c;
import com.umeng.socialize.net.utils.AbstractC16446d;
import com.umeng.socialize.net.utils.C16443b;
import com.umeng.socialize.p418c.C16310c;
import com.umeng.socialize.utils.C16504c;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.umeng.socialize.net.base.b */
/* loaded from: classes5.dex */
public class C16395b extends AbstractC16446d {

    /* renamed from: d */
    protected static final String f51259d = "SocializeReseponse";

    /* renamed from: a */
    private int f51260a;

    /* renamed from: e */
    protected JSONObject f51261e;

    /* renamed from: f */
    public String f51262f;

    /* renamed from: g */
    public int f51263g;

    /* renamed from: d */
    public void m22956d() {
    }

    public C16395b(JSONObject jSONObject) {
        super(jSONObject);
        this.f51263g = C16300c.f50857b;
        this.f51261e = mo22833a(jSONObject);
        m22956d();
    }

    public C16395b(Integer num, JSONObject jSONObject) {
        this(jSONObject);
        this.f51260a = num == null ? -1 : num.intValue();
    }

    /* renamed from: a */
    public boolean m22961a() {
        return this.f51260a == 200;
    }

    /* renamed from: b */
    public boolean m22958b() {
        StringBuilder sb = new StringBuilder();
        sb.append("is http 200:");
        sb.append(this.f51263g == 200);
        C16504c.m22574c("umeng_share_response", sb.toString());
        return this.f51263g == 200;
    }

    /* renamed from: c */
    public JSONObject m22957c() {
        return this.f51261e;
    }

    /* renamed from: a */
    public JSONObject mo22833a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            this.f51263g = jSONObject.optInt("st", C16310c.f50901o);
            if (this.f51263g == 0) {
                C16504c.m22577b(f51259d, "no status code in response.");
                return null;
            }
            this.f51262f = jSONObject.optString("msg", "");
            String optString = jSONObject.optString("data", null);
            if (TextUtils.isEmpty(optString)) {
                return null;
            }
            if (this.f51263g != 200) {
                m22960a(optString);
            }
            return new JSONObject(optString);
        } catch (JSONException e) {
            e.printStackTrace();
            C16504c.m22577b(f51259d, "Data body can`t convert to json ");
            return null;
        }
    }

    /* renamed from: a */
    private void m22960a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                JSONObject jSONObject2 = jSONObject.getJSONObject(next);
                String string = jSONObject2.getString("msg");
                if (!TextUtils.isEmpty(string)) {
                    m22959a(next, string);
                } else {
                    m22959a(next, jSONObject2.getJSONObject("data").getString(C16443b.f51482S));
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: a */
    private void m22959a(String str, String str2) {
        C16504c.m22577b(f51259d, "error message -> " + str + " : " + str2);
    }
}
