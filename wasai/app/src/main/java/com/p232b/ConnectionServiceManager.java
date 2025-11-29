package com.p232b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import com.amap.api.location.AMapLocation;
import com.amap.api.location.DPoint;
import com.autonavi.aps.amapapi.model.AMapLocationServer;
import com.p232b.ILocationProviderService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.b.bs */
/* loaded from: classes.dex */
public class ConnectionServiceManager {

    /* renamed from: b */
    private String f12625b;

    /* renamed from: c */
    private Context f12626c;

    /* renamed from: d */
    private boolean f12627d = true;

    /* renamed from: a */
    public boolean f12624a = false;

    /* renamed from: e */
    private ILocationProviderService f12628e = null;

    /* renamed from: f */
    private ServiceConnection f12629f = null;

    /* renamed from: g */
    private ServiceConnection f12630g = null;

    /* renamed from: h */
    private ServiceConnection f12631h = null;

    /* renamed from: i */
    private Intent f12632i = new Intent();

    /* renamed from: j */
    private String f12633j = "com.autonavi.minimap";

    /* renamed from: k */
    private String f12634k = "com.amap.api.service.AMapService";

    /* renamed from: l */
    private String f12635l = "com.autonavi.minimap.LBSConnectionService";

    /* renamed from: m */
    private boolean f12636m = false;

    /* renamed from: n */
    private boolean f12637n = false;

    /* renamed from: o */
    private boolean f12638o = false;

    /* renamed from: p */
    private boolean f12639p = false;

    /* renamed from: q */
    private boolean f12640q = false;

    /* renamed from: r */
    private boolean f12641r = false;

    /* renamed from: s */
    private List<Intent> f12642s = new ArrayList();

    /* renamed from: t */
    private boolean f12643t = false;

    public ConnectionServiceManager(Context context) {
        this.f12625b = null;
        this.f12626c = null;
        this.f12626c = context;
        try {
            this.f12625b = C2643di.m11788b(C2591ca.m12266a(C2627dd.m11852f(context).getBytes("UTF-8"), "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDCEYwdO3V2ANrhApjqyk7X8FH5AEaWly58kP9IDAhMqwtIbmcJrUK9oO9Afh3KZnOlDtjiowy733YqpLRO7WBvdbW/c4Dz/d3dy/m+6HMqxaak+GQQRHw/VPdKciaZ3eIZp4MWOyIQwiFSQvPTAo/Na8hV4SgBZHB3lGFw0yu+BmG+h32eIE6p4Y8EDCn+G+yzekX+taMrWTQIysledrygZSGPv1ukbdFDnH/xZEI0dCr9pZT+AZQl3o9a2aMyuRrHM0oupXKKiYl69Y8fKh1Tyd752rF6LrR5uOb9aOfXt18hb+3YL5P9rQ+ZRYbyHYFaxzBPA2jLq0KUQ+Dmg7YhAgMBAAECggEAL9pj0lF3BUHwtssNKdf42QZJMD0BKuDcdZrLV9ifs0f54EJY5enzKw8j76MpdV8N5QVkNX4/BZR0bs9uJogh31oHFs5EXeWbb7V8P7bRrxpNnSAijGBWwscQsyqymf48YlcL28949ujnjoEz3jQjgWOyYnrCgpVhphrQbCGmB5TcZnTFvHfozt/0tzuMj5na5lRnkD0kYXgr0x/SRZcPoCybSpc3t/B/9MAAboGaV/QQkTotr7VOuJfaPRjvg8rzyPzavo3evxsjXj7vDXbN4w0cbk/Uqn2JtvPQ8HoysmF2HdYvILZibvJmWH1hA58b4sn5s6AqFRjMOL7rHdD+gQKBgQD+IzoofmZK5tTxgO9sWsG71IUeshQP9fe159jKCehk1RfuIqqbRP0UcxJiw4eNjHs4zU0HeRL3iF5XfUs0FQanO/pp6YL1xgVdfQlDdTdk6KFHJ0sUJapnJn1S2k7IKfRKE1+rkofSXMYUTsgHF1fDp+gxy4yUMY+h9O+JlKVKOwKBgQDDfaDIblaSm+B0lyG//wFPynAeGd0Q8wcMZbQQ/LWMJZhMZ7fyUZ+A6eL/jB53a2tgnaw2rXBpMe1qu8uSpym2plU0fkgLAnVugS5+KRhOkUHyorcbpVZbs5azf7GlTydR5dI1PHF3Bncemoa6IsEvumHWgQbVyTTz/O9mlFafUwKBgQCvDebms8KUf5JY1F6XfaCLWGVl8nZdVCmQFKbA7Lg2lI5KS3jHQWsupeEZRORffU/3nXsc1apZ9YY+r6CYvI77rRXd1KqPzxos/o7d96TzjkZhc9CEjTlmmh2jb5rqx/Ns/xFcZq/GGH+cx3ODZvHeZQ9NFY+9GLJ+dfB2DX0ZtwKBgQC+9/lZ8telbpqMqpqwqRaJ8LMn5JIdHZu0E6IcuhFLr+ogMW3zTKMpVtGGXEXi2M/TWRPDchiO2tQX4Q5T2/KW19QCbJ5KCwPWiGF3owN4tNOciDGh0xkSidRc0xAh8bnyejSoBry8zlcNUVztdkgMLOGonvCjZWPSOTNQnPYluwKBgCV+WVftpTk3l+OfAJTaXEPNYdh7+WQjzxZKjUaDzx80Ts7hRo2U+EQT7FBjQQNqmmDnWtujo5p1YmJC0FT3n1CVa7g901pb3b0RcOziYWAoJi0/+kLyeo6XBhuLeZ7h90S70GGh1o0V/j/9N1jb5DCL4xKkvdYePPTSTku0BM+n"));
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ConnectionServiceManager", "ConnectionServiceManager");
        }
    }

