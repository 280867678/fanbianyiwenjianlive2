package d.c.c.c.k;

import android.os.Handler;
import android.text.TextUtils;
import d.c.c.c.m.j;
import d.c.c.c.o;

/* compiled from: DeviceIdTask.java */
/* loaded from: classes.dex */
public class b extends a {
    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Handler handler, long j2, long j3) {
        super(handler, j2, j3);
    }

    @Override // java.lang.Runnable
    public void run() {
        String e2 = o.a().e();
        if (TextUtils.isEmpty(e2) || "0".equals(e2)) {
            a(c());
            j.a("[DeviceIdTask] did is null, continue check.");
            return;
        }
        o.c().a(e2);
        j.a("[DeviceIdTask] did is " + e2);
    }
}
