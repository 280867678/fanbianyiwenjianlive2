package com.google.android.exoplayer2.util;

import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.google.android.exoplayer2.util.C1567kd;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: com.google.android.exoplayer2.util.jd */
/* loaded from: classes6.dex */
public final class C1531jd extends AbstractC1395fg {
    public static final AtomicInteger OooO0o0 = new AtomicInteger(0);

    public C1531jd(AbstractC1465hg hgVar) {
        super(hgVar);
    }

    public static C1531jd OooO0o(String str, int i, Map<String, String> map, Map<String, String> map2, long j, long j2) {
        return new C1531jd(new C1567kd(str, i, C1567kd.OooO00o.CUSTOM, map, map2, true, false, j, SystemClock.elapsedRealtime(), j2));
    }

    public static EnumC1597l8 OooO0o0(@NonNull String str, C1567kd.OooO00o oooO00o, Map<String, String> map, boolean z, boolean z2, long j, long j2) {
        HashMap hashMap;
        if (map.size() > 10) {
            hashMap = new HashMap();
            hashMap.put("fl.parameter.limit.exceeded", String.valueOf(map.size()));
            map.clear();
        } else {
            hashMap = null;
        }
        C1208ac.OooO00o().OooO0O0(new C1531jd(new C1567kd(C1780qb.OooO0O0(str), OooO0o0.incrementAndGet(), oooO00o, map, hashMap, new ArrayList(), z, z2, j, j2)));
        return EnumC1597l8.kFlurryEventRecorded;
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    /* renamed from: a */
    public final EnumC1430gg mo938a() {
        return EnumC1430gg.ANALYTICS_EVENT;
    }
}
