package kotlin.random;

import java.util.Random;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m10020e = {"Lkotlin/random/PlatformRandom;", "Lkotlin/random/AbstractPlatformRandom;", "impl", "Ljava/util/Random;", "(Ljava/util/Random;)V", "getImpl", "()Ljava/util/Random;", "kotlin-stdlib"})
/* renamed from: kotlin.random.c */
/* loaded from: classes.dex */
final class C19646c extends AbstractC19643a {
    @AbstractC21186d

    /* renamed from: c */
    private final Random f60207c;

    public C19646c(@AbstractC21186d Random impl) {
        C19563ae.m10736f(impl, "impl");
        this.f60207c = impl;
    }

    @Override // kotlin.random.AbstractC19643a
    @AbstractC21186d
    /* renamed from: a */
    public Random mo10401a() {
        return this.f60207c;
    }
}
