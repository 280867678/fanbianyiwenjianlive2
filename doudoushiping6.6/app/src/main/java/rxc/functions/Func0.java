package rxc.functions;

import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
public interface Func0<R> extends Callable<R>, Function {
    @Override // java.util.concurrent.Callable
    R call();
}
