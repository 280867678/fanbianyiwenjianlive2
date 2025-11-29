package a.h.g;

import a.h.c.b.g;
import a.h.g.e;
import a.h.g.f;
import android.os.Handler;

/* loaded from: classes.dex */
public final class c implements f.c<e.d> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ g.a f829a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Handler f830b;

    public c(g.a aVar, Handler handler) {
        this.f829a = aVar;
        this.f830b = handler;
    }

    @Override // a.h.g.f.c
    public void a(e.d dVar) {
        g.a aVar;
        int i;
        e.d dVar2 = dVar;
        if (dVar2 == null) {
            aVar = this.f829a;
            i = 1;
        } else {
            i = dVar2.f845b;
            if (i == 0) {
                this.f829a.b(dVar2.f844a, this.f830b);
                return;
            }
            aVar = this.f829a;
        }
        aVar.a(i, this.f830b);
    }
}
