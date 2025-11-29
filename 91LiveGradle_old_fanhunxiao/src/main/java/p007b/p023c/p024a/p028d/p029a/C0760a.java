package p007b.p023c.p024a.p028d.p029a;

import com.zzz.ipfssdk.sdkReport.Dao.ReportItemJsonWrapper;
import p007b.p008a.p009a.p011b.AbstractC0577a;

/* renamed from: b.c.a.d.a.a */
public class C0760a extends AbstractC0577a {

    /* renamed from: d */
    public static C0760a f529d;

    /* renamed from: b */
    public static C0760a m582b() {
        if (f529d == null) {
            synchronized (C0760a.class) {
                f529d = new C0760a();
            }
        }
        return f529d;
    }

    @Override // p007b.p008a.p009a.p011b.AbstractC0577a
    /* renamed from: a */
    public void mo11205a() {
        mo11209a(ReportItemJsonWrapper.class);
    }
}
