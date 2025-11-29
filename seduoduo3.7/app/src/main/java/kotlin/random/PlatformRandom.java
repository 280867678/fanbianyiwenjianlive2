package kotlin.random;

import java.io.Serializable;
import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformRandom.kt */
/* loaded from: classes.dex */
public final class PlatformRandom extends AbstractPlatformRandom implements Serializable {
    @NotNull

    /* renamed from: c */
    public static final Companion f40609c = new Companion(null);
    @NotNull

    /* renamed from: d */
    public final Random f40610d;

    /* compiled from: PlatformRandom.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // kotlin.random.AbstractPlatformRandom
    @NotNull
    /* renamed from: h */
    public Random mo3870h() {
        return this.f40610d;
    }
}
