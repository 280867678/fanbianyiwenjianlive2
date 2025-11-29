package tencent.p679v4;

/* renamed from: tencent.v4.a1 */
/* loaded from: classes.dex */
public final class IllegalSeekPositionException extends IllegalStateException {
    public final long positionMs;
    public final Timeline timeline;
    public final int windowIndex;

    public IllegalSeekPositionException(Timeline z1Var, int i, long j) {
        this.timeline = z1Var;
        this.windowIndex = i;
        this.positionMs = j;
    }
}
