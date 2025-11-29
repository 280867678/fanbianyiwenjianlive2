package kotlinx.coroutines.internal;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: SystemProps.kt */
/* loaded from: classes2.dex */
final /* synthetic */ class d0 {

    /* renamed from: a  reason: collision with root package name */
    private static final int f10162a = Runtime.getRuntime().availableProcessors();

    public static final int a() {
        return f10162a;
    }

    @Nullable
    public static final String a(@NotNull String propertyName) {
        Intrinsics.checkParameterIsNotNull(propertyName, "propertyName");
        try {
            return System.getProperty(propertyName);
        } catch (SecurityException unused) {
            return null;
        }
    }
}
