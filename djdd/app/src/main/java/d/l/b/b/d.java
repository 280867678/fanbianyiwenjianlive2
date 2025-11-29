package d.l.b.b;

import android.content.Context;
import d.l.b.c.b;
import d.l.c.f0;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ b f10026a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(b bVar) {
        this.f10026a = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        b bVar;
        ExecutorService executorService;
        context = this.f10026a.f10021d;
        bVar = this.f10026a.f10024g;
        f0 f0Var = new f0(context, bVar);
        executorService = this.f10026a.f10018a;
        executorService.execute(f0Var);
    }
}
