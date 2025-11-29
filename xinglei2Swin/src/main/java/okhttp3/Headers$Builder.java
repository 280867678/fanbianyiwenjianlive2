package okhttp3;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Headers.Companion;
import okhttp3.internal.http.DatesKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\b\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005J\u0018\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0016\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rJ\u0016\u0010\b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u001d\u0010\u0011\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u0016\u0010\u0013\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005J\u0006\u0010\u0014\u001a\u00020\u0010J\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00052\u0006\u0010\n\u001a\u00020\u0005H\u0002J\u000e\u0010\u0016\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0005J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\rH\u0002J\u0019\u0010\u0017\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u0005H\u0002R\u001a\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0018"}, d2 = {"Lokhttp3/Headers$Builder;", "", "()V", "namesAndValues", "", "", "getNamesAndValues$okhttp", "()Ljava/util/List;", "add", "line", "name", "value", "Ljava/time/Instant;", "Ljava/util/Date;", "addAll", "headers", "Lokhttp3/Headers;", "addLenient", "addLenient$okhttp", "addUnsafeNonAscii", "build", "get", "removeAll", "set", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Headers$Builder {
    @NotNull
    private final List<String> namesAndValues = new ArrayList(20);

    @NotNull
    public final List<String> getNamesAndValues$okhttp() {
        return this.namesAndValues;
    }

    @NotNull
    public final Headers$Builder addLenient$okhttp(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "line");
        int indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ':', 1, false, 4, null);
        String str2 = "(this as java.lang.String).substring(startIndex)";
        if (indexOf$default != -1) {
            String substring = str.substring(0, indexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            str = str.substring(indexOf$default + 1);
            Intrinsics.checkExpressionValueIsNotNull(str, str2);
            addLenient$okhttp(substring, str);
        } else {
            String str3 = "";
            if (str.charAt(0) == ':') {
                str = str.substring(1);
                Intrinsics.checkExpressionValueIsNotNull(str, str2);
                addLenient$okhttp(str3, str);
            } else {
                addLenient$okhttp(str3, str);
            }
        }
        return this;
    }

    @NotNull
    public final Headers$Builder add(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "line");
        int indexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, ':', 0, false, 6, null);
        if ((indexOf$default != -1 ? 1 : null) != null) {
            CharSequence substring = str.substring(0, indexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            if (substring != null) {
                String obj = StringsKt__StringsKt.trim(substring).toString();
                str = str.substring(indexOf$default + 1);
                Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.String).substring(startIndex)");
                add(obj, str);
                return this;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unexpected header: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString().toString());
    }

    @NotNull
    public final Headers$Builder add(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        Companion.access$checkName(Headers.Companion, str);
        Companion.access$checkValue(Headers.Companion, str2, str);
        addLenient$okhttp(str, str2);
        return this;
    }

    @NotNull
    public final Headers$Builder addUnsafeNonAscii(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        Companion.access$checkName(Headers.Companion, str);
        addLenient$okhttp(str, str2);
        return this;
    }

    @NotNull
    public final Headers$Builder addAll(@NotNull Headers headers) {
        Intrinsics.checkParameterIsNotNull(headers, "headers");
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            addLenient$okhttp(headers.name(i), headers.value(i));
        }
        return this;
    }

    @NotNull
    public final Headers$Builder add(@NotNull String str, @NotNull Date date) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(date, "value");
        add(str, DatesKt.toHttpDateString(date));
        return this;
    }

    @NotNull
    @IgnoreJRERequirement
    public final Headers$Builder add(@NotNull String str, @NotNull Instant instant) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(instant, "value");
        add(str, new Date(instant.toEpochMilli()));
        return this;
    }

    @NotNull
    public final Headers$Builder set(@NotNull String str, @NotNull Date date) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(date, "value");
        set(str, DatesKt.toHttpDateString(date));
        return this;
    }

    @NotNull
    @IgnoreJRERequirement
    public final Headers$Builder set(@NotNull String str, @NotNull Instant instant) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(instant, "value");
        return set(str, new Date(instant.toEpochMilli()));
    }

    @NotNull
    public final Headers$Builder addLenient$okhttp(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        this.namesAndValues.add(str);
        this.namesAndValues.add(StringsKt__StringsKt.trim((CharSequence) str2).toString());
        return this;
    }

    @NotNull
    public final Headers$Builder removeAll(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        int i = 0;
        while (i < this.namesAndValues.size()) {
            if (StringsKt__StringsJVMKt.equals(str, (String) this.namesAndValues.get(i), true)) {
                this.namesAndValues.remove(i);
                this.namesAndValues.remove(i);
                i -= 2;
            }
            i += 2;
        }
        return this;
    }

    @NotNull
    public final Headers$Builder set(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        Companion.access$checkName(Headers.Companion, str);
        Companion.access$checkValue(Headers.Companion, str2, str);
        removeAll(str);
        addLenient$okhttp(str, str2);
        return this;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    public final java.lang.String get(@org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
        r5 = this;
        r0 = "name";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0);
        r0 = r5.namesAndValues;
        r0 = r0.size();
        r1 = 2;
        r0 = r0 - r1;
        r2 = 0;
        r0 = kotlin.ranges.RangesKt___RangesKt.downTo(r0, r2);
        r0 = kotlin.ranges.RangesKt___RangesKt.step(r0, r1);
        r1 = r0.getFirst();
        r2 = r0.getLast();
        r0 = r0.getStep();
        if (r0 < 0) goto L_0x0027;
    L_0x0024:
        if (r1 > r2) goto L_0x0046;
    L_0x0026:
        goto L_0x0029;
    L_0x0027:
        if (r1 < r2) goto L_0x0046;
    L_0x0029:
        r3 = r5.namesAndValues;
        r3 = r3.get(r1);
        r3 = (java.lang.String) r3;
        r4 = 1;
        r3 = kotlin.text.StringsKt__StringsJVMKt.equals(r6, r3, r4);
        if (r3 == 0) goto L_0x0042;
    L_0x0038:
        r6 = r5.namesAndValues;
        r1 = r1 + r4;
        r6 = r6.get(r1);
        r6 = (java.lang.String) r6;
        return r6;
    L_0x0042:
        if (r1 == r2) goto L_0x0046;
    L_0x0044:
        r1 = r1 + r0;
        goto L_0x0029;
    L_0x0046:
        r6 = 0;
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Headers$Builder.get(java.lang.String):java.lang.String");
    }

    @NotNull
    public final Headers build() {
        Object[] toArray = this.namesAndValues.toArray(new String[0]);
        if (toArray != null) {
            return new Headers((String[]) toArray, null);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }
}
