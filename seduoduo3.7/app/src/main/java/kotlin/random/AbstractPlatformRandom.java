package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformRandom.kt */
/* loaded from: classes.dex */
public abstract class AbstractPlatformRandom extends Random {
    @Override // kotlin.random.Random
    /* renamed from: a */
    public int mo3855a(int i) {
        return RandomKt.m3856b(mo3870h().nextInt(), i);
    }

    @Override // kotlin.random.Random
    /* renamed from: b */
    public int mo3864b(int i) {
        return mo3870h().nextInt(i);
    }

    @Override // kotlin.random.Random
    /* renamed from: c */
    public boolean mo3863c() {
        return mo3870h().nextBoolean();
    }

    @Override // kotlin.random.Random
    /* renamed from: d */
    public double mo3862d() {
        return mo3870h().nextDouble();
    }

    @Override // kotlin.random.Random
    /* renamed from: e */
    public float mo3861e() {
        return mo3870h().nextFloat();
    }

    @Override // kotlin.random.Random
    /* renamed from: f */
    public int mo3854f() {
        return mo3870h().nextInt();
    }

    @Override // kotlin.random.Random
    /* renamed from: g */
    public long mo3860g() {
        return mo3870h().nextLong();
    }

    @NotNull
    /* renamed from: h */
    public abstract Random mo3870h();

    @Override // kotlin.random.Random
    @NotNull
    /* renamed from: a */
    public byte[] mo3866a(@NotNull byte[] array) {
        Intrinsics.m3923c(array, "array");
        mo3870h().nextBytes(array);
        return array;
    }
}
