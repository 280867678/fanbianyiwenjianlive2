package kotlin.coroutines.jvm.internal;

import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: DebugMetadata.kt */
/* loaded from: classes.dex */
public final class DebugMetadataKt {
    /* renamed from: a */
    public static final DebugMetadata m4002a(BaseContinuationImpl baseContinuationImpl) {
        return (DebugMetadata) baseContinuationImpl.getClass().getAnnotation(DebugMetadata.class);
    }

    /* renamed from: b */
    public static final int m4001b(BaseContinuationImpl baseContinuationImpl) {
        try {
            Field field = baseContinuationImpl.getClass().getDeclaredField("label");
            Intrinsics.m3926b(field, "field");
            field.setAccessible(true);
            Object obj = field.get(baseContinuationImpl);
            if (!(obj instanceof Integer)) {
                obj = null;
            }
            Integer num = (Integer) obj;
            return (num != null ? num.intValue() : 0) - 1;
        } catch (Exception unused) {
            return -1;
        }
    }

    @Nullable
    /* renamed from: c */
    public static final StackTraceElement m4000c(@NotNull BaseContinuationImpl getStackTraceElementImpl) {
        String str;
        Intrinsics.m3923c(getStackTraceElementImpl, "$this$getStackTraceElementImpl");
        DebugMetadata a = m4002a(getStackTraceElementImpl);
        if (a == null) {
            return null;
        }
        m4003a(1, a.m4004v());
        int b = m4001b(getStackTraceElementImpl);
        int i = b < 0 ? -1 : a.m4006l()[b];
        String b2 = ModuleNameRetriever.f40457c.m3995b(getStackTraceElementImpl);
        if (b2 == null) {
            str = a.m4008c();
        } else {
            str = b2 + '/' + a.m4008c();
        }
        return new StackTraceElement(str, a.m4005m(), a.m4007f(), i);
    }

    /* renamed from: a */
    public static final void m4003a(int i, int i2) {
        if (i2 > i) {
            throw new IllegalStateException(("Debug metadata version mismatch. Expected: " + i + ", got " + i2 + ". Please update the Kotlin standard library.").toString());
        }
    }
}
