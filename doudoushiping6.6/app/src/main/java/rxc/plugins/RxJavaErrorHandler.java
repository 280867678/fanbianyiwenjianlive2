package rxc.plugins;

import rxc.annotations.Beta;
import rxc.exceptions.Exceptions;
import rxc.internal.operators.CryptoBox;

/* loaded from: classes6.dex */
public abstract class RxJavaErrorHandler {
    protected static final String ERROR_IN_RENDERING_SUFFIX = ".errorRendering";

    @Deprecated
    public void handleError(Throwable th) {
    }

    @Beta
    protected String render(Object obj) throws InterruptedException {
        return null;
    }

    @Beta
    public final String handleOnNextValueRendering(Object obj) {
        try {
            return render(obj);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            return obj.getClass().getName() + CryptoBox.decrypt("A0E8622C2509DA504E376524D459F318");
        } catch (Throwable th) {
            Exceptions.throwIfFatal(th);
            return obj.getClass().getName() + CryptoBox.decrypt("A0E8622C2509DA504E376524D459F318");
        }
    }
}
