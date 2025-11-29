package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.exoplayer2.util.kd */
/* loaded from: classes6.dex */
public final class C1567kd extends AbstractC1358eg {
    public final long OooO;
    public final String OooO0O0;
    public int OooO0OO;
    public final OooO00o OooO0Oo;
    public final Map<String, String> OooO0o;
    public final Map<String, String> OooO0o0;
    public final boolean OooO0oO;
    public final boolean OooO0oo;
    public final long OooOO0;
    public long OooOO0O;

    /* renamed from: com.google.android.exoplayer2.util.kd$OooO00o */
    /* loaded from: classes6.dex */
    public enum OooO00o {
        UNKNOWN(0),
        CUSTOM(1),
        PURCHASE(8),
        MESSAGE(9),
        USER_STANDARD(10),
        PERFORMANCE(1),
        SDK_LOG(1);
        
        public final int OooO0Oo;

        OooO00o(int i) {
            this.OooO0Oo = i;
        }
    }

    public C1567kd(@NonNull String str, int i, @NonNull OooO00o oooO00o, Map<String, String> map, Map<String, String> map2, boolean z, boolean z2, long j, long j2, long j3) {
        this.OooO00o = 2;
        this.OooO0O0 = str;
        this.OooO0OO = i;
        this.OooO0Oo = oooO00o;
        this.OooO0o0 = map;
        this.OooO0o = map2;
        this.OooO0oO = z;
        this.OooO0oo = z2;
        this.OooO = j;
        this.OooOO0 = j2;
        this.OooOO0O = j3;
    }

    public static Map<String, String> OooO00o(Map<String, String> map, List<String> list) {
        String str;
        String str2;
        HashMap hashMap = new HashMap();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            if (!list.contains(entry.getKey())) {
                str = C1780qb.OooO0oo(entry.getKey());
                str2 = C1780qb.OooO0oo(entry.getValue());
            } else {
                str = C1780qb.OooO0oo(entry.getKey());
                str2 = entry.getValue();
            }
            if (!TextUtils.isEmpty(str)) {
                hashMap.put(str, str2);
            }
        }
        return hashMap;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1358eg, com.google.android.exoplayer2.util.AbstractC1465hg
    /* renamed from: a */
    public final JSONObject mo939a() throws JSONException {
        JSONObject a = super.mo939a();
        a.put("fl.event.name", this.OooO0O0);
        a.put("fl.event.id", this.OooO0OO);
        a.put("fl.event.type", this.OooO0Oo.OooO0Oo);
        a.put("fl.event.timed", this.OooO0oO);
        a.put("fl.timed.event.starting", this.OooO0oo);
        long j = this.OooOO0O;
        if (j > 0) {
            a.put("fl.timed.event.duration", j);
        }
        a.put("fl.event.timestamp", this.OooO);
        a.put("fl.event.uptime", this.OooOO0);
        a.put("fl.event.user.parameters", C1815rb.OooO00o(this.OooO0o0));
        a.put("fl.event.flurry.parameters", C1815rb.OooO00o(this.OooO0o));
        return a;
    }

    public C1567kd(@NonNull String str, int i, @NonNull OooO00o oooO00o, Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2, long j, long j2) {
        this(C1780qb.OooO0oo(C1780qb.OooO0O0(str)), i, oooO00o, map != null ? OooO00o(map, list) : new HashMap(), map2 != null ? OooO00o(map2, list) : new HashMap(), z, z2, j, j2, 0L);
    }
}
