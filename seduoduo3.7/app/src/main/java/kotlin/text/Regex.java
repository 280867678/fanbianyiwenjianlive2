package kotlin.text;

import java.io.Serializable;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.PublishedApi;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: Regex.kt */
/* loaded from: classes.dex */
public final class Regex implements Serializable {
    @NotNull

    /* renamed from: a */
    public static final Companion f40927a = new Companion(null);

    /* renamed from: b */
    public final Pattern f40928b;

    /* compiled from: Regex.kt */
    /* loaded from: classes.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: Regex.kt */
    /* loaded from: classes.dex */
    private static final class Serialized implements Serializable {
        @NotNull

        /* renamed from: a */
        public static final Companion f40929a = new Companion(null);

        /* compiled from: Regex.kt */
        /* loaded from: classes.dex */
        public static final class Companion {
            public Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }
    }

    @PublishedApi
    public Regex(@NotNull Pattern nativePattern) {
        Intrinsics.m3923c(nativePattern, "nativePattern");
        this.f40928b = nativePattern;
    }

    @Nullable
    /* renamed from: a */
    public final MatchResult m3724a(@NotNull CharSequence input, int i) {
        MatchResult b;
        Intrinsics.m3923c(input, "input");
        Matcher matcher = this.f40928b.matcher(input);
        Intrinsics.m3926b(matcher, "nativePattern.matcher(input)");
        b = RegexKt.m3718b(matcher, i, input);
        return b;
    }

    @NotNull
    public String toString() {
        String pattern = this.f40928b.toString();
        Intrinsics.m3926b(pattern, "nativePattern.toString()");
        return pattern;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public Regex(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /*
            r1 = this;
            java.lang.String r0 = "pattern"
            kotlin.jvm.internal.Intrinsics.m3923c(r2, r0)
            java.util.regex.Pattern r2 = java.util.regex.Pattern.compile(r2)
            java.lang.String r0 = "Pattern.compile(pattern)"
            kotlin.jvm.internal.Intrinsics.m3926b(r2, r0)
            r1.<init>(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.text.Regex.<init>(java.lang.String):void");
    }
}
