package com.amazonaws.util;

import com.amazonaws.logging.Log;
import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
class TimingInfoFullSupport extends TimingInfo {

    /* renamed from: b */
    private final Map<String, List<TimingInfo>> f9210b = new HashMap();

    /* renamed from: c */
    private final Map<String, Number> f9211c = new HashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public TimingInfoFullSupport(Long l, long j, Long l2) {
        super(l, j, l2);
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: a */
    public void mo61861a(String str, TimingInfo timingInfo) {
        List<TimingInfo> list = this.f9210b.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f9210b.put(str, list);
        }
        if (timingInfo.m61866o()) {
            list.add(timingInfo);
            return;
        }
        Log a = LogFactory.m65837a(getClass());
        a.mo65850b("Skip submeasurement timing info with no end time for " + str);
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: a */
    public TimingInfo mo61864a(String str) {
        return mo61863a(str, 0);
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: a */
    public TimingInfo mo61863a(String str, int i) {
        List<TimingInfo> list = this.f9210b.get(str);
        if (i < 0 || list == null || list.size() == 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: b */
    public TimingInfo mo61860b(String str) {
        List<TimingInfo> list;
        Map<String, List<TimingInfo>> map = this.f9210b;
        if (map == null || map.size() == 0 || (list = this.f9210b.get(str)) == null || list.size() == 0) {
            return null;
        }
        return list.get(list.size() - 1);
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: c */
    public List<TimingInfo> mo61859c(String str) {
        return this.f9210b.get(str);
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: r */
    public Map<String, List<TimingInfo>> mo61856r() {
        return this.f9210b;
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: d */
    public Number mo61858d(String str) {
        return this.f9211c.get(str);
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: s */
    public Map<String, Number> mo61855s() {
        return this.f9211c;
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: a */
    public void mo61862a(String str, long j) {
        this.f9211c.put(str, Long.valueOf(j));
    }

    @Override // com.amazonaws.util.TimingInfo
    /* renamed from: e */
    public void mo61857e(String str) {
        Number d = mo61858d(str);
        mo61862a(str, (d != null ? d.intValue() : 0) + 1);
    }
}
