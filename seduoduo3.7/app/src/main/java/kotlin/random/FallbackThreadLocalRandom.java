package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformRandom.kt */
/* loaded from: classes.dex */
public final class FallbackThreadLocalRandom extends AbstractPlatformRandom {

    /* renamed from: c */
    public final FallbackThreadLocalRandom$implStorage$1 f40605c = new ThreadLocal<Random>() { // from class: kotlin.random.FallbackThreadLocalRandom$implStorage$1
        @Override // java.lang.ThreadLocal
        @NotNull
        public Random initialValue() {
            return new Random();
        }
    };

    @Override // kotlin.random.AbstractPlatformRandom
    @NotNull
    /* renamed from: h */
    public Random mo3870h() {
        Random random = get();
        Intrinsics.m3926b(random, "implStorage.get()");
        return random;
    }
}
