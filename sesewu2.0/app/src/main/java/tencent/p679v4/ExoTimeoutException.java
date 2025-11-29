package tencent.p679v4;

/* renamed from: tencent.v4.x0 */
/* loaded from: classes.dex */
public final class ExoTimeoutException extends Exception {
    public final int timeoutOperation;

    public ExoTimeoutException(int i) {
        super(i != 1 ? i != 2 ? i != 3 ? "Undefined timeout." : "Detaching surface timed out." : "Setting foreground mode timed out." : "Player release timed out.");
        this.timeoutOperation = i;
    }
}
