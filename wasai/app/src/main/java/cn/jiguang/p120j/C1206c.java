package cn.jiguang.p120j;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import cn.jiguang.common.app.entity.C1161b;
import cn.jiguang.common.app.helper.C1168b;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.AbstractRunnableC1233e;
import cn.jiguang.p125o.C1229b;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p136z.C1295c;
import com.tencent.open.SocialConstants;
import com.tencent.tauth.AuthActivity;
import io.agora.rtc.internal.RtcEngineEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.j.c */
/* loaded from: classes.dex */
public class C1206c extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: d */
    private static volatile C1206c f6181d;

    /* renamed from: a */
    private Context f6182a;

    /* renamed from: b */
    private Set<String> f6183b;

    /* renamed from: c */
    private List<C1161b> f6184c;

    /* renamed from: cn.jiguang.j.c$a */
    /* loaded from: classes.dex */
    public class C1207a extends AbstractRunnableC1233e {

        /* renamed from: c */
        private Context f6186c;

        /* renamed from: d */
        private Intent f6187d;

        C1207a(Context context, Intent intent) {
            this.f6186c = context;
            this.f6187d = intent;
            this.f6278b = "JAppMovement#MovementAction";
        }

        @Override // cn.jiguang.p125o.AbstractRunnableC1233e
        /* renamed from: a */
        public void mo18816a() {
            try {
                C1206c.this.m19284b(this.f6186c, this.f6187d);
            } catch (Throwable th) {
                C0972a.m20675e("JAppMovement", "dealMovementAction throwable:" + th.getMessage());
            }
        }
    }

    /* renamed from: a */
    public static C1206c m19289a() {
        if (f6181d == null) {
            synchronized (C1206c.class) {
                if (f6181d == null) {
                    f6181d = new C1206c();
                }
            }
        }
        return f6181d;
    }

    /* renamed from: a */
    private void m19285a(String str, int i, String str2, int i2) {
        try {
            Map<String, C1161b> a = C1168b.m19630a(this.f6182a);
            String str3 = "";
            if (a != null) {
                C1161b bVar = a.get(str);
                if (bVar == null) {
                    bVar = C1168b.m19613c(this.f6182a, str);
                }
                if (bVar != null) {
                    str3 = bVar.f6019a;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(AuthActivity.ACTION_KEY, str2);
            jSONObject.put("app_name", str3);
            jSONObject.put("appid", str);
            jSONObject.put(SocialConstants.PARAM_SOURCE, i2);
            if (i != -1000) {
                jSONObject.put("install_type", i);
            }
            C1232d.m19122a(this.f6182a, jSONObject, "app_add_rmv");
            C1232d.m19127a(this.f6182a, (Object) jSONObject);
        } catch (JSONException e) {
            C0972a.m20675e("JAppMovement", "package json exception:" + e.getMessage());
        }
    }

    /* renamed from: a */
    private boolean m19288a(int i, String str) {
        if (i != 1) {
            return false;
        }
        C0972a.m20675e("JAppMovement", "the " + str + " app is system app,need dealAction all apps,to executeMovementAction JAppAll");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m19284b(Context context, Intent intent) {
        String dataString;
        String str;
        int i;
        if (C1199a.m19304a().m19303a(RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY)) {
            String action = intent.getAction();
            if (action == null || TextUtils.isEmpty(action)) {
                C0972a.m20675e("JAppMovement", "the action'" + action + "'is illegal");
            } else if ((action.equals("android.intent.action.PACKAGE_ADDED") || action.equals("android.intent.action.PACKAGE_REMOVED")) && (dataString = intent.getDataString()) != null && !TextUtils.isEmpty(dataString) && dataString.length() > 8 && dataString.startsWith("package:")) {
                String substring = dataString.substring(8);
                C0972a.m20678b("JAppMovement", "receive the action'" + action + ",package:" + substring);
                boolean z = false;
                if (action.equals("android.intent.action.PACKAGE_ADDED")) {
                    i = C1168b.m19624a(C1168b.m19627a(context, substring));
                    C0972a.m20678b("JAppMovement", "report add app:" + substring);
                    str = "add";
                } else {
                    C0972a.m20678b("JAppMovement", "report remove app:" + substring);
                    i = -1000;
                    str = "rmv";
                }
                m19285a(substring, i, str, 0);
                this.f6183b = C1168b.m19611d(context);
                Set<String> set = this.f6183b;
                if (set == null || set.isEmpty()) {
                    C0972a.m20675e("JAppMovement", "get cache appList failed");
                } else {
                    try {
                        if (action.equals("android.intent.action.PACKAGE_ADDED")) {
                            this.f6183b.add(substring);
                            z = true;
                        }
                        if (action.equals("android.intent.action.PACKAGE_REMOVED")) {
                            this.f6183b.remove(substring);
                            z = true;
                        }
                        if (z && this.f6183b != null) {
                            String a = C1168b.m19620a(this.f6183b);
                            if (!TextUtils.isEmpty(a)) {
                                C0972a.m20678b("JAppMovement", "update installedAppList cache:" + this.f6183b);
                                C1295c.m18814a(context, "bal.catch", a);
                            }
                        }
                    } catch (Throwable th) {
                        C0972a.m20675e("JAppMovement", "cache appList add remove failed:" + th.getMessage());
                    }
                }
                C0972a.m20678b("JAppMovement", "executeAction: [JAppMovement]");
                mo18962c(context, "JAppMovement");
                mo18961d(context, "JAppMovement");
            }
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6182a = context;
        return "JAppMovement";
    }

    /* renamed from: a */
    public void m19287a(Context context, Intent intent) {
        String a = mo18965a(context);
        C0972a.m20678b("JAppMovement", "executeMovementAction: [" + a + "] from broadcast");
        if (mo19214b()) {
            C1232d.m19117a(new C1207a(context, intent));
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected boolean mo18986a(Context context, String str) {
        return C1229b.m19198a(context, str);
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    protected boolean mo19214b() {
        C0972a.m20678b("JAppMovement", "for googlePlay:false");
        return C1199a.m19304a().m19303a(RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: b */
    public boolean mo18993b(Context context, String str) {
        Set<String> set;
        List<C1161b> list = this.f6184c;
        return (list != null && !list.isEmpty()) || ((set = this.f6183b) != null && !set.isEmpty());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        if (C1199a.m19304a().m19303a(RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY)) {
            super.mo18962c(context, str);
            List<C1161b> a = C1168b.m19626a(context, true, false);
            if (a == null || a.isEmpty()) {
                C0972a.m20675e("JAppMovement", "collect installedAppList failed");
                return;
            }
            C0972a.m20678b("JAppMovement", "collect installedAppList success");
            if (a.size() != 1 || !a.get(0).f6020b.equals(context.getPackageName())) {
                this.f6183b = C1168b.m19611d(context);
                Set<String> set = this.f6183b;
                if (set == null || set.isEmpty()) {
                    C0972a.m20675e("JAppMovement", "current appList cache is empty,need collect appList first,to executeMovementAction JAppAll");
                    C1205b.m19291a().m19211c(context);
                    return;
                }
                C0972a.m20678b("JAppMovement", "get installedAppList cache:" + this.f6183b);
                this.f6184c = new ArrayList(a);
                for (C1161b bVar : a) {
                    if (this.f6183b.remove(bVar.f6020b)) {
                        this.f6184c.remove(bVar);
                    }
                }
                if (!this.f6183b.isEmpty() || !this.f6184c.isEmpty()) {
                    String a2 = C1168b.m19621a(a);
                    if (!TextUtils.isEmpty(a2)) {
                        C0972a.m20678b("JAppMovement", "update installedAppList cache:" + a);
                        C1295c.m18814a(context, "bal.catch", a2);
                        return;
                    }
                    return;
                }
                C0972a.m20678b("JAppMovement", "installedAppList has no change");
                return;
            }
            C0972a.m20675e("JAppMovement", "installedAppList only has one app and this app is itself");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(RtcEngineEvent.EvtType.EVT_TRANSPORT_QUALITY)) {
            List<C1161b> list = this.f6184c;
            if (list == null || list.isEmpty()) {
                C0972a.m20675e("JAppMovement", "there are no add app data to report");
            } else {
                for (C1161b bVar : this.f6184c) {
                    if (!m19288a(bVar.f6023e, "add")) {
                        m19285a(bVar.f6020b, bVar.f6023e, "add", 1);
                        super.mo18961d(context, str);
                    } else {
                        C1205b.m19291a().m19211c(context);
                    }
                }
            }
            Set<String> set = this.f6183b;
            if (set == null || set.isEmpty()) {
                C0972a.m20675e("JAppMovement", "there are no remove app data to report");
            } else {
                for (String str2 : this.f6183b) {
                    if (!m19288a(-1000, "rmv")) {
                        m19285a(str2, -1000, "rmv", 1);
                        super.mo18961d(context, str);
                    } else {
                        C1205b.m19291a().m19211c(context);
                    }
                }
            }
            this.f6184c = null;
            this.f6183b = null;
        }
    }
}
