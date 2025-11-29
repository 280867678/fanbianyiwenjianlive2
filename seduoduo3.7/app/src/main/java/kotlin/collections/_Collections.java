package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.text.Appendable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: kotlin.collections.CollectionsKt___CollectionsKt */
/* loaded from: classes.dex */
public class _Collections extends _CollectionsJvm {
    @NotNull
    /* renamed from: a */
    public static final <T, C extends Collection<? super T>> C m4191a(@NotNull Iterable<? extends T> toCollection, @NotNull C destination) {
        Intrinsics.m3923c(toCollection, "$this$toCollection");
        Intrinsics.m3923c(destination, "destination");
        for (T t : toCollection) {
            destination.add(t);
        }
        return destination;
    }

    @NotNull
    /* renamed from: c */
    public static final <T> List<T> m4189c(@NotNull Collection<? extends T> toMutableList) {
        Intrinsics.m3923c(toMutableList, "$this$toMutableList");
        return new ArrayList(toMutableList);
    }

    /* renamed from: d */
    public static final <T> T m4188d(@NotNull Iterable<? extends T> single) {
        Intrinsics.m3923c(single, "$this$single");
        if (single instanceof List) {
            return (T) m4181g((List<? extends Object>) single);
        }
        Iterator<? extends T> it = single.iterator();
        if (it.hasNext()) {
            T next = it.next();
            if (!it.hasNext()) {
                return next;
            }
            throw new IllegalArgumentException("Collection has more than one element.");
        }
        throw new NoSuchElementException("Collection is empty.");
    }

    @Nullable
    /* renamed from: e */
    public static final <T> T m4186e(@NotNull List<? extends T> firstOrNull) {
        Intrinsics.m3923c(firstOrNull, "$this$firstOrNull");
        if (firstOrNull.isEmpty()) {
            return null;
        }
        return firstOrNull.get(0);
    }

    /* renamed from: f */
    public static final <T> T m4183f(@NotNull List<? extends T> last) {
        Intrinsics.m3923c(last, "$this$last");
        if (!last.isEmpty()) {
            return last.get(CollectionsKt__CollectionsKt.m4211a((List) last));
        }
        throw new NoSuchElementException("List is empty.");
    }

    /* renamed from: g */
    public static final <T> T m4181g(@NotNull List<? extends T> single) {
        Intrinsics.m3923c(single, "$this$single");
        int size = single.size();
        if (size == 0) {
            throw new NoSuchElementException("List is empty.");
        } else if (size == 1) {
            return single.get(0);
        } else {
            throw new IllegalArgumentException("List has more than one element.");
        }
    }

