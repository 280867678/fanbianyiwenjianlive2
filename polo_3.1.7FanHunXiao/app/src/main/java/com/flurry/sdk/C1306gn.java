package com.flurry.sdk;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.flurry.sdk.gn */
/* loaded from: classes.dex */
public final class C1306gn extends AbstractC1393jm {

    /* renamed from: a */
    public final String f2978a;

    /* renamed from: b */
    public int f2979b;

    /* renamed from: c */
    public final Map<String, String> f2980c;

    /* renamed from: d */
    public final Map<String, String> f2981d;

    /* renamed from: e */
    public final boolean f2982e;

    /* renamed from: f */
    public final boolean f2983f;

    /* renamed from: g */
    public long f2984g;

    /* renamed from: h */
    public final EnumC1307a f2985h;

    /* renamed from: i */
    public final long f2986i;

    /* renamed from: j */
    public final long f2987j;

    /* renamed from: com.flurry.sdk.gn$a */
    /* loaded from: classes.dex */
    public enum EnumC1307a {
        CUSTOM_EVENT,
        PURCHASE_EVENT
    }

    public C1306gn(@NonNull String str, int i, @NonNull EnumC1307a aVar, Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2, long j, long j2) {
        this.f2978a = C1200dz.m19505b(C1200dz.m19508a(str));
        this.f2979b = i;
        this.f2985h = aVar;
        this.f2980c = map != null ? m19356a(map, list) : new HashMap<>();
        this.f2981d = map2 != null ? m19356a(map2, list) : new HashMap<>();
        this.f2982e = z;
        this.f2983f = z2;
        this.f2986i = j;
        this.f2987j = j2;
        this.f2984g = 0L;
    }

    @Override // com.flurry.sdk.AbstractC1393jm, com.flurry.sdk.AbstractC1396jp
    /* renamed from: a */
    public final JSONObject mo19326a() throws JSONException {
        JSONObject a = super.mo19326a();
        a.put("fl.event.name", this.f2978a);
        a.put("fl.event.id", this.f2979b);
        a.put("fl.event.type", this.f2985h.toString());
        a.put("fl.event.timed", this.f2982e);
        a.put("fl.timed.event.starting", this.f2983f);
        long j = this.f2984g;
        if (j > 0) {
            a.put("fl.timed.event.duration", j);
        }
        a.put("fl.event.timestamp", this.f2986i);
        a.put("fl.event.uptime", this.f2987j);
        a.put("fl.event.user.parameters", C1203ea.m19500a(this.f2980c));
        a.put("fl.event.flurry.parameters", C1203ea.m19500a(this.f2981d));
        return a;
    }

    public C1306gn(@NonNull String str, int i, Map<String, String> map, Map<String, String> map2, long j, long j2, long j3) {
        this.f2978a = str;
        this.f2979b = i;
        this.f2985h = EnumC1307a.CUSTOM_EVENT;
        this.f2980c = map;
        this.f2981d = map2;
        this.f2982e = true;
        this.f2983f = false;
        this.f2986i = j;
        this.f2987j = j2;
        this.f2984g = j3;
    }

    /* renamed from: a */
    public static Map<String, String> m19356a(Map<String, String> map, List<String> list) {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!list.contains(entry.getKey())) {
                str = C1200dz.m19505b(entry.getKey());
                str2 = C1200dz.m19505b(entry.getValue());
            } else {
                str = C1200dz.m19505b(entry.getKey());
                str2 = entry.getValue();
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(str, str2);
            }
        }
        return hashMap;
    }
}
