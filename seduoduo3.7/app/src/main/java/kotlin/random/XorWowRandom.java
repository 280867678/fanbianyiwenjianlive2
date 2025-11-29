package kotlin.random;

import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: XorWowRandom.kt */
/* loaded from: classes.dex */
public final class XorWowRandom extends Random implements Serializable {
    @NotNull

    /* renamed from: c */
    public static final Companion f40614c = new Companion(null);

    /* renamed from: d */
    public int f40615d;

    /* renamed from: e */
    public int f40616e;

    /* renamed from: f */
    public int f40617f;

    /* renamed from: g */
    public int f40618g;

    /* renamed from: h */
    public int f40619h;

    /* renamed from: i */
    public int f40620i;

    /* compiled from: XorWowRandom.kt */
    /* loaded from: classes.dex */
    private static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // kotlin.random.Random
    /* renamed from: a */
    public int mo3855a(int i) {
        return RandomKt.m3856b(mo3854f(), i);
    }

    @Override // kotlin.random.Random
    /* renamed from: f */
    public int mo3854f() {
        int i = this.f40615d;
        int i2 = i ^ (i >>> 2);
        this.f40615d = this.f40616e;
        this.f40616e = this.f40617f;
        this.f40617f = this.f40618g;
        int i3 = this.f40619h;
        this.f40618g = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.f40619h = i4;
        this.f40620i += 362437;
        return i4 + this.f40620i;
    }
}
