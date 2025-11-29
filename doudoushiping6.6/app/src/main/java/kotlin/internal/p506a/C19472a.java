package kotlin.internal.p506a;

import kotlin.AbstractC19741t;
import kotlin.internal.C19482k;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0002\b\u0010\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m10020e = {"Lkotlin/internal/jdk7/JDK7PlatformImplementations;", "Lkotlin/internal/PlatformImplementations;", "()V", "addSuppressed", "", "cause", "", "exception", "kotlin-stdlib-jdk7"})
/* renamed from: kotlin.internal.a.a */
/* loaded from: classes.dex */
public class C19472a extends C19482k {
    @Override // kotlin.internal.C19482k
    /* renamed from: a */
    public void mo10989a(@AbstractC21186d Throwable cause, @AbstractC21186d Throwable exception) {
        C19563ae.m10736f(cause, "cause");
        C19563ae.m10736f(exception, "exception");
        cause.addSuppressed(exception);
    }
}
