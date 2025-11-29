package okhttp3;

import com.seven.movie.common.utils.IOUtils;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ReplaceWith;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.text.StringsKt;
import okhttp3.internal.Util;
import okhttp3.internal.http.DatesKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010(\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 '2\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0001:\u0002&'B\u0015\b\u0002\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000b\u001a\u00020\fJ\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0002J\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0012\u001a\u00020\u0003H\u0002J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u0003J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0012\u001a\u00020\u0003H\u0007J\b\u0010\u0017\u001a\u00020\tH\u0016J\u001b\u0010\u0018\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00020\u0019H\u0002J\u000e\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\tJ\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00030\u001cJ\u0006\u0010\u001d\u001a\u00020\u001eJ\r\u0010\b\u001a\u00020\tH\u0007¢\u0006\u0002\b\u001fJ\u0018\u0010 \u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\"0!J\b\u0010#\u001a\u00020\u0003H\u0016J\u000e\u0010$\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\tJ\u0014\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\"2\u0006\u0010\u0012\u001a\u00020\u0003R\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005X\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u0011\u0010\b\u001a\u00020\t8G¢\u0006\u0006\u001a\u0004\b\b\u0010\n¨\u0006("}, d2 = {"Lokhttp3/Headers;", "", "Lkotlin/Pair;", "", "namesAndValues", "", "([Ljava/lang/String;)V", "[Ljava/lang/String;", "size", "", "()I", "byteCount", "", "equals", "", "other", "", "get", "name", "getDate", "Ljava/util/Date;", "getInstant", "Ljava/time/Instant;", "hashCode", "iterator", "", "index", "names", "", "newBuilder", "Lokhttp3/Headers$Builder;", "-deprecated_size", "toMultimap", "", "", "toString", "value", "values", "Builder", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Headers implements Iterable<Pair<? extends String, ? extends String>>, KMappedMarker {
    public static final Companion Companion = new Companion();
    private final String[] namesAndValues;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0018\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J%\u0010\t\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¢\u0006\u0002\u0010\fJ#\u0010\r\u001a\u00020\u000e2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000b\"\u00020\u0006H\u0007¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00060\u000b\"\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0010J!\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0002\b\u0011J\u001d\u0010\u0014\u001a\u00020\u000e*\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0002\b\u000f¨\u0006\u0015"}, d2 = {"Lokhttp3/Headers$Companion;", "", "()V", "checkName", "", "name", "", "checkValue", "value", "get", "namesAndValues", "", "([Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "headersOf", "Lokhttp3/Headers;", "of", "([Ljava/lang/String;)Lokhttp3/Headers;", "-deprecated_of", "headers", "", "toHeaders", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final java.lang.String get(java.lang.String[] r6, java.lang.String r7) {
            /*
            r5 = this;
            r0 = r6.length;
            r1 = 2;
            r0 = r0 - r1;
            r2 = 0;
            r0 = kotlin.ranges.RangesKt.downTo(r0, r2);
            r0 = kotlin.ranges.RangesKt.step(r0, r1);
            r1 = r0.getFirst();
            r2 = r0.getLast();
            r0 = r0.getStep();
            if (r0 < 0) goto L_0x001d;
        L_0x001a:
            if (r1 > r2) goto L_0x0030;
        L_0x001c:
            goto L_0x001f;
        L_0x001d:
            if (r1 < r2) goto L_0x0030;
        L_0x001f:
            r3 = r6[r1];
            r4 = 1;
            r3 = kotlin.text.StringsKt.equals(r7, r3, r4);
            if (r3 == 0) goto L_0x002c;
        L_0x0028:
            r1 = r1 + r4;
            r6 = r6[r1];
            return r6;
        L_0x002c:
            if (r1 == r2) goto L_0x0030;
        L_0x002e:
            r1 = r1 + r0;
            goto L_0x001f;
        L_0x0030:
            r6 = 0;
            return r6;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.Headers.Companion.get(java.lang.String[], java.lang.String):java.lang.String");
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        @kotlin.jvm.JvmStatic
        @org.jetbrains.annotations.NotNull
        @kotlin.jvm.JvmName(name = "of")
        public final okhttp3.Headers of(@org.jetbrains.annotations.NotNull java.lang.String... r7) {
            /*
            r6 = this;
            r0 = "namesAndValues";
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r0);
            r0 = r7.length;
            r1 = 2;
            r0 = r0 % r1;
            r2 = 1;
            r3 = 0;
            if (r0 != 0) goto L_0x000e;
        L_0x000c:
            r0 = 1;
            goto L_0x000f;
        L_0x000e:
            r0 = 0;
        L_0x000f:
            if (r0 == 0) goto L_0x0086;
        L_0x0011:
            r7 = r7.clone();
            if (r7 == 0) goto L_0x007e;
        L_0x0017:
            r7 = (java.lang.String[]) r7;
            r0 = r7.length;
            r4 = 0;
        L_0x001b:
            if (r4 >= r0) goto L_0x004b;
        L_0x001d:
            r5 = r7[r4];
            if (r5 == 0) goto L_0x0023;
        L_0x0021:
            r5 = 1;
            goto L_0x0024;
        L_0x0023:
            r5 = 0;
        L_0x0024:
            if (r5 == 0) goto L_0x003f;
        L_0x0026:
            r5 = r7[r4];
            if (r5 == 0) goto L_0x0037;
        L_0x002a:
            r5 = kotlin.text.StringsKt.trim(r5);
            r5 = r5.toString();
            r7[r4] = r5;
            r4 = r4 + 1;
            goto L_0x001b;
        L_0x0037:
            r7 = new kotlin.TypeCastException;
            r0 = "null cannot be cast to non-null type kotlin.CharSequence";
            r7.<init>(r0);
            throw r7;
        L_0x003f:
            r7 = new java.lang.IllegalArgumentException;
            r0 = "Headers cannot be null";
            r0 = r0.toString();
            r7.<init>(r0);
            throw r7;
        L_0x004b:
            r0 = r7.length;
            r0 = kotlin.ranges.RangesKt.until(r3, r0);
            r0 = kotlin.ranges.RangesKt.step(r0, r1);
            r1 = r0.getFirst();
            r2 = r0.getLast();
            r0 = r0.getStep();
            if (r0 < 0) goto L_0x0065;
        L_0x0062:
            if (r1 > r2) goto L_0x0077;
        L_0x0064:
            goto L_0x0067;
        L_0x0065:
            if (r1 < r2) goto L_0x0077;
        L_0x0067:
            r3 = r7[r1];
            r4 = r1 + 1;
            r4 = r7[r4];
            r6.checkName(r3);
            r6.checkValue(r4, r3);
            if (r1 == r2) goto L_0x0077;
        L_0x0075:
            r1 = r1 + r0;
            goto L_0x0067;
        L_0x0077:
            r0 = new okhttp3.Headers;
            r1 = 0;
            r0.<init>(r7);
            return r0;
        L_0x007e:
            r7 = new kotlin.TypeCastException;
            r0 = "null cannot be cast to non-null type kotlin.Array<kotlin.String>";
            r7.<init>(r0);
            throw r7;
        L_0x0086:
            r7 = new java.lang.IllegalArgumentException;
            r0 = "Expected alternating header names and values";
            r0 = r0.toString();
            r7.<init>(r0);
            goto L_0x0093;
        L_0x0092:
            throw r7;
        L_0x0093:
            goto L_0x0092;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.Headers.Companion.of(java.lang.String[]):okhttp3.Headers");
        }

        @NotNull
        @Deprecated(level = DeprecationLevel.ERROR, message = "function name changed", replaceWith = @ReplaceWith(expression = "headersOf(*namesAndValues)", imports = {}))
        @JvmName(name = "-deprecated_of")
        public final Headers -deprecated_of(@NotNull String... strArr) {
            Intrinsics.checkParameterIsNotNull(strArr, "namesAndValues");
            return of((String[]) Arrays.copyOf(strArr, strArr.length));
        }

        @JvmStatic
        @NotNull
        @JvmName(name = "of")
        public final Headers of(@NotNull Map<String, String> map) {
            Intrinsics.checkParameterIsNotNull(map, "$this$toHeaders");
            String[] strArr = new String[(map.size() * 2)];
            map = map.entrySet().iterator();
            int i = 0;
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                String str3 = "null cannot be cast to non-null type kotlin.CharSequence";
                if (str != null) {
                    str = StringsKt.trim(str).toString();
                    if (str2 != null) {
                        str2 = StringsKt.trim(str2).toString();
                        checkName(str);
                        checkValue(str2, str);
                        strArr[i] = str;
                        strArr[i + 1] = str2;
                        i += 2;
                    } else {
                        throw new TypeCastException(str3);
                    }
                }
                throw new TypeCastException(str3);
            }
            return new Headers(strArr);
        }

        @NotNull
        @Deprecated(level = DeprecationLevel.ERROR, message = "function moved to extension", replaceWith = @ReplaceWith(expression = "headers.toHeaders()", imports = {}))
        @JvmName(name = "-deprecated_of")
        public final Headers -deprecated_of(@NotNull Map<String, String> map) {
            Intrinsics.checkParameterIsNotNull(map, "headers");
            return of((Map) map);
        }

        private final void checkName(String str) {
            if ((str.length() > 0 ? 1 : null) != null) {
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    Object obj;
                    char charAt = str.charAt(i);
                    if ('!' <= charAt) {
                        if ('~' >= charAt) {
                            obj = 1;
                            if (obj == null) {
                            } else {
                                throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(charAt), Integer.valueOf(i), str}).toString());
                            }
                        }
                    }
                    obj = null;
                    if (obj == null) {
                        throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in header name: %s", new Object[]{Integer.valueOf(charAt), Integer.valueOf(i), str}).toString());
                    }
                }
                return;
            }
            throw new IllegalArgumentException("name is empty".toString());
        }

        private final void checkValue(String str, String str2) {
            int length = str.length();
            for (int i = 0; i < length; i++) {
                Object obj;
                char charAt = str.charAt(i);
                if (charAt != '\t') {
                    if (' ' <= charAt) {
                        if ('~' >= charAt) {
                        }
                    }
                    obj = null;
                    if (obj == null) {
                    } else {
                        throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in %s value: %s", new Object[]{Integer.valueOf(charAt), Integer.valueOf(i), str2, str}).toString());
                    }
                }
                obj = 1;
                if (obj == null) {
                    throw new IllegalArgumentException(Util.format("Unexpected char %#04x at %d in %s value: %s", new Object[]{Integer.valueOf(charAt), Integer.valueOf(i), str2, str}).toString());
                }
            }
        }
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "of")
    public static final Headers of(@NotNull Map<String, String> map) {
        return Companion.of((Map) map);
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "of")
    public static final Headers of(@NotNull String... strArr) {
        return Companion.of(strArr);
    }

    private Headers(String[] strArr) {
        this.namesAndValues = strArr;
    }

    @Nullable
    public final String get(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        return Companion.get(this.namesAndValues, str);
    }

    @Nullable
    public final Date getDate(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        str = get(str);
        return str != null ? DatesKt.toHttpDateOrNull(str) : null;
    }

    @Nullable
    @IgnoreJRERequirement
    public final Instant getInstant(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        str = getDate(str);
        return str != null ? str.toInstant() : null;
    }

    @JvmName(name = "size")
    public final int size() {
        return this.namesAndValues.length / 2;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = {}))
    @JvmName(name = "-deprecated_size")
    public final int -deprecated_size() {
        return size();
    }

    @NotNull
    public final String name(int i) {
        return this.namesAndValues[i * 2];
    }

    @NotNull
    public final String value(int i) {
        return this.namesAndValues[(i * 2) + 1];
    }

    @NotNull
    public final Set<String> names() {
        Set treeSet = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        int size = size();
        for (int i = 0; i < size; i++) {
            treeSet.add(name(i));
        }
        Set<String> unmodifiableSet = Collections.unmodifiableSet(treeSet);
        Intrinsics.checkExpressionValueIsNotNull(unmodifiableSet, "Collections.unmodifiableSet(result)");
        return unmodifiableSet;
    }

    @NotNull
    public final List<String> values(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        int size = size();
        List list = null;
        for (int i = 0; i < size; i++) {
            if (StringsKt.equals(str, name(i), true)) {
                if (list == null) {
                    list = new ArrayList(2);
                }
                list.add(value(i));
            }
        }
        if (list == null) {
            return CollectionsKt.emptyList();
        }
        str = Collections.unmodifiableList(list);
        Intrinsics.checkExpressionValueIsNotNull(str, "Collections.unmodifiableList(result)");
        return str;
    }

    public final long byteCount() {
        String[] strArr = this.namesAndValues;
        long length = (long) (strArr.length * 2);
        for (int i = 0; i < strArr.length; i++) {
            length += (long) this.namesAndValues[i].length();
        }
        return length;
    }

    @NotNull
    public Iterator<Pair<String, String>> iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = TuplesKt.to(name(i), value(i));
        }
        return ArrayIteratorKt.iterator(pairArr);
    }

    @NotNull
    public final Headers$Builder newBuilder() {
        Headers$Builder headers$Builder = new Headers$Builder();
        CollectionsKt.addAll(headers$Builder.getNamesAndValues$okhttp(), this.namesAndValues);
        return headers$Builder;
    }

    public boolean equals(@Nullable Object obj) {
        return (!(obj instanceof Headers) || Arrays.equals(this.namesAndValues, ((Headers) obj).namesAndValues) == null) ? null : true;
    }

    public int hashCode() {
        return Arrays.hashCode(this.namesAndValues);
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            stringBuilder.append(name(i));
            stringBuilder.append(": ");
            stringBuilder.append(value(i));
            stringBuilder.append(IOUtils.LINE_SEPARATOR_UNIX);
        }
        String stringBuilder2 = stringBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(stringBuilder2, "StringBuilder().apply(builderAction).toString()");
        return stringBuilder2;
    }

    @NotNull
    public final Map<String, List<String>> toMultimap() {
        Map<String, List<String>> treeMap = new TreeMap(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
        int size = size();
        int i = 0;
        while (i < size) {
            String name = name(i);
            Locale locale = Locale.US;
            Intrinsics.checkExpressionValueIsNotNull(locale, "Locale.US");
            if (name != null) {
                name = name.toLowerCase(locale);
                Intrinsics.checkExpressionValueIsNotNull(name, "(this as java.lang.String).toLowerCase(locale)");
                List list = (List) treeMap.get(name);
                if (list == null) {
                    list = new ArrayList(2);
                    treeMap.put(name, list);
                }
                list.add(value(i));
                i++;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return treeMap;
    }
}
