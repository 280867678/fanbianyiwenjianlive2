package okhttp3;

import com.alipay.sdk.cons.c;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import com.tencent.smtt.sdk.TbsListener.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;
import okhttp3.internal.HostnamesKt;
import okhttp3.internal.Util;
import org.eclipse.jetty.util.URIUtil;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010!\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0017\u0018\u0000 V2\u00020\u0001:\u0001VB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010$\u001a\u00020\u0004J\u000e\u0010%\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004J\u0018\u0010&\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u000e\u0010)\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0004J\u000e\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u0004J\u0018\u0010+\u001a\u00020\u00002\u0006\u0010,\u001a\u00020\u00042\u0006\u0010-\u001a\u00020.H\u0002J\u0018\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0004J\u0006\u00102\u001a\u000203J\b\u00104\u001a\u00020\u001bH\u0002J\u0010\u0010\u0003\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0004J\u000e\u00105\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u0004J\u0010\u00106\u001a\u00020\u00002\b\u00106\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0004J\u0010\u00107\u001a\u00020\u00002\b\u00107\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u0004J\u0010\u00108\u001a\u00020.2\u0006\u00109\u001a\u00020\u0004H\u0002J\u0010\u0010:\u001a\u00020.2\u0006\u00109\u001a\u00020\u0004H\u0002J\u001f\u0010;\u001a\u00020\u00002\b\u0010<\u001a\u0004\u0018\u0001032\u0006\u00109\u001a\u00020\u0004H\u0000¢\u0006\u0002\b=J\u000e\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020\u0004J\b\u0010?\u001a\u00020@H\u0002J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001bJ0\u0010A\u001a\u00020@2\u0006\u00109\u001a\u00020\u00042\u0006\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020.2\u0006\u0010-\u001a\u00020.H\u0002J\u0010\u0010E\u001a\u00020\u00002\b\u0010E\u001a\u0004\u0018\u00010\u0004J\r\u0010F\u001a\u00020\u0000H\u0000¢\u0006\u0002\bGJ\u0010\u0010H\u001a\u00020@2\u0006\u0010I\u001a\u00020\u0004H\u0002J\u000e\u0010J\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u0004J\u000e\u0010K\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0004J\u000e\u0010L\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001bJ \u0010N\u001a\u00020@2\u0006\u00109\u001a\u00020\u00042\u0006\u0010O\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020\u001bH\u0002J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010 \u001a\u00020\u0004J\u0016\u0010P\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u0004J\u0018\u0010Q\u001a\u00020\u00002\u0006\u0010'\u001a\u00020\u00042\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u0016\u0010R\u001a\u00020\u00002\u0006\u0010M\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020\u0004J\u0018\u0010S\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0004J\b\u0010T\u001a\u00020\u0004H\u0016J\u000e\u0010U\u001a\u00020\u00002\u0006\u0010U\u001a\u00020\u0004R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0006\"\u0004\b\u000b\u0010\bR\u001a\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\rX\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000f\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0014\u001a\u00020\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0006\"\u0004\b\u0016\u0010\bR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0006\"\u0004\b\u0019\u0010\bR\u001a\u0010\u001a\u001a\u00020\u001bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010 \u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0006\"\u0004\b\"\u0010\b¨\u0006W"}, d2 = {"Lokhttp3/HttpUrl$Builder;", "", "()V", "encodedFragment", "", "getEncodedFragment$okhttp", "()Ljava/lang/String;", "setEncodedFragment$okhttp", "(Ljava/lang/String;)V", "encodedPassword", "getEncodedPassword$okhttp", "setEncodedPassword$okhttp", "encodedPathSegments", "", "getEncodedPathSegments$okhttp", "()Ljava/util/List;", "encodedQueryNamesAndValues", "getEncodedQueryNamesAndValues$okhttp", "setEncodedQueryNamesAndValues$okhttp", "(Ljava/util/List;)V", "encodedUsername", "getEncodedUsername$okhttp", "setEncodedUsername$okhttp", "host", "getHost$okhttp", "setHost$okhttp", "port", "", "getPort$okhttp", "()I", "setPort$okhttp", "(I)V", "scheme", "getScheme$okhttp", "setScheme$okhttp", "addEncodedPathSegment", "encodedPathSegment", "addEncodedPathSegments", "addEncodedQueryParameter", "encodedName", "encodedValue", "addPathSegment", "pathSegment", "addPathSegments", "pathSegments", "alreadyEncoded", "", "addQueryParameter", "name", "value", "build", "Lokhttp3/HttpUrl;", "effectivePort", "encodedPath", "encodedQuery", "fragment", "isDot", "input", "isDotDot", "parse", "base", "parse$okhttp", "password", "pop", "", "push", "pos", "limit", "addTrailingSlash", "query", "reencodeForUri", "reencodeForUri$okhttp", "removeAllCanonicalQueryParameters", "canonicalName", "removeAllEncodedQueryParameters", "removeAllQueryParameters", "removePathSegment", "index", "resolvePath", "startPos", "setEncodedPathSegment", "setEncodedQueryParameter", "setPathSegment", "setQueryParameter", "toString", "username", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class HttpUrl$Builder {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String INVALID_HOST = "Invalid URL host";
    @Nullable
    private String encodedFragment;
    @NotNull
    private String encodedPassword;
    @NotNull
    private final List<String> encodedPathSegments = new ArrayList();
    @Nullable
    private List<String> encodedQueryNamesAndValues;
    @NotNull
    private String encodedUsername;
    @Nullable
    private String host;
    private int port = -1;
    @Nullable
    private String scheme;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J \u0010\n\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J \u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002J\u001c\u0010\f\u001a\u00020\u0006*\u00020\u00042\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lokhttp3/HttpUrl$Builder$Companion;", "", "()V", "INVALID_HOST", "", "parsePort", "", "input", "pos", "limit", "portColonOffset", "schemeDelimiterOffset", "slashCount", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARNING: inconsistent code. */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private final int schemeDelimiterOffset(java.lang.String r9, int r10, int r11) {
            /*
            r8 = this;
            r0 = r11 - r10;
            r1 = -1;
            r2 = 2;
            if (r0 >= r2) goto L_0x0007;
        L_0x0006:
            return r1;
        L_0x0007:
            r0 = r9.charAt(r10);
            r2 = 90;
            r3 = 122; // 0x7a float:1.71E-43 double:6.03E-322;
            r4 = 65;
            r5 = 97;
            if (r0 < r5) goto L_0x0017;
        L_0x0015:
            if (r0 <= r3) goto L_0x001c;
        L_0x0017:
            if (r0 < r4) goto L_0x0050;
        L_0x0019:
            if (r0 <= r2) goto L_0x001c;
        L_0x001b:
            goto L_0x0050;
        L_0x001c:
            r10 = r10 + 1;
            if (r10 >= r11) goto L_0x0050;
        L_0x0020:
            r0 = r9.charAt(r10);
            if (r5 <= r0) goto L_0x0027;
        L_0x0026:
            goto L_0x002a;
        L_0x0027:
            if (r3 < r0) goto L_0x002a;
        L_0x0029:
            goto L_0x0048;
        L_0x002a:
            if (r4 <= r0) goto L_0x002d;
        L_0x002c:
            goto L_0x0030;
        L_0x002d:
            if (r2 < r0) goto L_0x0030;
        L_0x002f:
            goto L_0x0048;
        L_0x0030:
            r6 = 57;
            r7 = 48;
            if (r7 <= r0) goto L_0x0037;
        L_0x0036:
            goto L_0x003a;
        L_0x0037:
            if (r6 < r0) goto L_0x003a;
        L_0x0039:
            goto L_0x0048;
        L_0x003a:
            r6 = 43;
            if (r0 != r6) goto L_0x003f;
        L_0x003e:
            goto L_0x0048;
        L_0x003f:
            r6 = 45;
            if (r0 != r6) goto L_0x0044;
        L_0x0043:
            goto L_0x0048;
        L_0x0044:
            r6 = 46;
            if (r0 != r6) goto L_0x0049;
        L_0x0048:
            goto L_0x001c;
        L_0x0049:
            r9 = 58;
            if (r0 != r9) goto L_0x004e;
        L_0x004d:
            goto L_0x004f;
        L_0x004e:
            r10 = -1;
        L_0x004f:
            return r10;
        L_0x0050:
            return r1;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.Companion.schemeDelimiterOffset(java.lang.String, int, int):int");
        }

        private final int slashCount(@NotNull String str, int i, int i2) {
            int i3 = 0;
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt != IOUtils.DIR_SEPARATOR_WINDOWS && charAt != IOUtils.DIR_SEPARATOR_UNIX) {
                    break;
                }
                i3++;
                i++;
            }
            return i3;
        }

        private final int portColonOffset(String str, int i, int i2) {
            while (i < i2) {
                char charAt = str.charAt(i);
                if (charAt == ':') {
                    return i;
                }
                if (charAt == '[') {
                    do {
                        i++;
                        if (i >= i2) {
                            break;
                        }
                    } while (str.charAt(i) != ']');
                }
                i++;
            }
            return i2;
        }

        private final int parsePort(java.lang.String r14, int r15, int r16) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r13 = this;
            r0 = -1;
            r1 = okhttp3.HttpUrl.Companion;	 Catch:{ NumberFormatException -> 0x0023 }
            r5 = "";	 Catch:{ NumberFormatException -> 0x0023 }
            r6 = 0;	 Catch:{ NumberFormatException -> 0x0023 }
            r7 = 0;	 Catch:{ NumberFormatException -> 0x0023 }
            r8 = 0;	 Catch:{ NumberFormatException -> 0x0023 }
            r9 = 0;	 Catch:{ NumberFormatException -> 0x0023 }
            r10 = 0;	 Catch:{ NumberFormatException -> 0x0023 }
            r11 = 248; // 0xf8 float:3.48E-43 double:1.225E-321;	 Catch:{ NumberFormatException -> 0x0023 }
            r12 = 0;	 Catch:{ NumberFormatException -> 0x0023 }
            r2 = r14;	 Catch:{ NumberFormatException -> 0x0023 }
            r3 = r15;	 Catch:{ NumberFormatException -> 0x0023 }
            r4 = r16;	 Catch:{ NumberFormatException -> 0x0023 }
            r1 = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12);	 Catch:{ NumberFormatException -> 0x0023 }
            r1 = java.lang.Integer.parseInt(r1);	 Catch:{ NumberFormatException -> 0x0023 }
            r2 = 65535; // 0xffff float:9.1834E-41 double:3.23786E-319;
            r3 = 1;
            if (r3 <= r1) goto L_0x0020;
        L_0x001f:
            goto L_0x0023;
        L_0x0020:
            if (r2 < r1) goto L_0x0023;
        L_0x0022:
            r0 = r1;
        L_0x0023:
            return r0;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Builder.Companion.parsePort(java.lang.String, int, int):int");
        }
    }

    public HttpUrl$Builder() {
        String str = "";
        this.encodedUsername = str;
        this.encodedPassword = str;
        this.encodedPathSegments.add(str);
    }

    @Nullable
    public final String getScheme$okhttp() {
        return this.scheme;
    }

    public final void setScheme$okhttp(@Nullable String str) {
        this.scheme = str;
    }

    @NotNull
    public final String getEncodedUsername$okhttp() {
        return this.encodedUsername;
    }

    public final void setEncodedUsername$okhttp(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.encodedUsername = str;
    }

    @NotNull
    public final String getEncodedPassword$okhttp() {
        return this.encodedPassword;
    }

    public final void setEncodedPassword$okhttp(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "<set-?>");
        this.encodedPassword = str;
    }

    @Nullable
    public final String getHost$okhttp() {
        return this.host;
    }

    public final void setHost$okhttp(@Nullable String str) {
        this.host = str;
    }

    public final int getPort$okhttp() {
        return this.port;
    }

    public final void setPort$okhttp(int i) {
        this.port = i;
    }

    @NotNull
    public final List<String> getEncodedPathSegments$okhttp() {
        return this.encodedPathSegments;
    }

    @Nullable
    public final List<String> getEncodedQueryNamesAndValues$okhttp() {
        return this.encodedQueryNamesAndValues;
    }

    public final void setEncodedQueryNamesAndValues$okhttp(@Nullable List<String> list) {
        this.encodedQueryNamesAndValues = list;
    }

    @Nullable
    public final String getEncodedFragment$okhttp() {
        return this.encodedFragment;
    }

    public final void setEncodedFragment$okhttp(@Nullable String str) {
        this.encodedFragment = str;
    }

    @NotNull
    public final HttpUrl$Builder scheme(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, XEditor.ATTR_SCHEME);
        String str2 = "http";
        if (StringsKt__StringsJVMKt.equals(str, str2, true)) {
            this.scheme = str2;
        } else {
            str2 = "https";
            if (StringsKt__StringsJVMKt.equals(str, str2, true)) {
                this.scheme = str2;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unexpected scheme: ");
                stringBuilder.append(str);
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        }
        return this;
    }

    @NotNull
    public final HttpUrl$Builder username(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "username");
        this.encodedUsername = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder encodedUsername(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "encodedUsername");
        this.encodedUsername = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder password(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "password");
        this.encodedPassword = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder encodedPassword(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "encodedPassword");
        this.encodedPassword = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 243, null);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder host(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, c.f);
        String toCanonicalHost = HostnamesKt.toCanonicalHost(okhttp3.HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, 0, 0, false, 7, null));
        if (toCanonicalHost != null) {
            this.host = toCanonicalHost;
            return this;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unexpected host: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString());
    }

    @NotNull
    public final HttpUrl$Builder port(int i) {
        Object obj = 1;
        if (1 <= i) {
            if (65535 >= i) {
                if (obj == null) {
                    this.port = i;
                    return this;
                }
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("unexpected port: ");
                stringBuilder.append(i);
                throw new IllegalArgumentException(stringBuilder.toString().toString());
            }
        }
        obj = null;
        if (obj == null) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("unexpected port: ");
            stringBuilder2.append(i);
            throw new IllegalArgumentException(stringBuilder2.toString().toString());
        }
        this.port = i;
        return this;
    }

    private final int effectivePort() {
        int i = this.port;
        if (i != -1) {
            return i;
        }
        okhttp3.HttpUrl.Companion companion = HttpUrl.Companion;
        String str = this.scheme;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        return companion.defaultPort(str);
    }

    @NotNull
    public final HttpUrl$Builder addPathSegment(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "pathSegment");
        push(str, 0, str.length(), false, false);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder addPathSegments(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "pathSegments");
        return addPathSegments(str, false);
    }

    @NotNull
    public final HttpUrl$Builder addEncodedPathSegment(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "encodedPathSegment");
        push(str, 0, str.length(), false, true);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder addEncodedPathSegments(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "encodedPathSegments");
        return addPathSegments(str, true);
    }

    private final HttpUrl$Builder addPathSegments(String str, boolean z) {
        int i = 0;
        do {
            int delimiterOffset = Util.delimiterOffset(str, "/\\", i, str.length());
            push(str, i, delimiterOffset, delimiterOffset < str.length(), z);
            i = delimiterOffset + 1;
        } while (i <= str.length());
        return this;
    }

    @NotNull
    public final HttpUrl$Builder setPathSegment(int i, @NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "pathSegment");
        String canonicalize$okhttp$default = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, false, false, false, false, null, 251, null);
        Object obj = (isDot(canonicalize$okhttp$default) || isDotDot(canonicalize$okhttp$default)) ? null : 1;
        if (obj != null) {
            this.encodedPathSegments.set(i, canonicalize$okhttp$default);
            return this;
        }
        i = new StringBuilder();
        i.append("unexpected path segment: ");
        i.append(str);
        throw new IllegalArgumentException(i.toString().toString());
    }

    @NotNull
    public final HttpUrl$Builder setEncodedPathSegment(int i, @NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "encodedPathSegment");
        String canonicalize$okhttp$default = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET, true, false, false, false, null, 243, null);
        this.encodedPathSegments.set(i, canonicalize$okhttp$default);
        i = (isDot(canonicalize$okhttp$default) == 0 && isDotDot(canonicalize$okhttp$default) == 0) ? 1 : 0;
        if (i != 0) {
            return this;
        }
        i = new StringBuilder();
        i.append("unexpected path segment: ");
        i.append(str);
        throw new IllegalArgumentException(i.toString().toString());
    }

    @NotNull
    public final HttpUrl$Builder removePathSegment(int i) {
        this.encodedPathSegments.remove(i);
        if (this.encodedPathSegments.isEmpty() != 0) {
            this.encodedPathSegments.add("");
        }
        return this;
    }

    @NotNull
    public final HttpUrl$Builder encodedPath(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "encodedPath");
        if (StringsKt__StringsJVMKt.startsWith$default(str, "/", false, 2, null)) {
            resolvePath(str, 0, str.length());
            return this;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("unexpected encodedPath: ");
        stringBuilder.append(str);
        throw new IllegalArgumentException(stringBuilder.toString().toString());
    }

    @NotNull
    public final HttpUrl$Builder query(@Nullable String str) {
        if (str != null) {
            str = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_ENCODE_SET, false, false, true, false, null, ErrorCode.RENAME_EXCEPTION, null);
            if (str != null) {
                str = HttpUrl.Companion.toQueryNamesAndValues$okhttp(str);
                this.encodedQueryNamesAndValues = str;
                return this;
            }
        }
        str = null;
        this.encodedQueryNamesAndValues = str;
        return this;
    }

    @NotNull
    public final HttpUrl$Builder encodedQuery(@Nullable String str) {
        if (str != null) {
            str = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 211, null);
            if (str != null) {
                str = HttpUrl.Companion.toQueryNamesAndValues$okhttp(str);
                this.encodedQueryNamesAndValues = str;
                return this;
            }
        }
        str = null;
        this.encodedQueryNamesAndValues = str;
        return this;
    }

    @NotNull
    public final HttpUrl$Builder addQueryParameter(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        if (this.encodedQueryNamesAndValues == null) {
            this.encodedQueryNamesAndValues = new ArrayList();
        }
        List list = this.encodedQueryNamesAndValues;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        list.add(okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, ErrorCode.RENAME_EXCEPTION, null));
        str = this.encodedQueryNamesAndValues;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        if (str2 != null) {
            str2 = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, ErrorCode.RENAME_EXCEPTION, null);
        } else {
            str2 = null;
        }
        str.add(str2);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder addEncodedQueryParameter(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkParameterIsNotNull(str, "encodedName");
        if (this.encodedQueryNamesAndValues == null) {
            this.encodedQueryNamesAndValues = new ArrayList();
        }
        List list = this.encodedQueryNamesAndValues;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        list.add(okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
        str = this.encodedQueryNamesAndValues;
        if (str == null) {
            Intrinsics.throwNpe();
        }
        if (str2 != null) {
            str2 = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null);
        } else {
            str2 = null;
        }
        str.add(str2);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder setQueryParameter(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        removeAllQueryParameters(str);
        addQueryParameter(str, str2);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder setEncodedQueryParameter(@NotNull String str, @Nullable String str2) {
        Intrinsics.checkParameterIsNotNull(str, "encodedName");
        removeAllEncodedQueryParameters(str);
        addEncodedQueryParameter(str, str2);
        return this;
    }

    @NotNull
    public final HttpUrl$Builder removeAllQueryParameters(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        if (this.encodedQueryNamesAndValues == null) {
            return this;
        }
        removeAllCanonicalQueryParameters(okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET, false, false, true, false, null, ErrorCode.RENAME_EXCEPTION, null));
        return this;
    }

    @NotNull
    public final HttpUrl$Builder removeAllEncodedQueryParameters(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "encodedName");
        if (this.encodedQueryNamesAndValues == null) {
            return this;
        }
        removeAllCanonicalQueryParameters(okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, HttpUrl.QUERY_COMPONENT_REENCODE_SET, true, false, true, false, null, 211, null));
        return this;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void removeAllCanonicalQueryParameters(java.lang.String r6) {
        /*
        r5 = this;
        r0 = r5.encodedQueryNamesAndValues;
        if (r0 != 0) goto L_0x0007;
    L_0x0004:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0007:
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
        if (r1 > r2) goto L_0x0067;
    L_0x0026:
        goto L_0x0029;
    L_0x0027:
        if (r1 < r2) goto L_0x0067;
    L_0x0029:
        r3 = r5.encodedQueryNamesAndValues;
        if (r3 != 0) goto L_0x0030;
    L_0x002d:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0030:
        r3 = r3.get(r1);
        r3 = (java.lang.String) r3;
        r3 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r3);
        if (r3 == 0) goto L_0x0063;
    L_0x003c:
        r3 = r5.encodedQueryNamesAndValues;
        if (r3 != 0) goto L_0x0043;
    L_0x0040:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0043:
        r4 = r1 + 1;
        r3.remove(r4);
        r3 = r5.encodedQueryNamesAndValues;
        if (r3 != 0) goto L_0x004f;
    L_0x004c:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x004f:
        r3.remove(r1);
        r3 = r5.encodedQueryNamesAndValues;
        if (r3 != 0) goto L_0x0059;
    L_0x0056:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0059:
        r3 = r3.isEmpty();
        if (r3 == 0) goto L_0x0063;
    L_0x005f:
        r6 = 0;
        r5.encodedQueryNamesAndValues = r6;
        return;
    L_0x0063:
        if (r1 == r2) goto L_0x0067;
    L_0x0065:
        r1 = r1 + r0;
        goto L_0x0029;
    L_0x0067:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl$Builder.removeAllCanonicalQueryParameters(java.lang.String):void");
    }

    @NotNull
    public final HttpUrl$Builder fragment(@Nullable String str) {
        if (str != null) {
            str = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", false, false, false, true, null, 187, null);
        } else {
            str = null;
        }
        this.encodedFragment = str;
        return this;
    }

    @NotNull
    public final HttpUrl$Builder encodedFragment(@Nullable String str) {
        if (str != null) {
            str = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, 0, 0, "", true, false, false, true, null, 179, null);
        } else {
            str = null;
        }
        this.encodedFragment = str;
        return this;
    }

    @NotNull
    public final HttpUrl$Builder reencodeForUri$okhttp() {
        int size = this.encodedPathSegments.size();
        for (int i = 0; i < size; i++) {
            List list = r0.encodedPathSegments;
            list.set(i, okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, (String) list.get(i), 0, 0, HttpUrl.PATH_SEGMENT_ENCODE_SET_URI, true, true, false, false, null, ErrorCode.HOST_CONTEXT_IS_NULL, null));
        }
        List list2 = r0.encodedQueryNamesAndValues;
        String str = null;
        if (list2 != null) {
            int size2 = list2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                String str2 = (String) list2.get(i2);
                list2.set(i2, str2 != null ? okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str2, 0, 0, HttpUrl.QUERY_COMPONENT_ENCODE_SET_URI, true, true, true, false, null, 195, null) : null);
            }
        }
        String str3 = r0.encodedFragment;
        if (str3 != null) {
            str = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str3, 0, 0, HttpUrl.FRAGMENT_ENCODE_SET_URI, true, true, false, true, null, 163, null);
        }
        r0.encodedFragment = str;
        return r0;
    }

    @NotNull
    public final HttpUrl build() {
        String str = this.scheme;
        if (str != null) {
            String percentDecode$okhttp$default = okhttp3.HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, r0.encodedUsername, 0, 0, false, 7, null);
            String percentDecode$okhttp$default2 = okhttp3.HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, r0.encodedPassword, 0, 0, false, 7, null);
            String str2 = r0.host;
            if (str2 != null) {
                int effectivePort = effectivePort();
                List percentDecode$default = okhttp3.HttpUrl.Companion.percentDecode$default(HttpUrl.Companion, r0.encodedPathSegments, false, 1, null);
                if (percentDecode$default != null) {
                    List list = r0.encodedQueryNamesAndValues;
                    List access$percentDecode = list != null ? okhttp3.HttpUrl.Companion.access$percentDecode(HttpUrl.Companion, list, true) : null;
                    String str3 = r0.encodedFragment;
                    return new HttpUrl(str, percentDecode$okhttp$default, percentDecode$okhttp$default2, str2, effectivePort, percentDecode$default, access$percentDecode, str3 != null ? okhttp3.HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, str3, 0, 0, false, 7, null) : null, toString());
                }
                throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<kotlin.String>");
            }
            throw new IllegalStateException("host == null");
        }
        throw new IllegalStateException("scheme == null");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public java.lang.String toString() {
        /*
        r6 = this;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = r6.scheme;
        if (r1 == 0) goto L_0x0012;
    L_0x0009:
        r0.append(r1);
        r1 = "://";
        r0.append(r1);
        goto L_0x0017;
    L_0x0012:
        r1 = "//";
        r0.append(r1);
    L_0x0017:
        r1 = r6.encodedUsername;
        r1 = r1.length();
        r2 = 1;
        r3 = 0;
        if (r1 <= 0) goto L_0x0023;
    L_0x0021:
        r1 = 1;
        goto L_0x0024;
    L_0x0023:
        r1 = 0;
    L_0x0024:
        r4 = 58;
        if (r1 != 0) goto L_0x0035;
    L_0x0028:
        r1 = r6.encodedPassword;
        r1 = r1.length();
        if (r1 <= 0) goto L_0x0032;
    L_0x0030:
        r1 = 1;
        goto L_0x0033;
    L_0x0032:
        r1 = 0;
    L_0x0033:
        if (r1 == 0) goto L_0x0053;
    L_0x0035:
        r1 = r6.encodedUsername;
        r0.append(r1);
        r1 = r6.encodedPassword;
        r1 = r1.length();
        if (r1 <= 0) goto L_0x0043;
    L_0x0042:
        goto L_0x0044;
    L_0x0043:
        r2 = 0;
    L_0x0044:
        if (r2 == 0) goto L_0x004e;
    L_0x0046:
        r0.append(r4);
        r1 = r6.encodedPassword;
        r0.append(r1);
    L_0x004e:
        r1 = 64;
        r0.append(r1);
    L_0x0053:
        r1 = r6.host;
        if (r1 == 0) goto L_0x0079;
    L_0x0057:
        if (r1 != 0) goto L_0x005c;
    L_0x0059:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x005c:
        r2 = 2;
        r5 = 0;
        r1 = kotlin.text.StringsKt__StringsKt.contains$default(r1, r4, r3, r2, r5);
        if (r1 == 0) goto L_0x0074;
    L_0x0064:
        r1 = 91;
        r0.append(r1);
        r1 = r6.host;
        r0.append(r1);
        r1 = 93;
        r0.append(r1);
        goto L_0x0079;
    L_0x0074:
        r1 = r6.host;
        r0.append(r1);
    L_0x0079:
        r1 = r6.port;
        r2 = -1;
        if (r1 != r2) goto L_0x0082;
    L_0x007e:
        r1 = r6.scheme;
        if (r1 == 0) goto L_0x009d;
    L_0x0082:
        r1 = r6.effectivePort();
        r2 = r6.scheme;
        if (r2 == 0) goto L_0x0097;
    L_0x008a:
        r3 = okhttp3.HttpUrl.Companion;
        if (r2 != 0) goto L_0x0091;
    L_0x008e:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x0091:
        r2 = r3.defaultPort(r2);
        if (r1 == r2) goto L_0x009d;
    L_0x0097:
        r0.append(r4);
        r0.append(r1);
    L_0x009d:
        r1 = okhttp3.HttpUrl.Companion;
        r2 = r6.encodedPathSegments;
        r1.toPathString$okhttp(r2, r0);
        r1 = r6.encodedQueryNamesAndValues;
        if (r1 == 0) goto L_0x00b9;
    L_0x00a8:
        r1 = 63;
        r0.append(r1);
        r1 = okhttp3.HttpUrl.Companion;
        r2 = r6.encodedQueryNamesAndValues;
        if (r2 != 0) goto L_0x00b6;
    L_0x00b3:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x00b6:
        r1.toQueryString$okhttp(r2, r0);
    L_0x00b9:
        r1 = r6.encodedFragment;
        if (r1 == 0) goto L_0x00c7;
    L_0x00bd:
        r1 = 35;
        r0.append(r1);
        r1 = r6.encodedFragment;
        r0.append(r1);
    L_0x00c7:
        r0 = r0.toString();
        r1 = "StringBuilder().apply(builderAction).toString()";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl$Builder.toString():java.lang.String");
    }

    @NotNull
    public final HttpUrl$Builder parse$okhttp(@Nullable HttpUrl httpUrl, @NotNull String str) {
        int i;
        int i2;
        int delimiterOffset;
        okhttp3.HttpUrl.Companion companion;
        int delimiterOffset2;
        String str2;
        int access$portColonOffset;
        int i3;
        HttpUrl$Builder httpUrl$Builder = this;
        String str3 = str;
        Intrinsics.checkParameterIsNotNull(str3, "input");
        int indexOfFirstNonAsciiWhitespace$default = Util.indexOfFirstNonAsciiWhitespace$default(str3, 0, 0, 3, null);
        int indexOfLastNonAsciiWhitespace$default = Util.indexOfLastNonAsciiWhitespace$default(str3, indexOfFirstNonAsciiWhitespace$default, 0, 2, null);
        int access$schemeDelimiterOffset = Companion.schemeDelimiterOffset(str3, indexOfFirstNonAsciiWhitespace$default, indexOfLastNonAsciiWhitespace$default);
        String str4 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
        char c = '￿';
        if (access$schemeDelimiterOffset != -1) {
            if (StringsKt__StringsJVMKt.startsWith(str3, URIUtil.HTTPS_COLON, indexOfFirstNonAsciiWhitespace$default, true)) {
                httpUrl$Builder.scheme = "https";
                indexOfFirstNonAsciiWhitespace$default += 6;
            } else if (StringsKt__StringsJVMKt.startsWith(str3, URIUtil.HTTP_COLON, indexOfFirstNonAsciiWhitespace$default, true)) {
                httpUrl$Builder.scheme = "http";
                indexOfFirstNonAsciiWhitespace$default += 5;
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Expected URL scheme 'http' or 'https' but was '");
                String substring = str3.substring(0, access$schemeDelimiterOffset);
                Intrinsics.checkExpressionValueIsNotNull(substring, str4);
                stringBuilder.append(substring);
                stringBuilder.append("'");
                throw new IllegalArgumentException(stringBuilder.toString());
            }
        } else if (httpUrl != null) {
            httpUrl$Builder.scheme = httpUrl.scheme();
        } else {
            throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
        }
        access$schemeDelimiterOffset = Companion.slashCount(str3, indexOfFirstNonAsciiWhitespace$default, indexOfLastNonAsciiWhitespace$default);
        char c2 = '?';
        char c3 = '#';
        if (access$schemeDelimiterOffset < 2 && httpUrl != null) {
            if ((Intrinsics.areEqual(httpUrl.scheme(), httpUrl$Builder.scheme) ^ 1) == 0) {
                httpUrl$Builder.encodedUsername = httpUrl.encodedUsername();
                httpUrl$Builder.encodedPassword = httpUrl.encodedPassword();
                httpUrl$Builder.host = httpUrl.host();
                httpUrl$Builder.port = httpUrl.port();
                httpUrl$Builder.encodedPathSegments.clear();
                httpUrl$Builder.encodedPathSegments.addAll(httpUrl.encodedPathSegments());
                if (indexOfFirstNonAsciiWhitespace$default == indexOfLastNonAsciiWhitespace$default || str3.charAt(indexOfFirstNonAsciiWhitespace$default) == '#') {
                    encodedQuery(httpUrl.encodedQuery());
                }
                i = indexOfLastNonAsciiWhitespace$default;
                indexOfLastNonAsciiWhitespace$default = indexOfFirstNonAsciiWhitespace$default;
                i2 = i;
                access$schemeDelimiterOffset = Util.delimiterOffset(str3, "?#", indexOfLastNonAsciiWhitespace$default, i2);
                resolvePath(str3, indexOfLastNonAsciiWhitespace$default, access$schemeDelimiterOffset);
                if (access$schemeDelimiterOffset < i2 && str3.charAt(access$schemeDelimiterOffset) == '?') {
                    delimiterOffset = Util.delimiterOffset(str3, '#', access$schemeDelimiterOffset, i2);
                    companion = HttpUrl.Companion;
                    httpUrl$Builder.encodedQueryNamesAndValues = companion.toQueryNamesAndValues$okhttp(okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(companion, str, access$schemeDelimiterOffset + 1, delimiterOffset, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 208, null));
                    access$schemeDelimiterOffset = delimiterOffset;
                }
                if (access$schemeDelimiterOffset < i2 && str3.charAt(access$schemeDelimiterOffset) == '#') {
                    httpUrl$Builder.encodedFragment = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, access$schemeDelimiterOffset + 1, i2, "", true, false, false, true, null, ErrorCode.NEEDDOWNLOAD_FALSE_6, null);
                }
                return httpUrl$Builder;
            }
        }
        int i4 = indexOfFirstNonAsciiWhitespace$default + access$schemeDelimiterOffset;
        Object obj = null;
        Object obj2 = null;
        while (true) {
            delimiterOffset2 = Util.delimiterOffset(str3, "@/\\?#", i4, indexOfLastNonAsciiWhitespace$default);
            char charAt = delimiterOffset2 != indexOfLastNonAsciiWhitespace$default ? str3.charAt(delimiterOffset2) : '￿';
            if (charAt == c || charAt == r8 || charAt == IOUtils.DIR_SEPARATOR_UNIX || charAt == IOUtils.DIR_SEPARATOR_WINDOWS || charAt == r9) {
                str2 = str4;
                i = indexOfLastNonAsciiWhitespace$default;
                indexOfLastNonAsciiWhitespace$default = delimiterOffset2;
                access$portColonOffset = Companion.portColonOffset(str3, i4, indexOfLastNonAsciiWhitespace$default);
                i3 = access$portColonOffset + 1;
            } else {
                if (charAt != '@') {
                    str2 = str4;
                    i = indexOfLastNonAsciiWhitespace$default;
                } else {
                    String str5 = "%40";
                    String str6;
                    String str7;
                    if (obj == null) {
                        int delimiterOffset3 = Util.delimiterOffset(str3, ':', i4, delimiterOffset2);
                        str6 = str5;
                        int i5 = delimiterOffset2;
                        int i6 = delimiterOffset3;
                        i = indexOfLastNonAsciiWhitespace$default;
                        str7 = str4;
                        substring = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i4, delimiterOffset3, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                        if (obj2 != null) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append(httpUrl$Builder.encodedUsername);
                            stringBuilder.append(str6);
                            stringBuilder.append(substring);
                            substring = stringBuilder.toString();
                        }
                        httpUrl$Builder.encodedUsername = substring;
                        i2 = i5;
                        access$schemeDelimiterOffset = i6;
                        if (access$schemeDelimiterOffset != i2) {
                            httpUrl$Builder.encodedPassword = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, access$schemeDelimiterOffset + 1, i2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            obj = 1;
                        }
                        str2 = str7;
                        obj2 = 1;
                        indexOfLastNonAsciiWhitespace$default = i2;
                    } else {
                        str6 = str5;
                        i = indexOfLastNonAsciiWhitespace$default;
                        str7 = str4;
                        int i7 = delimiterOffset2;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append(httpUrl$Builder.encodedPassword);
                        stringBuilder2.append(str6);
                        StringBuilder stringBuilder3 = stringBuilder2;
                        str2 = str7;
                        indexOfLastNonAsciiWhitespace$default = i7;
                        stringBuilder3.append(okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i4, i7, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                        httpUrl$Builder.encodedPassword = stringBuilder3.toString();
                    }
                    i4 = indexOfLastNonAsciiWhitespace$default + 1;
                }
                indexOfLastNonAsciiWhitespace$default = i;
                str4 = str2;
                c3 = '#';
                c2 = '?';
                c = '￿';
            }
        }
        str2 = str4;
        i = indexOfLastNonAsciiWhitespace$default;
        indexOfLastNonAsciiWhitespace$default = delimiterOffset2;
        access$portColonOffset = Companion.portColonOffset(str3, i4, indexOfLastNonAsciiWhitespace$default);
        i3 = access$portColonOffset + 1;
        if (i3 < indexOfLastNonAsciiWhitespace$default) {
            i7 = i4;
            httpUrl$Builder.host = HostnamesKt.toCanonicalHost(okhttp3.HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, i4, access$portColonOffset, false, 4, null));
            httpUrl$Builder.port = Companion.parsePort(str3, i3, indexOfLastNonAsciiWhitespace$default);
            if ((httpUrl$Builder.port != -1 ? 1 : null) != null) {
                String str8 = str2;
            } else {
                StringBuilder stringBuilder4 = new StringBuilder();
                stringBuilder4.append("Invalid URL port: \"");
                String substring2 = str3.substring(i3, indexOfLastNonAsciiWhitespace$default);
                Intrinsics.checkExpressionValueIsNotNull(substring2, str2);
                stringBuilder4.append(substring2);
                stringBuilder4.append(Typography.quote);
                throw new IllegalArgumentException(stringBuilder4.toString().toString());
            }
        }
        i7 = i4;
        str8 = str2;
        httpUrl$Builder.host = HostnamesKt.toCanonicalHost(okhttp3.HttpUrl.Companion.percentDecode$okhttp$default(HttpUrl.Companion, str, i7, access$portColonOffset, false, 4, null));
        okhttp3.HttpUrl.Companion companion2 = HttpUrl.Companion;
        substring2 = httpUrl$Builder.scheme;
        if (substring2 == null) {
            Intrinsics.throwNpe();
        }
        httpUrl$Builder.port = companion2.defaultPort(substring2);
        if ((httpUrl$Builder.host != null ? 1 : null) == null) {
            stringBuilder4 = new StringBuilder();
            stringBuilder4.append("Invalid URL host: \"");
            substring2 = str3.substring(i7, access$portColonOffset);
            Intrinsics.checkExpressionValueIsNotNull(substring2, str8);
            stringBuilder4.append(substring2);
            stringBuilder4.append(Typography.quote);
            throw new IllegalArgumentException(stringBuilder4.toString().toString());
        }
        i2 = i;
        access$schemeDelimiterOffset = Util.delimiterOffset(str3, "?#", indexOfLastNonAsciiWhitespace$default, i2);
        resolvePath(str3, indexOfLastNonAsciiWhitespace$default, access$schemeDelimiterOffset);
        delimiterOffset = Util.delimiterOffset(str3, '#', access$schemeDelimiterOffset, i2);
        companion = HttpUrl.Companion;
        httpUrl$Builder.encodedQueryNamesAndValues = companion.toQueryNamesAndValues$okhttp(okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(companion, str, access$schemeDelimiterOffset + 1, delimiterOffset, HttpUrl.QUERY_ENCODE_SET, true, false, true, false, null, 208, null));
        access$schemeDelimiterOffset = delimiterOffset;
        httpUrl$Builder.encodedFragment = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, access$schemeDelimiterOffset + 1, i2, "", true, false, false, true, null, ErrorCode.NEEDDOWNLOAD_FALSE_6, null);
        return httpUrl$Builder;
    }

    private final void resolvePath(java.lang.String r11, int r12, int r13) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:37)
	at jadx.core.utils.ErrorsCounter.methodError(ErrorsCounter.java:61)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:33)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r10 = this;
        if (r12 != r13) goto L_0x0003;
    L_0x0002:
        return;
    L_0x0003:
        r0 = r11.charAt(r12);
        r1 = 47;
        r2 = "";
        r3 = 1;
        if (r0 == r1) goto L_0x001e;
    L_0x000e:
        r1 = 92;
        if (r0 != r1) goto L_0x0013;
    L_0x0012:
        goto L_0x001e;
    L_0x0013:
        r0 = r10.encodedPathSegments;
        r1 = r0.size();
        r1 = r1 - r3;
        r0.set(r1, r2);
        goto L_0x0029;
    L_0x001e:
        r0 = r10.encodedPathSegments;
        r0.clear();
        r0 = r10.encodedPathSegments;
        r0.add(r2);
        goto L_0x0041;
    L_0x0029:
        r6 = r12;
        if (r6 >= r13) goto L_0x0044;
    L_0x002c:
        r12 = "/\\";
        r12 = okhttp3.internal.Util.delimiterOffset(r11, r12, r6, r13);
        if (r12 >= r13) goto L_0x0036;
    L_0x0034:
        r0 = 1;
        goto L_0x0037;
    L_0x0036:
        r0 = 0;
    L_0x0037:
        r9 = 1;
        r4 = r10;
        r5 = r11;
        r7 = r12;
        r8 = r0;
        r4.push(r5, r6, r7, r8, r9);
        if (r0 == 0) goto L_0x0029;
    L_0x0041:
        r12 = r12 + 1;
        goto L_0x0029;
    L_0x0044:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl$Builder.resolvePath(java.lang.String, int, int):void");
    }

    private final void push(String str, int i, int i2, boolean z, boolean z2) {
        HttpUrl$Builder httpUrl$Builder = this;
        String canonicalize$okhttp$default = okhttp3.HttpUrl.Companion.canonicalize$okhttp$default(HttpUrl.Companion, str, i, i2, HttpUrl.PATH_SEGMENT_ENCODE_SET, z2, false, false, false, null, 240, null);
        if (!isDot(canonicalize$okhttp$default)) {
            if (isDotDot(canonicalize$okhttp$default)) {
                pop();
                return;
            }
            List list = httpUrl$Builder.encodedPathSegments;
            if ((((CharSequence) list.get(list.size() - 1)).length() == 0 ? 1 : null) != null) {
                list = httpUrl$Builder.encodedPathSegments;
                list.set(list.size() - 1, canonicalize$okhttp$default);
            } else {
                httpUrl$Builder.encodedPathSegments.add(canonicalize$okhttp$default);
            }
            if (z) {
                httpUrl$Builder.encodedPathSegments.add("");
            }
        }
    }

    private final boolean isDot(String str) {
        if (Intrinsics.areEqual((Object) str, (Object) ".")) {
            return true;
        }
        return StringsKt__StringsJVMKt.equals(str, "%2e", true) != null;
    }

    private final boolean isDotDot(String str) {
        if (Intrinsics.areEqual((Object) str, (Object) "..") || StringsKt__StringsJVMKt.equals(str, "%2e.", true) || StringsKt__StringsJVMKt.equals(str, ".%2e", true)) {
            return true;
        }
        return StringsKt__StringsJVMKt.equals(str, "%2e%2e", true) != null;
    }

    private final void pop() {
        List list = this.encodedPathSegments;
        String str = "";
        if ((((String) list.remove(list.size() - 1)).length() == 0 ? 1 : null) == null || (this.encodedPathSegments.isEmpty() ^ 1) == 0) {
            this.encodedPathSegments.add(str);
            return;
        }
        list = this.encodedPathSegments;
        list.set(list.size() - 1, str);
    }
}
