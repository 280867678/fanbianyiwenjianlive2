package kotlin.sequences;

import java.util.Iterator;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19161aq;
import kotlin.C19167au;
import kotlin.C19173ay;
import kotlin.C19187be;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001c\u0010\u0000\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\n0\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, m10020e = {"sum", "Lkotlin/UInt;", "Lkotlin/sequences/Sequence;", "Lkotlin/UByte;", "sumOfUByte", "(Lkotlin/sequences/Sequence;)I", "sumOfUInt", "Lkotlin/ULong;", "sumOfULong", "(Lkotlin/sequences/Sequence;)J", "Lkotlin/UShort;", "sumOfUShort", "kotlin-stdlib"}, m10019f = "kotlin/sequences/USequencesKt", m10017h = 1)
/* renamed from: kotlin.sequences.ab */
/* loaded from: classes.dex */
class C19691ab {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19544e(m10785a = "sumOfUInt")
    /* renamed from: a */
    public static final int m10281a(@AbstractC21186d AbstractC19710m<C19167au> sum) {
        C19563ae.m10736f(sum, "$this$sum");
        Iterator<C19167au> a = sum.mo9448a();
        int i = 0;
        while (a.hasNext()) {
            i = C19167au.m14364b(i + a.next().m14365b());
        }
        return i;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19544e(m10785a = "sumOfULong")
    /* renamed from: b */
    public static final long m10280b(@AbstractC21186d AbstractC19710m<C19173ay> sum) {
        C19563ae.m10736f(sum, "$this$sum");
        Iterator<C19173ay> a = sum.mo9448a();
        long j = 0;
        while (a.hasNext()) {
            j = C19173ay.m14284b(j + a.next().m14285b());
        }
        return j;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19544e(m10785a = "sumOfUByte")
    /* renamed from: c */
    public static final int m10279c(@AbstractC21186d AbstractC19710m<C19161aq> sum) {
        C19563ae.m10736f(sum, "$this$sum");
        Iterator<C19161aq> a = sum.mo9448a();
        int i = 0;
        while (a.hasNext()) {
            i = C19167au.m14364b(i + C19167au.m14364b(a.next().m14441b() & 255));
        }
        return i;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19544e(m10785a = "sumOfUShort")
    /* renamed from: d */
    public static final int m10278d(@AbstractC21186d AbstractC19710m<C19187be> sum) {
        C19563ae.m10736f(sum, "$this$sum");
        Iterator<C19187be> a = sum.mo9448a();
        int i = 0;
        while (a.hasNext()) {
            i = C19167au.m14364b(i + C19167au.m14364b(a.next().m14155b() & 65535));
        }
        return i;
    }
}
