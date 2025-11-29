package kotlin.text;

import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges._Ranges;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.text.StringsKt__StringsJVMKt */
/* loaded from: classes.dex */
public class StringsJVM extends StringNumberConversions {
    /* renamed from: a */
    public static /* synthetic */ String m3707a(String str, String str2, String str3, boolean z, int i, Object obj) {
        if ((i & 4) != 0) {
            z = false;
        }
        return m3708a(str, str2, str3, z);
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m3703b(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m3704b(str, str2, z);
    }

    @NotNull
    /* renamed from: a */
    public static final String m3708a(@NotNull String replace, @NotNull String oldValue, @NotNull String newValue, boolean z) {
        Intrinsics.m3923c(replace, "$this$replace");
        Intrinsics.m3923c(oldValue, "oldValue");
        Intrinsics.m3923c(newValue, "newValue");
        int i = 0;
        int a = StringsKt__StringsKt.m3695a(replace, oldValue, 0, z);
        if (a < 0) {
            return replace;
        }
        int length = oldValue.length();
        int a2 = _Ranges.m3845a(length, 1);
        int length2 = (replace.length() - length) + newValue.length();
        if (length2 >= 0) {
            StringBuilder sb = new StringBuilder(length2);
            do {
                sb.append((CharSequence) replace, i, a);
                sb.append(newValue);
                i = a + length;
                if (a >= replace.length()) {
                    break;
                }
                a = StringsKt__StringsKt.m3695a(replace, oldValue, a + a2, z);
            } while (a > 0);
            sb.append((CharSequence) replace, i, replace.length());
            String sb2 = sb.toString();
            Intrinsics.m3926b(sb2, "stringBuilder.append(this, i, length).toString()");
            return sb2;
        }
        throw new OutOfMemoryError();
    }

    /* renamed from: b */
    public static final boolean m3704b(@NotNull String startsWith, @NotNull String prefix, boolean z) {
        Intrinsics.m3923c(startsWith, "$this$startsWith");
        Intrinsics.m3923c(prefix, "prefix");
        if (!z) {
            return startsWith.startsWith(prefix);
        }
        return m3709a(startsWith, 0, prefix, 0, prefix.length(), z);
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m3705a(String str, String str2, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return m3706a(str, str2, z);
    }

    /* renamed from: a */
    public static final boolean m3706a(@NotNull String endsWith, @NotNull String suffix, boolean z) {
        Intrinsics.m3923c(endsWith, "$this$endsWith");
        Intrinsics.m3923c(suffix, "suffix");
        if (!z) {
            return endsWith.endsWith(suffix);
        }
        return m3709a(endsWith, endsWith.length() - suffix.length(), suffix, 0, suffix.length(), true);
    }

    /* renamed from: a */
    public static final boolean m3711a(@NotNull CharSequence isBlank) {
        boolean z;
        Intrinsics.m3923c(isBlank, "$this$isBlank");
        if (isBlank.length() != 0) {
            IntRange b = StringsKt__StringsKt.m3681b(isBlank);
            if (!(b instanceof Collection) || !((Collection) b).isEmpty()) {
                Iterator<Integer> it = b.iterator();
                while (it.hasNext()) {
                    if (!CharJVM.m3740a(isBlank.charAt(((IntIterator) it).nextInt()))) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
            if (!z) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: a */
    public static final boolean m3709a(@NotNull String regionMatches, int i, @NotNull String other, int i2, int i3, boolean z) {
        Intrinsics.m3923c(regionMatches, "$this$regionMatches");
        Intrinsics.m3923c(other, "other");
        if (!z) {
            return regionMatches.regionMatches(i, other, i2, i3);
        }
        return regionMatches.regionMatches(z, i, other, i2, i3);
    }

    @NotNull
    /* renamed from: a */
    public static final String m3710a(@NotNull CharSequence repeat, int i) {
        Intrinsics.m3923c(repeat, "$this$repeat");
        int i2 = 1;
        if (!(i >= 0)) {
            throw new IllegalArgumentException(("Count 'n' must be non-negative, but was " + i + '.').toString());
        } else if (i == 0) {
            return "";
        } else {
            if (i == 1) {
                return repeat.toString();
            }
            int length = repeat.length();
            if (length == 0) {
                return "";
            }
            if (length != 1) {
                StringBuilder sb = new StringBuilder(repeat.length() * i);
                if (1 <= i) {
                    while (true) {
                        sb.append(repeat);
                        if (i2 == i) {
                            break;
                        }
                        i2++;
                    }
                }
                String sb2 = sb.toString();
                Intrinsics.m3926b(sb2, "sb.toString()");
                return sb2;
            }
            char charAt = repeat.charAt(0);
            char[] cArr = new char[i];
            for (int i3 = 0; i3 < i; i3++) {
                cArr[i3] = charAt;
            }
            return new String(cArr);
        }
    }
}
