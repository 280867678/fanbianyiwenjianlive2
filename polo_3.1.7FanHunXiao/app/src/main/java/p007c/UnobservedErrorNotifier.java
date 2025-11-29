package p007c;

import bolts.UnobservedTaskException;
import p007c.Task;

/* renamed from: c.i */
/* loaded from: classes.dex */
public class UnobservedErrorNotifier {

    /* renamed from: a */
    public Task<?> f126a;

    public UnobservedErrorNotifier(Task<?> gVar) {
        this.f126a = gVar;
    }

    /* renamed from: a */
    public void m21497a() {
        this.f126a = null;
    }

    public void finalize() throws Throwable {
        Task.AbstractC0547f h;
        try {
            Task<?> gVar = this.f126a;
            if (!(gVar == null || (h = Task.m21506h()) == null)) {
                h.m21505a(gVar, new UnobservedTaskException(gVar.m21526a()));
            }
        } finally {
            super.finalize();
        }
    }
}
