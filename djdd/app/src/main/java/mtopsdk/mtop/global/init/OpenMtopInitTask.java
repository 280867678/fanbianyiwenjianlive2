package mtopsdk.mtop.global.init;

import android.os.Process;
import f.b.c.e;
import f.c.e.c;
import f.c.f.a;
import f.e.a;
import f.e.d;
import mtopsdk.xstate.b;

/* loaded from: classes.dex */
public class OpenMtopInitTask implements IMtopInitTask {
    private static final String TAG = "mtopsdk.OpenMtopInitTask";

    @Override // mtopsdk.mtop.global.init.IMtopInitTask
    public void executeCoreTask(a aVar) {
        f.b.b.a aVar2 = a.logAdapterImpl;
        if (aVar2 != null) {
            e.a(aVar2);
        }
        String str = aVar.f11554a;
        if (e.a(e.a.InfoEnable)) {
            e.c(TAG, str + " [executeInitCoreTask]MtopSDK initcore start. ");
        }
        try {
            c.a(aVar.f11555b, 5, true);
            b.a(aVar.f11558e);
            b.a(str, "ttid", aVar.m);
            d dVar = new d();
            dVar.a(aVar);
            aVar.f11557d = f.c.d.c.GW_OPEN;
            aVar.l = dVar;
            aVar.f11563j = dVar.a(new a.C0330a(aVar.f11564k, aVar.f11561h));
            aVar.q = Process.myPid();
            aVar.L = new f.a.b.a.b();
            if (aVar.K == null) {
                aVar.K = new f.d.g.a(aVar.f11558e, f.c.j.d.c());
            }
        } catch (Throwable th) {
            e.a(TAG, str + " [executeInitCoreTask]MtopSDK initcore error.", th);
        }
        if (e.a(e.a.InfoEnable)) {
            e.c(TAG, str + " [executeInitCoreTask]MtopSDK initcore end");
        }
    }

    @Override // mtopsdk.mtop.global.init.IMtopInitTask
    public void executeExtraTask(f.c.f.a aVar) {
        String str = aVar.f11554a;
        if (e.a(e.a.InfoEnable)) {
            e.c(TAG, str + " [executeInitExtraTask]MtopSDK initextra start");
        }
        try {
            f.c.f.e.m().a(aVar.f11558e);
        } catch (Throwable th) {
            e.a(TAG, str + " [executeInitExtraTask] execute MtopSDK initExtraTask error.", th);
        }
        if (e.a(e.a.InfoEnable)) {
            e.c(TAG, str + " [executeInitExtraTask]MtopSDK initextra end");
        }
    }
}
