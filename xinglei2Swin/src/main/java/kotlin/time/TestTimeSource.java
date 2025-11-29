package kotlin.time;

import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.SinceKotlin;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\nJ\b\u0010\r\u001a\u00020\u0004H\u0014R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u000e"}, d2 = {"Lkotlin/time/TestTimeSource;", "Lkotlin/time/AbstractLongTimeSource;", "()V", "reading", "", "overflow", "", "duration", "Lkotlin/time/Duration;", "overflow-LRDsOJo", "(D)V", "plusAssign", "plusAssign-LRDsOJo", "read", "kotlin-stdlib"}, k = 1, mv = {1, 4, 0})
@SinceKotlin(version = "1.3")
@ExperimentalTime
public final class TestTimeSource extends AbstractLongTimeSource {
    private long reading;

    public TestTimeSource() {
        super(TimeUnit.NANOSECONDS);
    }

    protected long read() {
        return this.reading;
    }

    public final void plusAssign-LRDsOJo(double d) {
        long j;
        double toDouble-impl = Duration.toDouble-impl(d, getUnit());
        long j2 = (long) toDouble-impl;
        if (j2 == Long.MIN_VALUE || j2 == Long.MAX_VALUE) {
            double d2 = (double) this.reading;
            Double.isNaN(d2);
            d2 += toDouble-impl;
            if (d2 > ((double) 9223372036854775807) || d2 < ((double) -9223372036854775808)) {
                overflow-LRDsOJo(d);
            }
            j = (long) d2;
        } else {
            long j3 = this.reading;
            j = j3 + j2;
            if ((j2 ^ j3) >= 0 && (j3 ^ j) < 0) {
                overflow-LRDsOJo(d);
            }
        }
        this.reading = j;
    }

    private final void overflow-LRDsOJo(double d) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TestTimeSource will overflow if its reading ");
        stringBuilder.append(this.reading);
        stringBuilder.append("ns is advanced by ");
        stringBuilder.append(Duration.toString-impl(d));
        stringBuilder.append(2.27E-322d);
        throw new IllegalStateException(stringBuilder.toString());
    }
}
