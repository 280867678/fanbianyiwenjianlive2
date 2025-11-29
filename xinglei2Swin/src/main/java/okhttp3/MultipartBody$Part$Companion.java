package okhttp3;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MultipartBody.Part;
import okhttp3.RequestBody.Companion;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0007J\"\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\u000e"}, d2 = {"Lokhttp3/MultipartBody$Part$Companion;", "", "()V", "create", "Lokhttp3/MultipartBody$Part;", "headers", "Lokhttp3/Headers;", "body", "Lokhttp3/RequestBody;", "createFormData", "name", "", "value", "filename", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class MultipartBody$Part$Companion {
    private MultipartBody$Part$Companion() {
    }

    @JvmStatic
    @NotNull
    public final Part create(@NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        return create(null, requestBody);
    }

    @JvmStatic
    @NotNull
    public final Part create(@Nullable Headers headers, @NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        Object obj = 1;
        if (((headers != null ? headers.get("Content-Type") : null) == null ? 1 : null) != null) {
            if ((headers != null ? headers.get("Content-Length") : null) != null) {
                obj = null;
            }
            if (obj != null) {
                return new Part(headers, requestBody, null);
            }
            throw new IllegalArgumentException("Unexpected header: Content-Length".toString());
        }
        throw new IllegalArgumentException("Unexpected header: Content-Type".toString());
    }

    @JvmStatic
    @NotNull
    public final Part createFormData(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        return createFormData(str, null, Companion.create$default(RequestBody.Companion, str2, null, 1, null));
    }

    @JvmStatic
    @NotNull
    public final Part createFormData(@NotNull String str, @Nullable String str2, @NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("form-data; name=");
        MultipartBody.Companion.appendQuotedString$okhttp(stringBuilder, str);
        if (str2 != null) {
            stringBuilder.append("; filename=");
            MultipartBody.Companion.appendQuotedString$okhttp(stringBuilder, str2);
        }
        str = stringBuilder.toString();
        Intrinsics.checkExpressionValueIsNotNull(str, "StringBuilder().apply(builderAction).toString()");
        return create(new Headers$Builder().addUnsafeNonAscii("Content-Disposition", str).build(), requestBody);
    }
}
