package com.tencent.beacon.event;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.beacon.a.a.b;
import com.tencent.beacon.a.a.c;
import com.tencent.beacon.a.a.d;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.a.k;
import com.tencent.beacon.event.a.a;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: EventReportTask.java */
/* loaded from: classes2.dex */
public class e implements Runnable, d {

    /* renamed from: a  reason: collision with root package name */
    public boolean f6160a;

    /* renamed from: b  reason: collision with root package name */
    public final String f6161b;

    /* renamed from: c  reason: collision with root package name */
    public int f6162c;

    /* renamed from: d  reason: collision with root package name */
    public final int f6163d;

    /* renamed from: e  reason: collision with root package name */
    public final a f6164e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f6165f;

    /* renamed from: g  reason: collision with root package name */
    public final Set<Long> f6166g = new HashSet();

    /* renamed from: h  reason: collision with root package name */
    public final Set<Long> f6167h = new HashSet();

    /* renamed from: i  reason: collision with root package name */
    public final String f6168i;
    public String j;

    public e(int i2, a aVar, boolean z) {
        this.f6163d = i2;
        this.f6164e = aVar;
        this.f6160a = z;
        this.f6161b = z ? "t_r_e" : "t_n_e";
        this.f6162c = 48;
        this.f6168i = "[EventReport (" + this.f6161b + ")]";
    }

    private List<EventBean> a() {
        StringBuilder sb = new StringBuilder();
        for (Long l : this.f6166g) {
            sb.append(l);
            sb.append(",");
        }
        return this.f6164e.a(this.f6161b, sb.length() > 0 ? sb.substring(0, sb.lastIndexOf(",")) : "", this.f6162c);
    }

    private void b() {
        b.a().a(2, this);
    }

    @Override // com.tencent.beacon.a.a.d
    public void onEvent(c cVar) {
        Map map;
        if (cVar.f5902a == 2 && (map = (Map) cVar.f5903b.get("d_m")) != null) {
            if (this.f6160a) {
                this.f6162c = com.tencent.beacon.a.e.b.a((String) map.get("realtimeUploadNum"), this.f6162c, 24, 60);
            } else {
                this.f6162c = com.tencent.beacon.a.e.b.a((String) map.get("normalUploadNum"), this.f6162c, 24, 60);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f6165f) {
            b();
            this.f6165f = true;
        }
        if (!com.tencent.beacon.base.net.c.d.d() || com.tencent.beacon.base.net.d.c().d()) {
            com.tencent.beacon.a.b.a.a().a(this.f6163d, false);
            return;
        }
        synchronized (this.f6166g) {
            com.tencent.beacon.a.e.c.a(this.f6168i, 0, "start read EventBean from DB.", new Object[0]);
            List<EventBean> a2 = a();
            if (a2 != null && !a2.isEmpty()) {
                HashMap hashMap = new HashMap();
                for (EventBean eventBean : a2) {
                    long cid = eventBean.getCid();
                    this.f6166g.add(Long.valueOf(cid));
                    this.f6167h.add(Long.valueOf(cid));
                    Map<String, String> eventValue = eventBean.getEventValue();
                    if (eventValue != null) {
                        String appKey = eventBean.getAppKey();
                        String str = (String) hashMap.get(appKey);
                        if (str == null) {
                            StringBuilder sb = new StringBuilder();
                            sb.append(appKey);
                            sb.append(": ");
                            str = sb.toString();
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(str);
                        sb2.append(eventValue.get("A100"));
                        sb2.append(", ");
                        hashMap.put(appKey, sb2.toString());
                    }
                }
                StringBuilder sb3 = new StringBuilder("--logID: \n");
                for (Map.Entry entry : hashMap.entrySet()) {
                    sb3.append((String) entry.getValue());
                    sb3.append(IOUtils.LINE_SEPARATOR_UNIX);
                }
                this.j = sb3.toString();
                com.tencent.beacon.a.e.c.a(this.f6168i, 1, "send LogID: %s", this.j);
                a(a2, this.f6167h);
                a2.clear();
                this.f6167h.clear();
                return;
            }
            com.tencent.beacon.a.e.c.a(this.f6168i, 1, "EventBean List == null. Task end!", new Object[0]);
            com.tencent.beacon.a.b.a.a().a(this.f6163d, false);
        }
    }

    private k a(List<EventBean> list) {
        return k.a().a(RequestType.EVENT).a(this.f6160a ? 2 : 1).a(com.tencent.beacon.base.net.c.b.a(true), 8081).a(com.tencent.beacon.a.c.c.d().f()).a(LitePalParser.NODE_VERSION, "v2").a(com.tencent.beacon.event.c.c.a(list)).a();
    }

    private void a(List<EventBean> list, Set<Long> set) {
        k a2 = a(list);
        com.tencent.beacon.a.e.c.a(this.f6168i, 2, "event request entity: %s", a2.toString());
        com.tencent.beacon.base.net.d.c().a(a2).a(new e.u.a.a.a(this, this.f6161b, this.f6164e, set, this.j));
    }

    public void a(Set<Long> set) {
        synchronized (this.f6166g) {
            this.f6166g.removeAll(set);
            set.clear();
        }
    }
}
