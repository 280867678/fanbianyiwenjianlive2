package com.tencent.wxop.stat;

import com.one.cucumber.constants.C8899c;
import com.tencent.wxop.stat.common.C13404l;
import com.tencent.wxop.stat.common.C13410r;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes5.dex */
public class StatAccount {
    public static final int CUSTOM_TYPE = 7;
    public static final int DEFAULT_TYPE = 0;
    public static final int EMAIL_TYPE = 6;
    public static final int PHONE_NUM_TYPE = 5;
    public static final int QQ_NUM_TYPE = 1;
    public static final int QQ_OPENID_TYPE = 3;
    public static final int WECHAT_ID_TYPE = 2;
    public static final int WECHAT_OPENID_TYPE = 4;

    /* renamed from: a */
    private String f46661a;

    /* renamed from: b */
    private int f46662b;

    /* renamed from: c */
    private String f46663c;

    /* renamed from: d */
    private String f46664d;

    public StatAccount(String str) {
        this.f46661a = "";
        this.f46662b = 0;
        this.f46663c = "";
        this.f46664d = "";
        this.f46661a = str;
    }

    public StatAccount(String str, int i) {
        this.f46661a = "";
        this.f46662b = 0;
        this.f46663c = "";
        this.f46664d = "";
        this.f46661a = str;
        this.f46662b = i;
    }

    public String getAccount() {
        return this.f46661a;
    }

    public int getAccountType() {
        return this.f46662b;
    }

    public String getExt() {
        return this.f46663c;
    }

    public String getExt1() {
        return this.f46664d;
    }

    public void setAccount(String str) {
        this.f46661a = str;
    }

    public void setAccountType(int i) {
        this.f46662b = i;
    }

    public void setExt(String str) {
        this.f46663c = str;
    }

    public void setExt1(String str) {
        this.f46664d = str;
    }

    public String toJsonString() {
        JSONObject jSONObject = new JSONObject();
        if (C13404l.m26240c(this.f46661a)) {
            try {
                C13410r.m26195a(jSONObject, "a", this.f46661a);
                jSONObject.put("t", this.f46662b);
                C13410r.m26195a(jSONObject, C8899c.C8901b.f28960e, this.f46663c);
                C13410r.m26195a(jSONObject, "e1", this.f46664d);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return jSONObject.toString();
    }

    public String toString() {
        return "StatAccount [account=" + this.f46661a + ", accountType=" + this.f46662b + ", ext=" + this.f46663c + ", ext1=" + this.f46664d + "]";
    }
}
