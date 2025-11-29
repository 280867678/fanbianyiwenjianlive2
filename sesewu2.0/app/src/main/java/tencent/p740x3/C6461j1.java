package tencent.p740x3;

import java.lang.ref.WeakReference;
import java.util.concurrent.FutureTask;

/* renamed from: tencent.x3.j1 */
/* loaded from: classes.dex */
public final class C6461j1<V> extends FutureTask<V> {

    /* renamed from: a */
    public final WeakReference<Runnable> f24343a;

    public C6461j1(Runnable runnable, V v) {
        super(runnable, v);
        new WeakReference(null);
        this.f24343a = new WeakReference<>(runnable);
    }
}
