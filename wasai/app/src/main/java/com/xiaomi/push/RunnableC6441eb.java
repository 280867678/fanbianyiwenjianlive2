package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.tauth.AuthActivity;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.eb */
/* loaded from: classes2.dex */
public class RunnableC6441eb implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f24421a;

    /* renamed from: a */
    final /* synthetic */ C6440ea f24422a;

    /* renamed from: a */
    final /* synthetic */ String f24423a;

    /* renamed from: b */
    final /* synthetic */ String f24424b;

    /* renamed from: c */
    final /* synthetic */ String f24425c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6441eb(C6440ea eaVar, String str, Context context, String str2, String str3) {
        this.f24422a = eaVar;
        this.f24423a = str;
        this.f24421a = context;
        this.f24424b = str2;
        this.f24425c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        String str;
        String str2;
        Context context2;
        String str3;
        String str4;
        C6440ea eaVar;
        EnumC6442ec ecVar;
        Context context3;
        if (!TextUtils.isEmpty(this.f24423a)) {
            try {
                C6435dw.m2106a(this.f24421a, this.f24423a, 1001, "get message");
                JSONObject jSONObject = new JSONObject(this.f24423a);
                String optString = jSONObject.optString(AuthActivity.ACTION_KEY);
                String optString2 = jSONObject.optString("awakened_app_packagename");
                String optString3 = jSONObject.optString("awake_app_packagename");
                String optString4 = jSONObject.optString("awake_app");
                String optString5 = jSONObject.optString("awake_type");
                int optInt = jSONObject.optInt("awake_foreground", 0);
                if (this.f24424b.equals(optString3) && this.f24425c.equals(optString4)) {
                    if (TextUtils.isEmpty(optString5) || TextUtils.isEmpty(optString3) || TextUtils.isEmpty(optString4) || TextUtils.isEmpty(optString2)) {
                        context2 = this.f24421a;
                        str3 = this.f24423a;
                        str4 = "A receive a incorrect message with empty type";
                    } else {
                        this.f24422a.m2065b(optString3);
                        this.f24422a.m2068a(optString4);
                        C6438dz dzVar = new C6438dz();
                        dzVar.m2093b(optString);
                        dzVar.m2095a(optString2);
                        dzVar.m2096a(optInt);
                        dzVar.m2089d(this.f24423a);
                        if ("service".equals(optString5)) {
                            if (!TextUtils.isEmpty(optString)) {
                                eaVar = this.f24422a;
                                ecVar = EnumC6442ec.SERVICE_ACTION;
                                context3 = this.f24421a;
                            } else {
                                dzVar.m2091c("com.xiaomi.mipush.sdk.PushMessageHandler");
                                eaVar = this.f24422a;
                                ecVar = EnumC6442ec.SERVICE_COMPONENT;
                                context3 = this.f24421a;
                            }
                        } else if (EnumC6442ec.ACTIVITY.f24431a.equals(optString5)) {
                            eaVar = this.f24422a;
                            ecVar = EnumC6442ec.ACTIVITY;
                            context3 = this.f24421a;
                        } else if (EnumC6442ec.PROVIDER.f24431a.equals(optString5)) {
                            eaVar = this.f24422a;
                            ecVar = EnumC6442ec.PROVIDER;
                            context3 = this.f24421a;
                        } else {
                            context2 = this.f24421a;
                            str3 = this.f24423a;
                            str4 = "A receive a incorrect message with unknown type " + optString5;
                        }
                        eaVar.m2070a(ecVar, context3, dzVar);
                        return;
                    }
                    C6435dw.m2106a(context2, str3, 1008, str4);
                    return;
                }
                C6435dw.m2106a(this.f24421a, this.f24423a, 1008, "A receive a incorrect message with incorrect package info" + optString3);
                return;
            } catch (JSONException e) {
                AbstractC6188c.m3170a(e);
                context = this.f24421a;
                str = this.f24423a;
                str2 = "A meet a exception when receive the message";
            }
        } else {
            context = this.f24421a;
            str = "null";
            str2 = "A receive a incorrect message with empty info";
        }
        C6435dw.m2106a(context, str, 1008, str2);
    }
}
