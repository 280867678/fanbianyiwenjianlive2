package okhttp3;

import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import java.nio.charset.Charset;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0002\u0010\bJ\u001b\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u0007H\u0007¢\u0006\u0002\b\u000eJ\r\u0010\n\u001a\u00020\u000bH\u0007¢\u0006\u0002\b\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\u000f\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b\u0015J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0016J\b\u0010\u0017\u001a\u00020\u0003H\u0016J\u000e\u0010\u0018\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bR!\u0010\u0006\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0012\u0004\u0012\u00020\u00030\u00078G¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\tR\u0011\u0010\n\u001a\u00020\u000b8G¢\u0006\u0006\u001a\u0004\b\n\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u0004\u0010\rR\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\r¨\u0006\u0019"}, d2 = {"Lokhttp3/Challenge;", "", "scheme", "", "realm", "(Ljava/lang/String;Ljava/lang/String;)V", "authParams", "", "(Ljava/lang/String;Ljava/util/Map;)V", "()Ljava/util/Map;", "charset", "Ljava/nio/charset/Charset;", "()Ljava/nio/charset/Charset;", "()Ljava/lang/String;", "-deprecated_authParams", "-deprecated_charset", "equals", "", "other", "hashCode", "", "-deprecated_realm", "-deprecated_scheme", "toString", "withCharset", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Challenge {
    @NotNull
    private final Map<String, String> authParams;
    @NotNull
    private final String scheme;

    public Challenge(@NotNull String str, @NotNull Map<String, String> map) {
        Intrinsics.checkParameterIsNotNull(str, XEditor.ATTR_SCHEME);
        Intrinsics.checkParameterIsNotNull(map, "authParams");
        this.scheme = str;
        str = new LinkedHashMap();
        map = map.entrySet().iterator();
        while (map.hasNext()) {
            Object toLowerCase;
            Entry entry = (Entry) map.next();
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (str2 != null) {
                Locale locale = Locale.US;
                Intrinsics.checkExpressionValueIsNotNull(locale, "US");
                if (str2 != null) {
                    toLowerCase = str2.toLowerCase(locale);
                    Intrinsics.checkExpressionValueIsNotNull(toLowerCase, "(this as java.lang.String).toLowerCase(locale)");
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
            toLowerCase = null;
            str.put(toLowerCase, str3);
        }
        str = Collections.unmodifiableMap(str);
        Intrinsics.checkExpressionValueIsNotNull(str, "unmodifiableMap<String?, String>(newAuthParams)");
        this.authParams = str;
    }

    @NotNull
    @JvmName(name = "scheme")
    public final String scheme() {
        return this.scheme;
    }

    @NotNull
    @JvmName(name = "authParams")
    public final Map<String, String> authParams() {
        return this.authParams;
    }

    @Nullable
    @JvmName(name = "realm")
    public final String realm() {
        return (String) this.authParams.get("realm");
    }

    @org.jetbrains.annotations.NotNull
    @kotlin.jvm.JvmName(name = "charset")
    public final java.nio.charset.Charset charset() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = r2.authParams;
        r1 = "charset";
        r0 = r0.get(r1);
        r0 = (java.lang.String) r0;
        if (r0 == 0) goto L_0x0016;
    L_0x000c:
        r0 = java.nio.charset.Charset.forName(r0);	 Catch:{ Exception -> 0x0016 }
        r1 = "Charset.forName(charset)";	 Catch:{ Exception -> 0x0016 }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1);	 Catch:{ Exception -> 0x0016 }
        return r0;
    L_0x0016:
        r0 = java.nio.charset.StandardCharsets.ISO_8859_1;
        r1 = "ISO_8859_1";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.Challenge.charset():java.nio.charset.Charset");
    }

    public Challenge(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, XEditor.ATTR_SCHEME);
        String str3 = "realm";
        Intrinsics.checkParameterIsNotNull(str2, str3);
        Map singletonMap = Collections.singletonMap(str3, str2);
        Intrinsics.checkExpressionValueIsNotNull(singletonMap, "singletonMap(\"realm\", realm)");
        this(str, singletonMap);
    }

    @NotNull
    public final Challenge withCharset(@NotNull Charset charset) {
        String str = "charset";
        Intrinsics.checkParameterIsNotNull(charset, str);
        Map toMutableMap = MapsKt.toMutableMap(this.authParams);
        charset = charset.name();
        Intrinsics.checkExpressionValueIsNotNull(charset, "charset.name()");
        toMutableMap.put(str, charset);
        return new Challenge(this.scheme, toMutableMap);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "scheme", imports = {}))
    @JvmName(name = "-deprecated_scheme")
    public final String -deprecated_scheme() {
        return this.scheme;
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "authParams", imports = {}))
    @JvmName(name = "-deprecated_authParams")
    public final Map<String, String> -deprecated_authParams() {
        return this.authParams;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "realm", imports = {}))
    @Nullable
    @JvmName(name = "-deprecated_realm")
    public final String -deprecated_realm() {
        return realm();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "charset", imports = {}))
    @JvmName(name = "-deprecated_charset")
    public final Charset -deprecated_charset() {
        return charset();
    }

    public boolean equals(@Nullable Object obj) {
        if (obj instanceof Challenge) {
            Challenge challenge = (Challenge) obj;
            if (Intrinsics.areEqual(challenge.scheme, this.scheme) && Intrinsics.areEqual(challenge.authParams, this.authParams) != null) {
                return true;
            }
        }
        return null;
    }

    public int hashCode() {
        return ((899 + this.scheme.hashCode()) * 31) + this.authParams.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.scheme);
        stringBuilder.append(" authParams=");
        stringBuilder.append(this.authParams);
        return stringBuilder.toString();
    }
}
