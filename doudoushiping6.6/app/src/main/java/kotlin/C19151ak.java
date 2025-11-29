package kotlin;

import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19560ab;
import kotlin.jvm.p509a.AbstractC19517a;
import org.aspectj.lang.AbstractC20324c;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00010\u0005H\u0087\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0002 \u0001¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, m10020e = {"synchronized", "R", AbstractC20324c.f62673k, "", "block", "Lkotlin/Function0;", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "kotlin-stdlib"}, m10019f = "kotlin/StandardKt", m10017h = 1)
/* renamed from: kotlin.ak */
/* loaded from: classes.dex */
class C19151ak extends C19150aj {
    @AbstractC19477f
    /* renamed from: a */
    private static final <R> R m14472a(Object obj, AbstractC19517a<? extends R> aVar) {
        R invoke;
        synchronized (obj) {
            try {
                invoke = aVar.invoke();
                C19560ab.m10775b(1);
            } catch (Throwable th) {
                C19560ab.m10775b(1);
                C19560ab.m10774c(1);
                throw th;
            }
        }
        C19560ab.m10774c(1);
        return invoke;
    }
}
