package kotlin.math;

import kotlin.jvm.JvmPlatformAnnotations;
import org.jetbrains.annotations.NotNull;

/* renamed from: kotlin.math.Constants */
/* loaded from: classes.dex */
public final class MathJVM {
    @JvmPlatformAnnotations

    /* renamed from: e */
    public static final double f40601e;
    @JvmPlatformAnnotations

    /* renamed from: f */
    public static final double f40602f;
    @NotNull

    /* renamed from: g */
    public static final MathJVM f40603g = new MathJVM();
    @JvmPlatformAnnotations

    /* renamed from: a */
    public static final double f40597a = Math.log(2.0d);
    @JvmPlatformAnnotations

    /* renamed from: b */
    public static final double f40598b = Math.ulp(1.0d);
    @JvmPlatformAnnotations

    /* renamed from: c */
    public static final double f40599c = Math.sqrt(f40598b);
    @JvmPlatformAnnotations

    /* renamed from: d */
    public static final double f40600d = Math.sqrt(f40599c);

    static {
        double d = 1;
        f40601e = d / f40599c;
        f40602f = d / f40600d;
    }
}
