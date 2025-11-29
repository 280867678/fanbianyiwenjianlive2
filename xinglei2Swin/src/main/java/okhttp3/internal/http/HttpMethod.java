package okhttp3.internal.http;

import com.alipay.sdk.packet.e;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.eclipse.jetty.http.HttpMethods;
import org.jetbrains.annotations.NotNull;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u000e\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u000b"}, d2 = {"Lokhttp3/internal/http/HttpMethod;", "", "()V", "invalidatesCache", "", "method", "", "permitsRequestBody", "redirectsToGet", "redirectsWithBody", "requiresRequestBody", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class HttpMethod {
    public static final HttpMethod INSTANCE = new HttpMethod();

    private HttpMethod() {
    }

    public final boolean invalidatesCache(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, e.q);
        if (!(Intrinsics.areEqual((Object) str, HttpMethods.POST) || Intrinsics.areEqual((Object) str, (Object) "PATCH") || Intrinsics.areEqual((Object) str, HttpMethods.PUT) || Intrinsics.areEqual((Object) str, HttpMethods.DELETE))) {
            if (Intrinsics.areEqual((Object) str, HttpMethods.MOVE) == null) {
                return null;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean requiresRequestBody(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, e.q);
        if (!(Intrinsics.areEqual((Object) str, HttpMethods.POST) || Intrinsics.areEqual((Object) str, HttpMethods.PUT) || Intrinsics.areEqual((Object) str, (Object) "PATCH") || Intrinsics.areEqual((Object) str, (Object) "PROPPATCH"))) {
            if (Intrinsics.areEqual((Object) str, (Object) "REPORT") == null) {
                return null;
            }
        }
        return true;
    }

    @JvmStatic
    public static final boolean permitsRequestBody(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, e.q);
        return (Intrinsics.areEqual((Object) str, HttpMethods.GET) || Intrinsics.areEqual((Object) str, (Object) "HEAD") != null) ? null : true;
    }

    public final boolean redirectsWithBody(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, e.q);
        return Intrinsics.areEqual((Object) str, (Object) "PROPFIND");
    }

    public final boolean redirectsToGet(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, e.q);
        return Intrinsics.areEqual((Object) str, (Object) "PROPFIND") ^ 1;
    }
}
