package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformRandom.kt */
/* loaded from: classes.dex */
public final class KotlinRandom extends Random {
    @NotNull

    /* renamed from: a */
    public static final Companion f40606a = new Companion(null);

    /* renamed from: b */
    public boolean f40607b;
    @NotNull

    /* renamed from: c */
    public final Random f40608c;

    /* compiled from: PlatformRandom.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // java.util.Random
    public int next(int i) {
        return this.f40608c.mo3855a(i);
    }

    @Override // java.util.Random
    public boolean nextBoolean() {
        return this.f40608c.mo3863c();
    }

    @Override // java.util.Random
    public void nextBytes(@NotNull byte[] bytes) {
        Intrinsics.m3923c(bytes, "bytes");
        this.f40608c.mo3866a(bytes);
    }

    @Override // java.util.Random
    public double nextDouble() {
        return this.f40608c.mo3862d();
    }

    @Override // java.util.Random
    public float nextFloat() {
        return this.f40608c.mo3861e();
    }

    @Override // java.util.Random
    public int nextInt() {
        return this.f40608c.mo3854f();
    }

    @Override // java.util.Random
    public long nextLong() {
        return this.f40608c.mo3860g();
    }

    @Override // java.util.Random
    public void setSeed(long j) {
        if (!this.f40607b) {
            this.f40607b = true;
            return;
        }
        throw new UnsupportedOperationException("Setting seed is not supported.");
    }

    @Override // java.util.Random
    public int nextInt(int i) {
        return this.f40608c.mo3864b(i);
    }
}
