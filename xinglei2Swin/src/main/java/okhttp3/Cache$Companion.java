package okhttp3;

import com.slzhibo.library.utils.LogConstants;
import java.io.IOException;
import java.util.Collection;
import java.util.Set;
import java.util.TreeSet;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Typography;
import okhttp3.internal.Util;
import okio.BufferedSource;
import okio.ByteString;
import org.eclipse.jetty.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0007J\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0000¢\u0006\u0002\b\u000fJ\u0018\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002J\u001e\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00112\u0006\u0010\u0019\u001a\u00020\u001aJ\n\u0010\u001b\u001a\u00020\u0015*\u00020\u0017J\u0012\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\t0\u001d*\u00020\u0011H\u0002J\n\u0010\u0010\u001a\u00020\u0011*\u00020\u0017R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lokhttp3/Cache$Companion;", "", "()V", "ENTRY_BODY", "", "ENTRY_COUNT", "ENTRY_METADATA", "VERSION", "key", "", "url", "Lokhttp3/HttpUrl;", "readInt", "source", "Lokio/BufferedSource;", "readInt$okhttp", "varyHeaders", "Lokhttp3/Headers;", "requestHeaders", "responseHeaders", "varyMatches", "", "cachedResponse", "Lokhttp3/Response;", "cachedRequest", "newRequest", "Lokhttp3/Request;", "hasVaryAll", "varyFields", "", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class Cache$Companion {
    private Cache$Companion() {
    }

    @JvmStatic
    @NotNull
    public final String key(@NotNull HttpUrl httpUrl) {
        Intrinsics.checkParameterIsNotNull(httpUrl, "url");
        return ByteString.Companion.encodeUtf8(httpUrl.toString()).md5().hex();
    }

    public final int readInt$okhttp(@NotNull BufferedSource bufferedSource) throws IOException {
        Intrinsics.checkParameterIsNotNull(bufferedSource, LogConstants.ENTER_SOURCE);
        try {
            long readDecimalLong = bufferedSource.readDecimalLong();
            bufferedSource = bufferedSource.readUtf8LineStrict();
            if (readDecimalLong >= 0 && readDecimalLong <= ((long) Integer.MAX_VALUE)) {
                if ((bufferedSource.length() > 0 ? 1 : null) == null) {
                    return (int) readDecimalLong;
                }
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("expected an int but was \"");
            stringBuilder.append(readDecimalLong);
            stringBuilder.append(bufferedSource);
            stringBuilder.append(Typography.quote);
            throw new IOException(stringBuilder.toString());
        } catch (BufferedSource bufferedSource2) {
            throw new IOException(bufferedSource2.getMessage());
        }
    }

    public final boolean varyMatches(@NotNull Response response, @NotNull Headers headers, @NotNull Request request) {
        Intrinsics.checkParameterIsNotNull(response, "cachedResponse");
        Intrinsics.checkParameterIsNotNull(headers, "cachedRequest");
        Intrinsics.checkParameterIsNotNull(request, "newRequest");
        Response<String> varyFields = varyFields(response.headers());
        if ((varyFields instanceof Collection) && varyFields.isEmpty()) {
            return true;
        }
        for (String str : varyFields) {
            if ((Intrinsics.areEqual(headers.values(str), request.headers(str)) ^ 1) != 0) {
                return false;
            }
        }
        return true;
    }

    public final boolean hasVaryAll(@NotNull Response response) {
        Intrinsics.checkParameterIsNotNull(response, "$this$hasVaryAll");
        return varyFields(response.headers()).contains("*");
    }

    private final Set<String> varyFields(@NotNull Headers headers) {
        int size = headers.size();
        Set<String> set = null;
        for (int i = 0; i < size; i++) {
            if (StringsKt__StringsJVMKt.equals(HttpHeaders.VARY, headers.name(i), true)) {
                CharSequence value = headers.value(i);
                if (set == null) {
                    set = new TreeSet(StringsKt__StringsJVMKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
                }
                for (String str : StringsKt__StringsKt.split$default(value, new char[]{','}, false, 0, 6, null)) {
                    if (str != null) {
                        set.add(StringsKt__StringsKt.trim((CharSequence) str).toString());
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
                continue;
            }
        }
        return set != null ? set : SetsKt__SetsKt.emptySet();
    }

    @NotNull
    public final Headers varyHeaders(@NotNull Response response) {
        Intrinsics.checkParameterIsNotNull(response, "$this$varyHeaders");
        Response networkResponse = response.networkResponse();
        if (networkResponse == null) {
            Intrinsics.throwNpe();
        }
        return varyHeaders(networkResponse.request().headers(), response.headers());
    }

    private final Headers varyHeaders(Headers headers, Headers headers2) {
        headers2 = varyFields(headers2);
        if (headers2.isEmpty()) {
            return Util.EMPTY_HEADERS;
        }
        Headers$Builder headers$Builder = new Headers$Builder();
        int size = headers.size();
        for (int i = 0; i < size; i++) {
            String name = headers.name(i);
            if (headers2.contains(name)) {
                headers$Builder.add(name, headers.value(i));
            }
        }
        return headers$Builder.build();
    }
}
