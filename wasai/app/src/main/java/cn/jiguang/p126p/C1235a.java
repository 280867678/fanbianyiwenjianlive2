package cn.jiguang.p126p;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.ArrayMap;
import cn.jiguang.p085ar.C0972a;
import cn.jiguang.p119i.C1199a;
import cn.jiguang.p125o.AbstractC1225a;
import cn.jiguang.p125o.C1232d;
import cn.jiguang.p127q.C1239a;
import cn.jiguang.p128r.C1240a;
import cn.jiguang.p128r.C1241b;
import java.util.Map;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: cn.jiguang.p.a */
/* loaded from: classes.dex */
public class C1235a extends AbstractC1225a {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static volatile C1235a f6280b;

    /* renamed from: a */
    private Context f6281a;

    /* renamed from: c */
    private JSONObject f6282c;

    private C1235a() {
    }

    /* renamed from: a */
    public static C1235a m19075a() {
        if (f6280b == null) {
            synchronized (C1235a.class) {
                if (f6280b == null) {
                    f6280b = new C1235a();
                }
            }
        }
        return f6280b;
    }

    /* renamed from: a */
    private void m19074a(ArrayMap<String, C1239a> arrayMap, JSONArray jSONArray) {
        try {
            for (Map.Entry<String, C1239a> entry : arrayMap.entrySet()) {
                C1239a value = entry.getValue();
                if (value != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", value.m19064a());
                    jSONObject.put("class", value.m19063b());
                    jSONObject.put("name", TextUtils.isEmpty(value.m19061d()) ? "" : value.m19061d());
                    jSONObject.put("address", value.m19062c());
                    jSONObject.put("b_state", value.m19060e());
                    jSONObject.put("rssi", value.m19059f());
                    jSONObject.put("uuids", C1241b.m19042a(value.m19058g()));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("adv_sid", value.m19056i());
                    jSONObject2.put("adv_f", value.m19057h());
                    jSONObject2.put("name", value.m19055j());
                    jSONObject2.put("man_id", value.m19054k());
                    jSONObject2.put("s_data", value.m19053l());
                    jSONObject2.put("s_uuids", C1241b.m19042a(value.m19052m()));
                    jSONObject2.put("tpl", value.m19050o());
                    jSONObject2.put("tp", value.m19051n());
                    jSONObject2.put("pphy", value.m19049p());
                    jSONObject2.put("sphy", value.m19048q());
                    jSONObject.put("edd", jSONObject2);
                    jSONArray.put(jSONObject);
                }
            }
        } catch (Throwable th) {
            C0972a.m20675e("JBt", "packageJson bt fail, error is " + th);
        }
    }

    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: a */
    protected String mo18965a(Context context) {
        this.f6281a = context;
        return "JBt";
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: c */
    public void mo18962c(Context context, String str) {
        String str2;
        String str3;
        if (C1199a.m19304a().m19303a(1450)) {
            if (!C1232d.m19110b(context, "android.permission.BLUETOOTH") || !C1232d.m19110b(context, "android.permission.BLUETOOTH_ADMIN")) {
                str2 = "JBt";
                str3 = "not has define permission";
            } else if (Build.VERSION.SDK_INT >= 23 && !C1232d.m19125a(context, "android.permission.ACCESS_COARSE_LOCATION") && !C1232d.m19125a(context, "android.permission.ACCESS_FINE_LOCATION")) {
                str2 = "JBt";
                str3 = "not has lt permission";
            } else if (Build.VERSION.SDK_INT < 29 || C1240a.m19044b(context)) {
                try {
                    BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
                    if (defaultAdapter != null && defaultAdapter.isEnabled()) {
                        if (this.f6282c == null) {
                            this.f6282c = new JSONObject();
                        }
                        this.f6282c.put("name", defaultAdapter.getName());
                        this.f6282c.put("address", C1240a.m19045a(context));
                        this.f6282c.put("scan_m", defaultAdapter.getScanMode());
                        this.f6282c.put("state", defaultAdapter.getState());
                        FutureTask futureTask = new FutureTask(new CallableC1236b(context));
                        C1232d.m19109b(futureTask);
                        ArrayMap<String, C1239a> arrayMap = (ArrayMap) futureTask.get(120L, TimeUnit.SECONDS);
                        if (arrayMap != null && arrayMap.size() > 0) {
                            JSONArray jSONArray = new JSONArray();
                            m19074a(arrayMap, jSONArray);
                            if (jSONArray.length() > 0) {
                                this.f6282c.put("pls", jSONArray);
                            }
                        }
                        C0972a.m20678b("JBt", "collect bt success:" + this.f6282c);
                        super.mo18962c(context, str);
                        return;
                    }
                    C0972a.m20678b("JBt", "bt not enable");
                    return;
                } catch (Throwable th) {
                    C0972a.m20675e("JBt", "collect bt fail, error is " + th);
                    return;
                }
            } else {
                str2 = "JBt";
                str3 = "not has lt service";
            }
            C0972a.m20678b(str2, str3);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // cn.jiguang.p125o.AbstractC1225a
    /* renamed from: d */
    public void mo18961d(Context context, String str) {
        if (C1199a.m19304a().m19303a(1450)) {
            JSONObject jSONObject = this.f6282c;
            if (jSONObject == null) {
                C0972a.m20675e("JBt", "there are no data to report");
                return;
            }
            C1232d.m19122a(context, jSONObject, "ble_info");
            C1232d.m19127a(context, (Object) this.f6282c);
            super.mo18961d(context, str);
            C0972a.m20678b("JBt", str + "report success, reportData: " + this.f6282c);
            this.f6282c = null;
        }
    }
}
