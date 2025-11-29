package com.one.cucumber.p282e;

import android.text.TextUtils;
import com.one.cucumber.constants.C8915i;
import com.one.cucumber.net.net2.CucumberCallback2;
import com.one.cucumber.net.net2.CucumberParams2;
import com.one.cucumber.net.net2.RequestCallback;
import com.one.cucumber.p282e.p283a.C8936b;
import com.one.cucumber.utils.C10680c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import org.xutils.common.util.KeyValue;
import org.xutils.p603ex.DbException;

/* renamed from: com.one.cucumber.e.d */
/* loaded from: classes3.dex */
public class C8949d<T> {

    /* renamed from: a */
    private int f29474a = 3;

    /* renamed from: b */
    private int f29475b = 0;

    /* renamed from: c */
    private int f29476c = 1;

    /* renamed from: d */
    private String f29477d;

    /* renamed from: e */
    private Class<T> f29478e;

    /* renamed from: f */
    private Map<String, Object> f29479f;

    /* renamed from: g */
    private String f29480g;

    /* renamed from: a */
    public C8949d<T> m41254a(int i) {
        this.f29474a = i;
        return this;
    }

    /* renamed from: b */
    public C8949d<T> m41247b(int i) {
        if (i < 0) {
            i = 0;
        }
        this.f29475b = i;
        return this;
    }

    /* renamed from: a */
    public C8949d<T> m41252a(String str) {
        this.f29480g = str;
        return this;
    }

    @Deprecated
    /* renamed from: c */
    public C8949d<T> m41245c(int i) {
        this.f29476c = i;
        return this;
    }

    /* renamed from: a */
    public C8949d<T> m41255a() {
        this.f29476c = 1;
        return this;
    }

    /* renamed from: b */
    public C8949d<T> m41248b() {
        this.f29476c = 2;
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public C8949d<T> m41251a(String str, Class<T> cls) {
        this.f29477d = str;
        this.f29478e = cls;
        return this;
    }

    /* renamed from: c */
    public Map<String, Object> m41246c() {
        Map<String, Object> map = this.f29479f;
        return map == null ? new HashMap() : map;
    }

    /* renamed from: a */
    public C8949d<T> m41250a(String str, Object obj) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (this.f29479f == null) {
                this.f29479f = new HashMap();
            }
            this.f29479f.put(str, obj);
        }
        return this;
    }

    /* renamed from: a */
    public C8949d<T> m41249a(String str, Object obj, boolean z) {
        if (!TextUtils.isEmpty(str) && obj != null) {
            if (this.f29479f == null) {
                this.f29479f = new HashMap();
            }
            if (z) {
                this.f29479f.put(str, obj);
            }
        }
        return this;
    }

    /* renamed from: a */
    public void m41253a(RequestCallback<T> requestCallback) {
        if (TextUtils.isEmpty(this.f29480g)) {
            this.f29480g = C8915i.m41417a(1001);
        }
        ArrayList arrayList = new ArrayList();
        CucumberParams2 cucumberParams2 = new CucumberParams2(this.f29480g, this.f29477d);
        Map<String, Object> map = this.f29479f;
        if (map != null) {
            int i = this.f29476c;
            if (i == 1) {
                for (String str : map.keySet()) {
                    cucumberParams2.addParameter(str, this.f29479f.get(str));
                    arrayList.add(new KeyValue(str, this.f29479f.get(str)));
                }
            } else if (i == 2) {
                JSONObject jSONObject = new JSONObject();
                for (String str2 : this.f29479f.keySet()) {
                    try {
                        jSONObject.put(str2, this.f29479f.get(str2));
                        arrayList.add(new KeyValue(str2, this.f29479f.get(str2)));
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                }
                cucumberParams2.setBodyContent(jSONObject.toString());
            }
        }
        try {
            C8936b a = C8946c.m41262a(C10680c.m36278m(C8936b.getParam(arrayList)), C10680c.m36278m(this.f29477d), this.f29474a);
            if (this.f29475b <= 0 && a != null) {
                this.f29475b = a.totalTime;
            }
        } catch (DbException unused) {
        }
        cucumberParams2.setAsJsonContent(true);
        new CucumberCallback2(cucumberParams2, arrayList, requestCallback, this.f29480g, this.f29477d, this.f29478e, this.f29474a, this.f29475b).start(this.f29476c);
    }

    /* renamed from: d */
    public void m41244d() {
        m41253a((RequestCallback) null);
    }
}
