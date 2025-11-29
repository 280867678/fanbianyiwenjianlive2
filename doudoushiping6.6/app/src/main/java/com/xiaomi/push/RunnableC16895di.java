package com.xiaomi.push;

import android.content.Context;
import android.support.p019v4.app.NotificationCompat;
import android.text.TextUtils;
import com.amazonaws.services.p092s3.internal.Constants;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.di */
/* loaded from: classes2.dex */
public class RunnableC16895di implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f53082a;

    /* renamed from: b */
    final /* synthetic */ Context f53083b;

    /* renamed from: c */
    final /* synthetic */ String f53084c;

    /* renamed from: d */
    final /* synthetic */ String f53085d;

    /* renamed from: e */
    final /* synthetic */ C16894dh f53086e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16895di(C16894dh dhVar, String str, Context context, String str2, String str3) {
        this.f53086e = dhVar;
        this.f53082a = str;
        this.f53083b = context;
        this.f53084c = str2;
        this.f53085d = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        String str;
        String str2;
        Context context2;
        String str3;
        String str4;
        C16894dh dhVar;
        EnumC16918ec ecVar;
        Context context3;
        if (!TextUtils.isEmpty(this.f53082a)) {
            try {
                C16889dc.m20867a(this.f53083b, this.f53082a, 1001, "get message");
                JSONObject jSONObject = new JSONObject(this.f53082a);
                String optString = jSONObject.optString("action");
                String optString2 = jSONObject.optString("awakened_app_packagename");
                String optString3 = jSONObject.optString("awake_app_packagename");
                String optString4 = jSONObject.optString("awake_app");
                String optString5 = jSONObject.optString("awake_type");
                int optInt = jSONObject.optInt("awake_foreground", 0);
                if (this.f53084c.equals(optString3) && this.f53085d.equals(optString4)) {
                    if (TextUtils.isEmpty(optString5) || TextUtils.isEmpty(optString3) || TextUtils.isEmpty(optString4) || TextUtils.isEmpty(optString2)) {
                        context2 = this.f53083b;
                        str3 = this.f53082a;
                        str4 = "A receive a incorrect message with empty type";
                    } else {
                        this.f53086e.m20828b(optString3);
                        this.f53086e.m20832a(optString4);
                        C16892df dfVar = new C16892df();
                        dfVar.m20855b(optString);
                        dfVar.m20857a(optString2);
                        dfVar.m20858a(optInt);
                        dfVar.m20851d(this.f53082a);
                        if (NotificationCompat.CATEGORY_SERVICE.equals(optString5)) {
                            if (!TextUtils.isEmpty(optString)) {
                                dhVar = this.f53086e;
                                ecVar = EnumC16918ec.SERVICE_ACTION;
                                context3 = this.f53083b;
                            } else {
                                dfVar.m20853c("com.xiaomi.mipush.sdk.PushMessageHandler");
                                dhVar = this.f53086e;
                                ecVar = EnumC16918ec.SERVICE_COMPONENT;
                                context3 = this.f53083b;
                            }
                        } else if (EnumC16918ec.ACTIVITY.f53136a.equals(optString5)) {
                            dhVar = this.f53086e;
                            ecVar = EnumC16918ec.ACTIVITY;
                            context3 = this.f53083b;
                        } else if (EnumC16918ec.PROVIDER.f53136a.equals(optString5)) {
                            dhVar = this.f53086e;
                            ecVar = EnumC16918ec.PROVIDER;
                            context3 = this.f53083b;
                        } else {
                            context2 = this.f53083b;
                            str3 = this.f53082a;
                            str4 = "A receive a incorrect message with unknown type " + optString5;
                        }
                        dhVar.m20833a(ecVar, context3, dfVar);
                        return;
                    }
                    C16889dc.m20867a(context2, str3, 1008, str4);
                    return;
                }
                C16889dc.m20867a(this.f53083b, this.f53082a, 1008, "A receive a incorrect message with incorrect package info" + optString3);
                return;
            } catch (JSONException e) {
                AbstractC16662c.m22020a(e);
                context = this.f53083b;
                str = this.f53082a;
                str2 = "A meet a exception when receive the message";
            }
        } else {
            context = this.f53083b;
            str = Constants.f8361n;
            str2 = "A receive a incorrect message with empty info";
        }
        C16889dc.m20867a(context, str, 1008, str2);
    }
}
