package kotlin.p505i;

import java.util.NoSuchElementException;
import kotlin.AbstractC19148ah;
import kotlin.AbstractC19432i;
import kotlin.AbstractC19741t;
import kotlin.C19161aq;
import kotlin.C19167au;
import kotlin.C19173ay;
import kotlin.C19187be;
import kotlin.C19195bk;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.p505i.C19459s;
import kotlin.p505i.C19464v;
import kotlin.random.AbstractC19648e;
import kotlin.random.C19652g;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\n\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001e\u0010\u0000\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001e\u0010\u0000\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001e\u0010\u0000\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001e\u0010\u000e\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001e\u0010\u000e\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0007\u001a\u001e\u0010\u000e\u001a\u00020\b*\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\n\u001a\u001e\u0010\u000e\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\r\u001a&\u0010\u0014\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a&\u0010\u0014\u001a\u00020\u0005*\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u0005H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a$\u0010\u0014\u001a\u00020\u0005*\u00020\u00052\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a&\u0010\u0014\u001a\u00020\b*\u00020\b2\u0006\u0010\u0002\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a$\u0010\u0014\u001a\u00020\b*\u00020\b2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\b0\u001aH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 \u001a&\u0010\u0014\u001a\u00020\u000b*\u00020\u000b2\u0006\u0010\u0002\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020\u0001H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010#\u001a\u00020$*\u00020%2\b\u0010)\u001a\u0004\u0018\u00010\u0005H\u0087\nø\u0001\u0000¢\u0006\u0002\b*\u001a\u001f\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020\bH\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010#\u001a\u00020$*\u00020%2\u0006\u0010&\u001a\u00020\u000bH\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b-\u0010.\u001a\u001f\u0010#\u001a\u00020$*\u00020/2\u0006\u0010&\u001a\u00020\u0001H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b0\u00101\u001a\u001f\u0010#\u001a\u00020$*\u00020/2\u0006\u0010&\u001a\u00020\u0005H\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b2\u00103\u001a\u001f\u0010#\u001a\u00020$*\u00020/2\b\u0010)\u001a\u0004\u0018\u00010\bH\u0087\nø\u0001\u0000¢\u0006\u0002\b4\u001a\u001f\u0010#\u001a\u00020$*\u00020/2\u0006\u0010&\u001a\u00020\u000bH\u0087\u0002ø\u0001\u0000¢\u0006\u0004\b5\u00106\u001a\u001f\u00107\u001a\u000208*\u00020\u00012\u0006\u00109\u001a\u00020\u0001H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b:\u0010;\u001a\u001f\u00107\u001a\u000208*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b<\u0010=\u001a\u001f\u00107\u001a\u00020>*\u00020\b2\u0006\u00109\u001a\u00020\bH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\b?\u0010@\u001a\u001f\u00107\u001a\u000208*\u00020\u000b2\u0006\u00109\u001a\u00020\u000bH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\bA\u0010B\u001a\u0015\u0010C\u001a\u00020\u0005*\u00020%H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010D\u001a\u001c\u0010C\u001a\u00020\u0005*\u00020%2\u0006\u0010C\u001a\u00020EH\u0007ø\u0001\u0000¢\u0006\u0002\u0010F\u001a\u0015\u0010C\u001a\u00020\b*\u00020/H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010G\u001a\u001c\u0010C\u001a\u00020\b*\u00020/2\u0006\u0010C\u001a\u00020EH\u0007ø\u0001\u0000¢\u0006\u0002\u0010H\u001a\f\u0010I\u001a\u000208*\u000208H\u0007\u001a\f\u0010I\u001a\u00020>*\u00020>H\u0007\u001a\u0015\u0010J\u001a\u000208*\u0002082\u0006\u0010J\u001a\u00020KH\u0087\u0004\u001a\u0015\u0010J\u001a\u00020>*\u00020>2\u0006\u0010J\u001a\u00020LH\u0087\u0004\u001a\u001f\u0010M\u001a\u00020%*\u00020\u00012\u0006\u00109\u001a\u00020\u0001H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\bN\u0010O\u001a\u001f\u0010M\u001a\u00020%*\u00020\u00052\u0006\u00109\u001a\u00020\u0005H\u0087\u0004ø\u0001\u0000¢\u0006\u0004\bP\u0010Q\u001a\u001f\u0010M\u001a\u00020/*\u00020\b2\u0006\u00109\u001a\u00020\bH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\bR\u0010S\u001a\u001f\u0010M\u001a\u00020%*\u00020\u000b2\u0006\u00109\u001a\u00020\u000bH\u0087\u0004ø\u0001\u0000¢\u0006\u0004\bT\u0010U\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006V"}, m10020e = {"coerceAtLeast", "Lkotlin/UByte;", "minimumValue", "coerceAtLeast-Kr8caGY", "(BB)B", "Lkotlin/UInt;", "coerceAtLeast-J1ME1BU", "(II)I", "Lkotlin/ULong;", "coerceAtLeast-eb3DHEI", "(JJ)J", "Lkotlin/UShort;", "coerceAtLeast-5PvTz6A", "(SS)S", "coerceAtMost", "maximumValue", "coerceAtMost-Kr8caGY", "coerceAtMost-J1ME1BU", "coerceAtMost-eb3DHEI", "coerceAtMost-5PvTz6A", "coerceIn", "coerceIn-b33U2AM", "(BBB)B", "coerceIn-WZ9TVnA", "(III)I", "range", "Lkotlin/ranges/ClosedRange;", "coerceIn-wuiCnnA", "(ILkotlin/ranges/ClosedRange;)I", "coerceIn-sambcqE", "(JJJ)J", "coerceIn-JPwROB0", "(JLkotlin/ranges/ClosedRange;)J", "coerceIn-VKSA0NQ", "(SSS)S", "contains", "", "Lkotlin/ranges/UIntRange;", "value", "contains-68kG9v0", "(Lkotlin/ranges/UIntRange;B)Z", "element", "contains-biwQdVI", "contains-fz5IDCE", "(Lkotlin/ranges/UIntRange;J)Z", "contains-ZsK3CEQ", "(Lkotlin/ranges/UIntRange;S)Z", "Lkotlin/ranges/ULongRange;", "contains-ULb-yJY", "(Lkotlin/ranges/ULongRange;B)Z", "contains-Gab390E", "(Lkotlin/ranges/ULongRange;I)Z", "contains-GYNo2lE", "contains-uhHAxoY", "(Lkotlin/ranges/ULongRange;S)Z", "downTo", "Lkotlin/ranges/UIntProgression;", "to", "downTo-Kr8caGY", "(BB)Lkotlin/ranges/UIntProgression;", "downTo-J1ME1BU", "(II)Lkotlin/ranges/UIntProgression;", "Lkotlin/ranges/ULongProgression;", "downTo-eb3DHEI", "(JJ)Lkotlin/ranges/ULongProgression;", "downTo-5PvTz6A", "(SS)Lkotlin/ranges/UIntProgression;", "random", "(Lkotlin/ranges/UIntRange;)I", "Lkotlin/random/Random;", "(Lkotlin/ranges/UIntRange;Lkotlin/random/Random;)I", "(Lkotlin/ranges/ULongRange;)J", "(Lkotlin/ranges/ULongRange;Lkotlin/random/Random;)J", "reversed", "step", "", "", "until", "until-Kr8caGY", "(BB)Lkotlin/ranges/UIntRange;", "until-J1ME1BU", "(II)Lkotlin/ranges/UIntRange;", "until-eb3DHEI", "(JJ)Lkotlin/ranges/ULongRange;", "until-5PvTz6A", "(SS)Lkotlin/ranges/UIntRange;", "kotlin-stdlib"}, m10019f = "kotlin/ranges/URangesKt", m10017h = 1)
/* renamed from: kotlin.i.z */
/* loaded from: classes.dex */
class C19470z {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final int m11018a(@AbstractC21186d C19462u uVar) {
        return C19469y.m11014a(uVar, AbstractC19648e.f60209b);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final long m11010a(@AbstractC21186d C19467x xVar) {
        return C19469y.m11006a(xVar, AbstractC19648e.f60209b);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final int m11014a(@AbstractC21186d C19462u random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        try {
            return C19652g.m10363a(random2, random);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final long m11006a(@AbstractC21186d C19467x random, @AbstractC21186d AbstractC19648e random2) {
        C19563ae.m10736f(random, "$this$random");
        C19563ae.m10736f(random2, "random");
        try {
            return C19652g.m10362a(random2, random);
        } catch (IllegalArgumentException e) {
            throw new NoSuchElementException(e.getMessage());
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m11015a(@AbstractC21186d C19462u contains, C19167au auVar) {
        C19563ae.m10736f(contains, "$this$contains");
        return auVar != null && contains.m11048a(auVar.m14365b());
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final boolean m11007a(@AbstractC21186d C19467x contains, C19173ay ayVar) {
        C19563ae.m10736f(contains, "$this$contains");
        return ayVar != null && contains.m11037a(ayVar.m14285b());
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m11017a(@AbstractC21186d C19462u contains, byte b) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.m11048a(C19167au.m14364b(b & 255));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m11009a(@AbstractC21186d C19467x contains, byte b) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.m11037a(C19173ay.m14284b(b & 255));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m11008a(@AbstractC21186d C19467x contains, int i) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.m11037a(C19173ay.m14284b(i & 4294967295L));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m11016a(@AbstractC21186d C19462u contains, long j) {
        C19563ae.m10736f(contains, "$this$contains");
        return C19173ay.m14284b(j >>> 32) == 0 && contains.m11048a(C19167au.m14364b((int) j));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m11013a(@AbstractC21186d C19462u contains, short s) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.m11048a(C19167au.m14364b(s & 65535));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final boolean m11005a(@AbstractC21186d C19467x contains, short s) {
        C19563ae.m10736f(contains, "$this$contains");
        return contains.m11037a(C19173ay.m14284b(s & 65535));
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final C19459s m11028a(byte b, byte b2) {
        return C19459s.f60020a.m11050a(C19167au.m14364b(b & 255), C19167au.m14364b(b2 & 255), -1);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final C19459s m11026a(int i, int i2) {
        return C19459s.f60020a.m11050a(i, i2, -1);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final C19464v m11023a(long j, long j2) {
        return C19464v.f60030a.m11039a(j, j2, -1L);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final C19459s m11004a(short s, short s2) {
        return C19459s.f60020a.m11050a(C19167au.m14364b(s & 65535), C19167au.m14364b(s2 & 65535), -1);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final C19459s m11020a(@AbstractC21186d C19459s reversed) {
        C19563ae.m10736f(reversed, "$this$reversed");
        return C19459s.f60020a.m11050a(reversed.m11053b(), reversed.m11054a(), -reversed.m11052c());
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final C19464v m11012a(@AbstractC21186d C19464v reversed) {
        C19563ae.m10736f(reversed, "$this$reversed");
        return C19464v.f60030a.m11039a(reversed.m11042b(), reversed.m11043a(), -reversed.m11041c());
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final C19459s m11019a(@AbstractC21186d C19459s step, int i) {
        C19563ae.m10736f(step, "$this$step");
        C19455o.m11173a(i > 0, Integer.valueOf(i));
        C19459s.C19460a aVar = C19459s.f60020a;
        int a = step.m11054a();
        int b = step.m11053b();
        if (step.m11052c() <= 0) {
            i = -i;
        }
        return aVar.m11050a(a, b, i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final C19464v m11011a(@AbstractC21186d C19464v step, long j) {
        C19563ae.m10736f(step, "$this$step");
        C19455o.m11173a(j > 0, Long.valueOf(j));
        C19464v.C19465a aVar = C19464v.f60030a;
        long a = step.m11043a();
        long b = step.m11042b();
        if (step.m11041c() <= 0) {
            j = -j;
        }
        return aVar.m11039a(a, b, j);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: b */
    public static final C19462u m11002b(byte b, byte b2) {
        int i = b2 & 255;
        return C19563ae.m10767a(i, 0) <= 0 ? C19462u.f60028b.m11044a() : new C19462u(C19167au.m14364b(b & 255), C19167au.m14364b(C19167au.m14364b(i) - 1), null);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: b */
    public static final C19462u m11001b(int i, int i2) {
        return C19195bk.m14084a(i2, 0) <= 0 ? C19462u.f60028b.m11044a() : new C19462u(i, C19167au.m14364b(i2 - 1), null);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: b */
    public static final C19467x m11000b(long j, long j2) {
        return C19195bk.m14081a(j2, 0L) <= 0 ? C19467x.f60038b.m11029a() : new C19467x(j, C19173ay.m14284b(j2 - C19173ay.m14284b(1 & 4294967295L)), null);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: b */
    public static final C19462u m10999b(short s, short s2) {
        int i = s2 & 65535;
        return C19563ae.m10767a(i, 0) <= 0 ? C19462u.f60028b.m11044a() : new C19462u(C19167au.m14364b(s & 65535), C19167au.m14364b(C19167au.m14364b(i) - 1), null);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: c */
    public static final int m10997c(int i, int i2) {
        return C19195bk.m14084a(i, i2) < 0 ? i2 : i;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: c */
    public static final long m10996c(long j, long j2) {
        return C19195bk.m14081a(j, j2) < 0 ? j2 : j;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: c */
    public static final byte m10998c(byte b, byte b2) {
        return C19563ae.m10767a(b & 255, b2 & 255) < 0 ? b2 : b;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: c */
    public static final short m10995c(short s, short s2) {
        return C19563ae.m10767a(s & 65535, 65535 & s2) < 0 ? s2 : s;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: d */
    public static final int m10993d(int i, int i2) {
        return C19195bk.m14084a(i, i2) > 0 ? i2 : i;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: d */
    public static final long m10992d(long j, long j2) {
        return C19195bk.m14081a(j, j2) > 0 ? j2 : j;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: d */
    public static final byte m10994d(byte b, byte b2) {
        return C19563ae.m10767a(b & 255, b2 & 255) > 0 ? b2 : b;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: d */
    public static final short m10991d(short s, short s2) {
        return C19563ae.m10767a(s & 65535, 65535 & s2) > 0 ? s2 : s;
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final int m11025a(int i, int i2, int i3) {
        if (C19195bk.m14084a(i2, i3) <= 0) {
            return C19195bk.m14084a(i, i2) < 0 ? i2 : C19195bk.m14084a(i, i3) > 0 ? i3 : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + C19167au.m14371a(i3) + " is less than minimum " + C19167au.m14371a(i2) + '.');
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final long m11022a(long j, long j2, long j3) {
        if (C19195bk.m14081a(j2, j3) <= 0) {
            return C19195bk.m14081a(j, j2) < 0 ? j2 : C19195bk.m14081a(j, j3) > 0 ? j3 : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + C19173ay.m14291a(j3) + " is less than minimum " + C19173ay.m14291a(j2) + '.');
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final byte m11027a(byte b, byte b2, byte b3) {
        int i = b2 & 255;
        int i2 = b3 & 255;
        if (C19563ae.m10767a(i, i2) <= 0) {
            int i3 = b & 255;
            return C19563ae.m10767a(i3, i) < 0 ? b2 : C19563ae.m10767a(i3, i2) > 0 ? b3 : b;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + C19161aq.m14447a(b3) + " is less than minimum " + C19161aq.m14447a(b2) + '.');
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final short m11003a(short s, short s2, short s3) {
        int i = s2 & 65535;
        int i2 = s3 & 65535;
        if (C19563ae.m10767a(i, i2) <= 0) {
            int i3 = 65535 & s;
            return C19563ae.m10767a(i3, i) < 0 ? s2 : C19563ae.m10767a(i3, i2) > 0 ? s3 : s;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + C19187be.m14161a(s3) + " is less than minimum " + C19187be.m14161a(s2) + '.');
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final int m11024a(int i, @AbstractC21186d AbstractC19442g<C19167au> range) {
        C19563ae.m10736f(range, "range");
        if (range instanceof AbstractC19440f) {
            return ((C19167au) C19455o.m11147a(C19167au.m14359c(i), (AbstractC19440f<C19167au>) range)).m14365b();
        }
        if (!range.mo11035e()) {
            return C19195bk.m14084a(i, range.mo11033g().m14365b()) < 0 ? range.mo11033g().m14365b() : C19195bk.m14084a(i, range.mo11031i().m14365b()) > 0 ? range.mo11031i().m14365b() : i;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final long m11021a(long j, @AbstractC21186d AbstractC19442g<C19173ay> range) {
        C19563ae.m10736f(range, "range");
        if (range instanceof AbstractC19440f) {
            return ((C19173ay) C19455o.m11147a(C19173ay.m14279c(j), (AbstractC19440f<C19173ay>) range)).m14285b();
        }
        if (!range.mo11035e()) {
            return C19195bk.m14081a(j, range.mo11033g().m14285b()) < 0 ? range.mo11033g().m14285b() : C19195bk.m14081a(j, range.mo11031i().m14285b()) > 0 ? range.mo11031i().m14285b() : j;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + range + '.');
    }
}