    /* renamed from: a */
    private AMapLocationServer m12371a(Bundle bundle) {
        byte[] bArr;
        if (bundle == null || !bundle.containsKey("key")) {
            return null;
        }
        try {
            bArr = C2591ca.m12263b(C2643di.m11789b(bundle.getString("key")), "MIIEvgIBADANBgkqhkiG9w0BAQEFAASCBKgwggSkAgEAAoIBAQDCEYwdO3V2ANrhApjqyk7X8FH5AEaWly58kP9IDAhMqwtIbmcJrUK9oO9Afh3KZnOlDtjiowy733YqpLRO7WBvdbW/c4Dz/d3dy/m+6HMqxaak+GQQRHw/VPdKciaZ3eIZp4MWOyIQwiFSQvPTAo/Na8hV4SgBZHB3lGFw0yu+BmG+h32eIE6p4Y8EDCn+G+yzekX+taMrWTQIysledrygZSGPv1ukbdFDnH/xZEI0dCr9pZT+AZQl3o9a2aMyuRrHM0oupXKKiYl69Y8fKh1Tyd752rF6LrR5uOb9aOfXt18hb+3YL5P9rQ+ZRYbyHYFaxzBPA2jLq0KUQ+Dmg7YhAgMBAAECggEAL9pj0lF3BUHwtssNKdf42QZJMD0BKuDcdZrLV9ifs0f54EJY5enzKw8j76MpdV8N5QVkNX4/BZR0bs9uJogh31oHFs5EXeWbb7V8P7bRrxpNnSAijGBWwscQsyqymf48YlcL28949ujnjoEz3jQjgWOyYnrCgpVhphrQbCGmB5TcZnTFvHfozt/0tzuMj5na5lRnkD0kYXgr0x/SRZcPoCybSpc3t/B/9MAAboGaV/QQkTotr7VOuJfaPRjvg8rzyPzavo3evxsjXj7vDXbN4w0cbk/Uqn2JtvPQ8HoysmF2HdYvILZibvJmWH1hA58b4sn5s6AqFRjMOL7rHdD+gQKBgQD+IzoofmZK5tTxgO9sWsG71IUeshQP9fe159jKCehk1RfuIqqbRP0UcxJiw4eNjHs4zU0HeRL3iF5XfUs0FQanO/pp6YL1xgVdfQlDdTdk6KFHJ0sUJapnJn1S2k7IKfRKE1+rkofSXMYUTsgHF1fDp+gxy4yUMY+h9O+JlKVKOwKBgQDDfaDIblaSm+B0lyG//wFPynAeGd0Q8wcMZbQQ/LWMJZhMZ7fyUZ+A6eL/jB53a2tgnaw2rXBpMe1qu8uSpym2plU0fkgLAnVugS5+KRhOkUHyorcbpVZbs5azf7GlTydR5dI1PHF3Bncemoa6IsEvumHWgQbVyTTz/O9mlFafUwKBgQCvDebms8KUf5JY1F6XfaCLWGVl8nZdVCmQFKbA7Lg2lI5KS3jHQWsupeEZRORffU/3nXsc1apZ9YY+r6CYvI77rRXd1KqPzxos/o7d96TzjkZhc9CEjTlmmh2jb5rqx/Ns/xFcZq/GGH+cx3ODZvHeZQ9NFY+9GLJ+dfB2DX0ZtwKBgQC+9/lZ8telbpqMqpqwqRaJ8LMn5JIdHZu0E6IcuhFLr+ogMW3zTKMpVtGGXEXi2M/TWRPDchiO2tQX4Q5T2/KW19QCbJ5KCwPWiGF3owN4tNOciDGh0xkSidRc0xAh8bnyejSoBry8zlcNUVztdkgMLOGonvCjZWPSOTNQnPYluwKBgCV+WVftpTk3l+OfAJTaXEPNYdh7+WQjzxZKjUaDzx80Ts7hRo2U+EQT7FBjQQNqmmDnWtujo5p1YmJC0FT3n1CVa7g901pb3b0RcOziYWAoJi0/+kLyeo6XBhuLeZ7h90S70GGh1o0V/j/9N1jb5DCL4xKkvdYePPTSTku0BM+n");
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ConnectionServiceManager", "parseData part");
            bArr = null;
        }
        if (bundle.containsKey("result")) {
            try {
                JSONObject jSONObject = new JSONObject(new String(C2591ca.m12265a(bArr, C2643di.m11789b(bundle.getString("result"))), "utf-8"));
                if (jSONObject.has("error")) {
                    String string = jSONObject.getString("error");
                    if ("invaid type".equals(string)) {
                        this.f12627d = false;
                    }
                    if ("empty appkey".equals(string)) {
                        this.f12627d = false;
                    }
                    if ("refused".equals(string)) {
                        this.f12627d = false;
                    }
                    "failed".equals(string);
                    return null;
                }
                AMapLocationServer aMapLocationServer = new AMapLocationServer("");
                aMapLocationServer.m12645b(jSONObject);
                aMapLocationServer.setProvider("lbs");
                aMapLocationServer.setLocationType(7);
                if (AMapLocation.COORD_TYPE_WGS84.equals(aMapLocationServer.m12640e()) && C2607cm.m12103a(aMapLocationServer.getLatitude(), aMapLocationServer.getLongitude())) {
                    DPoint a = C2608cn.m12084a(this.f12626c, aMapLocationServer.getLongitude(), aMapLocationServer.getLatitude());
                    aMapLocationServer.setLatitude(a.getLatitude());
                    aMapLocationServer.setLongitude(a.getLongitude());
                }
                return aMapLocationServer;
            } catch (Throwable th2) {
                C2607cm.m12093a(th2, ConnectionServiceManager.class.getName(), "parseData");
            }
        }
        return null;
    }

