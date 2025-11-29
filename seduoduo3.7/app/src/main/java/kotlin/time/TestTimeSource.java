package kotlin.time;

import java.util.concurrent.TimeUnit;

/* compiled from: TimeSources.kt */
@ExperimentalTime
/* loaded from: classes.dex */
public final class TestTimeSource extends AbstractLongTimeSource {
    public TestTimeSource() {
        super(TimeUnit.NANOSECONDS);
    }
}
