package d.l.b.b;

import android.content.Context;
import d.l.b.c.a;
import d.l.c.f0;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f10025a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(b bVar) {
        this.f10025a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        a aVar;
        ExecutorService executorService;
        context = this.f10025a.f10021d;
        aVar = this.f10025a.f10023f;
        f0 f0Var = new f0(context, aVar);
        executorService = this.f10025a.f10018a;
        executorService.execute(f0Var);
    }
}