    /* renamed from: f */
    private void m12365f() {
        ArrayList<String> n;
        if (C2605cl.m12135c(this.f12626c)) {
            Intent intent = new Intent();
            intent.putExtra("appkey", this.f12625b);
            intent.setComponent(new ComponentName(this.f12633j, this.f12635l));
            try {
                this.f12637n = this.f12626c.bindService(intent, this.f12630g, 1);
            } catch (Throwable unused) {
            }
            if (!this.f12637n && (n = C2605cl.m12117n()) != null) {
                Iterator<String> it2 = n.iterator();
                while (it2.hasNext()) {
                    String next = it2.next();
                    if (!next.equals(this.f12635l)) {
                        intent.setComponent(new ComponentName(this.f12633j, next));
                        try {
                            this.f12637n = this.f12626c.bindService(intent, this.f12630g, 1);
                        } catch (Throwable unused2) {
                        }
                        if (this.f12636m) {
                            break;
                        }
                    }
                }
            }
            this.f12640q = true;
        }
    }

    /* renamed from: g */
    private AMapLocationServer m12364g() {
        try {
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ConnectionServiceManager", "sendCommand");
        }
        if (this.f12627d && this.f12636m) {
            Bundle bundle = new Bundle();
            bundle.putString("type", "corse");
            bundle.putString("appkey", this.f12625b);
            bundle.putInt("opensdk", 1);
            if (this.f12628e != null) {
                this.f12628e.mo11868a(bundle);
                if (bundle.size() > 0) {
                    return m12371a(bundle);
                }
            }
            return null;
        }
        return null;
    }

