package defpackage;

import java.util.concurrent.Callable;

/* compiled from: ScalarCallable.java */
/* renamed from: ys  reason: default package */
/* loaded from: classes2.dex */
public interface ys<T> extends Callable<T> {
    @Override // java.util.concurrent.Callable
    T call();
}