    @Nullable
    /* renamed from: h */
    public static final <T> T m4180h(@NotNull List<? extends T> singleOrNull) {
        Intrinsics.m3923c(singleOrNull, "$this$singleOrNull");
        if (singleOrNull.size() == 1) {
            return singleOrNull.get(0);
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final <T> Sequence<T> m4190c(@NotNull final Iterable<? extends T> asSequence) {
        Intrinsics.m3923c(asSequence, "$this$asSequence");
        return new Sequence<T>() { // from class: kotlin.collections.CollectionsKt___CollectionsKt$asSequence$$inlined$Sequence$1
            @Override // kotlin.sequences.Sequence
            @NotNull
            public Iterator<T> iterator() {
                return asSequence.iterator();
            }
        };
    }

    @Nullable
    /* renamed from: e */
    public static final <T> T m4185e(@NotNull List<? extends T> getOrNull, int i) {
        Intrinsics.m3923c(getOrNull, "$this$getOrNull");
        if (i < 0 || i > CollectionsKt__CollectionsKt.m4211a((List) getOrNull)) {
            return null;
        }
        return getOrNull.get(i);
    }

    @NotNull
    /* renamed from: a */
    public static final <T, A extends Appendable> A m4194a(@NotNull Iterable<? extends T> joinTo, @NotNull A buffer, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i, @NotNull CharSequence truncated, @Nullable Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.m3923c(joinTo, "$this$joinTo");
        Intrinsics.m3923c(buffer, "buffer");
        Intrinsics.m3923c(separator, "separator");
        Intrinsics.m3923c(prefix, "prefix");
        Intrinsics.m3923c(postfix, "postfix");
        Intrinsics.m3923c(truncated, "truncated");
        buffer.append(prefix);
        int i2 = 0;
        for (T t : joinTo) {
            i2++;
            if (i2 > 1) {
                buffer.append(separator);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            Appendable.m3715a(buffer, t, function1);
        }
        if (i >= 0 && i2 > i) {
            buffer.append(truncated);
        }
        buffer.append(postfix);
        return buffer;
    }

    @NotNull
    /* renamed from: e */
    public static final <T> HashSet<T> m4187e(@NotNull Iterable<? extends T> toHashSet) {
        Intrinsics.m3923c(toHashSet, "$this$toHashSet");
        HashSet<T> hashSet = new HashSet<>(MapsJVM.m4160a(CollectionsKt__IterablesKt.m4204a(toHashSet, 12)));
        m4191a(toHashSet, hashSet);
        return hashSet;
    }

    @NotNull
    /* renamed from: f */
    public static final <T> List<T> m4184f(@NotNull Iterable<? extends T> toList) {
        Intrinsics.m3923c(toList, "$this$toList");
        if (!(toList instanceof Collection)) {
            return CollectionsKt__CollectionsKt.m4208b(m4182g(toList));
        }
        Collection collection = (Collection) toList;
        int size = collection.size();
        if (size == 0) {
            return CollectionsKt__CollectionsKt.m4213a();
        }
        if (size != 1) {
            return m4189c(collection);
        }
        return CollectionsJVM.m4215a(toList instanceof List ? ((List) toList).get(0) : toList.iterator().next());
    }

    @NotNull
    /* renamed from: g */
    public static final <T> List<T> m4182g(@NotNull Iterable<? extends T> toMutableList) {
        Intrinsics.m3923c(toMutableList, "$this$toMutableList");
        if (toMutableList instanceof Collection) {
            return m4189c((Collection) toMutableList);
        }
        ArrayList arrayList = new ArrayList();
        m4191a(toMutableList, arrayList);
        return arrayList;
    }

    /* renamed from: a */
    public static /* synthetic */ String m4192a(Iterable iterable, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = "";
        CharSequence charSequence6 = (i2 & 2) != 0 ? charSequence5 : charSequence2;
        if ((i2 & 4) == 0) {
            charSequence5 = charSequence3;
        }
        int i3 = (i2 & 8) != 0 ? -1 : i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence7 = charSequence4;
        if ((i2 & 32) != 0) {
            function1 = null;
        }
        return m4193a(iterable, charSequence, charSequence6, charSequence5, i3, charSequence7, function1);
    }

    @NotNull
    /* renamed from: a */
    public static final <T> String m4193a(@NotNull Iterable<? extends T> joinToString, @NotNull CharSequence separator, @NotNull CharSequence prefix, @NotNull CharSequence postfix, int i, @NotNull CharSequence truncated, @Nullable Function1<? super T, ? extends CharSequence> function1) {
        Intrinsics.m3923c(joinToString, "$this$joinToString");
        Intrinsics.m3923c(separator, "separator");
        Intrinsics.m3923c(prefix, "prefix");
        Intrinsics.m3923c(postfix, "postfix");
        Intrinsics.m3923c(truncated, "truncated");
        StringBuilder sb = new StringBuilder();
        m4194a(joinToString, sb, separator, prefix, postfix, i, truncated, function1);
        String sb2 = sb.toString();
        Intrinsics.m3926b(sb2, "joinTo(StringBuilder(), …ed, transform).toString()");
        return sb2;
    }
}
