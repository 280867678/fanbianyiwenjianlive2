package kotlin;

import android.support.p014f.C0460a;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import org.aspectj.lang.AbstractC20324c;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a \u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\u001a*\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004\u001a(\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004¨\u0006\t"}, m10020e = {"lazy", "Lkotlin/Lazy;", C0460a.f1912er, "initializer", "Lkotlin/Function0;", AbstractC20324c.f62673k, "", "mode", "Lkotlin/LazyThreadSafetyMode;", "kotlin-stdlib"}, m10019f = "kotlin/LazyKt", m10017h = 1)
/* renamed from: kotlin.r */
/* loaded from: classes.dex */
public class C19642r {
    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19639o<T> m10403a(@AbstractC21186d AbstractC19517a<? extends T> initializer) {
        C19563ae.m10736f(initializer, "initializer");
        return new SynchronizedLazyImpl(initializer, null, 2, null);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19639o<T> m10404a(@AbstractC21186d LazyThreadSafetyMode mode, @AbstractC21186d AbstractC19517a<? extends T> initializer) {
        C19563ae.m10736f(mode, "mode");
        C19563ae.m10736f(initializer, "initializer");
        int i = C19641q.f60205a[mode.ordinal()];
        if (i == 1) {
            return new SynchronizedLazyImpl(initializer, null, 2, null);
        }
        if (i == 2) {
            return new SafePublicationLazyImpl(initializer);
        }
        if (i == 3) {
            return new UnsafeLazyImpl(initializer);
        }
        throw new NoWhenBranchMatchedException();
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> AbstractC19639o<T> m10405a(@AbstractC21187e Object obj, @AbstractC21186d AbstractC19517a<? extends T> initializer) {
        C19563ae.m10736f(initializer, "initializer");
        return new SynchronizedLazyImpl(initializer, obj);
    }
}
