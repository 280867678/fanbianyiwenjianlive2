package tencent.p795yr;

import java.util.concurrent.Callable;

/* renamed from: tencent.yr.e */
/* loaded from: classes.dex */
public interface ScalarCallable<T> extends Callable<T> {
    @Override // java.util.concurrent.Callable
    T call();
}
