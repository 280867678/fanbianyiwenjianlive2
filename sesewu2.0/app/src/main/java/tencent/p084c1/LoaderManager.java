package tencent.p084c1;

import java.io.FileDescriptor;
import java.io.PrintWriter;
import tencent.p052b1.LifecycleOwner;
import tencent.p052b1.ViewModelStoreOwner;

/* renamed from: tencent.c1.a */
/* loaded from: classes.dex */
public abstract class LoaderManager {
    /* renamed from: b */
    public static <T extends LifecycleOwner & ViewModelStoreOwner> LoaderManager m9560b(T t) {
        return new LoaderManagerImpl(t, t.mo837s());
    }

    @Deprecated
    /* renamed from: a */
    public abstract void mo9559a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);
}
