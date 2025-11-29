package kotlinx.coroutines.internal;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SystemProps.common.kt */
@Metadata(m3938bv = {1, 0, 3}, m3937d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\u001a\u0018\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0001H\u0000\u001a,\u0010\u0000\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005H\u0000\u001a,\u0010\u0000\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\b2\b\b\u0002\u0010\u0006\u001a\u00020\b2\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0000¨\u0006\t"}, m3936d2 = {"systemProp", "", "propertyName", "", "defaultValue", "", "minValue", "maxValue", "", "kotlinx-coroutines-core"}, m3935k = 5, m3934mv = {1, 1, 15}, m3931xs = "kotlinx/coroutines/internal/SystemPropsKt")
/* renamed from: kotlinx.coroutines.internal.af */
/* loaded from: classes2.dex */
public final /* synthetic */ class C6333af {
    /* renamed from: a */
    public static final boolean m2422a(@NotNull String propertyName, boolean z) {
        Intrinsics.checkParameterIsNotNull(propertyName, "propertyName");
        String a = C6332ad.m2434a(propertyName);
        return a != null ? Boolean.parseBoolean(a) : z;
    }

    /* renamed from: a */
    public static /* synthetic */ int m2425a(String str, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 4) != 0) {
            i2 = 1;
        }
        if ((i4 & 8) != 0) {
            i3 = Integer.MAX_VALUE;
        }
        return C6332ad.m2433a(str, i, i2, i3);
    }

    /* renamed from: a */
    public static final int m2426a(@NotNull String propertyName, int i, int i2, int i3) {
        Intrinsics.checkParameterIsNotNull(propertyName, "propertyName");
        return (int) C6332ad.m2431a(propertyName, i, i2, i3);
    }

    /* renamed from: a */
    public static /* synthetic */ long m2423a(String str, long j, long j2, long j3, int i, Object obj) {
        return C6332ad.m2431a(str, j, (i & 4) != 0 ? 1L : j2, (i & 8) != 0 ? Long.MAX_VALUE : j3);
    }

    /* renamed from: a */
    public static final long m2424a(@NotNull String propertyName, long j, long j2, long j3) {
        Intrinsics.checkParameterIsNotNull(propertyName, "propertyName");
        String a = C6332ad.m2434a(propertyName);
        if (a == null) {
            return j;
        }
        Long longOrNull = StringsKt.toLongOrNull(a);
        if (longOrNull != null) {
            long longValue = longOrNull.longValue();
            if (j2 <= longValue && j3 >= longValue) {
                return longValue;
            }
            throw new IllegalStateException(("System property '" + propertyName + "' should be in range " + j2 + ".." + j3 + ", but is '" + longValue + '\'').toString());
        }
        throw new IllegalStateException(("System property '" + propertyName + "' has unrecognized value '" + a + '\'').toString());
    }
}
