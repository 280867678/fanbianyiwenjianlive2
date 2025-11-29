package p067e.p452u.p453a.p454a;

import com.tencent.beacon.base.net.NetFailure;
import com.tencent.beacon.base.net.p031a.Callback;
import com.tencent.beacon.event.EventReportTask;
import com.tencent.beacon.event.p035a.EventDAO;
import com.tencent.beacon.module.EventModule;
import com.tencent.beacon.module.ModuleName;
import com.tencent.beacon.p023a.p025b.AbsAsyncTask;
import com.tencent.beacon.p023a.p026c.BeaconInfo;
import com.tencent.beacon.p023a.p028e.ELog;
import java.util.HashSet;
import java.util.Set;

/* renamed from: e.u.a.a.a */
/* loaded from: classes2.dex */
public final class EventReportCallback implements Callback<byte[]> {

    /* renamed from: b */
    public EventReportTask f20376b;

    /* renamed from: c */
    public String f20377c;

    /* renamed from: d */
    public EventDAO f20378d;

    /* renamed from: e */
    public final Set<Long> f20379e;

    /* renamed from: f */
    public final String f20380f;

    /* renamed from: g */
    public final String f20381g;

    /* compiled from: EventReportCallback.java */
    /* renamed from: e.u.a.a.a$a */
    /* loaded from: classes2.dex */
    public class RunnableC6076a implements Runnable {
        public RunnableC6076a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb = new StringBuilder();
            for (Long l : EventReportCallback.this.f20379e) {
                sb.append(l);
                sb.append(",");
            }
            ELog.m12911a(EventReportCallback.this.f20380f, 4, "delete: %s", Boolean.valueOf(EventReportCallback.this.f20378d.m12684a(EventReportCallback.this.f20377c, sb.substring(0, sb.lastIndexOf(",")))));
            EventReportCallback.this.f20376b.m12647a(EventReportCallback.this.f20379e);
        }
    }

    public EventReportCallback(EventReportTask eVar, String str, EventDAO aVar, Set<Long> set, String str2) {
        this.f20376b = eVar;
        this.f20377c = str;
        this.f20378d = aVar;
        this.f20379e = new HashSet(set);
        this.f20380f = "[EventReport(" + str + ")]";
        this.f20381g = str2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo983a(byte[] bArr) {
        ELog.m12911a(this.f20380f, 3, "report success! sendingID will delete this time's IDs. offer task: %s! ", Boolean.valueOf(((EventModule) BeaconInfo.m13006d().m13013a(ModuleName.EVENT)).m12618c().mo12644a(new RunnableC6076a())));
        AbsAsyncTask.m13063a().mo13048a(this.f20376b);
    }

    @Override // com.tencent.beacon.base.net.p031a.Callback
    /* renamed from: a */
    public void mo985a(NetFailure eVar) {
        ELog.m12911a(this.f20380f, 3, "send failure reason: %s. LogID: %s.", eVar.toString(), this.f20381g);
        this.f20376b.m12647a(this.f20379e);
    }
}
