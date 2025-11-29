package com.flurry.sdk;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.support.customtabs.CustomTabsIntent;
import com.alibaba.fastjson.asm.Label;
import com.flurry.android.FlurryPrivacySession;
import com.flurry.sdk.C1156dd;
import com.flurry.sdk.C1161df;
import com.flurry.sdk.C1206ed;
import com.flurry.sdk.C1222ex;
import com.tencent.qcloud.core.http.HttpConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.eg */
/* loaded from: classes.dex */
public final class C1210eg extends C1232f {

    /* renamed from: a */
    public static C1210eg f2764a = new C1210eg();

    /* renamed from: b */
    public FlurryPrivacySession.Request f2765b;

    /* renamed from: d */
    public final AbstractC1416o<C1003ak> f2766d = new AbstractC1416o<C1003ak>() { // from class: com.flurry.sdk.eg.3
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1003ak akVar) {
            C1415n.m19299a().f3190g.unsubscribe(C1210eg.this.f2766d);
            C1210eg.m19493a(C1210eg.this);
        }
    };

    public C1210eg() {
        super("PrivacyManager", C1222ex.m19477a(C1222ex.EnumC1224a.MISC));
    }

    /* renamed from: a */
    public static void m19494a(FlurryPrivacySession.Request request) {
        C1210eg egVar = f2764a;
        egVar.f2765b = request;
        egVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.eg.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                if (C1415n.m19299a().f3190g.m19876c()) {
                    C1210eg.m19493a(C1210eg.this);
                    return;
                }
                C1150cy.m19609a(3, "PrivacyManager", "Waiting for ID provider.");
                C1415n.m19299a().f3190g.subscribe(C1210eg.this.f2766d);
            }
        });
    }

    /* renamed from: b */
    public static void m19491b(Context context, FlurryPrivacySession.C0936a aVar) {
        Intent intent = new Intent("android.intent.action.VIEW", aVar.f2039a);
        intent.setFlags(Label.FORWARD_REFERENCE_TYPE_SHORT);
        context.startActivity(intent);
    }

    /* renamed from: a */
    public static /* synthetic */ void m19493a(C1210eg egVar) {
        egVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.eg.2
            /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String, RequestObjectType] */
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                Map b = C1210eg.m19490b(C1210eg.this.f2765b);
                C1156dd ddVar = new C1156dd();
                ddVar.f2649f = "https://api.login.yahoo.com/oauth2/device_session";
                ddVar.f2650g = C1161df.EnumC1164a.kPost;
                ddVar.m19568a("Content-Type", HttpConstants.ContentType.JSON);
                ddVar.f2635b = new JSONObject(b).toString();
                ddVar.f2637d = new C1191dt();
                ddVar.f2636c = new C1191dt();
                ddVar.f2634a = new C1156dd.AbstractC1158a<String, String>() { // from class: com.flurry.sdk.eg.2.1
                    @Override // com.flurry.sdk.C1156dd.AbstractC1158a
                    /* renamed from: a */
                    public final /* synthetic */ void mo19487a(C1156dd<String, String> ddVar2, String str) {
                        String str2 = str;
                        try {
                            int i = ddVar2.f2656m;
                            if (i == 200) {
                                JSONObject jSONObject = new JSONObject(str2);
                                C1210eg.m19492a(C1210eg.this, new FlurryPrivacySession.C0936a(jSONObject.getString("device_session_id"), jSONObject.getLong("expires_in"), C1210eg.this.f2765b));
                                C1210eg.this.f2765b.callback.success();
                                return;
                            }
                            C1150cy.m19594e("PrivacyManager", "Error in getting privacy dashboard url. Error code = ".concat(String.valueOf(i)));
                            C1210eg.this.f2765b.callback.failure();
                        } catch (JSONException e) {
                            C1150cy.m19600b("PrivacyManager", "Error in getting privacy dashboard url. ", e);
                            C1210eg.this.f2765b.callback.failure();
                        }
                    }
                };
                C1140ct.m19622a().m19615a(C1210eg.this, ddVar);
            }
        });
    }

    /* renamed from: b */
    public static /* synthetic */ Map m19490b(FlurryPrivacySession.Request request) {
        HashMap hashMap = new HashMap();
        hashMap.put("device_verifier", request.verifier);
        HashMap hashMap2 = new HashMap();
        C1003ak a = C1415n.m19299a().f3190g.m19883a();
        String str = a.m19867a().get(EnumC1004al.AndroidAdvertisingId);
        if (str != null) {
            hashMap2.put("gpaid", str);
        }
        String str2 = a.m19867a().get(EnumC1004al.DeviceId);
        if (str2 != null) {
            hashMap2.put("andid", str2);
        }
        hashMap.putAll(hashMap2);
        HashMap hashMap3 = new HashMap();
        byte[] bytes = C1415n.m19299a().f3190g.m19883a().m19867a().get(EnumC1004al.AndroidInstallationId).getBytes();
        if (bytes != null) {
            hashMap3.put("flurry_guid", C1200dz.m19506a(bytes));
        }
        hashMap3.put("flurry_project_api_key", C1415n.m19299a().f3191h.f2168a);
        hashMap.putAll(hashMap3);
        Context context = request.context;
        HashMap hashMap4 = new HashMap();
        hashMap4.put("src", "flurryandroidsdk");
        hashMap4.put("srcv", "12.11.0");
        hashMap4.put("appsrc", context.getPackageName());
        C1066bl.m19789a();
        hashMap4.put("appsrcv", C1066bl.m19788a(context));
        hashMap.putAll(hashMap4);
        return hashMap;
    }

    /* renamed from: a */
    public static /* synthetic */ void m19492a(C1210eg egVar, final FlurryPrivacySession.C0936a aVar) {
        Context a = C1038b.m19815a();
        if (C1206ed.m19499a(a)) {
            C1206ed.m19498a(a, new CustomTabsIntent.Builder().setShowTitle(true).build(), Uri.parse(aVar.f2039a.toString()), new C1206ed.AbstractC1207a() { // from class: com.flurry.sdk.eg.4
                @Override // com.flurry.sdk.C1206ed.AbstractC1207a
                /* renamed from: a */
                public final void mo19486a(Context context) {
                    C1210eg.m19491b(context, aVar);
                }
            });
        } else {
            m19491b(a, aVar);
        }
    }
}
