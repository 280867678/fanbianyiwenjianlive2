package d.l.c;

import android.content.Context;
import android.text.TextUtils;
import com.ali.auth.third.core.model.Constants;
import com.duoduo.util.g;
import d.l.a.a.a.c;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
class q3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f10749a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Context f10750b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ String f10751c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ String f10752d;

    /* renamed from: e  reason: collision with root package name */
    final /* synthetic */ p3 f10753e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public q3(p3 p3Var, String str, Context context, String str2, String str3) {
        this.f10753e = p3Var;
        this.f10749a = str;
        this.f10750b = context;
        this.f10751c = str2;
        this.f10752d = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        String str;
        String str2;
        p3 p3Var;
        r3 r3Var;
        Context context2;
        if (!TextUtils.isEmpty(this.f10749a)) {
            try {
                l3.a(this.f10750b, this.f10749a, g.REPORT_POLITICS_ID, "get message");
                JSONObject jSONObject = new JSONObject(this.f10749a);
                String optString = jSONObject.optString(Constants.WEB_ACTION);
                String optString2 = jSONObject.optString("awakened_app_packagename");
                String optString3 = jSONObject.optString("awake_app_packagename");
                String optString4 = jSONObject.optString("awake_app");
                String optString5 = jSONObject.optString("awake_type");
                if (this.f10751c.equals(optString3) && this.f10752d.equals(optString4)) {
                    if (TextUtils.isEmpty(optString5) || TextUtils.isEmpty(optString3) || TextUtils.isEmpty(optString4) || TextUtils.isEmpty(optString2)) {
                        l3.a(this.f10750b, this.f10749a, 1008, "A receive a incorrect message with empty type");
                        return;
                    }
                    this.f10753e.b(optString3);
                    this.f10753e.a(optString4);
                    o3 o3Var = new o3();
                    o3Var.b(optString);
                    o3Var.a(optString2);
                    o3Var.d(this.f10749a);
                    if ("service".equals(optString5)) {
                        if (!TextUtils.isEmpty(optString)) {
                            p3Var = this.f10753e;
                            r3Var = r3.SERVICE_ACTION;
                            context2 = this.f10750b;
                        } else {
                            o3Var.c("com.xiaomi.mipush.sdk.PushMessageHandler");
                            p3Var = this.f10753e;
                            r3Var = r3.SERVICE_COMPONENT;
                            context2 = this.f10750b;
                        }
                    } else if (r3.ACTIVITY.f10788e.equals(optString5)) {
                        p3Var = this.f10753e;
                        r3Var = r3.ACTIVITY;
                        context2 = this.f10750b;
                    } else if (r3.PROVIDER.f10788e.equals(optString5)) {
                        p3Var = this.f10753e;
                        r3Var = r3.PROVIDER;
                        context2 = this.f10750b;
                    } else {
                        Context context3 = this.f10750b;
                        String str3 = this.f10749a;
                        l3.a(context3, str3, 1008, "A receive a incorrect message with unknown type " + optString5);
                        return;
                    }
                    p3Var.a(r3Var, context2, o3Var);
                    return;
                }
                Context context4 = this.f10750b;
                String str4 = this.f10749a;
                l3.a(context4, str4, 1008, "A receive a incorrect message with incorrect package info" + optString3);
                return;
            } catch (JSONException e2) {
                c.a(e2);
                context = this.f10750b;
                str = this.f10749a;
                str2 = "A meet a exception when receive the message";
            }
        } else {
            context = this.f10750b;
            str = "null";
            str2 = "A receive a incorrect message with empty info";
        }
        l3.a(context, str, 1008, str2);
    }
}
