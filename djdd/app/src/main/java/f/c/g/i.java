package f.c.g;

import f.b.c.e;
import f.c.d.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Mtop.java */
/* loaded from: classes.dex */
public final class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    private /* synthetic */ d f11591a;

    /* renamed from: b  reason: collision with root package name */
    private /* synthetic */ a f11592b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public i(a aVar, d dVar) {
        this.f11592b = aVar;
        this.f11591a = dVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f11592b.b();
        if (this.f11592b.f11579d.f11556c == this.f11591a) {
            e.c("mtopsdk.Mtop", this.f11592b.f11578c + " [switchEnvMode] Current EnvMode matches target EnvMode,envMode=" + this.f11591a);
            return;
        }
        if (e.a(e.a.InfoEnable)) {
            e.c("mtopsdk.Mtop", this.f11592b.f11578c + " [switchEnvMode]MtopSDK switchEnvMode start");
        }
        a aVar = this.f11592b;
        aVar.f11579d.f11556c = this.f11591a;
        try {
            aVar.a();
            if (d.ONLINE == this.f11591a) {
                e.a(false);
            }
            this.f11592b.f11580e.executeCoreTask(this.f11592b.f11579d);
            this.f11592b.f11580e.executeExtraTask(this.f11592b.f11579d);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (e.a(e.a.InfoEnable)) {
            e.c("mtopsdk.Mtop", this.f11592b.f11578c + " [switchEnvMode]MtopSDK switchEnvMode end. envMode =" + this.f11591a);
        }
    }
}
