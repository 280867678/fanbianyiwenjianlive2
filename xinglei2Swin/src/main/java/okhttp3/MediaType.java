package okhttp3;

import java.nio.charset.Charset;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B)\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u0016\u0010\u0006\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tH\u0007J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001H\u0002J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\r\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0010J\b\u0010\u0011\u001a\u00020\u0003H\u0016J\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\u0012R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0005\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\b¨\u0006\u0014"}, d2 = {"Lokhttp3/MediaType;", "", "mediaType", "", "type", "subtype", "charset", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()Ljava/lang/String;", "Ljava/nio/charset/Charset;", "defaultValue", "equals", "", "other", "hashCode", "", "-deprecated_subtype", "toString", "-deprecated_type", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class MediaType {
    public static final Companion Companion = new Companion();
    private static final Pattern PARAMETER = Pattern.compile(";\\s*(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)=(?:([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)|\"([^\"]*)\"))?");
    private static final String QUOTED = "\"([^\"]*)\"";
    private static final String TOKEN = "([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)";
    private static final Pattern TYPE_SUBTYPE = Pattern.compile("([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)/([a-zA-Z0-9-!#$%&'*+.^_`{|}~]+)");
    private final String charset;
    private final String mediaType;
    @NotNull
    private final String subtype;
    @NotNull
    private final String type;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\rJ\u0017\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\u0007H\u0007¢\u0006\u0002\b\u000fJ\u0011\u0010\u0010\u001a\u00020\u000b*\u00020\u0007H\u0007¢\u0006\u0002\b\nJ\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u000b*\u00020\u0007H\u0007¢\u0006\u0002\b\u000eR\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lokhttp3/MediaType$Companion;", "", "()V", "PARAMETER", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "QUOTED", "", "TOKEN", "TYPE_SUBTYPE", "get", "Lokhttp3/MediaType;", "mediaType", "-deprecated_get", "parse", "-deprecated_parse", "toMediaType", "toMediaTypeOrNull", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        @NotNull
        @JvmName(name = "get")
        public final MediaType get(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "$this$toMediaType");
            Matcher matcher = MediaType.TYPE_SUBTYPE.matcher(str);
            if (matcher.lookingAt()) {
                String group = matcher.group(1);
                Intrinsics.checkExpressionValueIsNotNull(group, "typeSubtype.group(1)");
                Locale locale = Locale.US;
                String str2 = "Locale.US";
                Intrinsics.checkExpressionValueIsNotNull(locale, str2);
                String str3 = "null cannot be cast to non-null type java.lang.String";
                if (group != null) {
                    String toLowerCase = group.toLowerCase(locale);
                    group = "(this as java.lang.String).toLowerCase(locale)";
                    Intrinsics.checkExpressionValueIsNotNull(toLowerCase, group);
                    String group2 = matcher.group(2);
                    Intrinsics.checkExpressionValueIsNotNull(group2, "typeSubtype.group(2)");
                    Locale locale2 = Locale.US;
                    Intrinsics.checkExpressionValueIsNotNull(locale2, str2);
                    if (group2 != null) {
                        String toLowerCase2 = group2.toLowerCase(locale2);
                        Intrinsics.checkExpressionValueIsNotNull(toLowerCase2, group);
                        Matcher matcher2 = MediaType.PARAMETER.matcher(str);
                        int end = matcher.end();
                        String str4 = null;
                        while (end < str.length()) {
                            matcher2.region(end, str.length());
                            group2 = "\" for: \"";
                            String group3;
                            StringBuilder stringBuilder;
                            if (matcher2.lookingAt()) {
                                group3 = matcher2.group(1);
                                if (group3 != null) {
                                    if (StringsKt.equals(group3, "charset", true)) {
                                        group3 = matcher2.group(2);
                                        boolean z = false;
                                        if (group3 == null) {
                                            group3 = matcher2.group(3);
                                            Intrinsics.checkExpressionValueIsNotNull(group3, "parameter.group(3)");
                                        } else {
                                            String str5 = "'";
                                            if (StringsKt.startsWith$default(group3, str5, false, 2, null) && StringsKt.endsWith$default(group3, str5, false, 2, null) && group3.length() > 2) {
                                                group3 = group3.substring(1, group3.length() - 1);
                                                Intrinsics.checkExpressionValueIsNotNull(group3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                            }
                                        }
                                        if (str4 == null || StringsKt.equals(group3, str4, true)) {
                                            z = true;
                                        }
                                        if (z) {
                                            str4 = group3;
                                            end = matcher2.end();
                                        } else {
                                            stringBuilder = new StringBuilder();
                                            stringBuilder.append("Multiple charsets defined: \"");
                                            stringBuilder.append(str4);
                                            stringBuilder.append("\" and: \"");
                                            stringBuilder.append(group3);
                                            stringBuilder.append(group2);
                                            stringBuilder.append(str);
                                            stringBuilder.append(Typography.quote);
                                            throw new IllegalArgumentException(stringBuilder.toString().toString());
                                        }
                                    }
                                }
                                end = matcher2.end();
                            } else {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("Parameter is not formatted correctly: \"");
                                group3 = str.substring(end);
                                Intrinsics.checkExpressionValueIsNotNull(group3, "(this as java.lang.String).substring(startIndex)");
                                stringBuilder.append(group3);
                                stringBuilder.append(group2);
                                stringBuilder.append(str);
                                stringBuilder.append(Typography.quote);
                                throw new IllegalArgumentException(stringBuilder.toString().toString());
                            }
                        }
                        return new MediaType(str, toLowerCase, toLowerCase2, str4);
                    }
                    throw new TypeCastException(str3);
                }
                throw new TypeCastException(str3);
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("No subtype found for: \"");
            stringBuilder2.append(str);
            stringBuilder2.append(Typography.quote);
            throw new IllegalArgumentException(stringBuilder2.toString().toString());
        }

        @kotlin.jvm.JvmStatic
        @org.jetbrains.annotations.Nullable
        @kotlin.jvm.JvmName(name = "parse")
        public final okhttp3.MediaType parse(@org.jetbrains.annotations.NotNull java.lang.String r2) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r1 = this;
            r0 = "$this$toMediaTypeOrNull";
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);
            r2 = r1.get(r2);	 Catch:{ IllegalArgumentException -> 0x000a }
            goto L_0x000b;
        L_0x000a:
            r2 = 0;
        L_0x000b:
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.MediaType.Companion.parse(java.lang.String):okhttp3.MediaType");
        }

        @NotNull
        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "mediaType.toMediaType()", imports = {"okhttp3.MediaType.Companion.toMediaType"}))
        @JvmName(name = "-deprecated_get")
        public final MediaType -deprecated_get(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "mediaType");
            return get(str);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "mediaType.toMediaTypeOrNull()", imports = {"okhttp3.MediaType.Companion.toMediaTypeOrNull"}))
        @Nullable
        @JvmName(name = "-deprecated_parse")
        public final MediaType -deprecated_parse(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "mediaType");
            return parse(str);
        }
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "get")
    public static final MediaType get(@NotNull String str) {
        return Companion.get(str);
    }

    @JvmStatic
    @Nullable
    @JvmName(name = "parse")
    public static final MediaType parse(@NotNull String str) {
        return Companion.parse(str);
    }

    @Nullable
    @JvmOverloads
    public final Charset charset() {
        return charset$default(this, null, 1, null);
    }

    private MediaType(String str, String str2, String str3, String str4) {
        this.mediaType = str;
        this.type = str2;
        this.subtype = str3;
        this.charset = str4;
    }

    @NotNull
    @JvmName(name = "type")
    public final String type() {
        return this.type;
    }

    @NotNull
    @JvmName(name = "subtype")
    public final String subtype() {
        return this.subtype;
    }

    public static /* synthetic */ Charset charset$default(MediaType mediaType, Charset charset, int i, Object obj) {
        if ((i & 1) != 0) {
            charset = null;
        }
        return mediaType.charset(charset);
    }

    @org.jetbrains.annotations.Nullable
    @kotlin.jvm.JvmOverloads
    public final java.nio.charset.Charset charset(@org.jetbrains.annotations.Nullable java.nio.charset.Charset r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r0 = r1.charset;	 Catch:{ IllegalArgumentException -> 0x000a }
        if (r0 == 0) goto L_0x000a;	 Catch:{ IllegalArgumentException -> 0x000a }
    L_0x0004:
        r0 = r1.charset;	 Catch:{ IllegalArgumentException -> 0x000a }
        r2 = java.nio.charset.Charset.forName(r0);	 Catch:{ IllegalArgumentException -> 0x000a }
    L_0x000a:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.MediaType.charset(java.nio.charset.Charset):java.nio.charset.Charset");
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "type", imports = {}))
    @JvmName(name = "-deprecated_type")
    public final String -deprecated_type() {
        return this.type;
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "subtype", imports = {}))
    @JvmName(name = "-deprecated_subtype")
    public final String -deprecated_subtype() {
        return this.subtype;
    }

    @NotNull
    public String toString() {
        return this.mediaType;
    }

    public boolean equals(@Nullable Object obj) {
        return (!(obj instanceof MediaType) || Intrinsics.areEqual(((MediaType) obj).mediaType, this.mediaType) == null) ? null : true;
    }

    public int hashCode() {
        return this.mediaType.hashCode();
    }
}
