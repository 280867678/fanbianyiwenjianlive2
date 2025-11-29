package kotlin.text;

import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringBuilderJVM.kt */
/* loaded from: classes.dex */
public final class SystemProperties {
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: a */
    public static final String f40960a;
    @NotNull

    /* renamed from: b */
    public static final SystemProperties f40961b = new SystemProperties();

    static {
        String property = System.getProperty("line.separator");
        Intrinsics.m3934a((Object) property);
        f40960a = property;
    }
}
