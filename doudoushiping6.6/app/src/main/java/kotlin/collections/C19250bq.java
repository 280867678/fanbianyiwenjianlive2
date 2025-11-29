package kotlin.collections;

import java.util.Collection;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19161aq;
import kotlin.C19163ar;
import kotlin.C19167au;
import kotlin.C19169av;
import kotlin.C19173ay;
import kotlin.C19175az;
import kotlin.C19187be;
import kotlin.C19189bf;
import kotlin.jvm.AbstractC19544e;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000F\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u001e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0005\u001a\u001c\u0010\u0000\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\n0\u0002H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\u0005\u001a\u001a\u0010\f\u001a\u00020\r*\b\u0012\u0004\u0012\u00020\u00030\u000eH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u000f\u001a\u001a\u0010\u0010\u001a\u00020\u0011*\b\u0012\u0004\u0012\u00020\u00010\u000eH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a\u001a\u0010\u0013\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020\u00070\u000eH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001a\u001a\u0010\u0016\u001a\u00020\u0017*\b\u0012\u0004\u0012\u00020\n0\u000eH\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0019"}, m10020e = {"sum", "Lkotlin/UInt;", "", "Lkotlin/UByte;", "sumOfUByte", "(Ljava/lang/Iterable;)I", "sumOfUInt", "Lkotlin/ULong;", "sumOfULong", "(Ljava/lang/Iterable;)J", "Lkotlin/UShort;", "sumOfUShort", "toUByteArray", "Lkotlin/UByteArray;", "", "(Ljava/util/Collection;)[B", "toUIntArray", "Lkotlin/UIntArray;", "(Ljava/util/Collection;)[I", "toULongArray", "Lkotlin/ULongArray;", "(Ljava/util/Collection;)[J", "toUShortArray", "Lkotlin/UShortArray;", "(Ljava/util/Collection;)[S", "kotlin-stdlib"}, m10019f = "kotlin/collections/UCollectionsKt", m10017h = 1)
/* renamed from: kotlin.collections.bq */
/* loaded from: classes.dex */
class C19250bq {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final byte[] m13584a(@AbstractC21186d Collection<C19161aq> toUByteArray) {
        C19563ae.m10736f(toUByteArray, "$this$toUByteArray");
        byte[] a = C19163ar.m14396a(toUByteArray.size());
        int i = 0;
        for (C19161aq aqVar : toUByteArray) {
            i++;
            C19163ar.m14392a(a, i, aqVar.m14441b());
        }
        return a;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: b */
    public static final int[] m13582b(@AbstractC21186d Collection<C19167au> toUIntArray) {
        C19563ae.m10736f(toUIntArray, "$this$toUIntArray");
        int[] b = C19169av.m14311b(toUIntArray.size());
        int i = 0;
        for (C19167au auVar : toUIntArray) {
            i++;
            C19169av.m14316a(b, i, auVar.m14365b());
        }
        return b;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: c */
    public static final long[] m13580c(@AbstractC21186d Collection<C19173ay> toULongArray) {
        C19563ae.m10736f(toULongArray, "$this$toULongArray");
        long[] a = C19175az.m14239a(toULongArray.size());
        int i = 0;
        for (C19173ay ayVar : toULongArray) {
            i++;
            C19175az.m14235a(a, i, ayVar.m14285b());
        }
        return a;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: d */
    public static final short[] m13578d(@AbstractC21186d Collection<C19187be> toUShortArray) {
        C19563ae.m10736f(toUShortArray, "$this$toUShortArray");
        short[] a = C19189bf.m14111a(toUShortArray.size());
        int i = 0;
        for (C19187be beVar : toUShortArray) {
            i++;
            C19189bf.m14107a(a, i, beVar.m14155b());
        }
        return a;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19544e(m10785a = "sumOfUInt")
    /* renamed from: a */
    public static final int m13585a(@AbstractC21186d Iterable<C19167au> sum) {
        C19563ae.m10736f(sum, "$this$sum");
        int i = 0;
        for (C19167au auVar : sum) {
            i = C19167au.m14364b(i + auVar.m14365b());
        }
        return i;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19544e(m10785a = "sumOfULong")
    /* renamed from: b */
    public static final long m13583b(@AbstractC21186d Iterable<C19173ay> sum) {
        C19563ae.m10736f(sum, "$this$sum");
        long j = 0;
        for (C19173ay ayVar : sum) {
            j = C19173ay.m14284b(j + ayVar.m14285b());
        }
        return j;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19544e(m10785a = "sumOfUByte")
    /* renamed from: c */
    public static final int m13581c(@AbstractC21186d Iterable<C19161aq> sum) {
        C19563ae.m10736f(sum, "$this$sum");
        int i = 0;
        for (C19161aq aqVar : sum) {
            i = C19167au.m14364b(i + C19167au.m14364b(aqVar.m14441b() & 255));
        }
        return i;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19544e(m10785a = "sumOfUShort")
    /* renamed from: d */
    public static final int m13579d(@AbstractC21186d Iterable<C19187be> sum) {
        C19563ae.m10736f(sum, "$this$sum");
        int i = 0;
        for (C19187be beVar : sum) {
            i = C19167au.m14364b(i + C19167au.m14364b(beVar.m14155b() & 65535));
        }
        return i;
    }
}
