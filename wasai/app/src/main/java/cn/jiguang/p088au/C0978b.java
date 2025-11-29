package cn.jiguang.p088au;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.text.TextUtils;
import cn.jiguang.internal.JConstants;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p089av.C0984c;
import cn.jiguang.p090aw.C0989c;
import cn.jiguang.p090aw.C0990d;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: cn.jiguang.au.b */
/* loaded from: classes.dex */
public class C0978b {

    /* renamed from: cn.jiguang.au.b$a */
    /* loaded from: classes.dex */
    public static class C0979a extends AbstractRunnableC1233e {

        /* renamed from: a */
        private Context f5389a;

        /* renamed from: c */
        private JSONObject f5390c;

        C0979a(Context context, JSONObject jSONObject) {
            this.f5389a = context;
            this.f5390c = jSONObject;
            this.f6278b = "JWakeCmd#WakeAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            try {
                long f = C1229b.m19173f(this.f5389a, "JWakeCmdcmd");
                long currentTimeMillis = System.currentTimeMillis();
                if (this.f5390c == null && currentTimeMillis - f < JConstants.HOUR) {
                    C0972a.m20675e("JWakeCmd", "is not cmd wake time");
                }
                C0978b.m20648c(this.f5389a, this.f5390c);
            } catch (Throwable th) {
                C0972a.m20675e("JWakeCmd", "WakeAction failed:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static void m20650a(Context context, JSONObject jSONObject) {
        String str;
        String str2;
        if (jSONObject == null) {
            str2 = "JWakeCmd";
            str = "executeWakeAction: [JWakeCmd] from heartBeat";
        } else {
            str2 = "JWakeCmd";
            str = "executeWakeAction: [JWakeCmd] from cmd";
        }
        try {
            C0972a.m20678b(str2, str);
            boolean booleanValue = ((Boolean) C0975a.m20655b(context)).booleanValue();
            C0972a.m20678b("JWakeCmd", "JWakeCmd isActionUserEnable:" + booleanValue);
            if (booleanValue) {
                C1232d.m19117a(new C0979a(context, jSONObject));
            }
        } catch (Throwable th) {
            C0972a.m20674f("JWakeCmd", "[executeWakeAction] failed:" + th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static void m20648c(Context context, JSONObject jSONObject) {
        List<C0984c> list;
        ApplicationInfo applicationInfo;
        try {
            C1229b.m19175e(context, "JWakeCmdcmd");
            String c = C1295c.m18807c(context, "bwct.catch.v2");
            C0972a.m20678b("JWakeCmd", "read cmd wakeTarget:" + c);
            if (jSONObject != null) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("content");
                int optInt = jSONObject2.optInt("type", 1);
                String optString = jSONObject2.optString("pkgName", "");
                String optString2 = jSONObject2.optString("serviceName", "");
                list = null;
                if (optInt == 1 && (applicationInfo = context.getPackageManager().getApplicationInfo(optString, 128)) != null) {
                    list = new ArrayList<>();
                    C0984c cVar = new C0984c();
                    cVar.f5419a = optString;
                    cVar.f5420b = optString2;
                    cVar.f5421c = applicationInfo.targetSdkVersion;
                    cVar.f5427i = 1;
                    cVar.f5425g = 4;
                    list.add(cVar);
                }
                String a = C0989c.m20617a(C0990d.m20607a(c, optString, optString2, optInt));
                C0972a.m20678b("JWakeCmd", "write cmd wakeTarget:" + a);
                C1295c.m18814a(context, "bwct.catch.v2", a);
            } else if (c == null || TextUtils.isEmpty(c)) {
                C0972a.m20675e("JWakeCmd", "there are no cache cmd wakeTarget");
                return;
            } else {
                list = C0989c.m20623a(context, C0989c.m20619a(c));
            }
            if (list != null) {
                C0975a.m20660a(context, list);
            }
        } catch (Throwable th) {
            C0972a.m20675e("JWakeCmd", "parse throwable:" + th.getMessage());
        }
    }
}
