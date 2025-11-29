package okhttp3;

import com.alipay.sdk.cons.c;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.hotfix.pack.axmleditor.editor.XEditor;
import com.slzhibo.library.ui.view.widget.matisse.internal.loader.AlbumLoader;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.TypeCastException;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlin.text.Typography;
import okhttp3.internal.Util;
import okhttp3.internal.publicsuffix.PublicSuffixDatabase;
import okio.Buffer;
import org.java_websocket.WebSocketImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Marker;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0002IJBa\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0010\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\u000f\u0010\u000f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b!J\r\u0010\u0011\u001a\u00020\u0003H\u0007¢\u0006\u0002\b\"J\r\u0010\u0012\u001a\u00020\u0003H\u0007¢\u0006\u0002\b#J\u0013\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\b$J\u000f\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b%J\r\u0010\u0016\u001a\u00020\u0003H\u0007¢\u0006\u0002\b&J\u0013\u0010'\u001a\u00020\u00182\b\u0010(\u001a\u0004\u0018\u00010\u0001H\u0002J\u000f\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b)J\b\u0010*\u001a\u00020\bH\u0016J\r\u0010\u0006\u001a\u00020\u0003H\u0007¢\u0006\u0002\b+J\u0006\u0010,\u001a\u00020-J\u0010\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020\u0003J\r\u0010\u0005\u001a\u00020\u0003H\u0007¢\u0006\u0002\b/J\u0013\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\nH\u0007¢\u0006\u0002\b0J\r\u0010\u001a\u001a\u00020\bH\u0007¢\u0006\u0002\b1J\r\u0010\u0007\u001a\u00020\bH\u0007¢\u0006\u0002\b2J\u000f\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0002\b3J\u0010\u00104\u001a\u0004\u0018\u00010\u00032\u0006\u00105\u001a\u00020\u0003J\u000e\u00106\u001a\u00020\u00032\u0006\u00107\u001a\u00020\bJ\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001eH\u0007¢\u0006\u0002\b8J\u0010\u00109\u001a\u0004\u0018\u00010\u00032\u0006\u00107\u001a\u00020\bJ\u0016\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\n2\u0006\u00105\u001a\u00020\u0003J\r\u0010 \u001a\u00020\bH\u0007¢\u0006\u0002\b;J\u0006\u0010<\u001a\u00020\u0003J\u0010\u0010=\u001a\u0004\u0018\u00010\u00002\u0006\u0010.\u001a\u00020\u0003J\r\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\b>J\b\u0010?\u001a\u00020\u0003H\u0016J\r\u0010@\u001a\u00020AH\u0007¢\u0006\u0002\bBJ\r\u0010C\u001a\u00020DH\u0007¢\u0006\u0002\b\rJ\b\u0010E\u001a\u0004\u0018\u00010\u0003J\r\u0010B\u001a\u00020AH\u0007¢\u0006\u0002\bFJ\r\u0010\r\u001a\u00020DH\u0007¢\u0006\u0002\bGJ\r\u0010\u0004\u001a\u00020\u0003H\u0007¢\u0006\u0002\bHR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0011\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0012\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0010R\u0017\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00030\n8G¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0016\u001a\u00020\u00038G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0010R\u0015\u0010\f\u001a\u0004\u0018\u00010\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u0010R\u0013\u0010\u0006\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0010R\u0011\u0010\u0017\u001a\u00020\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0019R\u0013\u0010\u0005\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0014R\u0011\u0010\u001a\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u0007\u001a\u00020\b8\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u001bR\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u00038G¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0010R\u0018\u0010\u000b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\nX\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u001e8G¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001fR\u0011\u0010 \u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b \u0010\u001bR\u0013\u0010\u0002\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0010R\u000e\u0010\r\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000R\u0013\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0010¨\u0006K"}, d2 = {"Lokhttp3/HttpUrl;", "", "scheme", "", "username", "password", "host", "port", "", "pathSegments", "", "queryNamesAndValues", "fragment", "url", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "encodedFragment", "()Ljava/lang/String;", "encodedPassword", "encodedPath", "encodedPathSegments", "()Ljava/util/List;", "encodedQuery", "encodedUsername", "isHttps", "", "()Z", "pathSize", "()I", "query", "queryParameterNames", "", "()Ljava/util/Set;", "querySize", "-deprecated_encodedFragment", "-deprecated_encodedPassword", "-deprecated_encodedPath", "-deprecated_encodedPathSegments", "-deprecated_encodedQuery", "-deprecated_encodedUsername", "equals", "other", "-deprecated_fragment", "hashCode", "-deprecated_host", "newBuilder", "Lokhttp3/HttpUrl$Builder;", "link", "-deprecated_password", "-deprecated_pathSegments", "-deprecated_pathSize", "-deprecated_port", "-deprecated_query", "queryParameter", "name", "queryParameterName", "index", "-deprecated_queryParameterNames", "queryParameterValue", "queryParameterValues", "-deprecated_querySize", "redact", "resolve", "-deprecated_scheme", "toString", "toUri", "Ljava/net/URI;", "uri", "toUrl", "Ljava/net/URL;", "topPrivateDomain", "-deprecated_uri", "-deprecated_url", "-deprecated_username", "Builder", "Companion", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class HttpUrl {
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String FORM_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#&!$(),~";
    @NotNull
    public static final String FRAGMENT_ENCODE_SET = "";
    @NotNull
    public static final String FRAGMENT_ENCODE_SET_URI = " \"#<>\\^`{|}";
    private static final char[] HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    @NotNull
    public static final String PASSWORD_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET = " \"<>^`{}|/\\?#";
    @NotNull
    public static final String PATH_SEGMENT_ENCODE_SET_URI = "[]";
    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET = " !\"#$&'(),/:;<=>?@[]\\^`{|}~";
    @NotNull
    public static final String QUERY_COMPONENT_ENCODE_SET_URI = "\\^`{|}";
    @NotNull
    public static final String QUERY_COMPONENT_REENCODE_SET = " \"'<>#&=";
    @NotNull
    public static final String QUERY_ENCODE_SET = " \"'<>#";
    @NotNull
    public static final String USERNAME_ENCODE_SET = " \"':;<=>@[]^`{}|/\\?#";
    @Nullable
    private final String fragment;
    @NotNull
    private final String host;
    private final boolean isHttps = Intrinsics.areEqual(this.scheme, "https");
    @NotNull
    private final String password;
    @NotNull
    private final List<String> pathSegments;
    private final int port;
    private final List<String> queryNamesAndValues;
    @NotNull
    private final String scheme;
    private final String url;
    @NotNull
    private final String username;

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0004H\u0007J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007¢\u0006\u0002\b\u0018J\u0017\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u001aH\u0007¢\u0006\u0002\b\u0018J\u0015\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\b\u0018J\u0017\u0010\u001b\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\u0004H\u0007¢\u0006\u0002\b\u001cJa\u0010\u001d\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00042\b\b\u0002\u0010!\u001a\u00020\"2\b\b\u0002\u0010#\u001a\u00020\"2\b\b\u0002\u0010$\u001a\u00020\"2\b\b\u0002\u0010%\u001a\u00020\"2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010'H\u0000¢\u0006\u0002\b(J\u001c\u0010)\u001a\u00020\"*\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u0012H\u0002J/\u0010*\u001a\u00020\u0004*\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u001f\u001a\u00020\u00122\b\b\u0002\u0010$\u001a\u00020\"H\u0000¢\u0006\u0002\b+J&\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,2\b\b\u0002\u0010$\u001a\u00020\"H\u0002J\u0011\u0010-\u001a\u00020\u0015*\u00020\u0004H\u0007¢\u0006\u0002\b\u0014J\u0013\u0010.\u001a\u0004\u0018\u00010\u0015*\u00020\u0017H\u0007¢\u0006\u0002\b\u0014J\u0013\u0010.\u001a\u0004\u0018\u00010\u0015*\u00020\u001aH\u0007¢\u0006\u0002\b\u0014J\u0013\u0010.\u001a\u0004\u0018\u00010\u0015*\u00020\u0004H\u0007¢\u0006\u0002\b\u001bJ#\u0010/\u001a\u000200*\b\u0012\u0004\u0012\u00020\u00040,2\n\u00101\u001a\u000602j\u0002`3H\u0000¢\u0006\u0002\b4J\u0019\u00105\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000406*\u00020\u0004H\u0000¢\u0006\u0002\b7J%\u00108\u001a\u000200*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040,2\n\u00101\u001a\u000602j\u0002`3H\u0000¢\u0006\u0002\b9JV\u0010:\u001a\u000200*\u00020;2\u0006\u0010<\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u00042\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\"2\u0006\u0010%\u001a\u00020\"2\b\u0010&\u001a\u0004\u0018\u00010'H\u0002J,\u0010=\u001a\u000200*\u00020;2\u0006\u0010>\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u00122\u0006\u0010\u001f\u001a\u00020\u00122\u0006\u0010$\u001a\u00020\"H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006?"}, d2 = {"Lokhttp3/HttpUrl$Companion;", "", "()V", "FORM_ENCODE_SET", "", "FRAGMENT_ENCODE_SET", "FRAGMENT_ENCODE_SET_URI", "HEX_DIGITS", "", "PASSWORD_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET", "PATH_SEGMENT_ENCODE_SET_URI", "QUERY_COMPONENT_ENCODE_SET", "QUERY_COMPONENT_ENCODE_SET_URI", "QUERY_COMPONENT_REENCODE_SET", "QUERY_ENCODE_SET", "USERNAME_ENCODE_SET", "defaultPort", "", "scheme", "get", "Lokhttp3/HttpUrl;", "uri", "Ljava/net/URI;", "-deprecated_get", "url", "Ljava/net/URL;", "parse", "-deprecated_parse", "canonicalize", "pos", "limit", "encodeSet", "alreadyEncoded", "", "strict", "plusIsSpace", "unicodeAllowed", "charset", "Ljava/nio/charset/Charset;", "canonicalize$okhttp", "isPercentEncoded", "percentDecode", "percentDecode$okhttp", "", "toHttpUrl", "toHttpUrlOrNull", "toPathString", "", "out", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "toPathString$okhttp", "toQueryNamesAndValues", "", "toQueryNamesAndValues$okhttp", "toQueryString", "toQueryString$okhttp", "writeCanonicalized", "Lokio/Buffer;", "input", "writePercentDecoded", "encoded", "okhttp"}, k = 1, mv = {1, 1, 15})
    public static final class Companion {
        private Companion() {
        }

        @JvmStatic
        public final int defaultPort(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, XEditor.ATTR_SCHEME);
            int hashCode = str.hashCode();
            if (hashCode != 3213448) {
                if (hashCode == 99617003) {
                    if (str.equals("https") != null) {
                        return WebSocketImpl.DEFAULT_WSS_PORT;
                    }
                }
            } else if (str.equals("http") != null) {
                return 80;
            }
            return -1;
        }

        public final void toPathString$okhttp(@NotNull List<String> list, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkParameterIsNotNull(list, "$this$toPathString");
            Intrinsics.checkParameterIsNotNull(stringBuilder, "out");
            int size = list.size();
            for (int i = 0; i < size; i++) {
                stringBuilder.append(IOUtils.DIR_SEPARATOR_UNIX);
                stringBuilder.append((String) list.get(i));
            }
        }

        public final void toQueryString$okhttp(@NotNull List<String> list, @NotNull StringBuilder stringBuilder) {
            Intrinsics.checkParameterIsNotNull(list, "$this$toQueryString");
            Intrinsics.checkParameterIsNotNull(stringBuilder, "out");
            IntProgression step = RangesKt.step(RangesKt.until(0, list.size()), 2);
            int first = step.getFirst();
            int last = step.getLast();
            int step2 = step.getStep();
            if (step2 >= 0) {
                if (first > last) {
                    return;
                }
            } else if (first < last) {
                return;
            }
            while (true) {
                String str = (String) list.get(first);
                String str2 = (String) list.get(first + 1);
                if (first > 0) {
                    stringBuilder.append(Typography.amp);
                }
                stringBuilder.append(str);
                if (str2 != null) {
                    stringBuilder.append('=');
                    stringBuilder.append(str2);
                }
                if (first != last) {
                    first += step2;
                } else {
                    return;
                }
            }
        }

        @NotNull
        public final List<String> toQueryNamesAndValues$okhttp(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "$this$toQueryNamesAndValues");
            List<String> arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                String substring;
                int indexOf$default = StringsKt.indexOf$default(str, Typography.amp, i, false, 4, null);
                if (indexOf$default == -1) {
                    indexOf$default = str.length();
                }
                int i2 = indexOf$default;
                indexOf$default = StringsKt.indexOf$default(str, '=', i, false, 4, null);
                String str2 = "(this as java.lang.Strin…ing(startIndex, endIndex)";
                if (indexOf$default != -1) {
                    if (indexOf$default <= i2) {
                        substring = str.substring(i, indexOf$default);
                        Intrinsics.checkExpressionValueIsNotNull(substring, str2);
                        arrayList.add(substring);
                        substring = str.substring(indexOf$default + 1, i2);
                        Intrinsics.checkExpressionValueIsNotNull(substring, str2);
                        arrayList.add(substring);
                        i = i2 + 1;
                    }
                }
                substring = str.substring(i, i2);
                Intrinsics.checkExpressionValueIsNotNull(substring, str2);
                arrayList.add(substring);
                arrayList.add(null);
                i = i2 + 1;
            }
            return arrayList;
        }

        @JvmStatic
        @NotNull
        @JvmName(name = "get")
        public final HttpUrl get(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "$this$toHttpUrl");
            return new HttpUrl$Builder().parse$okhttp(null, str).build();
        }

        @kotlin.jvm.JvmStatic
        @org.jetbrains.annotations.Nullable
        @kotlin.jvm.JvmName(name = "parse")
        public final okhttp3.HttpUrl parse(@org.jetbrains.annotations.NotNull java.lang.String r2) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:14)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
            /*
            r1 = this;
            r0 = "$this$toHttpUrlOrNull";
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);
            r2 = r1.get(r2);	 Catch:{ IllegalArgumentException -> 0x000a }
            goto L_0x000b;
        L_0x000a:
            r2 = 0;
        L_0x000b:
            return r2;
            */
            throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.Companion.parse(java.lang.String):okhttp3.HttpUrl");
        }

        @JvmStatic
        @Nullable
        @JvmName(name = "get")
        public final HttpUrl get(@NotNull URL url) {
            Intrinsics.checkParameterIsNotNull(url, "$this$toHttpUrlOrNull");
            url = url.toString();
            Intrinsics.checkExpressionValueIsNotNull(url, "toString()");
            return parse(url);
        }

        @JvmStatic
        @Nullable
        @JvmName(name = "get")
        public final HttpUrl get(@NotNull URI uri) {
            Intrinsics.checkParameterIsNotNull(uri, "$this$toHttpUrlOrNull");
            uri = uri.toString();
            Intrinsics.checkExpressionValueIsNotNull(uri, "toString()");
            return parse(uri);
        }

        @NotNull
        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrl()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrl"}))
        @JvmName(name = "-deprecated_get")
        public final HttpUrl -deprecated_get(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "url");
            return get(str);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @Nullable
        @JvmName(name = "-deprecated_parse")
        public final HttpUrl -deprecated_parse(@NotNull String str) {
            Intrinsics.checkParameterIsNotNull(str, "url");
            return parse(str);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "url.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @Nullable
        @JvmName(name = "-deprecated_get")
        public final HttpUrl -deprecated_get(@NotNull URL url) {
            Intrinsics.checkParameterIsNotNull(url, "url");
            return get(url);
        }

        @Deprecated(level = DeprecationLevel.ERROR, message = "moved to extension function", replaceWith = @ReplaceWith(expression = "uri.toHttpUrlOrNull()", imports = {"okhttp3.HttpUrl.Companion.toHttpUrlOrNull"}))
        @Nullable
        @JvmName(name = "-deprecated_get")
        public final HttpUrl -deprecated_get(@NotNull URI uri) {
            Intrinsics.checkParameterIsNotNull(uri, AlbumLoader.COLUMN_URI);
            return get(uri);
        }

        public static /* synthetic */ String percentDecode$okhttp$default(Companion companion, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != null) {
                i = 0;
            }
            if ((i3 & 2) != null) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return companion.percentDecode$okhttp(str, i, i2, z);
        }

        @NotNull
        public final String percentDecode$okhttp(@NotNull String str, int i, int i2, boolean z) {
            Intrinsics.checkParameterIsNotNull(str, "$this$percentDecode");
            int i3 = i;
            while (i3 < i2) {
                char charAt = str.charAt(i3);
                if (charAt != '%') {
                    if (charAt != '+' || !z) {
                        i3++;
                    }
                }
                Buffer buffer = new Buffer();
                buffer.writeUtf8(str, i, i3);
                writePercentDecoded(buffer, str, i3, i2, z);
                return buffer.readUtf8();
            }
            str = str.substring(i, i2);
            Intrinsics.checkExpressionValueIsNotNull(str, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return str;
        }

        private final void writePercentDecoded(@NotNull Buffer buffer, String str, int i, int i2, boolean z) {
            while (i < i2) {
                if (str != null) {
                    int codePointAt = str.codePointAt(i);
                    if (codePointAt == 37) {
                        int i3 = i + 2;
                        if (i3 < i2) {
                            int parseHexDigit = Util.parseHexDigit(str.charAt(i + 1));
                            int parseHexDigit2 = Util.parseHexDigit(str.charAt(i3));
                            if (!(parseHexDigit == -1 || parseHexDigit2 == -1)) {
                                buffer.writeByte((parseHexDigit << 4) + parseHexDigit2);
                                i = Character.charCount(codePointAt) + i3;
                            }
                            buffer.writeUtf8CodePoint(codePointAt);
                            i += Character.charCount(codePointAt);
                        }
                    }
                    if (codePointAt == 43 && z) {
                        buffer.writeByte(32);
                        i++;
                    }
                    buffer.writeUtf8CodePoint(codePointAt);
                    i += Character.charCount(codePointAt);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
        }

        static /* synthetic */ List percentDecode$default(Companion companion, List list, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                z = false;
            }
            return companion.percentDecode(list, z);
        }

        private final List<String> percentDecode(@NotNull List<String> list, boolean z) {
            List arrayList = new ArrayList(list.size());
            for (String str : list) {
                arrayList.add(str != null ? percentDecode$okhttp$default(this, str, 0, 0, z, 3, null) : null);
            }
            list = Collections.unmodifiableList(arrayList);
            Intrinsics.checkExpressionValueIsNotNull(list, "Collections.unmodifiableList(result)");
            return list;
        }

        private final boolean isPercentEncoded(@NotNull String str, int i, int i2) {
            int i3 = i + 2;
            if (i3 >= i2 || str.charAt(i) != 37 || Util.parseHexDigit(str.charAt(i + 1)) == -1 || Util.parseHexDigit(str.charAt(i3)) == -1) {
                return false;
            }
            return true;
        }

        public static /* synthetic */ String canonicalize$okhttp$default(Companion companion, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            int i4 = i3;
            return companion.canonicalize$okhttp(str, (i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? str.length() : i2, str2, (i4 & 8) != 0 ? false : z, (i4 & 16) != 0 ? false : z2, (i4 & 32) != 0 ? false : z3, (i4 & 64) != 0 ? false : z4, (i4 & 128) != 0 ? null : charset);
        }

        @NotNull
        public final String canonicalize$okhttp(@NotNull String str, int i, int i2, @NotNull String str2, boolean z, boolean z2, boolean z3, boolean z4, @Nullable Charset charset) {
            int codePointAt;
            Companion companion;
            String str3 = str;
            int i3 = i2;
            String str4 = str2;
            Intrinsics.checkParameterIsNotNull(str, "$this$canonicalize");
            Intrinsics.checkParameterIsNotNull(str4, "encodeSet");
            int i4 = i;
            while (i4 < i3) {
                Buffer buffer;
                codePointAt = str.codePointAt(i4);
                if (codePointAt >= 32 && codePointAt != 127 && ((codePointAt < 128 || z4) && !StringsKt.contains$default(str4, (char) codePointAt, false, 2, null))) {
                    if (codePointAt == 37) {
                        if (z) {
                            if (z2) {
                                companion = this;
                                if (!isPercentEncoded(str, i4, i3)) {
                                    buffer = new Buffer();
                                    codePointAt = i;
                                    buffer.writeUtf8(str, i, i4);
                                    writeCanonicalized(buffer, str, i4, i2, str2, z, z2, z3, z4, charset);
                                    return buffer.readUtf8();
                                } else if (codePointAt == 43 || !z3) {
                                    i4 += Character.charCount(codePointAt);
                                } else {
                                    buffer = new Buffer();
                                    codePointAt = i;
                                    buffer.writeUtf8(str, i, i4);
                                    writeCanonicalized(buffer, str, i4, i2, str2, z, z2, z3, z4, charset);
                                    return buffer.readUtf8();
                                }
                            }
                        }
                    }
                    companion = this;
                    if (codePointAt == 43) {
                    }
                    i4 += Character.charCount(codePointAt);
                }
                companion = this;
                buffer = new Buffer();
                codePointAt = i;
                buffer.writeUtf8(str, i, i4);
                writeCanonicalized(buffer, str, i4, i2, str2, z, z2, z3, z4, charset);
                return buffer.readUtf8();
            }
            companion = this;
            codePointAt = i;
            String substring = str.substring(i, i2);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }

        private final void writeCanonicalized(@NotNull Buffer buffer, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) {
            Companion companion;
            Buffer buffer2 = buffer;
            String str3 = str;
            int i3 = i2;
            Charset charset2 = charset;
            int i4 = i;
            Buffer buffer3 = null;
            while (i4 < i3) {
                if (str3 != null) {
                    String str4;
                    int codePointAt = str3.codePointAt(i4);
                    if (z) {
                        if (!(codePointAt == 9 || codePointAt == 10 || codePointAt == 12 || codePointAt == 13)) {
                        }
                        companion = this;
                        str4 = str2;
                        i4 += Character.charCount(codePointAt);
                    }
                    if (codePointAt == 43 && z3) {
                        buffer.writeUtf8(z ? Marker.ANY_NON_NULL_MARKER : "%2B");
                        companion = this;
                        str4 = str2;
                        i4 += Character.charCount(codePointAt);
                    } else {
                        int readByte;
                        if (codePointAt < 32 || codePointAt == 127 || (codePointAt >= 128 && !z4)) {
                            companion = this;
                            str4 = str2;
                        } else {
                            if (!StringsKt.contains$default(str2, (char) codePointAt, false, 2, null)) {
                                if (codePointAt == 37) {
                                    if (z) {
                                        if (z2) {
                                            companion = this;
                                            if (!isPercentEncoded(str3, i4, i3)) {
                                            }
                                            buffer.writeUtf8CodePoint(codePointAt);
                                            i4 += Character.charCount(codePointAt);
                                        }
                                    }
                                }
                                companion = this;
                                buffer.writeUtf8CodePoint(codePointAt);
                                i4 += Character.charCount(codePointAt);
                            }
                            companion = this;
                        }
                        if (buffer3 == null) {
                            buffer3 = new Buffer();
                        }
                        if (charset2 != null) {
                            if (!Intrinsics.areEqual(charset2, StandardCharsets.UTF_8)) {
                                buffer3.writeString(str3, i4, Character.charCount(codePointAt) + i4, charset2);
                                while (!buffer3.exhausted()) {
                                    readByte = buffer3.readByte() & 255;
                                    buffer.writeByte(37);
                                    buffer.writeByte(HttpUrl.HEX_DIGITS[(readByte >> 4) & 15]);
                                    buffer.writeByte(HttpUrl.HEX_DIGITS[readByte & 15]);
                                }
                                i4 += Character.charCount(codePointAt);
                            }
                        }
                        buffer3.writeUtf8CodePoint(codePointAt);
                        while (!buffer3.exhausted()) {
                            readByte = buffer3.readByte() & 255;
                            buffer.writeByte(37);
                            buffer.writeByte(HttpUrl.HEX_DIGITS[(readByte >> 4) & 15]);
                            buffer.writeByte(HttpUrl.HEX_DIGITS[readByte & 15]);
                        }
                        i4 += Character.charCount(codePointAt);
                    }
                } else {
                    companion = this;
                    throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                }
            }
            companion = this;
        }
    }

    @JvmStatic
    public static final int defaultPort(@NotNull String str) {
        return Companion.defaultPort(str);
    }

    @JvmStatic
    @NotNull
    @JvmName(name = "get")
    public static final HttpUrl get(@NotNull String str) {
        return Companion.get(str);
    }

    @JvmStatic
    @Nullable
    @JvmName(name = "get")
    public static final HttpUrl get(@NotNull URI uri) {
        return Companion.get(uri);
    }

    @JvmStatic
    @Nullable
    @JvmName(name = "get")
    public static final HttpUrl get(@NotNull URL url) {
        return Companion.get(url);
    }

    @JvmStatic
    @Nullable
    @JvmName(name = "parse")
    public static final HttpUrl parse(@NotNull String str) {
        return Companion.parse(str);
    }

    public HttpUrl(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, int i, @NotNull List<String> list, @Nullable List<String> list2, @Nullable String str5, @NotNull String str6) {
        Intrinsics.checkParameterIsNotNull(str, XEditor.ATTR_SCHEME);
        Intrinsics.checkParameterIsNotNull(str2, "username");
        Intrinsics.checkParameterIsNotNull(str3, "password");
        Intrinsics.checkParameterIsNotNull(str4, c.f);
        Intrinsics.checkParameterIsNotNull(list, "pathSegments");
        Intrinsics.checkParameterIsNotNull(str6, "url");
        this.scheme = str;
        this.username = str2;
        this.password = str3;
        this.host = str4;
        this.port = i;
        this.pathSegments = list;
        this.queryNamesAndValues = list2;
        this.fragment = str5;
        this.url = str6;
    }

    @NotNull
    @JvmName(name = "scheme")
    public final String scheme() {
        return this.scheme;
    }

    @NotNull
    @JvmName(name = "username")
    public final String username() {
        return this.username;
    }

    @NotNull
    @JvmName(name = "password")
    public final String password() {
        return this.password;
    }

    @NotNull
    @JvmName(name = "host")
    public final String host() {
        return this.host;
    }

    @JvmName(name = "port")
    public final int port() {
        return this.port;
    }

    @NotNull
    @JvmName(name = "pathSegments")
    public final List<String> pathSegments() {
        return this.pathSegments;
    }

    @Nullable
    @JvmName(name = "fragment")
    public final String fragment() {
        return this.fragment;
    }

    public final boolean isHttps() {
        return this.isHttps;
    }

    @NotNull
    @JvmName(name = "url")
    public final URL url() {
        try {
            return new URL(this.url);
        } catch (Throwable e) {
            throw new RuntimeException(e);
        }
    }

    @org.jetbrains.annotations.NotNull
    @kotlin.jvm.JvmName(name = "uri")
    public final java.net.URI uri() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r4 = this;
        r0 = r4.newBuilder();
        r0 = r0.reencodeForUri$okhttp();
        r0 = r0.toString();
        r1 = new java.net.URI;	 Catch:{ URISyntaxException -> 0x0013 }
        r1.<init>(r0);	 Catch:{ URISyntaxException -> 0x0013 }
        r0 = r1;
        goto L_0x002a;
    L_0x0013:
        r1 = move-exception;
        r2 = new kotlin.text.Regex;	 Catch:{ Exception -> 0x002b }
        r3 = "[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]";	 Catch:{ Exception -> 0x002b }
        r2.<init>(r3);	 Catch:{ Exception -> 0x002b }
        r3 = "";	 Catch:{ Exception -> 0x002b }
        r0 = r2.replace(r0, r3);	 Catch:{ Exception -> 0x002b }
        r0 = java.net.URI.create(r0);	 Catch:{ Exception -> 0x002b }
        r2 = "URI.create(stripped)";	 Catch:{ Exception -> 0x002b }
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r2);	 Catch:{ Exception -> 0x002b }
    L_0x002a:
        return r0;
    L_0x002b:
        r0 = new java.lang.RuntimeException;
        r0.<init>(r1);
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.uri():java.net.URI");
    }

    @NotNull
    @JvmName(name = "encodedUsername")
    public final String encodedUsername() {
        if ((this.username.length() == 0 ? 1 : null) != null) {
            return "";
        }
        int length = this.scheme.length() + 3;
        String str = this.url;
        int delimiterOffset = Util.delimiterOffset(str, ":@", length, str.length());
        String str2 = this.url;
        if (str2 != null) {
            String substring = str2.substring(length, delimiterOffset);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @NotNull
    @JvmName(name = "encodedPassword")
    public final String encodedPassword() {
        if ((this.password.length() == 0 ? 1 : null) != null) {
            return "";
        }
        int indexOf$default = StringsKt.indexOf$default(this.url, ':', this.scheme.length() + 3, false, 4, null) + 1;
        int indexOf$default2 = StringsKt.indexOf$default(this.url, '@', 0, false, 6, null);
        String str = this.url;
        if (str != null) {
            String substring = str.substring(indexOf$default, indexOf$default2);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @JvmName(name = "pathSize")
    public final int pathSize() {
        return this.pathSegments.size();
    }

    @NotNull
    @JvmName(name = "encodedPath")
    public final String encodedPath() {
        int indexOf$default = StringsKt.indexOf$default(this.url, IOUtils.DIR_SEPARATOR_UNIX, this.scheme.length() + 3, false, 4, null);
        String str = this.url;
        int delimiterOffset = Util.delimiterOffset(str, "?#", indexOf$default, str.length());
        String str2 = this.url;
        if (str2 != null) {
            String substring = str2.substring(indexOf$default, delimiterOffset);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @NotNull
    @JvmName(name = "encodedPathSegments")
    public final List<String> encodedPathSegments() {
        int indexOf$default = StringsKt.indexOf$default(this.url, IOUtils.DIR_SEPARATOR_UNIX, this.scheme.length() + 3, false, 4, null);
        String str = this.url;
        int delimiterOffset = Util.delimiterOffset(str, "?#", indexOf$default, str.length());
        List<String> arrayList = new ArrayList();
        while (indexOf$default < delimiterOffset) {
            indexOf$default++;
            int delimiterOffset2 = Util.delimiterOffset(this.url, IOUtils.DIR_SEPARATOR_UNIX, indexOf$default, delimiterOffset);
            String str2 = this.url;
            if (str2 != null) {
                String substring = str2.substring(indexOf$default, delimiterOffset2);
                Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                arrayList.add(substring);
                indexOf$default = delimiterOffset2;
            } else {
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
        }
        return arrayList;
    }

    @Nullable
    @JvmName(name = "encodedQuery")
    public final String encodedQuery() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        int indexOf$default = StringsKt.indexOf$default(this.url, '?', 0, false, 6, null) + 1;
        String str = this.url;
        int delimiterOffset = Util.delimiterOffset(str, '#', indexOf$default, str.length());
        String str2 = this.url;
        if (str2 != null) {
            String substring = str2.substring(indexOf$default, delimiterOffset);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @Nullable
    @JvmName(name = "query")
    public final String query() {
        if (this.queryNamesAndValues == null) {
            return null;
        }
        StringBuilder stringBuilder = new StringBuilder();
        Companion.toQueryString$okhttp(this.queryNamesAndValues, stringBuilder);
        return stringBuilder.toString();
    }

    @JvmName(name = "querySize")
    public final int querySize() {
        List list = this.queryNamesAndValues;
        return list != null ? list.size() / 2 : 0;
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.Nullable
    public final java.lang.String queryParameter(@org.jetbrains.annotations.NotNull java.lang.String r6) {
        /*
        r5 = this;
        r0 = "name";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r6, r0);
        r0 = r5.queryNamesAndValues;
        r1 = 0;
        if (r0 != 0) goto L_0x000b;
    L_0x000a:
        return r1;
    L_0x000b:
        r2 = 0;
        r0 = r0.size();
        r0 = kotlin.ranges.RangesKt.until(r2, r0);
        r2 = 2;
        r0 = kotlin.ranges.RangesKt.step(r0, r2);
        r2 = r0.getFirst();
        r3 = r0.getLast();
        r0 = r0.getStep();
        if (r0 < 0) goto L_0x002a;
    L_0x0027:
        if (r2 > r3) goto L_0x0049;
    L_0x0029:
        goto L_0x002c;
    L_0x002a:
        if (r2 < r3) goto L_0x0049;
    L_0x002c:
        r4 = r5.queryNamesAndValues;
        r4 = r4.get(r2);
        r4 = (java.lang.String) r4;
        r4 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r4);
        if (r4 == 0) goto L_0x0045;
    L_0x003a:
        r6 = r5.queryNamesAndValues;
        r2 = r2 + 1;
        r6 = r6.get(r2);
        r6 = (java.lang.String) r6;
        return r6;
    L_0x0045:
        if (r2 == r3) goto L_0x0049;
    L_0x0047:
        r2 = r2 + r0;
        goto L_0x002c;
    L_0x0049:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryParameter(java.lang.String):java.lang.String");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    @kotlin.jvm.JvmName(name = "queryParameterNames")
    public final java.util.Set<java.lang.String> queryParameterNames() {
        /*
        r5 = this;
        r0 = r5.queryNamesAndValues;
        if (r0 != 0) goto L_0x0009;
    L_0x0004:
        r0 = kotlin.collections.SetsKt.emptySet();
        return r0;
    L_0x0009:
        r0 = new java.util.LinkedHashSet;
        r0.<init>();
        r1 = 0;
        r2 = r5.queryNamesAndValues;
        r2 = r2.size();
        r1 = kotlin.ranges.RangesKt.until(r1, r2);
        r2 = 2;
        r1 = kotlin.ranges.RangesKt.step(r1, r2);
        r2 = r1.getFirst();
        r3 = r1.getLast();
        r1 = r1.getStep();
        if (r1 < 0) goto L_0x002f;
    L_0x002c:
        if (r2 > r3) goto L_0x0043;
    L_0x002e:
        goto L_0x0031;
    L_0x002f:
        if (r2 < r3) goto L_0x0043;
    L_0x0031:
        r4 = r5.queryNamesAndValues;
        r4 = r4.get(r2);
        if (r4 != 0) goto L_0x003c;
    L_0x0039:
        kotlin.jvm.internal.Intrinsics.throwNpe();
    L_0x003c:
        r0.add(r4);
        if (r2 == r3) goto L_0x0043;
    L_0x0041:
        r2 = r2 + r1;
        goto L_0x0031;
    L_0x0043:
        r0 = java.util.Collections.unmodifiableSet(r0);
        r1 = "Collections.unmodifiableSet(result)";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r0, r1);
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryParameterNames():java.util.Set<java.lang.String>");
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @org.jetbrains.annotations.NotNull
    public final java.util.List<java.lang.String> queryParameterValues(@org.jetbrains.annotations.NotNull java.lang.String r7) {
        /*
        r6 = this;
        r0 = "name";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r7, r0);
        r0 = r6.queryNamesAndValues;
        if (r0 != 0) goto L_0x000e;
    L_0x0009:
        r7 = kotlin.collections.CollectionsKt.emptyList();
        return r7;
    L_0x000e:
        r0 = new java.util.ArrayList;
        r0.<init>();
        r1 = 0;
        r2 = r6.queryNamesAndValues;
        r2 = r2.size();
        r1 = kotlin.ranges.RangesKt.until(r1, r2);
        r2 = 2;
        r1 = kotlin.ranges.RangesKt.step(r1, r2);
        r2 = r1.getFirst();
        r3 = r1.getLast();
        r1 = r1.getStep();
        if (r1 < 0) goto L_0x0034;
    L_0x0031:
        if (r2 > r3) goto L_0x0053;
    L_0x0033:
        goto L_0x0036;
    L_0x0034:
        if (r2 < r3) goto L_0x0053;
    L_0x0036:
        r4 = r6.queryNamesAndValues;
        r4 = r4.get(r2);
        r4 = (java.lang.String) r4;
        r4 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r4);
        if (r4 == 0) goto L_0x004f;
    L_0x0044:
        r4 = r6.queryNamesAndValues;
        r5 = r2 + 1;
        r4 = r4.get(r5);
        r0.add(r4);
    L_0x004f:
        if (r2 == r3) goto L_0x0053;
    L_0x0051:
        r2 = r2 + r1;
        goto L_0x0036;
    L_0x0053:
        r7 = java.util.Collections.unmodifiableList(r0);
        r0 = "Collections.unmodifiableList(result)";
        kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r7, r0);
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.queryParameterValues(java.lang.String):java.util.List<java.lang.String>");
    }

    @NotNull
    public final String queryParameterName(int i) {
        List list = this.queryNamesAndValues;
        if (list != null) {
            i = list.get(i * 2);
            if (i == 0) {
                Intrinsics.throwNpe();
            }
            return (String) i;
        }
        throw new IndexOutOfBoundsException();
    }

    @Nullable
    public final String queryParameterValue(int i) {
        List list = this.queryNamesAndValues;
        if (list != null) {
            return (String) list.get((i * 2) + 1);
        }
        throw new IndexOutOfBoundsException();
    }

    @Nullable
    @JvmName(name = "encodedFragment")
    public final String encodedFragment() {
        if (this.fragment == null) {
            return null;
        }
        int indexOf$default = StringsKt.indexOf$default(this.url, '#', 0, false, 6, null) + 1;
        String str = this.url;
        if (str != null) {
            String substring = str.substring(indexOf$default);
            Intrinsics.checkExpressionValueIsNotNull(substring, "(this as java.lang.String).substring(startIndex)");
            return substring;
        }
        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
    }

    @NotNull
    public final String redact() {
        HttpUrl$Builder newBuilder = newBuilder("/...");
        if (newBuilder == null) {
            Intrinsics.throwNpe();
        }
        String str = "";
        return newBuilder.username(str).password(str).build().toString();
    }

    @Nullable
    public final HttpUrl resolve(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "link");
        str = newBuilder(str);
        return str != null ? str.build() : null;
    }

    @NotNull
    public final HttpUrl$Builder newBuilder() {
        HttpUrl$Builder httpUrl$Builder = new HttpUrl$Builder();
        httpUrl$Builder.setScheme$okhttp(this.scheme);
        httpUrl$Builder.setEncodedUsername$okhttp(encodedUsername());
        httpUrl$Builder.setEncodedPassword$okhttp(encodedPassword());
        httpUrl$Builder.setHost$okhttp(this.host);
        httpUrl$Builder.setPort$okhttp(this.port != Companion.defaultPort(this.scheme) ? this.port : -1);
        httpUrl$Builder.getEncodedPathSegments$okhttp().clear();
        httpUrl$Builder.getEncodedPathSegments$okhttp().addAll(encodedPathSegments());
        httpUrl$Builder.encodedQuery(encodedQuery());
        httpUrl$Builder.setEncodedFragment$okhttp(encodedFragment());
        return httpUrl$Builder;
    }

    @org.jetbrains.annotations.Nullable
    public final okhttp3.HttpUrl$Builder newBuilder(@org.jetbrains.annotations.NotNull java.lang.String r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r1 = this;
        r0 = "link";
        kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r2, r0);
        r0 = new okhttp3.HttpUrl$Builder;	 Catch:{ IllegalArgumentException -> 0x000f }
        r0.<init>();	 Catch:{ IllegalArgumentException -> 0x000f }
        r2 = r0.parse$okhttp(r1, r2);	 Catch:{ IllegalArgumentException -> 0x000f }
        goto L_0x0010;
    L_0x000f:
        r2 = 0;
    L_0x0010:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.HttpUrl.newBuilder(java.lang.String):okhttp3.HttpUrl$Builder");
    }

    public boolean equals(@Nullable Object obj) {
        return (!(obj instanceof HttpUrl) || Intrinsics.areEqual(((HttpUrl) obj).url, this.url) == null) ? null : true;
    }

    public int hashCode() {
        return this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return this.url;
    }

    @Nullable
    public final String topPrivateDomain() {
        if (Util.canParseAsIpAddress(this.host)) {
            return null;
        }
        return PublicSuffixDatabase.Companion.get().getEffectiveTldPlusOne(this.host);
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to toUrl()", replaceWith = @ReplaceWith(expression = "toUrl()", imports = {}))
    @JvmName(name = "-deprecated_url")
    public final URL -deprecated_url() {
        return url();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to toUri()", replaceWith = @ReplaceWith(expression = "toUri()", imports = {}))
    @JvmName(name = "-deprecated_uri")
    public final URI -deprecated_uri() {
        return uri();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "scheme", imports = {}))
    @JvmName(name = "-deprecated_scheme")
    public final String -deprecated_scheme() {
        return this.scheme;
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedUsername", imports = {}))
    @JvmName(name = "-deprecated_encodedUsername")
    public final String -deprecated_encodedUsername() {
        return encodedUsername();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "username", imports = {}))
    @JvmName(name = "-deprecated_username")
    public final String -deprecated_username() {
        return this.username;
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPassword", imports = {}))
    @JvmName(name = "-deprecated_encodedPassword")
    public final String -deprecated_encodedPassword() {
        return encodedPassword();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "password", imports = {}))
    @JvmName(name = "-deprecated_password")
    public final String -deprecated_password() {
        return this.password;
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "host", imports = {}))
    @JvmName(name = "-deprecated_host")
    public final String -deprecated_host() {
        return this.host;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "port", imports = {}))
    @JvmName(name = "-deprecated_port")
    public final int -deprecated_port() {
        return this.port;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "pathSize", imports = {}))
    @JvmName(name = "-deprecated_pathSize")
    public final int -deprecated_pathSize() {
        return pathSize();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPath", imports = {}))
    @JvmName(name = "-deprecated_encodedPath")
    public final String -deprecated_encodedPath() {
        return encodedPath();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedPathSegments", imports = {}))
    @JvmName(name = "-deprecated_encodedPathSegments")
    public final List<String> -deprecated_encodedPathSegments() {
        return encodedPathSegments();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "pathSegments", imports = {}))
    @JvmName(name = "-deprecated_pathSegments")
    public final List<String> -deprecated_pathSegments() {
        return this.pathSegments;
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedQuery", imports = {}))
    @Nullable
    @JvmName(name = "-deprecated_encodedQuery")
    public final String -deprecated_encodedQuery() {
        return encodedQuery();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "query", imports = {}))
    @Nullable
    @JvmName(name = "-deprecated_query")
    public final String -deprecated_query() {
        return query();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "querySize", imports = {}))
    @JvmName(name = "-deprecated_querySize")
    public final int -deprecated_querySize() {
        return querySize();
    }

    @NotNull
    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "queryParameterNames", imports = {}))
    @JvmName(name = "-deprecated_queryParameterNames")
    public final Set<String> -deprecated_queryParameterNames() {
        return queryParameterNames();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "encodedFragment", imports = {}))
    @Nullable
    @JvmName(name = "-deprecated_encodedFragment")
    public final String -deprecated_encodedFragment() {
        return encodedFragment();
    }

    @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "fragment", imports = {}))
    @Nullable
    @JvmName(name = "-deprecated_fragment")
    public final String -deprecated_fragment() {
        return this.fragment;
    }
}
