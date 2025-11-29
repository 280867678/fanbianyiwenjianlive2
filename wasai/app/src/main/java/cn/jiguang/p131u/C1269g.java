package cn.jiguang.p131u;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.AbstractC1230c;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p132v.C1270a;
import cn.jiguang.p135y.C1282b;
import cn.jiguang.p135y.C1286e;
import com.tencent.open.SocialConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.u.g */
/* loaded from: classes.dex */
public class C1269g extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static volatile C1269g f6387c;

    /* renamed from: a */
    private Context f6388a;

    /* renamed from: b */
    private boolean f6389b;

    /* renamed from: a */
    public static C1269g m18966a() {
        if (f6387c == null) {
            synchronized (C1269g.class) {
                if (f6387c == null) {
                    f6387c = new C1269g();
                }
            }
        }
        return f6387c;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6388a = context;
        return "JDevicePhoneNumber";
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected void mo18964a(String str, JSONObject jSONObject) {
        if (C1199a.m19304a().m19303a(1700)) {
            try {
                int optInt = jSONObject.optInt("cmd");
                JSONObject optJSONObject = jSONObject.optJSONObject("content");
                if (optInt == 51) {
                    this.f6389b = optJSONObject.optBoolean("uploadnumber", false);
                    String optString = optJSONObject.optString("version", "");
                    String optString2 = optJSONObject.optString("app_id", "");
                    String optString3 = optJSONObject.optString("app_secret", "");
                    JSONArray optJSONArray = optJSONObject.optJSONArray("carriers");
                    if (optJSONArray != null) {
                        for (int i = 0; i < optJSONArray.length(); i++) {
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(i);
                            if (jSONObject2 != null) {
                                String optString4 = jSONObject2.optString("carrier", "");
                                String optString5 = jSONObject2.optString(SocialConstants.PARAM_URL, "");
                                if (!TextUtils.isEmpty(optString4) && !TextUtils.isEmpty(optString5)) {
                                    int a = C1282b.m18902a(optString4);
                                    if (!optString5.startsWith(AbstractC1230c.C1231a.f6272c)) {
                                        optString5 = AbstractC1230c.C1231a.f6272c + optString5;
                                    }
                                    if (!optString5.endsWith("/")) {
                                        optString5 = optString5 + "/";
                                    }
                                    if (a != -1) {
                                        C1270a.m18958a(this.f6388a, a, optString5);
                                    }
                                    C0972a.m20678b("JDevicePhoneNumber", "carrier:" + optString4 + " url:" + optString5 + " providerIndex:" + a);
                                }
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(optString)) {
                        C1270a.m18957a(this.f6388a, optString);
                    }
                    if (TextUtils.isEmpty(optString2)) {
                        C1270a.m18953b(this.f6388a, optString2);
                    }
                    if (TextUtils.isEmpty(optString3)) {
                        C1270a.m18950c(this.f6388a, optString3);
                    }
                }
            } catch (Throwable th) {
                C0972a.m20675e("JDevicePhoneNumber", "parse throwable:" + th.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    protected boolean mo18963c() {
        return this.f6389b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1700)) {
            try {
                C1270a.m18955a(context, true);
                if (!C1232d.m19083k(context).toUpperCase().startsWith("WIFI")) {
                    new C1286e(context).m18873a();
                } else {
                    C0972a.m20675e("JDevicePhoneNumber", "collect failed because current networkType is  wifi");
                }
            } catch (Throwable th) {
                C0972a.m20675e("JDevicePhoneNumber", "report throwable:" + th.getMessage());
            }
        }
    }
}
