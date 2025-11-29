package kotlin.p512k;

import java.util.concurrent.TimeUnit;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19148ah(m14484a = "1.3")
@AbstractC19629m
@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0014J\b\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, m10020e = {"Lkotlin/time/MonoClock;", "Lkotlin/time/AbstractLongClock;", "Lkotlin/time/Clock;", "()V", "read", "", "toString", "", "kotlin-stdlib"})
/* renamed from: kotlin.k.p */
/* loaded from: classes.dex */
public final class C19632p extends AbstractC19616b implements AbstractC19619d {

    /* renamed from: a */
    public static final C19632p f60194a = new C19632p();

    @AbstractC21186d
    public String toString() {
        return "Clock(System.nanoTime())";
    }

    private C19632p() {
        super(TimeUnit.NANOSECONDS);
    }

    @Override // kotlin.p512k.AbstractC19616b
    /* renamed from: a */
    protected long mo10424a() {
        return System.nanoTime();
    }
}
