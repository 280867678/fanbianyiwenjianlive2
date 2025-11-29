package com.tencent.beacon.event;

import com.slzhibo.library.utils.litepal.parser.LitePalParser;
import com.tencent.beacon.base.net.BeaconNet;
import com.tencent.beacon.base.net.RequestType;
import com.tencent.beacon.base.net.p031a.JceRequestEntity;
import com.tencent.beacon.base.net.p033c.Constant;
import com.tencent.beacon.base.net.p033c.NetUtils;
import com.tencent.beacon.event.p035a.EventDAO;
import com.tencent.beacon.event.p037c.EventUtils;
import com.tencent.beacon.p023a.p024a.BeaconBus;
import com.tencent.beacon.p023a.p024a.BusEvent;
import com.tencent.beacon.p023a.p024a.EventObserver;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p028e.CoreUtils;
import com.tencent.beacon.p023a.p028e.ELog;
import com.tencent.qcloud.core.util.IOUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p067e.p452u.p453a.p454a.EventReportCallback;

/* renamed from: com.tencent.beacon.event.e */
/* loaded from: classes2.dex */
public class EventReportTask implements Runnable, EventObserver {

    /* renamed from: a */
    public boolean f10096a;

    /* renamed from: b */
    public final String f10097b;

    /* renamed from: c */
    public int f10098c;

    /* renamed from: d */
    public final int f10099d;

    /* renamed from: e */
    public final EventDAO f10100e;

    /* renamed from: f */
    public boolean f10101f;

    /* renamed from: g */
    public final Set<Long> f10102g = new HashSet();

    /* renamed from: h */
    public final Set<Long> f10103h = new HashSet();

    /* renamed from: i */
    public final String f10104i;

    /* renamed from: j */
    public String f10105j;

    public EventReportTask(int i, EventDAO aVar, boolean z) {
        this.f10099d = i;
        this.f10100e = aVar;
        this.f10096a = z;
        this.f10097b = z ? "t_r_e" : "t_n_e";
        this.f10098c = 48;
        this.f10104i = "[EventReport (" + this.f10097b + ")]";
    }

    /* renamed from: a */
    private List<EventBean> m12650a() {
        StringBuilder sb = new StringBuilder();
        for (Long l : this.f10102g) {
            sb.append(l);
            sb.append(",");
        }
        return this.f10100e.m12683a(this.f10097b, sb.length() > 0 ? sb.substring(0, sb.lastIndexOf(",")) : "", this.f10098c);
    }

    /* renamed from: b */
    private void m12646b() {
        BeaconBus.m13071a().m13069a(2, this);
    }

    @Override // com.tencent.beacon.p023a.p024a.EventObserver
    public void onEvent(BusEvent cVar) {
        Map map;
        if (cVar.f9803a == 2 && (map = (Map) cVar.f9804b.get("d_m")) != null) {
            if (this.f10096a) {
                this.f10098c = CoreUtils.m12932a((String) map.get("realtimeUploadNum"), this.f10098c, 24, 60);
            } else {
                this.f10098c = CoreUtils.m12932a((String) map.get("normalUploadNum"), this.f10098c, 24, 60);
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.f10101f) {
            m12646b();
            this.f10101f = true;
        }
        if (!NetUtils.m12772d() || BeaconNet.m12758c().m12757d()) {
            AbsAsyncTask.m13063a().mo13050a(this.f10099d, false);
            return;
        }
        synchronized (this.f10102g) {
            ELog.m12911a(this.f10104i, 0, "start read EventBean from DB.", new Object[0]);
            List<EventBean> a = m12650a();
            if (a != null && !a.isEmpty()) {
                HashMap hashMap = new HashMap();
                for (EventBean eventBean : a) {
                    long cid = eventBean.getCid();
                    this.f10102g.add(Long.valueOf(cid));
                    this.f10103h.add(Long.valueOf(cid));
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
                this.f10105j = sb3.toString();
                ELog.m12911a(this.f10104i, 1, "send LogID: %s", this.f10105j);
                m12648a(a, this.f10103h);
                a.clear();
                this.f10103h.clear();
                return;
            }
            ELog.m12911a(this.f10104i, 1, "EventBean List == null. Task end!", new Object[0]);
            AbsAsyncTask.m13063a().mo13050a(this.f10099d, false);
        }
    }

    /* renamed from: a */
    private JceRequestEntity m12649a(List<EventBean> list) {
        return JceRequestEntity.m12854a().m12844a(RequestType.EVENT).m12845a(this.f10096a ? 2 : 1).m12841a(Constant.m12794a(true), 8081).m12842a(BeaconInfo.m13006d().m13004f()).m12840a(LitePalParser.NODE_VERSION, "v2").m12843a(EventUtils.m12665a(list)).m12846a();
    }

    /* renamed from: a */
    private void m12648a(List<EventBean> list, Set<Long> set) {
        JceRequestEntity a = m12649a(list);
        ELog.m12911a(this.f10104i, 2, "event request entity: %s", a.toString());
        BeaconNet.m12758c().m12764a(a).m12858a(new EventReportCallback(this, this.f10097b, this.f10100e, set, this.f10105j));
    }

    /* renamed from: a */
    public void m12647a(Set<Long> set) {
        synchronized (this.f10102g) {
            this.f10102g.removeAll(set);
            set.clear();
        }
    }
}
