package cn.jiguang.p131u;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import cn.jiguang.p067a.C0909a;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1232d;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: cn.jiguang.u.c */
/* loaded from: classes.dex */
public class C1261c extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: c */
    private static volatile C1261c f6361c;

    /* renamed from: a */
    private Context f6362a;

    /* renamed from: b */
    private JSONObject f6363b;

    /* renamed from: a */
    public static C1261c m18989a() {
        if (f6361c == null) {
            synchronized (C1261c.class) {
                if (f6361c == null) {
                    f6361c = new C1261c();
                }
            }
        }
        return f6361c;
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6362a = context;
        return "JDeviceBattery";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        if (C1199a.m19304a().m19303a(1200)) {
            try {
                Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), context.getPackageName() + C0909a.f5191a, null);
                if (registerReceiver != null) {
                    int intExtra = registerReceiver.getIntExtra("level", -1);
                    int intExtra2 = registerReceiver.getIntExtra("scale", -1);
                    int intExtra3 = registerReceiver.getIntExtra("status", -1);
                    switch (intExtra3) {
                        case 1:
                            intExtra3 = 0;
                            break;
                        case 2:
                            intExtra3 = 2;
                            break;
                        case 3:
                        case 4:
                            intExtra3 = 1;
                            break;
                        case 5:
                            intExtra3 = 3;
                            break;
                    }
                    int intExtra4 = registerReceiver.getIntExtra("voltage", -1);
                    int intExtra5 = registerReceiver.getIntExtra("temperature", -1);
                    if (this.f6363b == null) {
                        this.f6363b = new JSONObject();
                    }
                    this.f6363b.put("level", intExtra);
                    this.f6363b.put("scale", intExtra2);
                    this.f6363b.put("status", intExtra3);
                    this.f6363b.put("voltage", intExtra4);
                    this.f6363b.put("temperature", intExtra5);
                    C0972a.m20678b("JDeviceBattery", "collect success:" + this.f6363b);
                    super.mo18962c(context, str);
                }
            } catch (JSONException e) {
                C0972a.m20675e("JDeviceBattery", "packageJson exception: " + e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1200)) {
            JSONObject jSONObject = this.f6363b;
            if (jSONObject == null) {
                C0972a.m20675e("JDeviceBattery", "there are no data to report");
                return;
            }
            C1232d.m19122a(context, jSONObject, "battery");
            C1232d.m19127a(context, (Object) this.f6363b);
            super.mo18961d(context, str);
            this.f6363b = null;
        }
    }
}
