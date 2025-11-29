package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes.dex */
class TimingInfoFullSupport extends TimingInfo {
    private final Map<String, List<TimingInfo>> c = new HashMap();
    private final Map<String, Number> d = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public TimingInfoFullSupport(Long l, long j, Long l2) {
        super(l, j, l2);
    }

    @Override // com.amazonaws.util.TimingInfo
    public void a(String str, TimingInfo timingInfo) {
        List<TimingInfo> list = this.c.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.c.put(str, list);
        }
        if (timingInfo.h()) {
            list.add(timingInfo);
            return;
        }
        Log a = LogFactory.a(TimingInfoFullSupport.class);
        a.a("Skip submeasurement timing info with no end time for " + str);
    }

    public Number b(String str) {
        return this.d.get(str);
    }

    @Override // com.amazonaws.util.TimingInfo
    public Map<String, List<TimingInfo>> e() {
        return this.c;
    }

    @Override // com.amazonaws.util.TimingInfo
    public Map<String, Number> b() {
        return this.d;
    }

    @Override // com.amazonaws.util.TimingInfo
    public void a(String str, long j) {
        this.d.put(str, Long.valueOf(j));
    }

    @Override // com.amazonaws.util.TimingInfo
    public void a(String str) {
        Number b = b(str);
        a(str, (b != null ? b.intValue() : 0) + 1);
    }
}
