package kotlin.random;

import java.util.Random;

/* compiled from: PlatformRandom.kt */
public final class FallbackThreadLocalRandom$implStorage$1 extends ThreadLocal<Random> {
    FallbackThreadLocalRandom$implStorage$1() {
    }

    /* access modifiers changed from: protected */
    @Override // java.lang.ThreadLocal
    public Random initialValue() {
        return new Random();
    }
}
