package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PlatformRandom.kt */
public final class FallbackThreadLocalRandom extends PlatformRandom {
    private final FallbackThreadLocalRandom$implStorage$1 implStorage = new FallbackThreadLocalRandom$implStorage$1();

    @Override // kotlin.random.PlatformRandom
    public Random getImpl() {
        Object obj = this.implStorage.get();
        Intrinsics.checkExpressionValueIsNotNull(obj, "implStorage.get()");
        return (Random) obj;
    }
}
