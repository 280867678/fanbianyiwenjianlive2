package tencent.p109cq;

import java.io.File;
import tencent.p461o3.AbstractApplicationC3661k;
import tencent.p686vb.MD5;

/* compiled from: VAppLaunchPresenter.java */
/* renamed from: tencent.cq.f */
/* loaded from: classes.dex */
public class RunnableC1436f implements Runnable {

    /* renamed from: a */
    public final /* synthetic */ VAppData f7043a;

    public RunnableC1436f(C1437g gVar, VAppData dVar) {
        this.f7043a = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        File file = new File(AbstractApplicationC3661k.f15444c.getExternalCacheDir(), this.f7043a.apkDownloadInfo.f18101b);
        boolean z = false;
        if (file.exists()) {
            if (MD5.m2227b(file).equalsIgnoreCase(this.f7043a.apkDownloadInfo.f18101b)) {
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
