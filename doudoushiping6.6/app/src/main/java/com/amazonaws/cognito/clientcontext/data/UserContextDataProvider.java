package com.amazonaws.cognito.clientcontext.data;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.alipay.sdk.p087h.C2779d;
import com.amazonaws.cognito.clientcontext.datacollection.ContextDataAggregator;
import com.amazonaws.cognito.clientcontext.util.SignatureGenerator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class UserContextDataProvider {

    /* renamed from: a */
    public static final String f6161a = "ANDROID20171114";

    /* renamed from: b */
    private static final String f6162b = "UserContextDataProvider";

    /* renamed from: c */
    private ContextDataAggregator f6163c;

    /* renamed from: d */
    private SignatureGenerator f6164d;

    /* loaded from: classes2.dex */
    private static class InstanceHolder {

        /* renamed from: a */
        private static final UserContextDataProvider f6173a = new UserContextDataProvider();

        private InstanceHolder() {
        }
    }

    private UserContextDataProvider() {
        this(ContextDataAggregator.m66053a(), new SignatureGenerator());
    }

    protected UserContextDataProvider(ContextDataAggregator contextDataAggregator, SignatureGenerator signatureGenerator) {
        this.f6163c = contextDataAggregator;
        this.f6164d = signatureGenerator;
    }

    /* renamed from: a */
    public static UserContextDataProvider m66063a() {
        return InstanceHolder.f6173a;
    }

    /* renamed from: a */
    public String m66062a(Context context, String str, String str2, String str3) {
        new JSONObject();
        try {
            String jSONObject = m66060a(this.f6163c.m66052a(context), str, str2).toString();
            return m66059a(m66061a(jSONObject, this.f6164d.m66040a(jSONObject, str3, f6161a)));
        } catch (Exception unused) {
            Log.e(f6162b, "Exception in creating JSON from context data");
            return null;
        }
    }

    /* renamed from: a */
    private JSONObject m66060a(Map<String, String> map, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("contextData", new JSONObject(map));
        jSONObject.put("username", str);
        jSONObject.put("userPoolId", str2);
        jSONObject.put(C2779d.f5701f, m66058b());
        return jSONObject;
    }

    /* renamed from: b */
    protected String m66058b() {
        return String.valueOf(System.currentTimeMillis());
    }

    /* renamed from: a */
    private JSONObject m66061a(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("payload", str);
        jSONObject.put("signature", str2);
        jSONObject.put("version", f6161a);
        return jSONObject;
    }

    /* renamed from: a */
    protected String m66059a(JSONObject jSONObject) {
        return Base64.encodeToString(jSONObject.toString().getBytes(ConfigurationConstant.f6160a), 0);
    }

    /* loaded from: classes2.dex */
    private class ContextDataJsonKeys {

        /* renamed from: b */
        private static final String f6165b = "contextData";

        /* renamed from: c */
        private static final String f6166c = "username";

        /* renamed from: d */
        private static final String f6167d = "userPoolId";

        /* renamed from: e */
        private static final String f6168e = "timestamp";

        /* renamed from: f */
        private static final String f6169f = "payload";

        /* renamed from: g */
        private static final String f6170g = "version";

        /* renamed from: h */
        private static final String f6171h = "signature";

        private ContextDataJsonKeys() {
        }
    }
}
