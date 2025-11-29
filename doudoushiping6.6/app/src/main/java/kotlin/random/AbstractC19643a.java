package kotlin.random;

import java.util.Random;
import kotlin.AbstractC19741t;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\b \u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0012\u0010\u0003\u001a\u00020\u0004X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0017"}, m10020e = {"Lkotlin/random/AbstractPlatformRandom;", "Lkotlin/random/Random;", "()V", "impl", "Ljava/util/Random;", "getImpl", "()Ljava/util/Random;", "nextBits", "", "bitCount", "nextBoolean", "", "nextBytes", "", "array", "nextDouble", "", "nextFloat", "", "nextInt", "until", "nextLong", "", "kotlin-stdlib"})
/* renamed from: kotlin.random.a */
/* loaded from: classes.dex */
public abstract class AbstractC19643a extends AbstractC19648e {
    @AbstractC21186d
    /* renamed from: a */
    public abstract Random mo10401a();

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: a */
    public int mo10356a(int i) {
        return C19651f.m10378a(mo10401a().nextInt(), i);
    }

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: b */
    public int mo10355b() {
        return mo10401a().nextInt();
    }

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: b */
    public int mo10386b(int i) {
        return mo10401a().nextInt(i);
    }

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: c */
    public long mo10385c() {
        return mo10401a().nextLong();
    }

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: d */
    public boolean mo10383d() {
        return mo10401a().nextBoolean();
    }

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: e */
    public double mo10382e() {
        return mo10401a().nextDouble();
    }

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: f */
    public float mo10381f() {
        return mo10401a().nextFloat();
    }

    @Override // kotlin.random.AbstractC19648e
    @AbstractC21186d
    /* renamed from: a */
    public byte[] mo10388a(@AbstractC21186d byte[] array) {
        C19563ae.m10736f(array, "array");
        mo10401a().nextBytes(array);
        return array;
    }
}
