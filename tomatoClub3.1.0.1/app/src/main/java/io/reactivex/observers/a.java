package io.reactivex.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.util.VolatileSizeArrayList;
import io.reactivex.observers.a;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* compiled from: BaseTestConsumer.java */
/* loaded from: classes2.dex */
public abstract class a<T, U extends a<T, U>> implements b {
    protected long d;
    protected boolean e;
    protected int f;
    protected int g;
    protected final List<T> b = new VolatileSizeArrayList();
    protected final List<Throwable> c = new VolatileSizeArrayList();
    protected final CountDownLatch a = new CountDownLatch(1);
}
