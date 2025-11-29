package kotlin.collections.unsigned;

import com.one.cucumber.constants.C8903d;
import java.util.List;
import java.util.RandomAccess;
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
import kotlin.C19195bk;
import kotlin.collections.AbstractC19255d;
import kotlin.collections.C19273l;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import org.jetbrains.annotations.AbstractC21186d;

@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000>\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0016\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00060\u0001*\u00020\u0007H\u0007ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\n0\u0001*\u00020\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0001*\u00020\u000fH\u0007ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a2\u0010\u0012\u001a\u00020\u0013*\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00022\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a2\u0010\u0012\u001a\u00020\u0013*\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00062\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001a\u001a2\u0010\u0012\u001a\u00020\u0013*\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\n2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a2\u0010\u0012\u001a\u00020\u0013*\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0013H\u0007ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010\u001f\u001a\u00020\u0002*\u00020\u00032\u0006\u0010 \u001a\u00020\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b!\u0010\"\u001a\u001f\u0010\u001f\u001a\u00020\u0006*\u00020\u00072\u0006\u0010 \u001a\u00020\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b#\u0010$\u001a\u001f\u0010\u001f\u001a\u00020\n*\u00020\u000b2\u0006\u0010 \u001a\u00020\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b%\u0010&\u001a\u001f\u0010\u001f\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010 \u001a\u00020\u0013H\u0087\bø\u0001\u0000¢\u0006\u0004\b'\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006)"}, m10020e = {"asList", "", "Lkotlin/UByte;", "Lkotlin/UByteArray;", "asList-GBYM_sE", "([B)Ljava/util/List;", "Lkotlin/UInt;", "Lkotlin/UIntArray;", "asList--ajY-9A", "([I)Ljava/util/List;", "Lkotlin/ULong;", "Lkotlin/ULongArray;", "asList-QwZRm1k", "([J)Ljava/util/List;", "Lkotlin/UShort;", "Lkotlin/UShortArray;", "asList-rL5Bavg", "([S)Ljava/util/List;", "binarySearch", "", "element", "fromIndex", "toIndex", "binarySearch-WpHrYlw", "([BBII)I", "binarySearch-2fe2U9s", "([IIII)I", "binarySearch-K6DWlUc", "([JJII)I", "binarySearch-EtDCXyQ", "([SSII)I", "elementAt", C8903d.f28972f, "elementAt-PpDY95g", "([BI)B", "elementAt-qFRl0hI", "([II)I", "elementAt-r7IrZao", "([JI)J", "elementAt-nggk6HY", "([SI)S", "kotlin-stdlib"}, m10019f = "kotlin/collections/unsigned/UArraysKt", m10018g = "kotlin.collections", m10017h = 1)
/* renamed from: kotlin.collections.unsigned.b */
/* loaded from: classes.dex */
class C19311b {
    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final int m12071a(@AbstractC21186d int[] iArr, int i) {
        return C19169av.m14317a(iArr, i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final long m12067a(@AbstractC21186d long[] jArr, int i) {
        return C19175az.m14236a(jArr, i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final byte m12073a(@AbstractC21186d byte[] bArr, int i) {
        return C19163ar.m14393a(bArr, i);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    @AbstractC19477f
    /* renamed from: a */
    private static final short m12063a(@AbstractC21186d short[] sArr, int i) {
        return C19189bf.m14108a(sArr, i);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u001b\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0096\u0002ø\u0001\u0000J\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0013\u001a\u00020\nH\u0016J\u001a\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m10020e = {"kotlin/collections/unsigned/UArraysKt___UArraysJvmKt$asList$1", "Lkotlin/collections/AbstractList;", "Lkotlin/UInt;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "contains-WZ4Q5Ns", "(I)Z", "get", C8903d.f28972f, "indexOf", "indexOf-WZ4Q5Ns", "(I)I", "isEmpty", "lastIndexOf", "lastIndexOf-WZ4Q5Ns", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.unsigned.b$a */
    /* loaded from: classes.dex */
    public static final class C19312a extends AbstractC19255d<C19167au> implements RandomAccess {

        /* renamed from: b */
        final /* synthetic */ int[] f59895b;

        C19312a(int[] iArr) {
            this.f59895b = iArr;
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj instanceof C19167au) {
                return m12060a(((C19167au) obj).m14365b());
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int indexOf(Object obj) {
            if (obj instanceof C19167au) {
                return m12058c(((C19167au) obj).m14365b());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int lastIndexOf(Object obj) {
            if (obj instanceof C19167au) {
                return m12057d(((C19167au) obj).m14365b());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a
        /* renamed from: a */
        public int mo9908a() {
            return C19169av.m14318a(this.f59895b);
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public boolean isEmpty() {
            return C19169av.m14306c(this.f59895b);
        }

        /* renamed from: a */
        public boolean m12060a(int i) {
            return C19169av.m14309b(this.f59895b, i);
        }

        @AbstractC21186d
        /* renamed from: b */
        public C19167au get(int i) {
            return C19167au.m14359c(C19169av.m14317a(this.f59895b, i));
        }

        /* renamed from: c */
        public int m12058c(int i) {
            return C19273l.m12562d(this.f59895b, i);
        }

        /* renamed from: d */
        public int m12057d(int i) {
            return C19273l.m12506e(this.f59895b, i);
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final List<C19167au> m12072a(@AbstractC21186d int[] asList) {
        C19563ae.m10736f(asList, "$this$asList");
        return new C19312a(asList);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u001b\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0096\u0002ø\u0001\u0000J\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0013\u001a\u00020\nH\u0016J\u001a\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m10020e = {"kotlin/collections/unsigned/UArraysKt___UArraysJvmKt$asList$2", "Lkotlin/collections/AbstractList;", "Lkotlin/ULong;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "contains-VKZWuLQ", "(J)Z", "get", C8903d.f28972f, "indexOf", "indexOf-VKZWuLQ", "(J)I", "isEmpty", "lastIndexOf", "lastIndexOf-VKZWuLQ", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.unsigned.b$b */
    /* loaded from: classes.dex */
    public static final class C19313b extends AbstractC19255d<C19173ay> implements RandomAccess {

        /* renamed from: b */
        final /* synthetic */ long[] f59896b;

        C19313b(long[] jArr) {
            this.f59896b = jArr;
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj instanceof C19173ay) {
                return m12055a(((C19173ay) obj).m14285b());
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int indexOf(Object obj) {
            if (obj instanceof C19173ay) {
                return m12054b(((C19173ay) obj).m14285b());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int lastIndexOf(Object obj) {
            if (obj instanceof C19173ay) {
                return m12053c(((C19173ay) obj).m14285b());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a
        /* renamed from: a */
        public int mo9908a() {
            return C19175az.m14237a(this.f59896b);
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public boolean isEmpty() {
            return C19175az.m14226c(this.f59896b);
        }

        /* renamed from: a */
        public boolean m12055a(long j) {
            return C19175az.m14234a(this.f59896b, j);
        }

        @AbstractC21186d
        /* renamed from: a */
        public C19173ay get(int i) {
            return C19173ay.m14279c(C19175az.m14236a(this.f59896b, i));
        }

        /* renamed from: b */
        public int m12054b(long j) {
            return C19273l.m12630c(this.f59896b, j);
        }

        /* renamed from: c */
        public int m12053c(long j) {
            return C19273l.m12556d(this.f59896b, j);
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final List<C19173ay> m12068a(@AbstractC21186d long[] asList) {
        C19563ae.m10736f(asList, "$this$asList");
        return new C19313b(asList);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u001b\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0096\u0002ø\u0001\u0000J\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0013\u001a\u00020\nH\u0016J\u001a\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m10020e = {"kotlin/collections/unsigned/UArraysKt___UArraysJvmKt$asList$3", "Lkotlin/collections/AbstractList;", "Lkotlin/UByte;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "contains-7apg3OU", "(B)Z", "get", C8903d.f28972f, "indexOf", "indexOf-7apg3OU", "(B)I", "isEmpty", "lastIndexOf", "lastIndexOf-7apg3OU", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.unsigned.b$c */
    /* loaded from: classes.dex */
    public static final class C19314c extends AbstractC19255d<C19161aq> implements RandomAccess {

        /* renamed from: b */
        final /* synthetic */ byte[] f59897b;

        C19314c(byte[] bArr) {
            this.f59897b = bArr;
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj instanceof C19161aq) {
                return m12052a(((C19161aq) obj).m14441b());
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int indexOf(Object obj) {
            if (obj instanceof C19161aq) {
                return m12050b(((C19161aq) obj).m14441b());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int lastIndexOf(Object obj) {
            if (obj instanceof C19161aq) {
                return m12049c(((C19161aq) obj).m14441b());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a
        /* renamed from: a */
        public int mo9908a() {
            return C19163ar.m14395a(this.f59897b);
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public boolean isEmpty() {
            return C19163ar.m14384c(this.f59897b);
        }

        /* renamed from: a */
        public boolean m12052a(byte b) {
            return C19163ar.m14394a(this.f59897b, b);
        }

        @AbstractC21186d
        /* renamed from: a */
        public C19161aq get(int i) {
            return C19161aq.m14435c(C19163ar.m14393a(this.f59897b, i));
        }

        /* renamed from: b */
        public int m12050b(byte b) {
            return C19273l.m12675c(this.f59897b, b);
        }

        /* renamed from: c */
        public int m12049c(byte b) {
            return C19273l.m12586d(this.f59897b, b);
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final List<C19161aq> m12076a(@AbstractC21186d byte[] asList) {
        C19563ae.m10736f(asList, "$this$asList");
        return new C19314c(asList);
    }

    @AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004J\u001b\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u0002H\u0096\u0002ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJ\u0014\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u0006H\u0096\u0002ø\u0001\u0000J\u001a\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\b\u0010\u0013\u001a\u00020\nH\u0016J\u001a\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0015\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0016"}, m10020e = {"kotlin/collections/unsigned/UArraysKt___UArraysJvmKt$asList$4", "Lkotlin/collections/AbstractList;", "Lkotlin/UShort;", "Ljava/util/RandomAccess;", "Lkotlin/collections/RandomAccess;", "size", "", "getSize", "()I", "contains", "", "element", "contains-xj2QHRw", "(S)Z", "get", C8903d.f28972f, "indexOf", "indexOf-xj2QHRw", "(S)I", "isEmpty", "lastIndexOf", "lastIndexOf-xj2QHRw", "kotlin-stdlib"})
    /* renamed from: kotlin.collections.unsigned.b$d */
    /* loaded from: classes.dex */
    public static final class C19315d extends AbstractC19255d<C19187be> implements RandomAccess {

        /* renamed from: b */
        final /* synthetic */ short[] f59898b;

        C19315d(short[] sArr) {
            this.f59898b = sArr;
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public final boolean contains(Object obj) {
            if (obj instanceof C19187be) {
                return m12047a(((C19187be) obj).m14155b());
            }
            return false;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int indexOf(Object obj) {
            if (obj instanceof C19187be) {
                return m12046b(((C19187be) obj).m14155b());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, java.util.List
        public final int lastIndexOf(Object obj) {
            if (obj instanceof C19187be) {
                return m12045c(((C19187be) obj).m14155b());
            }
            return -1;
        }

        @Override // kotlin.collections.AbstractC19255d, kotlin.collections.AbstractC19202a
        /* renamed from: a */
        public int mo9908a() {
            return C19189bf.m14109a(this.f59898b);
        }

        @Override // kotlin.collections.AbstractC19202a, java.util.Collection
        public boolean isEmpty() {
            return C19189bf.m14098c(this.f59898b);
        }

        /* renamed from: a */
        public boolean m12047a(short s) {
            return C19189bf.m14104a(this.f59898b, s);
        }

        @AbstractC21186d
        /* renamed from: a */
        public C19187be get(int i) {
            return C19187be.m14149c(C19189bf.m14108a(this.f59898b, i));
        }

        /* renamed from: b */
        public int m12046b(short s) {
            return C19273l.m12596c(this.f59898b, s);
        }

        /* renamed from: c */
        public int m12045c(short s) {
            return C19273l.m12535d(this.f59898b, s);
        }
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC21186d
    @AbstractC19432i
    /* renamed from: a */
    public static final List<C19187be> m12064a(@AbstractC21186d short[] asList) {
        C19563ae.m10736f(asList, "$this$asList");
        return new C19315d(asList);
    }

    /* renamed from: a */
    public static /* synthetic */ int m12069a(int[] iArr, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 4) != 0) {
            i3 = C19169av.m14318a(iArr);
        }
        return C19310a.m12070a(iArr, i, i2, i3);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final int m12070a(@AbstractC21186d int[] binarySearch, int i, int i2, int i3) {
        C19563ae.m10736f(binarySearch, "$this$binarySearch");
        AbstractC19255d.f59850a.m13572a(i2, i3, C19169av.m14318a(binarySearch));
        int i4 = i3 - 1;
        while (i2 <= i4) {
            int i5 = (i2 + i4) >>> 1;
            int a = C19195bk.m14084a(binarySearch[i5], i);
            if (a < 0) {
                i2 = i5 + 1;
            } else if (a <= 0) {
                return i5;
            } else {
                i4 = i5 - 1;
            }
        }
        return -(i2 + 1);
    }

    /* renamed from: a */
    public static /* synthetic */ int m12065a(long[] jArr, long j, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = C19175az.m14237a(jArr);
        }
        return C19310a.m12066a(jArr, j, i, i2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final int m12066a(@AbstractC21186d long[] binarySearch, long j, int i, int i2) {
        C19563ae.m10736f(binarySearch, "$this$binarySearch");
        AbstractC19255d.f59850a.m13572a(i, i2, C19175az.m14237a(binarySearch));
        int i3 = i2 - 1;
        while (i <= i3) {
            int i4 = (i + i3) >>> 1;
            int a = C19195bk.m14081a(binarySearch[i4], j);
            if (a < 0) {
                i = i4 + 1;
            } else if (a <= 0) {
                return i4;
            } else {
                i3 = i4 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: a */
    public static /* synthetic */ int m12074a(byte[] bArr, byte b, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = C19163ar.m14395a(bArr);
        }
        return C19310a.m12075a(bArr, b, i, i2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final int m12075a(@AbstractC21186d byte[] binarySearch, byte b, int i, int i2) {
        C19563ae.m10736f(binarySearch, "$this$binarySearch");
        AbstractC19255d.f59850a.m13572a(i, i2, C19163ar.m14395a(binarySearch));
        int i3 = b & 255;
        int i4 = i2 - 1;
        while (i <= i4) {
            int i5 = (i + i4) >>> 1;
            int a = C19195bk.m14084a((int) binarySearch[i5], i3);
            if (a < 0) {
                i = i5 + 1;
            } else if (a <= 0) {
                return i5;
            } else {
                i4 = i5 - 1;
            }
        }
        return -(i + 1);
    }

    /* renamed from: a */
    public static /* synthetic */ int m12061a(short[] sArr, short s, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = C19189bf.m14109a(sArr);
        }
        return C19310a.m12062a(sArr, s, i, i2);
    }

    @AbstractC19148ah(m14484a = "1.3")
    @AbstractC19432i
    /* renamed from: a */
    public static final int m12062a(@AbstractC21186d short[] binarySearch, short s, int i, int i2) {
        C19563ae.m10736f(binarySearch, "$this$binarySearch");
        AbstractC19255d.f59850a.m13572a(i, i2, C19189bf.m14109a(binarySearch));
        int i3 = s & 65535;
        int i4 = i2 - 1;
        while (i <= i4) {
            int i5 = (i + i4) >>> 1;
            int a = C19195bk.m14084a((int) binarySearch[i5], i3);
            if (a < 0) {
                i = i5 + 1;
            } else if (a <= 0) {
                return i5;
            } else {
                i4 = i5 - 1;
            }
        }
        return -(i + 1);
    }
}
