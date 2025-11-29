package com.flurry.sdk;

import android.support.annotation.NonNull;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class gn extends jm {

    /* renamed from: a  reason: collision with root package name */
    public final String f2159a;

    /* renamed from: b  reason: collision with root package name */
    public int f2160b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f2161c;

    /* renamed from: d  reason: collision with root package name */
    public final Map<String, String> f2162d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f2163e;

    /* renamed from: f  reason: collision with root package name */
    public final boolean f2164f;

    /* renamed from: g  reason: collision with root package name */
    public long f2165g;

    /* renamed from: h  reason: collision with root package name */
    public final a f2166h;

    /* renamed from: i  reason: collision with root package name */
    public final long f2167i;
    public final long j;

    /* loaded from: classes.dex */
    public enum a {
        CUSTOM_EVENT,
        PURCHASE_EVENT
    }

    public gn(@NonNull String str, int i2, @NonNull a aVar, Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2, long j, long j2) {
        this.f2159a = dz.b(dz.a(str));
        this.f2160b = i2;
        this.f2166h = aVar;
        this.f2161c = map != null ? a(map, list) : new HashMap<>();
        this.f2162d = map2 != null ? a(map2, list) : new HashMap<>();
        this.f2163e = z;
        this.f2164f = z2;
        this.f2167i = j;
        this.j = j2;
        this.f2165g = 0L;
    }

    @Override // com.flurry.sdk.jm, com.flurry.sdk.jp
    public final JSONObject a() throws JSONException {
        JSONObject a2 = super.a();
        a2.put("fl.event.name", this.f2159a);
        a2.put("fl.event.id", this.f2160b);
        a2.put("fl.event.type", this.f2166h.toString());
        a2.put("fl.event.timed", this.f2163e);
        a2.put("fl.timed.event.starting", this.f2164f);
        long j = this.f2165g;
        if (j > 0) {
            a2.put("fl.timed.event.duration", j);
        }
        a2.put("fl.event.timestamp", this.f2167i);
        a2.put("fl.event.uptime", this.j);
        a2.put("fl.event.user.parameters", ea.a(this.f2161c));
        a2.put("fl.event.flurry.parameters", ea.a(this.f2162d));
        return a2;
    }

    public gn(@NonNull String str, int i2, Map<String, String> map, Map<String, String> map2, long j, long j2, long j3) {
        this.f2159a = str;
        this.f2160b = i2;
        this.f2166h = a.CUSTOM_EVENT;
        this.f2161c = map;
        this.f2162d = map2;
        this.f2163e = true;
        this.f2164f = false;
        this.f2167i = j;
        this.j = j2;
        this.f2165g = j3;
    }

    public static Map<String, String> a(Map<String, String> map, List<String> list) {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!list.contains(entry.getKey())) {
                str = dz.b(entry.getKey());
                str2 = dz.b(entry.getValue());
            } else {
                str = dz.b(entry.getKey());
                str2 = entry.getValue();
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(str, str2);
            }
        }
        return hashMap;
    }
}
