package p067e.p068a.p097w;

import com.amazonaws.logging.LogFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p067e.p068a.p075o.Log;

/* renamed from: e.a.w.o */
/* loaded from: classes.dex */
public class TimingInfoFullSupport extends TimingInfo {

    /* renamed from: c */
    public final Map<String, List<TimingInfo>> f12098c = new HashMap();

    /* renamed from: d */
    public final Map<String, Number> f12099d = new HashMap();

    public TimingInfoFullSupport(Long l, long j, Long l2) {
        super(l, j, l2);
    }

    @Override // p067e.p068a.p097w.TimingInfo
    /* renamed from: a */
    public void mo10452a(String str, TimingInfo nVar) {
        List<TimingInfo> list = this.f12098c.get(str);
        if (list == null) {
            list = new ArrayList<>();
            this.f12098c.put(str, list);
        }
        if (nVar.m10457h()) {
            list.add(nVar);
            return;
        }
        Log a = LogFactory.m21444a(TimingInfoFullSupport.class);
        a.mo10792a("Skip submeasurement timing info with no end time for " + str);
    }

    /* renamed from: b */
    public Number m10450b(String str) {
        return this.f12099d.get(str);
    }

    @Override // p067e.p068a.p097w.TimingInfo
    /* renamed from: e */
    public Map<String, List<TimingInfo>> mo10449e() {
        return this.f12098c;
    }

    @Override // p067e.p068a.p097w.TimingInfo
    /* renamed from: b */
    public Map<String, Number> mo10451b() {
        return this.f12099d;
    }

    @Override // p067e.p068a.p097w.TimingInfo
    /* renamed from: a */
    public void mo10453a(String str, long j) {
        this.f12099d.put(str, Long.valueOf(j));
    }

    @Override // p067e.p068a.p097w.TimingInfo
    /* renamed from: a */
    public void mo10454a(String str) {
        Number b = m10450b(str);
        mo10453a(str, (b != null ? b.intValue() : 0) + 1);
    }
}
