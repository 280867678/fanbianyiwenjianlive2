package tencent.p593sb;

import java.io.File;
import tencent.p438nb.DownInfo;
import tencent.p686vb.MD5;

/* compiled from: NotificationHelper.java */
/* renamed from: tencent.sb.b */
/* loaded from: classes.dex */
public class RunnableC5268b implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ DownInfo f20201a;

    public RunnableC5268b(C5270d dVar, DownInfo aVar) {
        this.f20201a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(this.f20201a.f14755b);
        boolean z = false;
        if (file.exists()) {
            if (MD5.m2227b(file).equalsIgnoreCase(this.f20201a.f14754a)) {
                z = true;
            } else {
                file.delete();
            }
        }
        if (!z) {
            throw new IllegalStateException("md5 is not same");
        }
    }
}
