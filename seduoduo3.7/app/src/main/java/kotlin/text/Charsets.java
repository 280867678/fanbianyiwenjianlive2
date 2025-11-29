package kotlin.text;

import java.nio.charset.Charset;
import kotlin.jvm.JvmPlatformAnnotations;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Charsets.kt */
/* loaded from: classes.dex */
public final class Charsets {
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: a */
    public static final Charset f40906a;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: b */
    public static final Charset f40907b;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: c */
    public static final Charset f40908c;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: d */
    public static final Charset f40909d;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: e */
    public static final Charset f40910e;
    @JvmPlatformAnnotations
    @NotNull

    /* renamed from: f */
    public static final Charset f40911f;
    @NotNull

    /* renamed from: g */
    public static final Charsets f40912g = new Charsets();

    static {
        Charset forName = Charset.forName("UTF-8");
        Intrinsics.m3926b(forName, "Charset.forName(\"UTF-8\")");
        f40906a = forName;
        Charset forName2 = Charset.forName("UTF-16");
        Intrinsics.m3926b(forName2, "Charset.forName(\"UTF-16\")");
        f40907b = forName2;
        Charset forName3 = Charset.forName("UTF-16BE");
        Intrinsics.m3926b(forName3, "Charset.forName(\"UTF-16BE\")");
        f40908c = forName3;
        Charset forName4 = Charset.forName("UTF-16LE");
        Intrinsics.m3926b(forName4, "Charset.forName(\"UTF-16LE\")");
        f40909d = forName4;
        Charset forName5 = Charset.forName("US-ASCII");
        Intrinsics.m3926b(forName5, "Charset.forName(\"US-ASCII\")");
        f40910e = forName5;
        Charset forName6 = Charset.forName("ISO-8859-1");
        Intrinsics.m3926b(forName6, "Charset.forName(\"ISO-8859-1\")");
        f40911f = forName6;
    }
}
