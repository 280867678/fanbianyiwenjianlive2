package com.wasai.openlive.p442b;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.wasai.openlive.b.d */
/* loaded from: classes2.dex */
public class StatsManager {

    /* renamed from: a */
    private List<Integer> f23623a = new ArrayList();

    /* renamed from: b */
    private Map<Integer, StatsData> f23624b = new HashMap();

    /* renamed from: c */
    private boolean f23625c = false;

    /* renamed from: c */
    public String m3273c(int i) {
        switch (i) {
            case 1:
                return "Exc";
            case 2:
                return "Good";
            case 3:
                return "Poor";
            case 4:
                return "Bad";
            case 5:
                return "VBad";
            case 6:
                return "Down";
            default:
                return "Unk";
        }
    }

    /* renamed from: a */
    public void m3277a(int i, boolean z) {
        if (!this.f23623a.contains(Integer.valueOf(i)) || !this.f23624b.containsKey(Integer.valueOf(i))) {
            StatsData aVar = z ? new LocalStatsData() : new RemoteStatsData();
            aVar.m3291a(i & 4294967295L);
            if (z) {
                this.f23623a.add(0, Integer.valueOf(i));
            } else {
                this.f23623a.add(Integer.valueOf(i));
            }
            this.f23624b.put(Integer.valueOf(i), aVar);
        }
    }

    /* renamed from: a */
    public void m3278a(int i) {
        if (this.f23623a.contains(Integer.valueOf(i)) && this.f23624b.containsKey(Integer.valueOf(i))) {
            this.f23623a.remove(Integer.valueOf(i));
            this.f23624b.remove(Integer.valueOf(i));
        }
    }

    /* renamed from: b */
    public StatsData m3274b(int i) {
        if (!this.f23623a.contains(Integer.valueOf(i)) || !this.f23624b.containsKey(Integer.valueOf(i))) {
            return null;
        }
        return this.f23624b.get(Integer.valueOf(i));
    }

    /* renamed from: a */
    public void m3276a(boolean z) {
        this.f23625c = z;
    }

    /* renamed from: a */
    public boolean m3279a() {
        return this.f23625c;
    }

    /* renamed from: b */
    public void m3275b() {
        this.f23623a.clear();
        this.f23624b.clear();
    }
}
