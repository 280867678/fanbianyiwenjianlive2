package b.c.a.d.a;

import com.zzz.ipfssdk.sdkReport.Dao.ReportItemJsonWrapper;

/* loaded from: classes2.dex */
public class a extends b.a.a.b.a {
    public static a d;

    public static a b() {
        if (d == null) {
            synchronized (a.class) {
                d = new a();
            }
        }
        return d;
    }

    @Override // b.a.a.b.a
    public void a() {
        a(ReportItemJsonWrapper.class);
    }
}
