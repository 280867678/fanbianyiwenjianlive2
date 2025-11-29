package p471rx.functions;

import java.util.concurrent.Callable;

/* renamed from: rx.functions.Func0 */
/* loaded from: classes2.dex */
public interface Func0<R> extends Callable<R>, Function {
    @Override // java.util.concurrent.Callable
    R call();
}
