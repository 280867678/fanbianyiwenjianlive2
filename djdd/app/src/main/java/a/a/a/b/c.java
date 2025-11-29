package a.a.a.b;

import a.b.a.g0;
import a.b.a.o0;

/* compiled from: TaskExecutor.java */
@o0({o0.a.LIBRARY_GROUP})
/* loaded from: classes.dex */
public abstract class c {
    public abstract void a(@g0 Runnable runnable);

    public abstract boolean a();

    public void b(@g0 Runnable runnable) {
        if (a()) {
            runnable.run();
        } else {
            c(runnable);
        }
    }

    public abstract void c(@g0 Runnable runnable);
}
