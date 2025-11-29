package okhttp3;

import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.MultipartBody.Part;
import okhttp3.internal.Util;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0016\u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003J \u0010\u000b\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0015\u001a\u00020\u0016J\u000e\u0010\u0017\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lokhttp3/MultipartBody$Builder;", "", "boundary", "", "(Ljava/lang/String;)V", "Lokio/ByteString;", "parts", "", "Lokhttp3/MultipartBody$Part;", "type", "Lokhttp3/MediaType;", "addFormDataPart", "name", "value", "filename", "body", "Lokhttp3/RequestBody;", "addPart", "headers", "Lokhttp3/Headers;", "part", "build", "Lokhttp3/MultipartBody;", "setType", "okhttp"}, k = 1, mv = {1, 1, 15})
public final class MultipartBody$Builder {
    private final ByteString boundary;
    private final List<Part> parts;
    private MediaType type;

    @JvmOverloads
    public MultipartBody$Builder() {
        this(null, 1, null);
    }

    @JvmOverloads
    public MultipartBody$Builder(@NotNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "boundary");
        this.boundary = ByteString.Companion.encodeUtf8(str);
        this.type = MultipartBody.MIXED;
        this.parts = new ArrayList();
    }

    public /* synthetic */ MultipartBody$Builder(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            str = UUID.randomUUID().toString();
            Intrinsics.checkExpressionValueIsNotNull(str, "UUID.randomUUID().toString()");
        }
        this(str);
    }

    @NotNull
    public final MultipartBody$Builder setType(@NotNull MediaType mediaType) {
        Intrinsics.checkParameterIsNotNull(mediaType, "type");
        if (Intrinsics.areEqual(mediaType.type(), (Object) "multipart")) {
            this.type = mediaType;
            return this;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("multipart != ");
        stringBuilder.append(mediaType);
        throw new IllegalArgumentException(stringBuilder.toString().toString());
    }

    @NotNull
    public final MultipartBody$Builder addPart(@NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        addPart(Part.Companion.create(requestBody));
        return this;
    }

    @NotNull
    public final MultipartBody$Builder addPart(@Nullable Headers headers, @NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        addPart(Part.Companion.create(headers, requestBody));
        return this;
    }

    @NotNull
    public final MultipartBody$Builder addFormDataPart(@NotNull String str, @NotNull String str2) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(str2, "value");
        addPart(Part.Companion.createFormData(str, str2));
        return this;
    }

    @NotNull
    public final MultipartBody$Builder addFormDataPart(@NotNull String str, @Nullable String str2, @NotNull RequestBody requestBody) {
        Intrinsics.checkParameterIsNotNull(str, "name");
        Intrinsics.checkParameterIsNotNull(requestBody, TtmlNode.TAG_BODY);
        addPart(Part.Companion.createFormData(str, str2, requestBody));
        return this;
    }

    @NotNull
    public final MultipartBody$Builder addPart(@NotNull Part part) {
        Intrinsics.checkParameterIsNotNull(part, "part");
        this.parts.add(part);
        return this;
    }

    @NotNull
    public final MultipartBody build() {
        if ((this.parts.isEmpty() ^ 1) != 0) {
            return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
        }
        throw new IllegalStateException("Multipart body must have at least one part.".toString());
    }
}
