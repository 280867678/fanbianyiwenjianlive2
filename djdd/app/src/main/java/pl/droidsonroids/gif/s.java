package pl.droidsonroids.gif;

import android.os.SystemClock;
import java.util.concurrent.TimeUnit;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RenderTask.java */
/* loaded from: classes.dex */
public class s extends t {
    /* JADX INFO: Access modifiers changed from: package-private */
    public s(e eVar) {
        super(eVar);
    }

    @Override // pl.droidsonroids.gif.t
    public void a() {
        e eVar = this.f13228a;
        long a2 = eVar.f13176g.a(eVar.f13175f);
        if (a2 >= 0) {
            this.f13228a.f13172c = SystemClock.uptimeMillis() + a2;
            if (this.f13228a.isVisible() && this.f13228a.f13171b) {
                e eVar2 = this.f13228a;
                if (!eVar2.l) {
                    eVar2.f13170a.remove(this);
                    e eVar3 = this.f13228a;
                    eVar3.p = eVar3.f13170a.schedule(this, a2, TimeUnit.MILLISECONDS);
                }
            }
            if (!this.f13228a.f13177h.isEmpty() && this.f13228a.f() == this.f13228a.f13176g.k() - 1) {
                e eVar4 = this.f13228a;
                eVar4.m.sendEmptyMessageAtTime(eVar4.g(), this.f13228a.f13172c);
            }
        } else {
            e eVar5 = this.f13228a;
            eVar5.f13172c = Long.MIN_VALUE;
            eVar5.f13171b = false;
        }
        if (this.f13228a.isVisible() && !this.f13228a.m.hasMessages(-1)) {
            this.f13228a.m.sendEmptyMessageAtTime(-1, 0L);
        }
    }
}
