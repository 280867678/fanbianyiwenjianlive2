package com.flurry.sdk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.customtabs.CustomTabsIntent;
import com.alibaba.fastjson.asm.Label;
import com.flurry.android.FlurryPrivacySession;
import com.flurry.sdk.dd;
import com.flurry.sdk.df;
import com.flurry.sdk.ed;
import com.flurry.sdk.ex;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class eg extends f {

    /* renamed from: a  reason: collision with root package name */
    public static eg f1962a = new eg();

    /* renamed from: b  reason: collision with root package name */
    public FlurryPrivacySession.Request f1963b;

    /* renamed from: d  reason: collision with root package name */
    public final o<ak> f1964d = new o<ak>() { // from class: com.flurry.sdk.eg.3
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(ak akVar) {
            n.a().f2329g.unsubscribe(eg.this.f1964d);
            eg.a(eg.this);
        }
    };

    public eg() {
        super("PrivacyManager", ex.a(ex.a.MISC));
    }

    public static void a(FlurryPrivacySession.Request request) {
        eg egVar = f1962a;
        egVar.f1963b = request;
        egVar.runAsync(new eb() { // from class: com.flurry.sdk.eg.1
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                if (n.a().f2329g.c()) {
                    eg.a(eg.this);
                    return;
                }
                cy.a(3, "PrivacyManager", "Waiting for ID provider.");
                n.a().f2329g.subscribe(eg.this.f1964d);
            }
        });
    }

    public static void b(Context context, FlurryPrivacySession.a aVar) {
        Intent intent = new Intent("android.intent.action.VIEW", aVar.f1283a);
        intent.setFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
        context.startActivity(intent);
    }

    public static /* synthetic */ void a(eg egVar) {
        egVar.runAsync(new eb() { // from class: com.flurry.sdk.eg.2
            /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String, RequestObjectType] */
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                Map b2 = eg.b(eg.this.f1963b);
                dd ddVar = new dd();
                ddVar.f1866f = "https://api.login.yahoo.com/oauth2/device_session";
                ddVar.f1867g = df.a.kPost;
                ddVar.a("Content-Type", HttpConstants.ContentType.JSON);
                ddVar.f1853b = new JSONObject(b2).toString();
                ddVar.f1855d = new dt();
                ddVar.f1854c = new dt();
                ddVar.f1852a = new dd.a<String, String>() { // from class: com.flurry.sdk.eg.2.1
                    @Override // com.flurry.sdk.dd.a
                    public final /* synthetic */ void a(dd<String, String> ddVar2, String str) {
                        String str2 = str;
                        try {
                            int i2 = ddVar2.m;
                            if (i2 == 200) {
                                JSONObject jSONObject = new JSONObject(str2);
                                eg.a(eg.this, new FlurryPrivacySession.a(jSONObject.getString("device_session_id"), jSONObject.getLong("expires_in"), eg.this.f1963b));
                                eg.this.f1963b.callback.success();
                                return;
                            }
                            cy.e("PrivacyManager", "Error in getting privacy dashboard url. Error code = ".concat(String.valueOf(i2)));
                            eg.this.f1963b.callback.failure();
                        } catch (JSONException e2) {
                            cy.b("PrivacyManager", "Error in getting privacy dashboard url. ", e2);
                            eg.this.f1963b.callback.failure();
                        }
                    }
                };
                ct.a().a(eg.this, ddVar);
            }
        });
    }

    public static /* synthetic */ Map b(FlurryPrivacySession.Request request) {
        HashMap hashMap = new HashMap();
        hashMap.put("device_verifier", request.verifier);
        HashMap hashMap2 = new HashMap();
        ak a2 = n.a().f2329g.a();
        String str = a2.a().get(al.AndroidAdvertisingId);
        if (str != null) {
            hashMap2.put("gpaid", str);
        }
        String str2 = a2.a().get(al.DeviceId);
        if (str2 != null) {
            hashMap2.put("andid", str2);
        }
        hashMap.putAll(hashMap2);
        HashMap hashMap3 = new HashMap();
        byte[] bytes = n.a().f2329g.a().a().get(al.AndroidInstallationId).getBytes();
        if (bytes != null) {
            hashMap3.put("flurry_guid", dz.a(bytes));
        }
        hashMap3.put("flurry_project_api_key", n.a().f2330h.f1411a);
        hashMap.putAll(hashMap3);
        Context context = request.context;
        HashMap hashMap4 = new HashMap();
        hashMap4.put("src", "flurryandroidsdk");
        hashMap4.put("srcv", "12.11.0");
        hashMap4.put("appsrc", context.getPackageName());
        bl.a();
        hashMap4.put("appsrcv", bl.a(context));
        hashMap.putAll(hashMap4);
        return hashMap;
    }

    public static /* synthetic */ void a(eg egVar, final FlurryPrivacySession.a aVar) {
        Context a2 = b.a();
        if (ed.a(a2)) {
            ed.a(a2, new CustomTabsIntent.Builder().setShowTitle(true).build(), Uri.parse(aVar.f1283a.toString()), new ed.a() { // from class: com.flurry.sdk.eg.4
                @Override // com.flurry.sdk.ed.a
                public final void a(Context context) {
                    eg.b(context, aVar);
                }
            });
        } else {
            b(a2, aVar);
        }
    }
}
