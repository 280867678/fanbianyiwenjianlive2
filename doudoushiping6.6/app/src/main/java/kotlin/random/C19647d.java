package kotlin.random;

import java.util.Random;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19741t;
import kotlin.internal.AbstractC19477f;
import kotlin.internal.C19484l;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\t\u0010\u0000\u001a\u00020\u0001H\u0081\b\u001a\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u0000\u001a\f\u0010\u0007\u001a\u00020\b*\u00020\u0001H\u0007\u001a\f\u0010\t\u001a\u00020\u0001*\u00020\bH\u0007¨\u0006\n"}, m10020e = {"defaultPlatformRandom", "Lkotlin/random/Random;", "doubleFromParts", "", "hi26", "", "low27", "asJavaRandom", "Ljava/util/Random;", "asKotlinRandom", "kotlin-stdlib"})
/* renamed from: kotlin.random.d */
/* loaded from: classes.dex */
public final class C19647d {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final Random m10397a(@AbstractC21186d AbstractC19648e asJavaRandom) {
        Random a;
        C19563ae.m10736f(asJavaRandom, "$this$asJavaRandom");
        AbstractC19643a aVar = (AbstractC19643a) (!(asJavaRandom instanceof AbstractC19643a) ? null : asJavaRandom);
        return (aVar == null || (a = aVar.mo10401a()) == null) ? new KotlinRandom(asJavaRandom) : a;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    /* renamed from: a */
    public static final AbstractC19648e m10398a(@AbstractC21186d Random asKotlinRandom) {
        AbstractC19648e impl;
        C19563ae.m10736f(asKotlinRandom, "$this$asKotlinRandom");
        KotlinRandom kotlinRandom = (KotlinRandom) (!(asKotlinRandom instanceof KotlinRandom) ? null : asKotlinRandom);
        return (kotlinRandom == null || (impl = kotlinRandom.getImpl()) == null) ? new C19646c(asKotlinRandom) : impl;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final AbstractC19648e m10400a() {
        return C19484l.f60043a.m10990a();
    }

    /* renamed from: a */
    public static final double m10399a(int i, int i2) {
        double d = (i << 27) + i2;
        double d2 = 9007199254740992L;
        Double.isNaN(d);
        Double.isNaN(d2);
        return d / d2;
    }
}