    /* renamed from: a */
    public final void m12372a() {
        try {
            if (this.f12629f != null && this.f12639p) {
                this.f12626c.unbindService(this.f12629f);
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ConnectionServiceManager", "unbindService connService");
        }
        try {
            if (this.f12630g != null && this.f12640q) {
                this.f12626c.unbindService(this.f12630g);
            }
        } catch (Throwable th2) {
            C2607cm.m12093a(th2, "ConnectionServiceManager", "unbindService pushService");
        }
        try {
            if (this.f12631h != null && this.f12641r) {
                this.f12626c.unbindService(this.f12631h);
            }
        } catch (Throwable th3) {
            C2607cm.m12093a(th3, "ConnectionServiceManager", "unbindService otherService");
        }
        List<Intent> list = this.f12642s;
        if (list != null && list.size() > 0) {
            for (Intent intent : this.f12642s) {
                this.f12626c.stopService(intent);
            }
        }
        this.f12628e = null;
        this.f12626c = null;
        this.f12628e = null;
        this.f12629f = null;
        this.f12630g = null;
        this.f12631h = null;
        this.f12627d = true;
        this.f12624a = false;
        this.f12636m = false;
        this.f12637n = false;
        this.f12638o = false;
        this.f12643t = false;
        this.f12639p = false;
        this.f12640q = false;
        this.f12641r = false;
        this.f12642s.clear();
        this.f12642s = null;
    }

    /* renamed from: b */
    public final void m12369b() {
        try {
            if (this.f12629f == null) {
                this.f12629f = new ServiceConnection() { // from class: com.b.bs.1
                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                        ConnectionServiceManager bsVar = ConnectionServiceManager.this;
                        bsVar.f12624a = true;
                        bsVar.f12628e = ILocationProviderService.AbstractBinderC2624a.m11869a(iBinder);
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName componentName) {
                        ConnectionServiceManager bsVar = ConnectionServiceManager.this;
                        bsVar.f12624a = false;
                        bsVar.f12628e = null;
                    }
                };
            }
            if (this.f12630g == null) {
                this.f12630g = new ServiceConnection() { // from class: com.b.bs.2
                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName componentName) {
                    }
                };
            }
            if (this.f12631h == null) {
                this.f12631h = new ServiceConnection() { // from class: com.b.bs.3
                    @Override // android.content.ServiceConnection
                    public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                    }

                    @Override // android.content.ServiceConnection
                    public final void onServiceDisconnected(ComponentName componentName) {
                    }
                };
            }
        } catch (Throwable th) {
            C2607cm.m12093a(th, "ConnectionServiceManager", "init");
        }
    }

    /* renamed from: c */
    public final void m12368c() {
        ArrayList<String> m;
        if (!this.f12643t) {
            try {
                if (C2605cl.m12137b(this.f12626c)) {
                    this.f12632i.putExtra("appkey", this.f12625b);
                    this.f12632i.setComponent(new ComponentName(this.f12633j, this.f12634k));
                    try {
                        this.f12636m = this.f12626c.bindService(this.f12632i, this.f12629f, 1);
                    } catch (Throwable unused) {
                    }
                    if (!this.f12636m && (m = C2605cl.m12118m()) != null) {
                        Iterator<String> it2 = m.iterator();
                        while (it2.hasNext()) {
                            String next = it2.next();
                            if (!next.equals(this.f12634k)) {
                                this.f12632i.setComponent(new ComponentName(this.f12633j, next));
                                try {
                                    this.f12636m = this.f12626c.bindService(this.f12632i, this.f12629f, 1);
                                } catch (Throwable unused2) {
                                }
                                if (this.f12636m) {
                                    break;
                                }
                            }
                        }
                    }
                    this.f12639p = true;
                }
                m12365f();
                m12367d();
            } catch (Throwable unused3) {
            }
            this.f12643t = true;
        }
    }

    /* renamed from: d */
    public final void m12367d() {
        if (!this.f12641r && !this.f12643t) {
            try {
            } catch (Throwable th) {
                C2607cm.m12093a(th, "ConnectionServiceManager", "bindOtherService");
            }
            if (C2605cl.m12127g(this.f12626c)) {
                List<OtherServiceEntity> w = C2605cl.m12108w();
                if (w != null && w.size() > 0) {
                    for (OtherServiceEntity coVar : w) {
                        if (coVar != null && coVar.m12075a()) {
                            Intent intent = new Intent();
                            intent.setComponent(new ComponentName(coVar.m12074b(), coVar.m12073c()));
                            if (!TextUtils.isEmpty(coVar.m12071e())) {
                                intent.setAction(coVar.m12071e());
                            }
                            List<Map<String, String>> d = coVar.m12072d();
                            if (d != null && d.size() > 0) {
                                for (int i = 0; i < d.size(); i++) {
                                    Iterator<Map.Entry<String, String>> it2 = d.get(i).entrySet().iterator();
                                    if (it2.hasNext()) {
                                        Map.Entry<String, String> next = it2.next();
                                        intent.putExtra(next.getKey().toString(), next.getValue().toString());
                                    }
                                }
                            }
                            if (coVar.m12070f()) {
                                this.f12626c.startService(intent);
                                this.f12642s.add(intent);
                            }
                            if (this.f12626c.bindService(intent, this.f12631h, 1)) {
                                this.f12638o = true;
                            }
                        }
                    }
                }
                this.f12641r = true;
            }
        }
    }

    /* renamed from: e */
    public final AMapLocationServer m12366e() {
        AMapLocationServer g;
        if (!C2605cl.m12119l()) {
            return null;
        }
        m12368c();
        for (int i = 4; i > 0 && !this.f12624a; i--) {
            SystemClock.sleep(500L);
        }
        if (!this.f12624a || (g = m12364g()) == null) {
            return null;
        }
        return g;
    }
}
