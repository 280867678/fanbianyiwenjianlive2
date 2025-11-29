package kotlin.p494a;

import android.support.p014f.C0460a;
import java.util.Comparator;
import kotlin.AbstractC19741t;
import kotlin.TypeCastException;
import kotlin.internal.AbstractC19477f;
import kotlin.jvm.internal.C19563ae;
import kotlin.jvm.p509a.AbstractC19518b;
import kotlin.jvm.p509a.AbstractC19529m;
import org.jetbrains.annotations.AbstractC21186d;
import org.jetbrains.annotations.AbstractC21187e;

/* JADX INFO: Access modifiers changed from: package-private */
@AbstractC19741t(m10024a = 5, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a;\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u00022\u001a\b\u0004\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0005H\u0087\b\u001aY\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u000226\u0010\u0007\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u00050\b\"\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0005¢\u0006\u0002\u0010\t\u001aW\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n2\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\n0\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\n`\u00032\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\n0\u0005H\u0087\b\u001a;\u0010\f\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u00022\u001a\b\u0004\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0005H\u0087\b\u001aW\u0010\f\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n2\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\n0\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\n`\u00032\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\n0\u0005H\u0087\b\u001a-\u0010\r\u001a\u00020\u000e\"\f\b\u0000\u0010\u0002*\u0006\u0012\u0002\b\u00030\u00062\b\u0010\u000f\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0010\u001a\u0004\u0018\u0001H\u0002¢\u0006\u0002\u0010\u0011\u001a>\u0010\u0012\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u000f\u001a\u0002H\u00022\u0006\u0010\u0010\u001a\u0002H\u00022\u0018\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0005H\u0087\b¢\u0006\u0002\u0010\u0013\u001aY\u0010\u0012\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u000f\u001a\u0002H\u00022\u0006\u0010\u0010\u001a\u0002H\u000226\u0010\u0007\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u00050\b\"\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0005¢\u0006\u0002\u0010\u0014\u001aZ\u0010\u0012\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n2\u0006\u0010\u000f\u001a\u0002H\u00022\u0006\u0010\u0010\u001a\u0002H\u00022\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\n0\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\n`\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\n0\u0005H\u0087\b¢\u0006\u0002\u0010\u0015\u001aG\u0010\u0016\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u000f\u001a\u0002H\u00022\u0006\u0010\u0010\u001a\u0002H\u00022 \u0010\u0007\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u00050\bH\u0002¢\u0006\u0004\b\u0017\u0010\u0014\u001a&\u0010\u0018\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0006\u001a-\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001j\n\u0012\u0006\u0012\u0004\u0018\u0001H\u0002`\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u0087\b\u001a@\u0010\u0019\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001j\n\u0012\u0006\u0012\u0004\u0018\u0001H\u0002`\u0003\"\b\b\u0000\u0010\u0002*\u00020\u001a2\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\u0002`\u0003\u001a-\u0010\u001b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001j\n\u0012\u0006\u0012\u0004\u0018\u0001H\u0002`\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0006H\u0087\b\u001a@\u0010\u001b\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001j\n\u0012\u0006\u0012\u0004\u0018\u0001H\u0002`\u0003\"\b\b\u0000\u0010\u0002*\u00020\u001a2\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\u0002`\u0003\u001a&\u0010\u001c\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u000e\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0006\u001a0\u0010\u001d\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\u001aO\u0010\u001e\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u00032\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\u0002`\u0003H\u0086\u0004\u001aO\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u00032\u001a\b\u0004\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0005H\u0087\b\u001ak\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u00032\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\n0\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\n`\u00032\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\n0\u0005H\u0087\b\u001aO\u0010 \u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u00032\u001a\b\u0004\u0010\u0004\u001a\u0014\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0002\b\u0003\u0018\u00010\u00060\u0005H\u0087\b\u001ak\u0010 \u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u00032\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\n0\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\n`\u00032\u0014\b\u0004\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\n0\u0005H\u0087\b\u001am\u0010!\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u000328\b\u0004\u0010\"\u001a2\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b$\u0012\b\b%\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u000e0#H\u0087\b\u001aO\u0010&\u001a\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u0003\"\u0004\b\u0000\u0010\u0002*\u0012\u0012\u0004\u0012\u0002H\u00020\u0001j\b\u0012\u0004\u0012\u0002H\u0002`\u00032\u001a\u0010\u000b\u001a\u0016\u0012\u0006\b\u0000\u0012\u0002H\u00020\u0001j\n\u0012\u0006\b\u0000\u0012\u0002H\u0002`\u0003H\u0086\u0004¨\u0006'"}, m10020e = {"compareBy", "Ljava/util/Comparator;", C0460a.f1912er, "Lkotlin/Comparator;", "selector", "Lkotlin/Function1;", "", "selectors", "", "([Lkotlin/jvm/functions/Function1;)Ljava/util/Comparator;", "K", "comparator", "compareByDescending", "compareValues", "", "a", "b", "(Ljava/lang/Comparable;Ljava/lang/Comparable;)I", "compareValuesBy", "(Ljava/lang/Object;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)I", "(Ljava/lang/Object;Ljava/lang/Object;[Lkotlin/jvm/functions/Function1;)I", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/util/Comparator;Lkotlin/jvm/functions/Function1;)I", "compareValuesByImpl", "compareValuesByImpl$ComparisonsKt__ComparisonsKt", "naturalOrder", "nullsFirst", "", "nullsLast", "reverseOrder", "reversed", "then", "thenBy", "thenByDescending", "thenComparator", "comparison", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "thenDescending", "kotlin-stdlib"}, m10019f = "kotlin/comparisons/ComparisonsKt", m10017h = 1)
/* renamed from: kotlin.a.b */
/* loaded from: classes.dex */
public class C19119b {
    /* renamed from: a */
    public static final <T> int m14584a(T t, T t2, @AbstractC21186d AbstractC19518b<? super T, ? extends Comparable<?>>... selectors) {
        C19563ae.m10736f(selectors, "selectors");
        if (selectors.length > 0) {
            return m14568c(t, t2, selectors);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final <T> int m14568c(T t, T t2, AbstractC19518b<? super T, ? extends Comparable<?>>[] bVarArr) {
        for (AbstractC19518b<? super T, ? extends Comparable<?>> bVar : bVarArr) {
            int a = C19118a.m14587a(bVar.invoke(t), bVar.invoke(t2));
            if (a != 0) {
                return a;
            }
        }
        return 0;
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T> int m14585a(T t, T t2, AbstractC19518b<? super T, ? extends Comparable<?>> bVar) {
        return C19118a.m14587a(bVar.invoke(t), bVar.invoke(t2));
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T, K> int m14586a(T t, T t2, Comparator<? super K> comparator, AbstractC19518b<? super T, ? extends K> bVar) {
        return comparator.compare((K) bVar.invoke(t), (K) bVar.invoke(t2));
    }

    /* renamed from: a */
    public static final <T extends Comparable<?>> int m14587a(@AbstractC21187e T t, @AbstractC21187e T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 == null) {
            return 1;
        }
        return t.compareTo(t2);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$a */
    /* loaded from: classes.dex */
    static final class C19120a<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19518b[] f59741a;

        C19120a(AbstractC19518b[] bVarArr) {
            this.f59741a = bVarArr;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return C19119b.m14568c(t, t2, this.f59741a);
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Comparator<T> m14577a(@AbstractC21186d AbstractC19518b<? super T, ? extends Comparable<?>>... selectors) {
        C19563ae.m10736f(selectors, "selectors");
        if (selectors.length > 0) {
            return new C19120a(selectors);
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$b */
    /* loaded from: classes.dex */
    public static final class C19121b<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19518b f59742a;

        public C19121b(AbstractC19518b bVar) {
            this.f59742a = bVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return C19118a.m14587a((Comparable) this.f59742a.invoke(t), (Comparable) this.f59742a.invoke(t2));
        }
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T> Comparator<T> m14578a(AbstractC19518b<? super T, ? extends Comparable<?>> bVar) {
        return new C19121b(bVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "K", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$c */
    /* loaded from: classes.dex */
    public static final class C19122c<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59743a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19518b f59744b;

        public C19122c(Comparator comparator, AbstractC19518b bVar) {
            this.f59743a = comparator;
            this.f59744b = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return this.f59743a.compare(this.f59744b.invoke(t), this.f59744b.invoke(t2));
        }
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T, K> Comparator<T> m14580a(Comparator<? super K> comparator, AbstractC19518b<? super T, ? extends K> bVar) {
        return new C19122c(comparator, bVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$d */
    /* loaded from: classes.dex */
    public static final class C19123d<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ AbstractC19518b f59745a;

        public C19123d(AbstractC19518b bVar) {
            this.f59745a = bVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return C19118a.m14587a((Comparable) this.f59745a.invoke(t2), (Comparable) this.f59745a.invoke(t));
        }
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <T> Comparator<T> m14570b(AbstractC19518b<? super T, ? extends Comparable<?>> bVar) {
        return new C19123d(bVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "K", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$e */
    /* loaded from: classes.dex */
    public static final class C19124e<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59746a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19518b f59747b;

        public C19124e(Comparator comparator, AbstractC19518b bVar) {
            this.f59746a = comparator;
            this.f59747b = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            return this.f59746a.compare(this.f59747b.invoke(t2), this.f59747b.invoke(t));
        }
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <T, K> Comparator<T> m14571b(Comparator<? super K> comparator, AbstractC19518b<? super T, ? extends K> bVar) {
        return new C19124e(comparator, bVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$i */
    /* loaded from: classes.dex */
    public static final class C19128i<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59752a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19518b f59753b;

        public C19128i(Comparator comparator, AbstractC19518b bVar) {
            this.f59752a = comparator;
            this.f59753b = bVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f59752a.compare(t, t2);
            return compare != 0 ? compare : C19118a.m14587a((Comparable) this.f59753b.invoke(t), (Comparable) this.f59753b.invoke(t2));
        }
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final <T> Comparator<T> m14566c(@AbstractC21186d Comparator<T> comparator, AbstractC19518b<? super T, ? extends Comparable<?>> bVar) {
        return new C19128i(comparator, bVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "K", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$j */
    /* loaded from: classes.dex */
    public static final class C19129j<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59754a;

        /* renamed from: b */
        final /* synthetic */ Comparator f59755b;

        /* renamed from: c */
        final /* synthetic */ AbstractC19518b f59756c;

        public C19129j(Comparator comparator, Comparator comparator2, AbstractC19518b bVar) {
            this.f59754a = comparator;
            this.f59755b = comparator2;
            this.f59756c = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f59754a.compare(t, t2);
            return compare != 0 ? compare : this.f59755b.compare(this.f59756c.invoke(t), this.f59756c.invoke(t2));
        }
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T, K> Comparator<T> m14581a(@AbstractC21186d Comparator<T> comparator, Comparator<? super K> comparator2, AbstractC19518b<? super T, ? extends K> bVar) {
        return new C19129j(comparator, comparator2, bVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$k */
    /* loaded from: classes.dex */
    public static final class C19130k<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59757a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19518b f59758b;

        public C19130k(Comparator comparator, AbstractC19518b bVar) {
            this.f59757a = comparator;
            this.f59758b = bVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f59757a.compare(t, t2);
            return compare != 0 ? compare : C19118a.m14587a((Comparable) this.f59758b.invoke(t2), (Comparable) this.f59758b.invoke(t));
        }
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <T> Comparator<T> m14564d(@AbstractC21186d Comparator<T> comparator, AbstractC19518b<? super T, ? extends Comparable<?>> bVar) {
        return new C19130k(comparator, bVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u000e\u0010\u0004\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0006\u001a\n \u0005*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0007\u0010\b"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "K", "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$l */
    /* loaded from: classes.dex */
    public static final class C19131l<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59759a;

        /* renamed from: b */
        final /* synthetic */ Comparator f59760b;

        /* renamed from: c */
        final /* synthetic */ AbstractC19518b f59761c;

        public C19131l(Comparator comparator, Comparator comparator2, AbstractC19518b bVar) {
            this.f59759a = comparator;
            this.f59760b = comparator2;
            this.f59761c = bVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f59759a.compare(t, t2);
            return compare != 0 ? compare : this.f59760b.compare(this.f59761c.invoke(t2), this.f59761c.invoke(t));
        }
    }

    @AbstractC19477f
    /* renamed from: b */
    private static final <T, K> Comparator<T> m14572b(@AbstractC21186d Comparator<T> comparator, Comparator<? super K> comparator2, AbstractC19518b<? super T, ? extends K> bVar) {
        return new C19131l(comparator, comparator2, bVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$m */
    /* loaded from: classes.dex */
    public static final class C19132m<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59762a;

        /* renamed from: b */
        final /* synthetic */ AbstractC19529m f59763b;

        public C19132m(Comparator comparator, AbstractC19529m mVar) {
            this.f59762a = comparator;
            this.f59763b = mVar;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f59762a.compare(t, t2);
            return compare != 0 ? compare : ((Number) this.f59763b.invoke(t, t2)).intValue();
        }
    }

    @AbstractC19477f
    /* renamed from: a */
    private static final <T> Comparator<T> m14579a(@AbstractC21186d Comparator<T> comparator, AbstractC19529m<? super T, ? super T, Integer> mVar) {
        return new C19132m(comparator, mVar);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$h */
    /* loaded from: classes.dex */
    static final class C19127h<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59750a;

        /* renamed from: b */
        final /* synthetic */ Comparator f59751b;

        C19127h(Comparator comparator, Comparator comparator2) {
            this.f59750a = comparator;
            this.f59751b = comparator2;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f59750a.compare(t, t2);
            return compare != 0 ? compare : this.f59751b.compare(t, t2);
        }
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Comparator<T> m14582a(@AbstractC21186d Comparator<T> then, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(then, "$this$then");
        C19563ae.m10736f(comparator, "comparator");
        return new C19127h(then, comparator);
    }

    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u000e\u0010\u0003\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u00022\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u0001H\u0002H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "a", "kotlin.jvm.PlatformType", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$n */
    /* loaded from: classes.dex */
    static final class C19133n<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59764a;

        /* renamed from: b */
        final /* synthetic */ Comparator f59765b;

        C19133n(Comparator comparator, Comparator comparator2) {
            this.f59764a = comparator;
            this.f59765b = comparator2;
        }

        @Override // java.util.Comparator
        public final int compare(T t, T t2) {
            int compare = this.f59764a.compare(t, t2);
            return compare != 0 ? compare : this.f59765b.compare(t2, t);
        }
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Comparator<T> m14573b(@AbstractC21186d Comparator<T> thenDescending, @AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(thenDescending, "$this$thenDescending");
        C19563ae.m10736f(comparator, "comparator");
        return new C19133n(thenDescending, comparator);
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T> Comparator<T> m14583a(@AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(comparator, "comparator");
        return new C19125f(comparator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "", "a", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$f */
    /* loaded from: classes.dex */
    public static final class C19125f<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59748a;

        C19125f(Comparator comparator) {
            this.f59748a = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(@AbstractC21187e T t, @AbstractC21187e T t2) {
            if (t == t2) {
                return 0;
            }
            if (t == null) {
                return -1;
            }
            if (t2 == null) {
                return 1;
            }
            return this.f59748a.compare(t, t2);
        }
    }

    @AbstractC19477f
    /* renamed from: c */
    private static final <T extends Comparable<? super T>> Comparator<T> m14569c() {
        return C19118a.m14583a(C19118a.m14588a());
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T> Comparator<T> m14574b(@AbstractC21186d Comparator<? super T> comparator) {
        C19563ae.m10736f(comparator, "comparator");
        return new C19126g(comparator);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC19741t(m10024a = 3, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u0001H\u00022\b\u0010\u0005\u001a\u0004\u0018\u0001H\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m10020e = {"<anonymous>", "", C0460a.f1912er, "", "a", "b", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I"})
    /* renamed from: kotlin.a.b$g */
    /* loaded from: classes.dex */
    public static final class C19126g<T> implements Comparator<T> {

        /* renamed from: a */
        final /* synthetic */ Comparator f59749a;

        C19126g(Comparator comparator) {
            this.f59749a = comparator;
        }

        @Override // java.util.Comparator
        public final int compare(@AbstractC21187e T t, @AbstractC21187e T t2) {
            if (t == t2) {
                return 0;
            }
            if (t == null) {
                return 1;
            }
            if (t2 == null) {
                return -1;
            }
            return this.f59749a.compare(t, t2);
        }
    }

    @AbstractC19477f
    /* renamed from: d */
    private static final <T extends Comparable<? super T>> Comparator<T> m14565d() {
        return C19118a.m14574b(C19118a.m14588a());
    }

    @AbstractC21186d
    /* renamed from: a */
    public static final <T extends Comparable<? super T>> Comparator<T> m14588a() {
        C19136e eVar = C19136e.f59766a;
        if (eVar != null) {
            return eVar;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Comparator<T> /* = java.util.Comparator<T> */");
    }

    @AbstractC21186d
    /* renamed from: b */
    public static final <T extends Comparable<? super T>> Comparator<T> m14576b() {
        C19137f fVar = C19137f.f59767a;
        if (fVar != null) {
            return fVar;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Comparator<T> /* = java.util.Comparator<T> */");
    }

    @AbstractC21186d
    /* renamed from: c */
    public static final <T> Comparator<T> m14567c(@AbstractC21186d Comparator<T> reversed) {
        C19563ae.m10736f(reversed, "$this$reversed");
        if (reversed instanceof C19138g) {
            return ((C19138g) reversed).m14529a();
        }
        if (C19563ae.m10758a(reversed, C19136e.f59766a)) {
            C19137f fVar = C19137f.f59767a;
            if (fVar != null) {
                return fVar;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Comparator<T> /* = java.util.Comparator<T> */");
        } else if (!C19563ae.m10758a(reversed, C19137f.f59767a)) {
            return new C19138g(reversed);
        } else {
            C19136e eVar = C19136e.f59766a;
            if (eVar != null) {
                return eVar;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Comparator<T> /* = java.util.Comparator<T> */");
        }
    }
}
