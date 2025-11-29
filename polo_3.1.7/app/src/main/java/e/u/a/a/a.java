package e.u.a.a;

import com.tencent.beacon.a.e.c;
import com.tencent.beacon.base.net.a.b;
import com.tencent.beacon.event.e;
import com.tencent.beacon.module.EventModule;
import com.tencent.beacon.module.ModuleName;
import java.util.HashSet;
import java.util.Set;

/* compiled from: EventReportCallback.java */
/* loaded from: classes2.dex */
public final class a implements b<byte[]> {

    /* renamed from: b  reason: collision with root package name */
    public e f14115b;

    /* renamed from: c  reason: collision with root package name */
    public String f14116c;

    /* renamed from: d  reason: collision with root package name */
    public com.tencent.beacon.event.a.a f14117d;

    /* renamed from: e  reason: collision with root package name */
    public final Set<Long> f14118e;

    /* renamed from: f  reason: collision with root package name */
    public final String f14119f;

    /* renamed from: g  reason: collision with root package name */
    public final String f14120g;

    /* compiled from: EventReportCallback.java */
    /* renamed from: e.u.a.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class RunnableC0165a implements Runnable {
        public RunnableC0165a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            StringBuilder sb = new StringBuilder();
            for (Long l : a.this.f14118e) {
                sb.append(l);
                sb.append(",");
            }
            c.a(a.this.f14119f, 4, "delete: %s", Boolean.valueOf(a.this.f14117d.a(a.this.f14116c, sb.substring(0, sb.lastIndexOf(",")))));
            a.this.f14115b.a(a.this.f14118e);
        }
    }

    public a(e eVar, String str, com.tencent.beacon.event.a.a aVar, Set<Long> set, String str2) {
        this.f14115b = eVar;
        this.f14116c = str;
        this.f14117d = aVar;
        this.f14118e = new HashSet(set);
        this.f14119f = "[EventReport(" + str + ")]";
        this.f14120g = str2;
    }

    public void a(byte[] bArr) {
        c.a(this.f14119f, 3, "report success! sendingID will delete this time's IDs. offer task: %s! ", Boolean.valueOf(((EventModule) com.tencent.beacon.a.c.c.d().a(ModuleName.EVENT)).c().a(new RunnableC0165a())));
        com.tencent.beacon.a.b.a.a().a(this.f14115b);
    }

    @Override // com.tencent.beacon.base.net.a.b
    public void a(com.tencent.beacon.base.net.e eVar) {
        c.a(this.f14119f, 3, "send failure reason: %s. LogID: %s.", eVar.toString(), this.f14120g);
        this.f14115b.a(this.f14118e);
    }
}
