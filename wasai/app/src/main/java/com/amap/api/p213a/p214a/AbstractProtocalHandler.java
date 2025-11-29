package com.amap.api.p213a.p214a;

import android.content.Context;
import com.amap.api.maps.AMapException;
import com.amap.api.p213a.p214a.AuthConfigManager;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.amap.api.a.a.bg */
/* loaded from: classes.dex */
public abstract class AbstractProtocalHandler<T, V> {

    /* renamed from: a */
    protected T f8744a;

    /* renamed from: b */
    protected int f8745b = 3;

    /* renamed from: c */
    protected Context f8746c;

    /* renamed from: a */
    protected abstract String mo15961a();

    /* renamed from: a */
    protected abstract JSONObject mo15959a(AuthConfigManager.C2089a aVar);

    /* renamed from: b */
    protected abstract V mo15957b(JSONObject jSONObject) throws AMapException;

    /* renamed from: b */
    protected abstract Map<String, String> mo15958b();

    public AbstractProtocalHandler(Context context, T t) {
        m15960a(context, t);
    }

    /* renamed from: a */
    private void m15960a(Context context, T t) {
        this.f8746c = context;
        this.f8744a = t;
    }

    /* renamed from: c */
    public V m15956c() throws AMapException {
        if (this.f8744a != null) {
            return m15955d();
        }
        return null;
    }

    /* renamed from: d */
    protected V m15955d() throws AMapException {
        int i;
        String str;
        AMapException aMapException;
        int i2 = 0;
        V v = null;
        AuthConfigManager.C2089a aVar = null;
        while (i2 < this.f8745b) {
            try {
                aVar = AuthConfigManager.m15045a(this.f8746c, C2044en.m15376e(), mo15961a(), mo15958b());
                v = mo15957b(mo15959a(aVar));
                i2 = this.f8745b;
            } finally {
                if (i2 < i) {
                    continue;
                }
            }
        }
        return v;
    }
}
