package kotlin.p508j;

import kotlin.AbstractC19741t;
import kotlin.C19193bi;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19517a;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 2, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0014\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0017\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0086\b\u001a\u0017\u0010\u0005\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0086\b¨\u0006\u0006"}, m10020e = {"measureNanoTime", "", "block", "Lkotlin/Function0;", "", "measureTimeMillis", "kotlin-stdlib"})
@AbstractC19544e(m10785a = "TimingKt")
/* renamed from: kotlin.j.b */
/* loaded from: classes.dex */
public final class C19515b {
    /* renamed from: a */
    public static final long m10798a(@AbstractC21186d AbstractC19517a<C19193bi> block) {
        C19563ae.m10736f(block, "block");
        long currentTimeMillis = System.currentTimeMillis();
        block.invoke();
        return System.currentTimeMillis() - currentTimeMillis;
    }

    /* renamed from: b */
    public static final long m10797b(@AbstractC21186d AbstractC19517a<C19193bi> block) {
        C19563ae.m10736f(block, "block");
        long nanoTime = System.nanoTime();
        block.invoke();
        return System.nanoTime() - nanoTime;
    }
}
