package tencent.p800z1;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import tencent.p769y1.C6930a;

/* renamed from: tencent.z1.b */
/* loaded from: classes.dex */
public class DestroyableTask {

    /* renamed from: a */
    public final ExecutorService f26837a = Executors.newSingleThreadExecutor();

    /* renamed from: b */
    public final AbstractC7119a f26838b;

    /* compiled from: DestroyableTask.java */
    /* renamed from: tencent.z1.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC7119a {
    }

    public DestroyableTask(AbstractC7119a aVar) {
        this.f26838b = aVar;
    }

    /* renamed from: a */
    public void m441a() {
        FileDataLoadTask dVar;
        AbstractC7119a aVar = this.f26838b;
        if (!(aVar == null || (dVar = ((C6930a) aVar).f26170a.f26840a) == null)) {
            dVar.f26839a = true;
        }
        this.f26837a.shutdownNow();
    }
}
